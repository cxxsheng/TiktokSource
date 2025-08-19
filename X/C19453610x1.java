package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.friends.service.IRecommendDependentService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RecommendDependentImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19453610x1 implements IRecommendDependentService {
    public static final C19453610x1 LIZIZ = new C19453610x1();
    public final /* synthetic */ IRecommendDependentService LIZ = RecommendDependentImpl.createIRecommendDependentServicebyMonsterPlugin(false);

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final IMUser convert(User user) {
        return this.LIZ.convert(user);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final List<IMUser> getAllFollowIMUsers() {
        return this.LIZ.getAllFollowIMUsers();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final List<IMUser> getRecentIMUsers() {
        return this.LIZ.getRecentIMUsers();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final IImContactService getRelationService() {
        return this.LIZ.getRelationService();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void inviteFriends(Activity activity, TokenShareDialogParams tokenShareDialogParams) {
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        this.LIZ.inviteFriends(activity, tokenShareDialogParams);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void inviteFriendsByChannel(Activity activity, TokenShareDialogParams tokenShareDialogParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        this.LIZ.inviteFriendsByChannel(activity, tokenShareDialogParams);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void inviteFriendsWithoutPanel(Activity activity, TokenShareDialogParams tokenShareDialogParams, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        this.LIZ.inviteFriendsWithoutPanel(activity, tokenShareDialogParams, function1);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void launchProfileActivity(Context context, User user, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.launchProfileActivity(context, user, str, "", 43);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void launchProfileActivity(Context context, User user, String str, String str2, String str3, int i, Boolean bool, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.launchProfileActivity(context, user, "search_result", "", "main_head", 2, bool, str4);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void launchQRCodePermissionActivity(Context context, boolean z, String str) {
        this.LIZ.launchQRCodePermissionActivity(context, false, "find_friends_discovery");
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void openPrivacyReminder(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.openPrivacyReminder(context, str);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final List<IMUser> searchFollowIMUser(List<? extends IMUser> data, String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return this.LIZ.searchFollowIMUser(data, keyword, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void sendEnterPersonalDetailForAddFriend(int i, String keyword, int i2, String str, String uid, String enterMethod, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.sendEnterPersonalDetailForAddFriend(i, keyword, 0, str, uid, enterMethod, str2, bool);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final String toPinyin(char c) {
        return this.LIZ.toPinyin(c);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public final void watchFromSearch(Context context, User user, String previousPage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ.watchFromSearch(context, user, previousPage, bundle);
    }
}
