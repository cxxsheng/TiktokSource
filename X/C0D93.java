package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D93, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D93 {
    public static final void LIZIZ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        Object obj = null;
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj2 = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (obj2 instanceof C0D94) {
                    obj = obj2;
                }
                C0D94 c0d94 = (C0D94) obj;
                if (c0d94 != null) {
                    baseMetricsEvent.appendBaseParams(c0d94.LIZ);
                }
            }
        }
    }

    public static final void LIZLLL(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C0D94)) {
                    obj = null;
                }
                C0D94 c0d94 = (C0D94) obj;
                if (c0d94 != null) {
                    baseMetricsEvent.appendBaseParams(c0d94.LIZ);
                }
            }
        }
        baseMetricsEvent.post(null, null);
    }

    public static final void LIZ(BaseMetricsEvent baseMetricsEvent, Context context, List<String> list) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        Object obj = null;
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj2 = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (obj2 instanceof C0D94) {
                    obj = obj2;
                }
                C0D94 c0d94 = (C0D94) obj;
                if (c0d94 != null) {
                    c0d94.LIZ(baseMetricsEvent, list);
                }
            }
        }
    }

    public static final void LIZJ(BaseMetricsEvent baseMetricsEvent, Context context, List<String> list) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C0D94)) {
                    obj = null;
                }
                C0D94 c0d94 = (C0D94) obj;
                if (c0d94 != null) {
                    c0d94.LIZ(baseMetricsEvent, list);
                }
            }
        }
        baseMetricsEvent.post(null, null);
    }
}
