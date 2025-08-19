package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.18Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21348318Zq {
    public static void LIZIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.ima38", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static byte[] LJ(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr);
                    if (i > -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        LIZIZ(byteArrayOutputStream);
                        return byteArrayOutputStream.toByteArray();
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.ima38", "readFromRawInput", "java/io/IOException", ProfileManager.VERSION);
                    LIZIZ(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th) {
                LIZIZ(byteArrayOutputStream);
                throw th;
            }
        }
    }

    public static byte[] LIZLLL(byte[] bArr, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            int length = str.length() / 2;
            byte[] bArr2 = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr2[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 12, bArr.length);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(Arrays.copyOfRange(bArr, 0, 12));
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArrCopyOfRange);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.ima38", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int LIZ(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = C18WZ.LIZLLL().LJJIIJZLJL;
        int i6 = 1;
        if (i5 <= 0) {
            int i7 = i3 / 2;
            int i8 = i4 / 2;
            while (i7 / i6 >= i && i8 / i6 >= i2) {
                i6 *= 2;
            }
            return i6;
        }
        while (i3 / i6 >= i && i4 / i6 >= i2) {
            i6 *= 2;
        }
        return Math.max(i6, i5);
    }

    public static Bitmap LIZJ(String str, int i, int i2, Bitmap.Config config) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i > 0 && i2 > 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            options.inSampleSize = LIZ(i, i2, options);
            options.inJustDecodeBounds = false;
            options.inPurgeable = true;
            options.inInputShareable = true;
            options.inPreferredConfig = config;
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.ima38", "com3im", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof OutOfMemoryError) {
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                    }
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inDither = true;
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
    }
}
