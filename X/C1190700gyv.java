package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190700gyv {
    public static AiTTSViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (AiTTSViewModel) ViewModelProviders.of(activity).get(AiTTSViewModel.class);
    }
}
