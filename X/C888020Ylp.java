package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ylp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888020Ylp {
    public static SearchAiStreamControlManageVM LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (SearchAiStreamControlManageVM) ViewModelProviders.of(activity).get(SearchAiStreamControlManageVM.class);
    }
}
