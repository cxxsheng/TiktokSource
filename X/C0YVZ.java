package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;

/* renamed from: X.0YVZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YVZ {
    public static C0YVY LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null) {
            return null;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null || !C1170560gSR.LIZIZ(fragmentActivity)) {
            return null;
        }
        return (C0YVY) ViewModelProviders.of(fragmentActivity).get(C0YVY.class);
    }
}
