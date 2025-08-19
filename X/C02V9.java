package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.godzilla.common.Logger;
import com.bytedance.platform.godzilla.utils.FieldUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.lang.reflect.Field;
import java.util.Objects;

/* renamed from: X.02V9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02V9 implements Application.ActivityLifecycleCallbacks {
    public Field a;
    public Field b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Logger.LIZ();
        if (this.a == null) {
            return;
        }
        try {
            final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.02V8
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    try {
                        Object obj = this.b.a.get(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                        C02V9 c02v9 = this.b;
                        if (c02v9.b == null) {
                            c02v9.b = FieldUtils.getField(obj.getClass(), "mHandler");
                        }
                        Handler handler = (Handler) this.b.b.get(obj);
                        Field field = FieldUtils.getField(Handler.class, "mCallback");
                        Handler.Callback callback = (Handler.Callback) field.get(handler);
                        if (callback != null && callback.getClass().getName().equals(C02V7.class.getName())) {
                            Logger.LIZ();
                        } else {
                            field.set(handler, new Handler.Callback(handler) { // from class: X.02V7
                                public final Handler a;
                                public final boolean b = !C153800bd.LIZ;

                                @Override // android.os.Handler.Callback
                                public final boolean handleMessage(Message message) {
                                    try {
                                        StackCarrier.replay(message);
                                        LIZ(message);
                                        StackCarrier.restore();
                                        return true;
                                    } catch (Throwable th) {
                                        StackCarrier.restore();
                                        throw th;
                                    }
                                }

                                {
                                    this.a = handler;
                                }

                                public final void LIZ(Message message) {
                                    try {
                                        if (this.b) {
                                            Objects.toString(message);
                                            Logger.LIZ();
                                        }
                                        this.a.handleMessage(message);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.god.vie34", "com_ss_android_ugc_aweme_godzilla_ViewRootImplHandlerHook2$PreventHandlerCallback_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                            Logger.LIZ();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.god.ViewRootImplHandlerHook2$1", "ovatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.god.vie27", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
