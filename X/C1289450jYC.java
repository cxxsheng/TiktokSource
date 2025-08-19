package X;

import android.content.Context;
import android.os.storage.StorageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0jYC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289450jYC {
    public static C1289450jYC LJI;
    public static volatile boolean LJII;
    public static Context LJIIIIZZ;
    public final InterfaceC1289470jYE LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public volatile Boolean LJ;
    public File LJFF;

    public final String LIZIZ() {
        C1289460jYD c1289460jYD;
        Method method;
        Object obj;
        InterfaceC1289470jYE interfaceC1289470jYE = this.LIZ;
        if (interfaceC1289470jYE != null && (method = (c1289460jYD = (C1289460jYD) interfaceC1289470jYE).LIZ) != null && (obj = c1289460jYD.LIZIZ) != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[0]);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.sto1.SdCardInfo$ReflectStateListener", "getState", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sto1.SdCardInfo$ReflectStateListener", "getState", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return "unknown";
            }
        }
        return "unknown";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state=");
        sb.append(LIZIZ());
        sb.append(", totalSize=");
        sb.append(this.LIZJ);
        sb.append(", availableSize=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1289450jYC.LIZJ():boolean");
    }

    public static C1289450jYC LIZ(Context context) {
        LJIIIIZZ = context.getApplicationContext();
        if (!LJII) {
            synchronized (C1289450jYC.class) {
                if (!LJII) {
                    try {
                        try {
                            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.storage.StorageVolume");
                            Method method = storageManager.getClass().getMethod("getVolumeList", new Class[0]);
                            Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getPathFile", new Class[0]);
                            Method method3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("isRemovable", new Class[0]);
                            Method method4 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getState", new Class[0]);
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, storageManager, new Object[0]);
                            int length = Array.getLength(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                            for (int i = 0; i < length; i++) {
                                Object obj = Array.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, i);
                                if (((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, obj, new Object[0])).booleanValue()) {
                                    File file = (File) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj, new Object[0]);
                                    C1289450jYC c1289450jYC = new C1289450jYC(new C1289460jYD(method4, obj), file.getFreeSpace(), file.getTotalSpace(), file.getPath());
                                    LJI = c1289450jYC;
                                    return c1289450jYC;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sto1.SdCardInfo", "gins1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } finally {
                        LJII = true;
                    }
                }
            }
        }
        return LJI;
    }

    public C1289450jYC(C1289460jYD c1289460jYD, long j, long j2, String str) {
        this.LIZ = c1289460jYD;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
    }
}
