package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0I1G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I1G {
    public static volatile C0I1G LIZJ;
    public final Class<?> LIZ;
    public final Class<?> LIZIZ;

    public static C0I1G LJ() {
        if (LIZJ == null) {
            synchronized (C0I1G.class) {
                if (LIZJ == null) {
                    LIZJ = new C0I1G();
                }
            }
        }
        return LIZJ;
    }

    public final String LIZLLL() {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return "";
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod("getDSSL0Result", new Class[0]), null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.LoaderNativeManager", "getDSSL0Result", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZIZ("[loader] ", O.C(" getDSSL0Result# error ", e.getMessage()));
            return "";
        }
    }

    public C0I1G() {
        try {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdinstall.nativeManager.NativeLogManager");
            C0HQY.LIZ("[loader] ", " LoaderNativeManager# reflect success~~~");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.LoaderNativeManager", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            C0HQY.LIZIZ("[loader] ", O.C(" aClass reflect error ", e.getMessage()));
        }
        try {
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.kite_device.wo.loa.LoaderNativeManager", "<i", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZIZ("[loader] ", O.C(" aClassZZ reflect error ", e2.getMessage()));
        }
    }

    public final String LIZ(String str) {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return "";
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getDA0Result", String.class), null, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.LoaderNativeManager", "getDA0Result", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" getDA0Result# error ");
            sb.append(e.getMessage());
            C0HQY.LIZIZ("[loader] ", StringBuilderCache.release(sb));
            return "";
        }
    }

    public final int[] LIZIZ(String[] strArr) {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return new int[0];
        }
        int[] iArr = new int[0];
        try {
            return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getDI0Result", String[].class), null, new Object[]{strArr});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.LoaderNativeManager", "getDI0Result", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" getDI0Result# error ");
            sb.append(e.getMessage());
            C0HQY.LIZIZ("[loader] ", StringBuilderCache.release(sb));
            return iArr;
        }
    }

    public final String LIZJ(String str) {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return "";
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getDM0Result", String.class), null, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.LoaderNativeManager", "getDM0Result", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" getDM0Result# error ");
            sb.append(e.getMessage());
            C0HQY.LIZIZ("[loader] ", StringBuilderCache.release(sb));
            return "";
        }
    }
}
