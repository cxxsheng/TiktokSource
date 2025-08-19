package X;

import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveTabFeedChannelFragment;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;

/* renamed from: X.0aBU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929410aBU {
    public static LiveTabFeedCommonViewModel LIZ(LiveTabFeedChannelFragment liveTabFeedChannelFragment) {
        if (liveTabFeedChannelFragment == null) {
            return null;
        }
        return (LiveTabFeedCommonViewModel) ViewModelProviders.of(liveTabFeedChannelFragment).get(LiveTabFeedCommonViewModel.class);
    }
}
