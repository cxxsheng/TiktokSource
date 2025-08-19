package X;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.util.Arrays;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import net.bytedance.zdplib.Delta;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.jcajce.JcaPKCS10CertificationRequestBuilder;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21751019xh {
    public static boolean LIZ;

    @JvmStatic
    public static final KeyPair LIZJ(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        Intrinsics.checkExpressionValueIsNotNull(keyPairGenerator, "KeyPairGenerator.getInst…Y_STORE_PROVIDER_ANDROID)");
        if (str == null) {
            Intrinsics.throwNpe();
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 4).setDigests("SHA-256").build();
        Intrinsics.checkExpressionValueIsNotNull(keyGenParameterSpecBuild, "KeyGenParameterSpec.Buil…256)\n            .build()");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkExpressionValueIsNotNull(keyPairGenerateKeyPair, "keyGen.generateKeyPair()");
        return keyPairGenerateKeyPair;
    }

    @JvmStatic
    public static final String LJ(ECPublicKey eCPublicKey) {
        ECPoint point = eCPublicKey.getW();
        Intrinsics.checkExpressionValueIsNotNull(point, "point");
        byte[] byteArray = point.getAffineX().toByteArray();
        byte[] byteArray2 = point.getAffineY().toByteArray();
        if (byteArray[0] == 0) {
            byteArray = Arrays.copyOfRange(byteArray, 1, byteArray.length);
        }
        if (byteArray2[0] == 0) {
            byteArray2 = Arrays.copyOfRange(byteArray2, 1, byteArray2.length);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("04");
        sb.append(Delta.LIZLLL(byteArray));
        sb.append(Delta.LIZLLL(byteArray2));
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(C813300Vob c813300Vob, C813360Voh c813360Voh) throws NoSuchAlgorithmException {
        String str = c813360Voh.LIZ;
        String str2 = c813360Voh.LIZJ;
        AbstractC813420Von abstractC813420Von = c813360Voh.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('#');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = Charsets.UTF_8;
        if (strRelease != null) {
            byte[] bytes = strRelease.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            c813300Vob.LJ(Base64.encodeToString(bArrDigest, 2));
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("bd_ticket_guard_key_attestation", 4).setDigests("SHA-256").setAttestationChallenge(bArrDigest).build();
            Intrinsics.checkExpressionValueIsNotNull(keyGenParameterSpecBuild, "KeyGenParameterSpec.Buil…nge)\n            .build()");
            Intrinsics.checkExpressionValueIsNotNull(abstractC813420Von.LIZJ(keyGenParameterSpecBuild).generateKeyPair(), "keyGen.generateKeyPair()");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @JvmStatic
    public static final String LIZIZ(String str, KeyPair keyPair) throws OperatorCreationException, IOException, InvalidKeyException {
        ContentSigner contentSignerBuild = new JcaContentSignerBuilder("SHA256withECDSA").build(keyPair.getPrivate());
        JcaPKCS10CertificationRequestBuilder jcaPKCS10CertificationRequestBuilder = new JcaPKCS10CertificationRequestBuilder(new X500Name(str), keyPair.getPublic());
        ExtensionsGenerator extensionsGenerator = new ExtensionsGenerator();
        extensionsGenerator.addExtension(Extension.basicConstraints, true, (ASN1Encodable) new BasicConstraints(true));
        jcaPKCS10CertificationRequestBuilder.addAttribute(PKCSObjectIdentifiers.pkcs_9_at_extensionRequest, extensionsGenerator.generate());
        PKCS10CertificationRequest csr = jcaPKCS10CertificationRequestBuilder.build(contentSignerBuild);
        Intrinsics.checkExpressionValueIsNotNull(csr, "csr");
        PemObject pemObject = new PemObject("CERTIFICATE REQUEST", csr.getEncoded());
        StringWriter stringWriter = new StringWriter();
        PemWriter pemWriter = new PemWriter(stringWriter);
        pemWriter.writeObject(pemObject);
        pemWriter.close();
        stringWriter.close();
        String string = stringWriter.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "stringWriter.toString()");
        return string;
    }

    @JvmStatic
    public static final boolean LIZLLL(PrivateKey privateKey, byte[] bArr) throws JSONException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, IOException, CertificateException {
        byte[] bytes = "test".getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKey);
        signature.update(bytes);
        byte[] bArrSign = signature.sign();
        Intrinsics.checkExpressionValueIsNotNull(bArrSign, "s.sign()");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
        byteArrayInputStream.close();
        if ((certificateGenerateCertificate instanceof X509Certificate) && certificateGenerateCertificate != null) {
            Signature signature2 = Signature.getInstance("SHA256withECDSA");
            signature2.initVerify(certificateGenerateCertificate);
            signature2.update(bytes);
            boolean zVerify = signature2.verify(bArrSign);
            if (!zVerify) {
                KProperty[] kPropertyArr = TicketGuardEventHelper.LIZ;
                TicketGuardEventHelper.onEvent("bd_ticket_guard_key_cert_not_match", new JSONObject());
            }
            return zVerify;
        }
        return false;
    }
}
