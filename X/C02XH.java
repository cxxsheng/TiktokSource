package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02XH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02XH {
    public static final Field LIZ;

    static {
        try {
            LIZ = View.class.getDeclaredField("mContext");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cat15.cat16", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Cathy", "contextField hookFail", e);
            LIZ = null;
        }
    }

    public static void LIZIZ(Activity activity, View view) {
        int childCount;
        synchronized (view) {
            if (!(view.getContext() instanceof Activity) || !Intrinsics.areEqual(view.getContext(), activity)) {
                LIZ(activity, view);
                if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() - 1 >= 0) {
                    int i = 0;
                    while (true) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, i);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                        LIZIZ(activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (i == childCount) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }

    public static void LIZ(Activity activity, View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Field field = LIZ;
            if (view instanceof ViewStub) {
                ((ViewStub) view).setLayoutInflater(LayoutInflater.from(activity).cloneInContext(activity));
            }
            if (view instanceof ProgressBar) {
                Field field2 = (Field) C02PU.LIZ(ProgressBar.class);
                if (field2 != null) {
                    field2.setAccessible(true);
                    field2.set(view, Long.valueOf(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()));
                } else {
                    ALog.e("Cathy", "mUiThreadId is null ");
                }
            }
            if (field != null) {
                synchronized (View.class) {
                    field.setAccessible(true);
                    field.set(view, activity);
                }
                return;
            }
            ALog.e("Cathy", "replace context failed contextField is null ");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cat15.cat16", "rep", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Cathy", "replace context failed for " + view, e);
        }
    }
}
