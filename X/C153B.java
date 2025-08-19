package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import java.lang.ref.WeakReference;

/* renamed from: X.153B, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C153B {
    public static WeakReference<C153S> LIZ;
    public static WeakReference<Activity> LIZIZ;

    static {
        LifecycleSDK.registerAppLifecycleCallback(new EmptyLifecycleCallback() { // from class: X.153E
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
            public final void onActivityDestroyed(Activity activity) {
                C153S c153s;
                super.onActivityDestroyed(activity);
                WeakReference<Activity> weakReference = C153B.LIZIZ;
                if (weakReference != null) {
                    Activity activity2 = weakReference.get();
                    WeakReference<C153S> weakReference2 = C153B.LIZ;
                    if (weakReference2 != null) {
                        c153s = weakReference2.get();
                    } else {
                        c153s = null;
                    }
                    if (activity2 != null && activity == activity2) {
                        LuckyDogLogger.i("InAppNotificationDialog", "onActivityDestroyed() 关闭弹窗");
                        C153B.LIZ(c153s, false);
                        C153B.LIZ = null;
                    }
                }
            }
        });
    }

    public static synchronized void LIZ(C153S c153s, boolean z) {
        if (c153s == null) {
            return;
        }
        LuckyDogLogger.i("InAppNotificationDialog", "dismiss() isShowing = " + c153s.isShowing());
        if (c153s.isShowing()) {
            try {
                if (z) {
                    c153s.LIZ();
                } else {
                    c153s.dismiss();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.no.InAppNotificationDialog", "dis", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("InAppNotificationDialog", th.getMessage());
            }
        }
    }
}
