package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* renamed from: X.0HPE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPE {
    public static String LIZ(Context context, String str) throws CertificateException {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        CertificateFactory certificateFactory;
        String str2 = "";
        try {
            X509Certificate x509Certificate = null;
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
            } catch (PackageManager.NameNotFoundException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures[0].toByteArray());
                try {
                    certificateFactory = CertificateFactory.getInstance("X509");
                } catch (CertificateException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    certificateFactory = null;
                }
                if (certificateFactory != null) {
                    try {
                        Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
                        if (certificateGenerateCertificate instanceof X509Certificate) {
                            x509Certificate = (X509Certificate) certificateGenerateCertificate;
                        }
                    } catch (CertificateException e3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
                try {
                } catch (NoSuchAlgorithmException | CertificateEncodingException e4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
                String strLIZIZ = x509Certificate != null ? LIZIZ(MessageDigest.getInstance("SHA256").digest(x509Certificate.getEncoded())) : "";
                if (strLIZIZ == null) {
                    return strLIZIZ;
                }
                try {
                    return strLIZIZ.replaceAll(Constants.COLON_SEPARATOR, "");
                } catch (Exception e5) {
                    e = e5;
                    str2 = strLIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return str2;
                }
            }
        } catch (Exception e6) {
            e = e6;
        }
        return str2;
    }

    public static String LIZIZ(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            } else if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }
}
