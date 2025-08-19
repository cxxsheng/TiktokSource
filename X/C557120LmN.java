package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557120LmN {
    public static ChatContentViewModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!fragment.isAdded()) {
            return null;
        }
        ChatContentViewModel chatContentViewModel = (ChatContentViewModel) ViewModelProviders.of(fragment).get(ChatContentViewModel.class);
        chatContentViewModel.b = fragment.getContext();
        return chatContentViewModel;
    }
}
