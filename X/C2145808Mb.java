package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;

/* renamed from: X.08Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2145808Mb {
    public static LongVideoFeedItemFragmentVM LIZ(Fragment fragment) {
        if (fragment == null) {
            return new LongVideoFeedItemFragmentVM();
        }
        if (!fragment.isDetached() && fragment.isAdded()) {
            return (LongVideoFeedItemFragmentVM) ViewModelProviders.of(fragment).get(LongVideoFeedItemFragmentVM.class);
        }
        return new LongVideoFeedItemFragmentVM();
    }
}
