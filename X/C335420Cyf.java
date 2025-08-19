package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335420Cyf {
    public static final void LIZ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C321120Cbb)) {
                    obj = null;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    c321120Cbb.LIZ(baseMetricsEvent, null);
                }
            }
        }
    }

    public static final void LIZIZ(BaseMetricsEvent baseMetricsEvent, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        Object obj = null;
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj2 = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (obj2 instanceof C321120Cbb) {
                    obj = obj2;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    baseMetricsEvent.appendBaseParams(c321120Cbb.LIZ);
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
                if (!(obj instanceof C321120Cbb)) {
                    obj = null;
                }
                C321120Cbb c321120Cbb = (C321120Cbb) obj;
                if (c321120Cbb != null) {
                    c321120Cbb.LIZ(baseMetricsEvent, list);
                }
            }
        }
        baseMetricsEvent.post(null, null);
    }
}
