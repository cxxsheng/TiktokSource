package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20465514vq {
    @JvmStatic
    public static C20465414vp LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (C20465414vp) C1727890uxM.LIZ(activity).get(C20465414vp.class);
        }
        return (C20465414vp) ViewModelProviders.of(activity).get(C20465414vp.class);
    }
}
