package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes41.dex */
public class cv {
    public static final char[] a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    public static final byte[] b = new byte[128];

    static {
        int i = 0;
        do {
            b[i] = -1;
            i++;
        } while (i < 128);
        int i2 = 65;
        do {
            b[i2] = (byte) (i2 - 65);
            i2++;
        } while (i2 <= 90);
        int i3 = 97;
        do {
            b[i3] = (byte) ((i3 - 97) + 26);
            i3++;
        } while (i3 <= 122);
        int i4 = 48;
        do {
            b[i4] = (byte) ((i4 - 48) + 52);
            i4++;
        } while (i4 <= 57);
        byte[] bArr = b;
        bArr[43] = 62;
        bArr[47] = 63;
    }

    public static String a(String str) {
        return db.a(b(str));
    }

    public static String c(byte[] bArr) {
        try {
            return d(bArr);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String b(byte[] bArr) {
        try {
            return d(bArr);
        } catch (Throwable th) {
            dl.a(th, "er", "e64");
            return null;
        }
    }

    public static byte[] a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        if (keyGenerator == null) {
            return null;
        }
        keyGenerator.init(256);
        byte[] encoded = keyGenerator.generateKey().getEncoded();
        PublicKey publicKeyD = db.d();
        if (publicKeyD == null) {
            return null;
        }
        byte[] bArrA = a(encoded, publicKeyD);
        byte[] bArrA2 = a(encoded, bArr);
        byte[] bArr2 = new byte[bArrA.length + bArrA2.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr2, bArrA.length, bArrA2.length);
        return bArr2;
    }

    public static byte[] b(String str) {
        int i;
        byte b2;
        int i2;
        byte b3;
        int i3 = 0;
        if (str == null) {
            return new byte[0];
        }
        byte[] bArrA = db.a(str);
        int length = bArrA.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        while (i3 < length) {
            while (true) {
                i = i3 + 1;
                b2 = b[bArrA[i3]];
                if (i >= length || b2 != -1) {
                    break;
                }
                i3 = i;
            }
            if (b2 != -1) {
                while (true) {
                    i2 = i + 1;
                    b3 = b[bArrA[i]];
                    if (i2 >= length || b3 != -1) {
                        break;
                    }
                    i = i2;
                }
                if (b3 == -1) {
                    break;
                }
                byteArrayOutputStream.write((b2 << 2) | ((b3 & 48) >>> 4));
                while (i2 != length) {
                    int i4 = i2 + 1;
                    byte b4 = bArrA[i2];
                    if (b4 == 61) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    byte b5 = b[b4];
                    if (i4 < length && b5 == -1) {
                        i2 = i4;
                    } else {
                        if (b5 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(((b3 & 15) << 4) | ((b5 & 60) >>> 2));
                        while (i4 != length) {
                            i3 = i4 + 1;
                            byte b6 = bArrA[i4];
                            if (b6 == 61) {
                                return byteArrayOutputStream.toByteArray();
                            }
                            byte b7 = b[b6];
                            if (i3 < length && b7 == -1) {
                                i4 = i3;
                            } else {
                                if (b7 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(b7 | ((b5 & 3) << 6));
                            }
                        }
                        return byteArrayOutputStream.toByteArray();
                    }
                }
                return byteArrayOutputStream.toByteArray();
            }
            break;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String d(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            int i3 = bArr[i] & 255;
            if (i2 == length) {
                char[] cArr = a;
                stringBuffer.append(cArr[i3 >>> 2]);
                stringBuffer.append(cArr[(i3 & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i4 = i2 + 1;
            int i5 = bArr[i2] & 255;
            if (i4 == length) {
                char[] cArr2 = a;
                stringBuffer.append(cArr2[i3 >>> 2]);
                stringBuffer.append(cArr2[((i3 & 3) << 4) | ((i5 & ReportExperiment.MASK_REPORT) >>> 4)]);
                stringBuffer.append(cArr2[(i5 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            i = i4 + 1;
            int i6 = bArr[i4] & 255;
            char[] cArr3 = a;
            stringBuffer.append(cArr3[i3 >>> 2]);
            stringBuffer.append(cArr3[((i3 & 3) << 4) | ((i5 & ReportExperiment.MASK_REPORT) >>> 4)]);
            stringBuffer.append(cArr3[((i5 & 15) << 2) | ((i6 & 192) >>> 6)]);
            stringBuffer.append(cArr3[i6 & 63]);
        }
        return stringBuffer.toString();
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        return c(bArr, bArr2, db.c());
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            return b(bArr, bArr2);
        } catch (Throwable th) {
            dl.a(th, "er", "asEn");
            return null;
        }
    }

    public static byte[] a(byte[] bArr, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(db.c(dj.a));
        cipher.init(1, key);
        return cipher.doFinal(bArr);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return d(bArr, bArr2, bArr3);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return c(bArr, bArr2, bArr3);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        try {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } catch (InvalidAlgorithmParameterException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return cipher.doFinal(bArr2);
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr2);
    }
}
