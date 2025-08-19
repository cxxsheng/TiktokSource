package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.fresco.nativeheif.Heif;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import java.io.UnsupportedEncodingException;

/* renamed from: X.0I6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465340I6n {
    public static String LIZ(String str) {
        String str2 = "ISO-8859-1";
        if (TextUtils.isEmpty("ISO-8859-1")) {
            str2 = "UTF-8";
        }
        try {
            return new String(Base64.decode(str, 0), str2);
        } catch (UnsupportedEncodingException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String recoverVvicMetaData(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strLIZ = LIZ(str);
                String strLIZ2 = LIZ(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ2);
                sb.append(strLIZ);
                return StringBuilderCache.release(sb);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        FLog.d("PreviewBlur", "recoverMetaData: base64data or metaData is null!");
        return null;
    }

    public static String recoverMetaData(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strLIZ = LIZ(str);
                String strLIZ2 = LIZ(str2);
                char cCharAt = strLIZ.charAt(0);
                char cCharAt2 = strLIZ.charAt(1);
                StringBuilder sb = new StringBuilder(strLIZ2);
                sb.setCharAt(166, cCharAt);
                sb.setCharAt(164, cCharAt2);
                sb.append(strLIZ.substring(2));
                return sb.toString();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        FLog.d("PreviewBlur", "recoverMetaData: base64data or metaData is null!");
        return null;
    }

    public static Bitmap getBlurhashBitmap(boolean z, String str, String str2, int i, int i2, InterfaceC465350I6o interfaceC465350I6o) {
        String strRecoverMetaData;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        if (z) {
            strRecoverMetaData = recoverVvicMetaData(str, str2);
        } else {
            strRecoverMetaData = recoverMetaData(str, str2);
        }
        if (TextUtils.isEmpty(strRecoverMetaData)) {
            FLog.d("PreviewBlur", "getBlurhashBitmap: totalImgStr is null!");
            interfaceC465350I6o.decodeFailed("getBlurhashBitmap: totalImgStr is null!");
            return null;
        }
        try {
            try {
                byte[] bytes = strRecoverMetaData.getBytes("ISO-8859-1");
                if (z) {
                    int[] iArr = new int[1];
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = Heif.previewToRgbaBitmap(bytes, bytes.length, 64, 64, iArr);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("previewToRgbaBitmap failed: errCode is ");
                        sb.append(iArr[0]);
                        interfaceC465350I6o.decodeFailed(StringBuilderCache.release(sb));
                        return null;
                    }
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bytes, 0, bytes.length);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
                        interfaceC465350I6o.decodeFailed("BitmapFactory decodeByteArray failed ");
                        return null;
                    }
                }
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.facebook.imagepipeline.nativecode.NativeBlurFilter");
                    Class<?> cls = Integer.TYPE;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("iterativeBoxBlur", Bitmap.class, cls, cls), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, Integer.valueOf(i), Integer.valueOf(i2)});
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NativeBlurFilter deal failed! ");
                    sb2.append(e.getMessage());
                    interfaceC465350I6o.decodeFailed(StringBuilderCache.release(sb2));
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                }
            } catch (Throwable th) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getBlurhashBitmap deal failed! ");
                sb3.append(th.getMessage());
                interfaceC465350I6o.decodeFailed(StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getBlurhashBitmap deal failed! UnsupportedEncodingException ");
            sb4.append(e2.getMessage());
            interfaceC465350I6o.decodeFailed(StringBuilderCache.release(sb4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
