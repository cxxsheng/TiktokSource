package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02XI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02XI {
    public static final Field LIZ;

    static {
        Field declaredField;
        try {
            declaredField = View.class.getDeclaredField("mContext");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.ReplaceUtil", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            declaredField = null;
        }
        LIZ = declaredField;
    }

    public static void LIZ(Activity activity, View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field field = LIZ;
            if (view instanceof ViewStub) {
                ((ViewStub) view).setLayoutInflater(LayoutInflater.from(activity).cloneInContext(activity));
            }
            if (field != null) {
                field.setAccessible(true);
                field.set(view, activity);
                field.setAccessible(false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.ReplaceUtil", "rep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(Activity activity, View view) {
        synchronized (view) {
            if (!(view.getContext() instanceof Activity) || (!Intrinsics.areEqual(view.getContext(), activity))) {
                LIZ(activity, view);
                if (view instanceof ViewGroup) {
                    int childCount = ((ViewGroup) view).getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, i);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "view.getChildAt(i)");
                        LIZIZ(activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
        }
    }
}
