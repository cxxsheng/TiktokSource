package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657850t8O {
    @JvmStatic
    public static boolean LIZLLL(String str) {
        int iLIZJ;
        if (!StoryFeedViewModel.R && (iLIZJ = LIZJ(str)) != 2 && iLIZJ != 1) {
            if (C2319041FjH.LIZIZ.LJIIJ()) {
                if (iLIZJ != 3 && iLIZJ != 4) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static int LIZJ(String str) {
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1289597002:
                if (!str.equals("homepage_familiar")) {
                    return -1;
                }
                return 3;
            case -1271119582:
                if (!str.equals("homepage_follow")) {
                    return -1;
                }
                return 2;
            case -562830579:
                if (!str.equals("personal_homepage")) {
                    return -1;
                }
                return 4;
            case 3052376:
                if (!str.equals("chat")) {
                    return -1;
                }
                return 9;
            case 37036339:
                if (!str.equals("fast_window")) {
                    return -1;
                }
                return 5;
            case 809483594:
                if (!str.equals("others_homepage")) {
                    return -1;
                }
                return 4;
            case 954925063:
                if (!str.equals("message")) {
                    return -1;
                }
                return 6;
            case 1691937916:
                if (!str.equals("homepage_hot")) {
                    return -1;
                }
                return 1;
            case 1966549995:
                if (!str.equals("unread_video")) {
                    return -1;
                }
                return 13;
            default:
                return -1;
        }
    }

    @JvmStatic
    public static boolean LJ(int i, Aweme aweme) {
        if (aweme == null || !TextUtils.equals(aweme.getAid(), String.valueOf(i))) {
            return false;
        }
        return true;
    }

    public static StoryFeedViewModel LIZIZ(FragmentActivity fragmentActivity, C1300340jpl c1300340jpl, String str) {
        if (fragmentActivity == null || !Intrinsics.areEqual(str, "close_friends_moment")) {
            return null;
        }
        ViewModelProvider viewModelProviderLIZJ = C1669240tQl.LIZJ(fragmentActivity, fragmentActivity, c1300340jpl);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryFeedViewModel_");
        sb.append(str);
        return (StoryFeedViewModel) viewModelProviderLIZJ.get(StringBuilderCache.release(sb), StoryFeedViewModel.class);
    }

    @JvmStatic
    public static StoryFeedViewModel LIZ(Fragment fragment, ViewModelStoreOwner viewModelStoreOwner, String enterFrom) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1300340jpl c1300340jpl = new C1300340jpl(enterFrom);
        StoryFeedViewModel.R = FeedPinchService.INSTANCE.getPinchService().isPinchDependentPage(fragment.getActivity());
        if (fragment.getActivity() == null) {
            EnsureManager.ensureNotReachHere("use detached fragment to create VM");
        }
        StoryFeedViewModel storyFeedViewModelLIZIZ = LIZIZ(fragment.getActivity(), c1300340jpl, enterFrom);
        if (storyFeedViewModelLIZIZ != null) {
            return storyFeedViewModelLIZIZ;
        }
        return (StoryFeedViewModel) C1669240tQl.LIZIZ(fragment, viewModelStoreOwner, c1300340jpl).get(enterFrom, StoryFeedViewModel.class);
    }
}
