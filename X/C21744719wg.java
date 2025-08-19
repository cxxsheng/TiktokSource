package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: X.19wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21744719wg {
    public static boolean LIZ;
    public static final Method LIZIZ;
    public static Method LIZJ;
    public static final Method LIZLLL;
    public static final Object LJ;
    public static Method LJFF;

    public static boolean LIZ() {
        Method method = LIZJ;
        if (method == null || LIZIZ == null) {
            if (LIZLLL == null || LJ == null) {
                if (LJFF != null && method != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    static {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            if (System.getProperty("java.specification.version", "99").startsWith("1.")) {
                LIZIZ = ByteBuffer.class.getMethod("cleaner", new Class[0]);
                LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Cleaner").getMethod("clean", new Class[0]);
                return;
            }
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            } catch (Exception unused) {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("jdk.internal.misc.Unsafe");
            }
            LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("invokeCleaner", ByteBuffer.class);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            LJ = declaredField.get(null);
        } catch (Exception unused2) {
        }
    }

    public static void LIZIZ(MappedByteBuffer mappedByteBuffer) {
        Object obj;
        Method method = LIZIZ;
        if (method != null && LIZJ != null) {
            method.setAccessible(true);
            LIZJ.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, mappedByteBuffer, new Object[0]), new Object[0]);
            return;
        }
        Method method2 = LJFF;
        if (method2 != null && LIZJ != null) {
            method2.setAccessible(true);
            LIZJ.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJFF, mappedByteBuffer, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
                return;
            }
            return;
        }
        Method method3 = LIZLLL;
        if (method3 != null && (obj = LJ) != null) {
            method3.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, obj, new Object[]{mappedByteBuffer});
        }
    }

    public static MappedByteBuffer LIZJ(File file, long j, long j2) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        if (j2 >= 2147483647L) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
        } catch (Throwable th) {
            th = th;
        }
        try {
            MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, j, j2);
            C21744919wi.LIZ(randomAccessFile);
            return map;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            C21744919wi.LIZ(randomAccessFile2);
            throw th;
        }
    }
}
