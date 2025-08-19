package X;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.FollowCollectFoldersDataCenter;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10HR, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10HR {
    public static User LIZ = AccountProxyService.get().userService().getCurUser();

    static {
        AccountProxyService.get().userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.10HQ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "AccountUtil";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                Lazy lazy = FollowCollectFoldersDataCenter.LIZ;
                FollowCollectFoldersDataCenter.LIZ(CollectionsKt__CollectionsKt.emptyList());
                C10HR.LIZ = user;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                Lazy lazy = FollowCollectFoldersDataCenter.LIZ;
                FollowCollectFoldersDataCenter.LIZ(CollectionsKt__CollectionsKt.emptyList());
                C10HR.LIZ = null;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                User user2 = C10HR.LIZ;
                C10HR.LIZ = newUser;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                Lazy lazy = FollowCollectFoldersDataCenter.LIZ;
                FollowCollectFoldersDataCenter.LIZ(CollectionsKt__CollectionsKt.emptyList());
                C10HR.LIZ = newUser;
            }
        });
    }

    public static boolean LIZ(Aweme aweme) {
        User author;
        String uid;
        if (!OtherProfileScrollOptExperiment.isOptOpened) {
            return C21629519e6.LJJJJLL(aweme);
        }
        if (LIZ == null) {
            CrashlyticsWrapper.log("AccountUtil#isMyAweme() curLoginUser=null");
            return C21629519e6.LJJJJLL(aweme);
        }
        if (aweme == null || (author = aweme.getAuthor()) == null) {
            return false;
        }
        String uid2 = author.getUid();
        User user = LIZ;
        if (user == null || (uid = user.getUid()) == null) {
            uid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return TextUtils.equals(uid2, uid);
    }
}
