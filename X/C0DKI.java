package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DKI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKI {
    public static final void LIZ(BaseMetricsEvent event, Context context) {
        FragmentActivity fragmentActivity;
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C2043307si)) {
                    obj = null;
                }
                C2043307si c2043307si = (C2043307si) obj;
                if (c2043307si != null) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    event.appendExtraParams(c2043307si.LIZ);
                }
            }
        }
        event.post(null, null);
    }
}
