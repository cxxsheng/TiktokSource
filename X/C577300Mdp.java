package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.MessageAdvTipsViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577300Mdp {
    @JvmStatic
    public static MessageAdvTipsViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (MessageAdvTipsViewModel) C1727890uxM.LIZ(activity).get(MessageAdvTipsViewModel.class);
        }
        return (MessageAdvTipsViewModel) ViewModelProviders.of(activity).get(MessageAdvTipsViewModel.class);
    }
}
