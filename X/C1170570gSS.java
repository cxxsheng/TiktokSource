package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gSS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170570gSS {
    @JvmStatic
    public static C1170580gST LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!C1170560gSR.LIZLLL() || context == null) {
            return null;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null) {
            return null;
        }
        return (C1170580gST) ViewModelProviders.of(fragmentActivity).get(C1170580gST.class);
    }
}
