package X;

import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutOnNewIntentListenerTask;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;

/* renamed from: X.0iF2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1239130iF2 implements Handler.Callback {
    public static boolean c = true;
    public final IBinder a;
    public final Handler.Callback b;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final boolean LIZ(Message message) {
        if (c && message.what == 159) {
            IBinder iBinderLIZJ = LandingPathCutOnNewIntentListenerTask.LIZJ(message);
            if (this.a == iBinderLIZJ) {
                try {
                    Object instanceField = ReflectHelper.getInstanceField(message.obj.getClass(), "mLifecycleStateRequest", message.obj);
                    if (instanceField != null && instanceField.getClass().getName().contains("PauseActivityItem")) {
                        int i = Build.VERSION.SDK_INT;
                        if (i == 28) {
                            ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager"), "activityPaused", new Class[]{IBinder.class}, new Object[]{iBinderLIZJ}, ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager"), "getService", new Object[0]));
                            return true;
                        }
                        if (i > 28 && i <= 30) {
                            ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityTaskManager"), "activityPaused", new Class[]{IBinder.class}, new Object[]{iBinderLIZJ}, ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager"), "getService", new Object[0]));
                            return true;
                        }
                        ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityClient"), "activityPaused", new Class[]{IBinder.class}, new Object[]{iBinderLIZJ}, ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityClient"), "getInstance", new Object[0]));
                        return true;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.lan9", "pau1dee1hanac", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return true;
            }
            Handler.Callback callback = this.b;
            if (callback == null) {
                return false;
            }
            return callback.handleMessage(message);
        }
        Handler.Callback callback2 = this.b;
        if (callback2 == null) {
            return false;
        }
        return callback2.handleMessage(message);
    }

    public C1239130iF2(IBinder iBinder, Handler.Callback callback) {
        this.a = iBinder;
        this.b = callback;
    }
}
