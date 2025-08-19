package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.02Ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C625402Ph {
    public static Application LIZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getApplication", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), null, new Object[0]), new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                return (Application) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
            throw new NullPointerException("you should init first");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sho1.scr4.uti.WindowAutoSizeUtils", "gapp2bref1", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            throw new NullPointerException("you should init first");
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sho1.scr4.uti.WindowAutoSizeUtils", "gapp2bref1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
            throw new NullPointerException("you should init first");
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.wi.ba.sho1.scr4.uti.WindowAutoSizeUtils", "gapp2bref1", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e3);
            throw new NullPointerException("you should init first");
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.wi.ba.sho1.scr4.uti.WindowAutoSizeUtils", "gapp2bref1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e4);
            throw new NullPointerException("you should init first");
        }
    }
}
