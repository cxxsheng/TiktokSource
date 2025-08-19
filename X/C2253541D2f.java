package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1D2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253541D2f {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static RelationLabelUser LIZIZ() {
        return LIZ(AccountProxyService.userService().getCurUser());
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1D2Y
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                Set<String> set = C2253541D2f.LIZ;
                return "FamiliarRecommendLabelStateUtils";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 3 || i == 2) {
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        Iterator<String> it = C2253541D2f.LIZ.iterator();
                        while (it.hasNext()) {
                            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(it.next());
                            if (awemeById != null && FamiliarRecommendLabelInfoUtils.LJFF(awemeById)) {
                                if (C1D2O.LIZ()) {
                                    awemeById.friendRecommendInfo = null;
                                }
                                awemeById.setRelationLabel(null);
                            }
                        }
                        C2253541D2f.LIZ.clear();
                    }
                }
            }
        });
    }

    public static RelationLabelUser LIZ(User user) {
        String secUid;
        UrlModel avatarThumb;
        UrlModel avatarLarger;
        Long longOrNull;
        RelationLabelUser relationLabelUser = new RelationLabelUser();
        String nickname = null;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        relationLabelUser.setSecUid(secUid);
        if (user != null) {
            String uid = user.getUid();
            if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                relationLabelUser.setUid(longOrNull.longValue());
            }
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        relationLabelUser.setAvatarThumb(avatarThumb);
        if (user != null) {
            avatarLarger = user.getAvatarLarger();
        } else {
            avatarLarger = null;
        }
        relationLabelUser.setAvatarLarger(avatarLarger);
        if (user != null) {
            nickname = user.getNickname();
        }
        relationLabelUser.setNickName(nickname);
        return relationLabelUser;
    }

    public static void LIZLLL(Aweme aweme) {
        boolean z;
        RelationDynamicLabel relationLabel;
        Integer num;
        Integer num2;
        Integer num3;
        List<RelationLabelUser> userList;
        Integer num4;
        Integer num5;
        if (aweme != null && (num5 = aweme.userRecommendStatus) != null && num5.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && !FamiliarRecommendLabelInfoUtils.LJFF(aweme)) {
            RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
            relationDynamicLabel.setType(75);
            relationDynamicLabel.setUserList(new ArrayList());
            RelationLabelExtra relationLabelExtra = new RelationLabelExtra();
            relationLabelExtra.setCount(0);
            relationDynamicLabel.setExtra(relationLabelExtra);
            aweme.setRelationLabel(relationDynamicLabel);
            aweme.setFeedRelationLabel(null);
        } else {
            if (aweme != null) {
            }
            if (!FamiliarRecommendLabelInfoUtils.LJFF(aweme) && aweme != null && (relationLabel = aweme.getRelationLabel()) != null) {
                num = aweme.userRecommendStatus;
                if (num == null && num.intValue() == 2) {
                    List<RelationLabelUser> userList2 = relationLabel.getUserList();
                    if (userList2 != null) {
                        for (RelationLabelUser relationLabelUser : userList2) {
                            String secUid = relationLabelUser.getSecUid();
                            if ((secUid != null && secUid.equals(AccountProxyService.userService().getCurSecUserId())) || Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId())) {
                                return;
                            }
                        }
                    }
                    List<RelationLabelUser> userList3 = relationLabel.getUserList();
                    if (userList3 != null) {
                        userList3.add(0, LIZIZ());
                    }
                    RelationLabelExtra extra = relationLabel.getExtra();
                    if (extra != null) {
                        extra.setCount(extra.getCount() + 1);
                        return;
                    }
                    return;
                }
                num2 = aweme.userRecommendStatus;
                if (((num2 == null && num2.intValue() == 1) || ((num3 = aweme.userRecommendStatus) != null && num3.intValue() == 0)) && (userList = relationLabel.getUserList()) != null) {
                    for (Object obj : userList) {
                        RelationLabelUser relationLabelUser2 = (RelationLabelUser) obj;
                        String secUid2 = relationLabelUser2.getSecUid();
                        if ((secUid2 != null && secUid2.equals(AccountProxyService.userService().getCurSecUserId())) || Intrinsics.areEqual(String.valueOf(relationLabelUser2.getUid()), AccountProxyService.userService().getCurUserId())) {
                            if (obj != null) {
                                List<RelationLabelUser> userList4 = relationLabel.getUserList();
                                if (userList4 != null) {
                                    userList4.remove(obj);
                                }
                                RelationLabelExtra extra2 = relationLabel.getExtra();
                                if (extra2 != null && extra2.getCount() > 0) {
                                    extra2.setCount(extra2.getCount() - 1);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            }
            return;
        }
        Integer num6 = aweme.userRecommendStatus;
        if (((num6 != null && num6.intValue() == 1) || ((num4 = aweme.userRecommendStatus) != null && num4.intValue() == 0)) && FamiliarRecommendLabelInfoUtils.LJIIIZ(aweme)) {
            aweme.setRelationLabel(null);
            return;
        }
        if (!FamiliarRecommendLabelInfoUtils.LJFF(aweme)) {
            return;
        }
        num = aweme.userRecommendStatus;
        if (num == null) {
        }
        num2 = aweme.userRecommendStatus;
        if (num2 == null) {
        }
    }

    public static void LIZJ(Boolean bool, Aweme aweme, boolean z) {
        List<RelationLabelUser> userList;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            if (!FamiliarRecommendLabelInfoUtils.LJFF(aweme)) {
                if (aweme != null) {
                    RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
                    relationDynamicLabel.setType(75);
                    relationDynamicLabel.setUserList(new ArrayList());
                    RelationLabelExtra relationLabelExtra = new RelationLabelExtra();
                    relationLabelExtra.setCount(0);
                    relationDynamicLabel.setExtra(relationLabelExtra);
                    aweme.setRelationLabel(relationDynamicLabel);
                    aweme.setFeedRelationLabel(null);
                    aweme.videoLabels = null;
                } else {
                    return;
                }
            } else if (aweme == null) {
                return;
            }
            aweme.generalLabel = null;
            aweme.userRecommendStatus = 2;
        } else {
            if (z && FamiliarRecommendLabelInfoUtils.LJII(aweme)) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112dd8);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                DmtToast.makeNeutralToast(applicationContext, strLJFF, 0).show();
            }
            boolean zLJIIIZ = FamiliarRecommendLabelInfoUtils.LJIIIZ(aweme);
            if (aweme != null) {
                aweme.userRecommendStatus = 1;
            }
            if (zLJIIIZ) {
                if (aweme != null) {
                    aweme.setRelationLabel(null);
                    return;
                }
                return;
            } else if (aweme == null) {
                return;
            }
        }
        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
        if (relationLabel != null) {
            if (Intrinsics.areEqual(bool, bool2) && FamiliarRecommendLabelInfoUtils.LJFF(aweme)) {
                List<RelationLabelUser> userList2 = relationLabel.getUserList();
                if (userList2 != null) {
                    for (RelationLabelUser relationLabelUser : userList2) {
                        String secUid = relationLabelUser.getSecUid();
                        if ((secUid != null && secUid.equals(AccountProxyService.userService().getCurSecUserId())) || Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId())) {
                            return;
                        }
                    }
                }
                List<RelationLabelUser> userList3 = relationLabel.getUserList();
                if (userList3 != null) {
                    userList3.add(0, LIZIZ());
                }
                RelationLabelExtra extra = relationLabel.getExtra();
                if (extra == null) {
                    return;
                }
                extra.setCount(extra.getCount() + 1);
                return;
            }
            if (Intrinsics.areEqual(bool, bool2) || !FamiliarRecommendLabelInfoUtils.LJFF(aweme) || (userList = relationLabel.getUserList()) == null) {
                return;
            }
            for (Object obj : userList) {
                RelationLabelUser relationLabelUser2 = (RelationLabelUser) obj;
                String secUid2 = relationLabelUser2.getSecUid();
                if ((secUid2 != null && secUid2.equals(AccountProxyService.userService().getCurSecUserId())) || Intrinsics.areEqual(String.valueOf(relationLabelUser2.getUid()), AccountProxyService.userService().getCurUserId())) {
                    if (obj == null) {
                        return;
                    }
                    List<RelationLabelUser> userList4 = relationLabel.getUserList();
                    if (userList4 != null) {
                        userList4.remove(obj);
                    }
                    RelationLabelExtra extra2 = relationLabel.getExtra();
                    if (extra2 == null || extra2.getCount() <= 0) {
                        return;
                    }
                    extra2.setCount(extra2.getCount() - 1);
                    return;
                }
            }
        }
    }
}
