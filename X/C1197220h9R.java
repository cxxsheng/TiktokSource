package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197220h9R {
    public static AiContextViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (AiContextViewModel) ViewModelProviders.of(activity).get(AiContextViewModel.class);
    }
}
