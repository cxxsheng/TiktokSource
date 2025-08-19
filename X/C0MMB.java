package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MMB {
    @JvmStatic
    public static IMGameViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (IMGameViewModel) C1727890uxM.LIZ(activity).get(IMGameViewModel.class);
        }
        return (IMGameViewModel) ViewModelProviders.of(activity).get(IMGameViewModel.class);
    }
}
