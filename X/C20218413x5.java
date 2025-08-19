package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20218413x5 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(List list) {
        if (list == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(5001);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
            if (aweme != null && hashSet.contains(Integer.valueOf(aweme.getAwemeType()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZJ(FollowFeedList followFeedList) {
        List<FollowFeed> items;
        List<FollowFeed> items2;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        if (followFeedList == null || (items = followFeedList.getItems()) == null || items.size() != 1 || (items2 = followFeedList.getItems()) == null || (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items2, 0)) == null || (aweme = baseFlowFeed.getAweme()) == null || aweme.getAwemeType() != 5001) {
            return false;
        }
        return true;
    }

    public static FollowFeed LIZ(RecUserTrigger recUserTrigger) {
        String strLIZ;
        int i;
        int i2;
        Aweme aweme = new Aweme();
        aweme.setAwemeType(5001);
        String string = null;
        if (recUserTrigger != null) {
            strLIZ = C20218513x6.LIZ(recUserTrigger);
        } else {
            strLIZ = null;
        }
        aweme.setAid(strLIZ);
        if (recUserTrigger != null) {
            String str = C20218513x6.LIZ;
            int i3 = C20218313x4.LIZ[recUserTrigger.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        string = C840820Wrt.LIZJ().getString(R.string.__res_0x7f1138ff);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null && curUser.getFollowingCount() >= 200) {
                        i2 = 7;
                    } else {
                        i2 = 14;
                    }
                    string = C840820Wrt.LIZJ().getString(R.string.__res_0x7f11b512, Integer.valueOf(i2));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            } else {
                Context contextLIZJ = C840820Wrt.LIZJ();
                User curUser2 = AccountProxyService.userService().getCurUser();
                if (curUser2 != null && curUser2.getFollowingCount() > 0) {
                    i = R.string.__res_0x7f1131e3;
                } else {
                    i = R.string.__res_0x7f1132bb;
                }
                string = contextLIZJ.getString(i);
            }
            Intrinsics.checkNotNull(string);
        }
        aweme.setDesc(string);
        aweme.setCreateTime(System.currentTimeMillis());
        return new FollowFeed(aweme);
    }
}
