package X;

import com.bytedance.common.profilesdk.ProfileManager;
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

/* renamed from: X.19xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21751219xj {
    public static ASN1Sequence LIZ(ASN1InputStream aSN1InputStream) throws CertificateParsingException, IOException {
        ASN1Primitive object = aSN1InputStream.readObject();
        if (object instanceof ASN1OctetString) {
            ASN1InputStream aSN1InputStream2 = new ASN1InputStream(((ASN1OctetString) object).getOctets());
            try {
                ASN1Primitive object2 = aSN1InputStream2.readObject();
                if (object2 instanceof ASN1Sequence) {
                    return (ASN1Sequence) object2;
                }
                throw new CertificateParsingException("Expected sequence, found ".concat(object2.getClass().getName()));
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.kite_device.soter.Asn1Utils", "getAsn1SequenceFromStream", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.kite_device.soter.Asn1Utils", "getAsn1SequenceFromStream", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } finally {
                    aSN1InputStream2.close();
                }
            }
        }
        throw new CertificateParsingException("Expected octet stream, found ".concat(object.getClass().getName()));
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
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.soter.Asn1Utils", "getAsn1SequenceFromBytes", "java/io/IOException", ProfileManager.VERSION);
                throw new CertificateParsingException("Failed to parse SEQUENCE", e);
            }
        } else {
            throw new CertificateParsingException("Did not find extension with OID 1.3.6.1.4.1.11129.2.1.17");
        }
    }
}
