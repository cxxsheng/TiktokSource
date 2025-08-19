package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4X, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4X {
    public static C0Z4V LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && !activity.isFinishing()) {
            return (C0Z4V) ViewModelProviders.of(fragment).get(C0Z4V.class);
        }
        Ensure.ensureNotReachHere("activity is finishing");
        return null;
    }

    @Deprecated(message = "废弃，使用 Fragment 的方式获取")
    public static C0Z4V LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        if (!(activity instanceof SearchAiActivity)) {
            Ensure.ensureNotReachHere("only SearchAiActivity can use this method");
            return null;
        }
        return (C0Z4V) ViewModelProviders.of(activity).get(C0Z4V.class);
    }
}
