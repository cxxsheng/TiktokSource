package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297210jki {
    @JvmStatic
    public static C1401720mTH LIZ(Fragment fragment) {
        FragmentActivity activity;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return (C1401720mTH) ViewModelProviders.of(activity).get(C1401720mTH.class);
        }
        CrashlyticsWrapper.logException(new IllegalStateException("ViewModel Activity Null"));
        return null;
    }
}
