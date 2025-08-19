package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719950ukY {
    public static C1719960ukZ LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (C1719960ukZ) ViewModelProviders.of(activity).get(C1719960ukZ.class);
        }
        return (C1719960ukZ) C1727890uxM.LIZ(activity).get(C1719960ukZ.class);
    }
}
