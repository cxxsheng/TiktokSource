package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMV {
    public static final void LIZ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C0DMU)) {
                    obj = null;
                }
                C0DMU c0dmu = (C0DMU) obj;
                if (c0dmu != null) {
                    c0dmu.LIZ(baseMetricsEvent, null);
                }
            }
        }
    }

    public static final void LIZIZ(BaseMetricsEvent baseMetricsEvent, Context context, List<String> list) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C0DMU)) {
                    obj = null;
                }
                C0DMU c0dmu = (C0DMU) obj;
                if (c0dmu != null) {
                    c0dmu.LIZ(baseMetricsEvent, list);
                }
            }
        }
        baseMetricsEvent.post(null, null);
    }
}
