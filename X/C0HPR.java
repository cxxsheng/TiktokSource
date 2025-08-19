package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0HPR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String data, String senderPublicKey, String sign) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(senderPublicKey, "senderPublicKey");
        Intrinsics.checkNotNullParameter(sign, "sign");
        try {
            byte[] bArrDecode = Base64.decode(senderPublicKey, 0);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            if (keyFactory != null) {
                PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode));
                Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                if (publicKeyGeneratePublic != null) {
                    Signature signature = Signature.getInstance("SHA256withRSA");
                    signature.initVerify(publicKeyGeneratePublic);
                    byte[] bytes = data.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    signature.update(bytes);
                    return signature.verify(Base64.decode(sign, 0));
                }
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.deb.uti.ope35", "gpub1k", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        } catch (NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.deb.uti.ope35", "gpub1k", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return false;
        } catch (InvalidKeySpecException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.ope.deb.uti.ope35", "gpub1k", "java/security/spec/InvalidKeySpecException", ProfileManager.VERSION);
            return false;
        }
        return false;
    }
}
