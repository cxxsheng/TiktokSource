package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C517580KBl {
    public static SearchAiViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (SearchAiViewModel) ViewModelProviders.of(activity).get(SearchAiViewModel.class);
    }
}
