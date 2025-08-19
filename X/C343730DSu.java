package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343730DSu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BaseMetricsEvent event, Context context) {
        FragmentActivity fragmentActivity;
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                if (!(obj instanceof C343740DSv)) {
                    obj = null;
                }
                C343740DSv c343740DSv = (C343740DSv) obj;
                if (c343740DSv != null) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    event.appendExtraParams(c343740DSv.LIZ);
                }
            }
        }
        event.post(null, null);
    }
}
