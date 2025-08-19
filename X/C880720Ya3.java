package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ya3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880720Ya3 {
    @JvmStatic
    public static C1163530gH6 LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if ((!C1170560gSR.LIZIZ(context) && !C1170560gSR.LIZ(context)) || context == null) {
            return null;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null) {
            return null;
        }
        return (C1163530gH6) ViewModelProviders.of(fragmentActivity).get(C1163530gH6.class);
    }
}
