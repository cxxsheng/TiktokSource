package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707040uPj {
    public static C1727220uwH LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (C1727220uwH) C1727890uxM.LIZ(activity).get(C1727220uwH.class);
        }
        return (C1727220uwH) ViewModelProviders.of(activity).get(C1727220uwH.class);
    }
}
