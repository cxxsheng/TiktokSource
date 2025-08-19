package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.IMFastChatFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10881047g {
    public static IMFastChatFragmentVM LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null) {
            return null;
        }
        return (IMFastChatFragmentVM) viewModelProviderLIZ.get(IMFastChatFragmentVM.class);
    }
}
