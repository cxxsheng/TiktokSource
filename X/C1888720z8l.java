package X;

import com.GlobalProxyLancet;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.ImageFormat;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0z8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888720z8l {
    public static final Class LIZ;
    public static ImageFormat LIZIZ;
    public static ImageFormat LIZJ;
    public static Method LIZLLL;

    static {
        try {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.fresco.avif.AvifDecoder");
        } catch (Throwable unused) {
            FLog.e("AvifFormatUtil", "No AvifDecoder class");
        }
    }

    public static int[] LIZ(InputStream inputStream) throws IOException {
        Class cls;
        int iAvailable = inputStream.available();
        byte[] bArr = new byte[iAvailable];
        inputStream.reset();
        if (inputStream.read(bArr, 0, iAvailable) != -1 && (cls = LIZ) != null) {
            try {
                if (LIZLLL == null) {
                    LIZLLL = cls.getDeclaredMethod("parseSimpleMeta", byte[].class, Integer.TYPE);
                }
                Method method = LIZLLL;
                if (method != null) {
                    method.setAccessible(true);
                    return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, null, new Object[]{bArr, Integer.valueOf(iAvailable)});
                }
            } catch (IllegalAccessException unused) {
                FLog.e("AvifFormatUtil", "IllegalAccessException happened when invoke parseSimpleMeta");
                return null;
            } catch (NoSuchMethodException unused2) {
                FLog.e("AvifFormatUtil", "No parseSimpleMeta method AvifDecoder");
            } catch (InvocationTargetException unused3) {
                FLog.e("AvifFormatUtil", "InvocationTargetException happened when invoke parseSimpleMeta");
                return null;
            } catch (Throwable unused4) {
                FLog.e("AvifFormatUtil", "Exception happened when invoke parseSimpleMeta");
                return null;
            }
        }
        return null;
    }
}
