package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;

/* renamed from: X.0YJ7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJ7 {
    public static C0YJ8 LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null) {
            return null;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null) {
            return null;
        }
        return (C0YJ8) ViewModelProviders.of(fragmentActivity).get(C0YJ8.class);
    }
}
