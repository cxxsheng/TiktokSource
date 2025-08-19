package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;

/* renamed from: X.0Xv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C868320Xv9 {
    public static C868780Xvt LIZ(View view) {
        FragmentActivity fragmentActivity;
        Activity activity = ViewUtils.getActivity(view);
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        return (C868780Xvt) ViewModelProviders.of(fragmentActivity).get(C868780Xvt.class);
    }
}
