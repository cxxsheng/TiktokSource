package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0Hsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459270Hsw {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] LIZIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String LIZJ(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            bArrDigest = null;
        }
        return LIZ(bArrDigest);
    }

    public static String LIZ(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return null;
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        int i2 = 0;
        do {
            int i3 = i2 + 1;
            char[] cArr2 = LIZ;
            byte b = bArr[i];
            cArr[i2] = cArr2[(b >>> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b & 15];
            i++;
        } while (i < length);
        return new String(cArr);
    }

    public static String LJ(byte[] bArr) {
        int length = bArr.length;
        if (length <= bArr.length) {
            int i = length * 2;
            char[] cArr = new char[i];
            int i2 = 0;
            for (byte b : bArr) {
                int i3 = b & 255;
                int i4 = i2 + 1;
                char[] cArr2 = LIZIZ;
                cArr[i2] = cArr2[i3 >> 4];
                i2 = i4 + 1;
                cArr[i4] = cArr2[i3 & 15];
            }
            return String.valueOf(cArr, 0, i);
        }
        throw new IndexOutOfBoundsException();
    }

    public static String LIZIZ(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrDigest = null;
        bArrDigest = null;
        bArrDigest = null;
        bArrDigest = null;
        FileInputStream fileInputStream2 = null;
        try {
            if (file != null) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, MessageDigest.getInstance("MD5"));
                        while (digestInputStream.read(new byte[262144]) > 0) {
                        }
                        bArrDigest = digestInputStream.getMessageDigest().digest();
                    } catch (IOException e) {
                        e = e;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C444690HPc.LIZ(fileInputStream);
                        return LIZ(bArrDigest);
                    } catch (NoSuchAlgorithmException e2) {
                        e = e2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C444690HPc.LIZ(fileInputStream);
                        return LIZ(bArrDigest);
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileInputStream = null;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C444690HPc.LIZ(fileInputStream);
                    return LIZ(bArrDigest);
                } catch (NoSuchAlgorithmException e4) {
                    e = e4;
                    fileInputStream = null;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C444690HPc.LIZ(fileInputStream);
                    return LIZ(bArrDigest);
                } catch (Throwable th) {
                    th = th;
                    C444690HPc.LIZ(fileInputStream2);
                    throw th;
                }
                C444690HPc.LIZ(fileInputStream);
            }
            return LIZ(bArrDigest);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
        }
    }

    public static String LIZLLL(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileInputStream = fileInputStream2;
        }
        try {
            byte[] bArr = new byte[1024];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            fileInputStream.close();
            String strLJ = LJ(messageDigest.digest());
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
            return strLJ;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return "";
                } catch (IOException unused2) {
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
