package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;

/* renamed from: X.19xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21751119xi {
    public static ASN1Sequence LIZ(ASN1InputStream aSN1InputStream) throws CertificateParsingException, IOException {
        ASN1Primitive object = aSN1InputStream.readObject();
        if (!(object instanceof ASN1OctetString)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected octet stream, found ");
            sb.append(object.getClass().getName());
            throw new CertificateParsingException(StringBuilderCache.release(sb));
        }
        ASN1InputStream aSN1InputStream2 = new ASN1InputStream(((ASN1OctetString) object).getOctets());
        try {
            ASN1Primitive object2 = aSN1InputStream2.readObject();
            if (object2 instanceof ASN1Sequence) {
                ASN1Sequence aSN1Sequence = (ASN1Sequence) object2;
                aSN1InputStream2.close();
                return aSN1Sequence;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Expected sequence, found ");
            sb2.append(object2.getClass().getName());
            throw new CertificateParsingException(StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            try {
                aSN1InputStream2.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static byte[] LIZIZ(X509Certificate x509Certificate) throws CertificateParsingException, IOException {
        byte[] extensionValue = x509Certificate.getExtensionValue("1.3.6.1.4.1.11129.2.1.17");
        if (extensionValue != null && extensionValue.length != 0) {
            try {
                ASN1InputStream aSN1InputStream = new ASN1InputStream(extensionValue);
                try {
                    ASN1Sequence aSN1SequenceLIZ = LIZ(aSN1InputStream);
                    aSN1InputStream.close();
                    ASN1Encodable objectAt = aSN1SequenceLIZ.getObjectAt(4);
                    if (objectAt != null && (objectAt instanceof DEROctetString)) {
                        return ((ASN1OctetString) objectAt).getOctets();
                    }
                    throw new CertificateParsingException("Expected DEROctetString");
                } finally {
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.badger.f.a", "a", "java/io/IOException", ProfileManager.VERSION);
                throw new CertificateParsingException("Failed to parse SEQUENCE", e);
            }
        }
        throw new CertificateParsingException("Did not find extension with OID 1.3.6.1.4.1.11129.2.1.17");
    }
}
