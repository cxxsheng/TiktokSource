package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841670WtG {
    public static final /* synthetic */ int LIZ = 0;

    public static ViewModel LIZ(FragmentActivity fragmentActivity, Class viewModelClazz) {
        FragmentActivity fragmentActivity2;
        Intrinsics.checkNotNullParameter(viewModelClazz, "viewModelClazz");
        if (fragmentActivity == null) {
            return null;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(fragmentActivity);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) activityByContext) == null) {
            return null;
        }
        return ViewModelProviders.of(fragmentActivity2).get(viewModelClazz);
    }
}
