package X;

import com.GlobalProxyLancet;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.ImageFormat;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0z8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888680z8h {
    public static volatile Class LIZ;
    public static final Class LIZIZ;
    public static ImageFormat LIZJ;
    public static ImageFormat LIZLLL;
    public static ImageFormat LJ;
    public static Method LJFF;
    public static Method LJI;
    public static Method LJII;
    public static Method LJIIIIZZ;

    static {
        try {
            LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.fresco.heif.HeifDecoder");
        } catch (ClassNotFoundException e) {
            FLog.e("HeifFormatUtil", "Heif init ", e);
        }
    }

    public static synchronized Class LIZ() {
        if (LIZ == null) {
            try {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.fresco.nativeheif.Heif");
            } catch (ClassNotFoundException e) {
                FLog.e("HeifFormatUtil", "Heif init ", e);
            }
        }
        return LIZ;
    }

    public static ImageFormat LIZIZ() {
        ImageFormat imageFormat = LJ;
        if (imageFormat != null) {
            return imageFormat;
        }
        Class cls = LIZIZ;
        if (cls == null) {
            return null;
        }
        try {
            LJ = (ImageFormat) cls.getDeclaredField("HEIF_FORMAT_ANIMATED").get(null);
        } catch (IllegalAccessException e) {
            FLog.e("HeifFormatUtil", "HEIF_FORMAT_ANIMATED init ", e);
        } catch (NoSuchFieldException e2) {
            FLog.e("HeifFormatUtil", "HEIF_FORMAT_ANIMATED init ", e2);
        } catch (Exception e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        return LJ;
    }

    public static int[] LIZLLL(InputStream inputStream) {
        Class clsLIZ;
        int iAvailable = inputStream.available();
        byte[] bArr = new byte[iAvailable];
        inputStream.reset();
        if (inputStream.read(bArr, 0, iAvailable) != -1 && (clsLIZ = LIZ()) != null) {
            try {
                if (LJFF == null) {
                    LJFF = clsLIZ.getDeclaredMethod("parseSimpleMeta", byte[].class, Integer.TYPE);
                }
                Method method = LJFF;
                if (method != null) {
                    method.setAccessible(true);
                    return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJFF, null, new Object[]{bArr, Integer.valueOf(iAvailable)});
                }
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (NoSuchMethodException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (InvocationTargetException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            } catch (Exception e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return null;
            }
        }
        return null;
    }

    public static int[] LJFF(InputStream inputStream) throws IOException, SecurityException {
        Class clsLIZ;
        if (inputStream == null) {
            return null;
        }
        int iAvailable = inputStream.available();
        byte[] bArr = new byte[iAvailable];
        inputStream.reset();
        if (inputStream.read(bArr, 0, iAvailable) != -1 && (clsLIZ = LIZ()) != null) {
            try {
                if (LJI == null) {
                    LJI = clsLIZ.getDeclaredMethod("parseThumbMeta", byte[].class, Integer.TYPE);
                }
                Method method = LJI;
                if (method != null) {
                    method.setAccessible(true);
                    return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJI, null, new Object[]{bArr, Integer.valueOf(iAvailable)});
                }
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (NoSuchMethodException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (InvocationTargetException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            } catch (Exception e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return null;
            }
        }
        return null;
    }

    public static int[] LIZJ(int i, long j) throws SecurityException {
        Class clsLIZ = LIZ();
        if (clsLIZ != null) {
            try {
                if (LJII == null) {
                    LJII = clsLIZ.getDeclaredMethod("parseSimpleMetaByNativePtr", Long.TYPE, Integer.TYPE);
                }
                Method method = LJII;
                if (method != null) {
                    method.setAccessible(true);
                    return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJII, null, new Object[]{Long.valueOf(j), Integer.valueOf(i)});
                }
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (NoSuchMethodException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (InvocationTargetException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            } catch (Exception e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return null;
            }
        }
        return null;
    }

    public static int[] LJ(int i, long j) throws SecurityException {
        Class clsLIZ = LIZ();
        if (clsLIZ != null) {
            try {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = clsLIZ.getDeclaredMethod("parseThumbMetaByNativePtr", Long.TYPE, Integer.TYPE);
                }
                Method method = LJIIIIZZ;
                if (method != null) {
                    method.setAccessible(true);
                    return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJIIIIZZ, null, new Object[]{Long.valueOf(j), Integer.valueOf(i)});
                }
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (NoSuchMethodException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (InvocationTargetException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            } catch (Exception e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return null;
            }
        }
        return null;
    }
}
