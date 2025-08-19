package X;

import Y.ARunnableS346S0100000_10;
import android.app.Application;
import android.app.Instrumentation;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.launch.AppContextManagerIniter;
import com.ss.android.ugc.aweme.application.PreinstallInstrumentation;
import com.ss.android.ugc.aweme.keva.AwemeKeva;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ijU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258010ijU extends C464070I1q {
    public final Application LIZ;
    public final C0I25 LIZIZ;

    @Override // X.C464070I1q, X.C0I22
    public final void LIZIZ() {
    }

    public static void LJ() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
        Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("currentActivityThread", new Class[0]);
        declaredMethod.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mBoundApplication");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        Field declaredField2 = obj.getClass().getDeclaredField("providers");
        declaredField2.setAccessible(true);
        declaredField2.set(obj, null);
    }

    public static void LJFF() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
        Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("currentActivityThread", null);
        declaredMethod.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
        Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mH");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        Field declaredField2 = Handler.class.getDeclaredField("mCallback");
        declaredField2.setAccessible(true);
        final Handler.Callback callback = (Handler.Callback) declaredField2.get(obj);
        declaredField2.set(obj, new Handler.Callback(callback) { // from class: X.0iYO
            public final Handler.Callback a;

            {
                this.a = callback;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean zHandleMessage;
                try {
                    StackCarrier.replay(message);
                    if (message.what != 113) {
                        Handler.Callback callback2 = this.a;
                        if (callback2 != null) {
                            zHandleMessage = callback2.handleMessage(message);
                        } else {
                            zHandleMessage = false;
                        }
                    } else {
                        Object obj2 = message.obj;
                        if (obj2 instanceof BroadcastReceiver.PendingResult) {
                            ((BroadcastReceiver.PendingResult) obj2).finish();
                        }
                        zHandleMessage = true;
                    }
                    return zHandleMessage;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInstrumentation");
        declaredField3.setAccessible(true);
        Instrumentation instrumentation = (Instrumentation) declaredField3.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        PreinstallInstrumentation preinstallInstrumentation = new PreinstallInstrumentation();
        preinstallInstrumentation.mOrigin = instrumentation;
        declaredField3.set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, preinstallInstrumentation);
    }

    @Override // X.C464070I1q, X.C0I22
    public final void LIZLLL(Context context) {
        AppContextManager.setHost("aweme.snssdk.com", "aweme.snssdk.com", "aweme.snssdk.com");
        this.LIZIZ.getClass();
        AppContextManager.setMainFunction("get_official_package");
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        C1258020ijV.LIZ = 350501;
        Intrinsics.checkNotNull("35.5.0");
        C1258020ijV.LIZIZ = "35.5.0";
        C1258020ijV.LIZJ = false;
        C1258020ijV.LIZLLL = false;
        C1258020ijV.LJ = true;
        this.LIZIZ.getClass();
        C1258030ijW.LIZ = "";
    }

    @Override // X.C464070I1q, X.C0I22
    public final void attachBaseContext(Context context) {
        Lazy lazy = AppContextManagerIniter.LIZ;
        AppContextManagerIniter.LIZJ(this.LIZ);
        AwemeKeva.initKeva(this.LIZ);
        Application application = this.LIZ;
        LocalTest.get().getLocalTestTagSettings();
        C980770bWK.LIZ(application);
        if (!ToolUtils.getCurProcessName(this.LIZ).endsWith("permission") && PreinstallUtils.LIZIZ(this.LIZ)) {
            try {
                LJFF();
            } catch (Exception e) {
                try {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app24.PreinstallApplicationImpl", "attbascon5", "java/lang/Exception", ProfileManager.VERSION);
                    LJFF();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.app24.PreinstallApplicationImpl", "attbascon5", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        Librarian.LIZJ(this.LIZ, AppContextManager.INSTANCE.getVersionName(), null);
        ThreadMethodProxy.start(new TransmitThread(new ARunnableS346S0100000_10(this, 6)));
        try {
            LJ();
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.app24.PreinstallApplicationImpl", "attbascon5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C1258010ijU(Application application, C0I23 c0i23) {
        this.LIZ = application;
        this.LIZIZ = c0i23;
    }
}
