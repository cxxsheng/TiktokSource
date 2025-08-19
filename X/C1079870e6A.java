package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.IMFeedBottomBtnMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMRelationFilterLight;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedFastChatPermanentExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079870e6A {
    public static boolean LIZ(Aweme aweme) {
        ABIMBizAccountOtherFilterLight aBIMBizAccountOtherFilterLight = ABIMBizAccountOtherFilterLight.LIZ;
        if (!ABIMBizAccountOtherFilterLight.LIZJ(aweme.getAuthorUid(), aweme.getSecAuthorUid()) && !ABIMRelationFilterLight.LIZIZ(aweme.getAuthorUid(), aweme.getSecAuthorUid())) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str, String str2) {
        if (str2 == null || str == null) {
            return false;
        }
        List<String> value = FriendFeedImInteractionPresenter.o.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return value.contains(StringBuilderCache.release(sb));
    }

    public static boolean LIZJ(Aweme aweme, String str, List list, boolean z) {
        String secUid;
        String secUid2;
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list2;
        String str2;
        String str3;
        String str4 = "";
        if (ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "like_im")) {
            if (z) {
                if (aweme != null && (commonBtnStruct = aweme.commonButton) != null && (list2 = commonBtnStruct.buttonList) != null) {
                    for (CommonBtnInfoStruct commonBtnInfoStruct : list2) {
                        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo;
                        if (commonBtnBasicInfoStruct != null) {
                            str2 = commonBtnBasicInfoStruct.btnGroup;
                        } else {
                            str2 = null;
                        }
                        if (!Intrinsics.areEqual(str2, "like_im")) {
                            CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = commonBtnInfoStruct.basicInfo;
                            if (commonBtnBasicInfoStruct2 != null) {
                                str3 = commonBtnBasicInfoStruct2.btnName;
                            } else {
                                str3 = null;
                            }
                            if (Intrinsics.areEqual(str3, "like_im")) {
                            }
                        }
                    }
                    return false;
                }
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (BottomActionReverseConfig.LIZIZ(aweme, 18, str, (String) it.next())) {
                    return false;
                }
            }
            User author = aweme.getAuthor();
            if (author != null) {
                secUid = author.getSecUid();
            } else {
                secUid = null;
            }
            if (C1754140vdh.LIZIZ(secUid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldShow return false, hit IMFastPanelInteractionReverse ");
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    secUid2 = author2.getSecUid();
                } else {
                    secUid2 = null;
                }
                sb.append(secUid2);
                sb.append(' ');
                IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
                return false;
            }
            if (BottomActionReverseConfig.LIZIZ(aweme, 18, str, null)) {
                return false;
            }
            if (str != null && Intrinsics.areEqual(str, "homepage_familiar")) {
                String str5 = FollowPublishPushLandingManager.LIZ;
                String aid = aweme.getAid();
                if (aid != null) {
                    str4 = aid;
                }
                if (((List) FollowPublishPushLandingManager.LIZJ.getValue()).contains(str4)) {
                    return false;
                }
            }
            if (FollowPublishPushLandingManager.LIZ(aweme, str)) {
                return false;
            }
            if (C193E.LIZIZ(aweme)) {
                IMLog.LIZIZ("FriendFeedImInteraction", "shouldShow ad return false");
                return false;
            }
            if (IMProxy.get().getExperimentService().LIZIZ(aweme.getSecAuthorUid())) {
                IMLog.i("FriendFeedImInteraction", "shouldShow call, but  lightinteraction reverse");
                return false;
            }
            String aid2 = aweme.getAid();
            if (aid2 != null && aid2.length() != 0 && LIZIZ(str, aweme.getAid())) {
                IMLog.i("FriendFeedImInteraction", "shouldShow call, but  aweme already consumed");
                return false;
            }
            if (C2253641D2p.LIZIZ.LJJIFFI(aweme)) {
                ALog.i("FriendFeedImInteraction", "not show: show recommend tag");
                return false;
            }
            if (((FriendFeedFastChatPermanentExp.Config) FriendFeedFastChatPermanentExp.LIZIZ.getValue()).getPermanent() != 0) {
                if (LIZ(aweme)) {
                    IMLog.i("FriendFeedImInteraction", "filterInteraction");
                    return false;
                }
                return true;
            }
            long j = C1754050vdY.LJ().LIZ.getLong("key_friend_feed_interaction_bar_exit_time", 0L);
            long serverTime = NetworkUtils.getServerTime();
            if (j > serverTime) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shouldShow call, but is exit Time,wait:");
                sb2.append(j - serverTime);
                IMLog.i("FriendFeedImInteraction", StringBuilderCache.release(sb2));
                return false;
            }
            if (LIZ(aweme)) {
                return false;
            }
            return true;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (BottomActionReverseConfig.LIZIZ(aweme, 18, str, (String) it2.next())) {
                return false;
            }
        }
        if (BottomActionReverseConfig.LIZIZ(aweme, 18, str, null) || !AccountProxyService.get().userService().isLogin() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        if (C2253641D2p.LIZIZ.LJJIFFI(aweme)) {
            ALog.i("FriendFeedImInteraction", "not show: show recommend tag");
            return false;
        }
        if (str != null && Intrinsics.areEqual(str, "homepage_familiar")) {
            String str6 = FollowPublishPushLandingManager.LIZ;
            String aid3 = aweme.getAid();
            if (aid3 != null) {
                str4 = aid3;
            }
            if (((List) FollowPublishPushLandingManager.LIZJ.getValue()).contains(str4)) {
                return false;
            }
        }
        if (FollowPublishPushLandingManager.LIZ(aweme, str)) {
            return false;
        }
        if (aweme.getFollowStatus() != 2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("shouldShow return false, because followStatus is");
            sb3.append(aweme.getFollowStatus());
            sb3.append(" ,aweme:");
            sb3.append(aweme.getDesc());
            sb3.append(' ');
            IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb3));
            return false;
        }
        if (C193E.LIZIZ(aweme)) {
            IMLog.LIZIZ("FriendFeedImInteraction", "shouldShow ad return false");
            return false;
        }
        if (CoCreatorUtils.LJI(aweme) != -1) {
            IMLog.LIZIZ("FriendFeedImInteraction", "shouldShow 共创作品互斥");
            return false;
        }
        if (IMProxy.get().getExperimentService().LIZIZ(aweme.getSecAuthorUid())) {
            IMLog.i("FriendFeedImInteraction", "shouldShow call, but  lightinteraction reverse");
            return false;
        }
        String aid4 = aweme.getAid();
        if (aid4 != null && aid4.length() != 0 && LIZIZ(str, aweme.getAid())) {
            IMLog.i("FriendFeedImInteraction", "shouldShow call, but  aweme already consumed");
            return false;
        }
        if (C1073000dv5.LIZJ(aweme)) {
            IMLog.i("FriendFeedImInteraction", "shouldShow call, 音乐卡屏蔽底部快捷私信");
            return false;
        }
        if (((FriendFeedFastChatPermanentExp.Config) FriendFeedFastChatPermanentExp.LIZIZ.getValue()).getPermanent() != 0) {
            if (LIZ(aweme)) {
                IMLog.i("FriendFeedImInteraction", "filterInteraction");
                return false;
            }
            return true;
        }
        long j2 = C1754050vdY.LJ().LIZ.getLong("key_friend_feed_interaction_bar_exit_time", 0L);
        long serverTime2 = NetworkUtils.getServerTime();
        if (j2 > serverTime2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("shouldShow call, but is exit Time,wait:");
            sb4.append(j2 - serverTime2);
            IMLog.i("FriendFeedImInteraction", StringBuilderCache.release(sb4));
            return false;
        }
        if (LIZ(aweme)) {
            return false;
        }
        return true;
    }
}
