package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C517530KBg {
    public static AiDataHolderViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (AiDataHolderViewModel) ViewModelProviders.of(activity).get(AiDataHolderViewModel.class);
    }
}
