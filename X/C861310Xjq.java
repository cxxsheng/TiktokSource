package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;

/* renamed from: X.0Xjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861310Xjq {
    public static C861320Xjr LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null) {
            return null;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null) {
            return null;
        }
        return (C861320Xjr) ViewModelProviders.of(fragmentActivity).get(C861320Xjr.class);
    }
}
