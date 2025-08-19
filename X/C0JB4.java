package X;

import com.bytedance.bdp.app.miniapp.se.account.AccountServiceImpl;
import com.bytedance.bdp.app.miniapp.se.account.MiniAppPlatformServiceImpl;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeAbilityServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.cloud.LiteCloudServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.host.HostRelatedServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.host.HostServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.pay.PayServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.preference.SePreferenceServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.share.ShareServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.subscribe.MiniAppSubscribeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.business.ui.InteractionBarServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.auth.AuthContextService;
import com.bytedance.bdp.app.miniapp.se.contextservice.aweme.AwemeAbilityService;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService;
import com.bytedance.bdp.app.miniapp.se.contextservice.live.LiveContextService;
import com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService;
import com.bytedance.bdp.app.miniapp.se.contextservice.ui.InteractionBarService;
import com.bytedance.bdp.app.miniapp.se.contextservice.verify.FacialVerifyService;
import com.bytedance.bdp.app.miniapp.se.contextservice.video.VideoContextService;
import com.bytedance.bdp.app.miniapp.se.customer.service.CustomerServiceManager;
import com.bytedance.bdp.app.miniapp.se.easteregg.EasterEggServiceImpl;
import com.bytedance.bdp.app.miniapp.se.facialverify.FacialVerifyServiceImpl;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteGuideWidgetServiceImpl;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackServiceImpl;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackUploadHandler;
import com.bytedance.bdp.app.miniapp.se.follow.FollowServiceImpl;
import com.bytedance.bdp.app.miniapp.se.game.MGDataManager;
import com.bytedance.bdp.app.miniapp.se.game.MGUtil;
import com.bytedance.bdp.app.miniapp.se.game.MoreGameManager;
import com.bytedance.bdp.app.miniapp.se.game.MoreGameNavigationServiceImpl;
import com.bytedance.bdp.app.miniapp.se.permission.JointAuthorizeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.permission.UserPrivacyAgreementServiceImpl;
import com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.cloud.LiteCloudService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.tt.miniapp.easteregg.EasterEggService;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.feedback.FeedbackService;
import com.tt.miniapp.game.MoreGameNavigationService;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import java.util.HashMap;

/* renamed from: X.0JB4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JB4 extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(AccountService.class, AccountServiceImpl.class);
        map.put(PlatformService.class, MiniAppPlatformServiceImpl.class);
        map.put(UserInfoManager.class, UserInfoManager.class);
        map.put(AwemeAbilityService.class, AwemeAbilityServiceImpl.class);
        map.put(AwemeService.class, AwemeServiceImpl.class);
        map.put(CalendarServiceImpl.class, CalendarServiceImpl.class);
        map.put(LiteCloudService.class, LiteCloudServiceImpl.class);
        map.put(HostRelatedService.class, HostRelatedServiceImpl.class);
        map.put(HostService.class, HostServiceImpl.class);
        map.put(PhoneNumberService.class, PhoneNumberServiceImpl.class);
        map.put(PreferenceService.class, SePreferenceServiceImpl.class);
        map.put(ShareService.class, ShareServiceImpl.class);
        map.put(MiniAppSubscribeMessageService.class, MiniAppSubscribeServiceImpl.class);
        map.put(InteractionBarService.class, InteractionBarServiceImpl.class);
        map.put(AuthContextService.class, AuthContextService.class);
        map.put(LiveContextService.class, LiveContextService.class);
        map.put(VideoContextService.class, VideoContextService.class);
        map.put(EasterEggService.class, EasterEggServiceImpl.class);
        map.put(FacialVerifyService.class, FacialVerifyServiceImpl.class);
        map.put(FavoriteService.class, FavoriteServiceImpl.class);
        map.put(FeedbackService.class, FeedbackServiceImpl.class);
        map.put(FollowService.class, FollowServiceImpl.class);
        map.put(MGDataManager.class, MGDataManager.class);
        map.put(MoreGameNavigationService.class, MoreGameNavigationServiceImpl.class);
        map.put(JointAuthorizeService.class, JointAuthorizeServiceImpl.class);
        map.put(UserPrivacyAgreementService.class, UserPrivacyAgreementServiceImpl.class);
        map.put(SubscribeMessageService.class, SubscribeMessageService.class);
        map.put(PayService.class, PayServiceImpl.class);
        map.put(FavoriteUtils.class, FavoriteUtils.class);
        map.put(FavoriteGuideWidgetService.class, FavoriteGuideWidgetServiceImpl.class);
        map.put(MGUtil.class, MGUtil.class);
        map.put(MoreGameManager.class, MoreGameManager.class);
        map.put(FeedbackUploadHandler.class, FeedbackUploadHandler.class);
        map.put(FeedbackLogHandler.class, FeedbackLogHandler.class);
        map.put(CustomerServiceManager.class, CustomerServiceManager.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1792957470:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberService")) {
                    return null;
                }
                return PhoneNumberServiceImpl.class;
            case -1634345595:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.game.MoreGameManager")) {
                    return null;
                }
                return MoreGameManager.class;
            case -1579888232:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService")) {
                    return null;
                }
                return SePreferenceServiceImpl.class;
            case -1535778412:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService")) {
                    return null;
                }
                return HostServiceImpl.class;
            case -1463234402:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.aweme.AwemeAbilityService")) {
                    return null;
                }
                return AwemeAbilityServiceImpl.class;
            case -1418068793:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.live.LiveContextService")) {
                    return null;
                }
                return LiveContextService.class;
            case -1125341350:
                if (!str.equals("com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService")) {
                    return null;
                }
                return UserPrivacyAgreementServiceImpl.class;
            case -955022280:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService")) {
                    return null;
                }
                return FavoriteServiceImpl.class;
            case -549879555:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.game.MGUtil")) {
                    return null;
                }
                return MGUtil.class;
            case -418961542:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl")) {
                    return null;
                }
                return CalendarServiceImpl.class;
            case -398417177:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.ui.InteractionBarService")) {
                    return null;
                }
                return InteractionBarServiceImpl.class;
            case -376551520:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService")) {
                    return null;
                }
                return SubscribeMessageService.class;
            case -353299246:
                if (!str.equals("com.tt.miniapp.easteregg.EasterEggService")) {
                    return null;
                }
                return EasterEggServiceImpl.class;
            case -293015098:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService")) {
                    return null;
                }
                return AwemeServiceImpl.class;
            case -146664632:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.game.MGDataManager")) {
                    return null;
                }
                return MGDataManager.class;
            case -87967040:
                if (!str.equals("com.tt.miniapp.permission.jointauth.JointAuthorizeService")) {
                    return null;
                }
                return JointAuthorizeServiceImpl.class;
            case 12066316:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService")) {
                    return null;
                }
                return FollowServiceImpl.class;
            case 124842567:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.auth.AuthContextService")) {
                    return null;
                }
                return AuthContextService.class;
            case 209060310:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.feedback.FeedbackUploadHandler")) {
                    return null;
                }
                return FeedbackUploadHandler.class;
            case 249169716:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.platform.PlatformService")) {
                    return null;
                }
                return MiniAppPlatformServiceImpl.class;
            case 258193722:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.account.AccountService")) {
                    return null;
                }
                return AccountServiceImpl.class;
            case 347108280:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.account.UserInfoManager")) {
                    return null;
                }
                return UserInfoManager.class;
            case 442442654:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils")) {
                    return null;
                }
                return FavoriteUtils.class;
            case 469221315:
                if (!str.equals("com.tt.miniapp.game.MoreGameNavigationService")) {
                    return null;
                }
                return MoreGameNavigationServiceImpl.class;
            case 589515489:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.video.VideoContextService")) {
                    return null;
                }
                return VideoContextService.class;
            case 656408470:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.share.ShareService")) {
                    return null;
                }
                return ShareServiceImpl.class;
            case 736779872:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService")) {
                    return null;
                }
                return PayServiceImpl.class;
            case 972295358:
                if (!str.equals("com.tt.miniapp.favorite.FavoriteGuideWidgetService")) {
                    return null;
                }
                return FavoriteGuideWidgetServiceImpl.class;
            case 1168677292:
                if (!str.equals("com.tt.miniapp.feedback.FeedbackService")) {
                    return null;
                }
                return FeedbackServiceImpl.class;
            case 1296867466:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService")) {
                    return null;
                }
                return HostRelatedServiceImpl.class;
            case 1378412791:
                if (!str.equals("com.tt.miniapp.subscribe.MiniAppSubscribeMessageService")) {
                    return null;
                }
                return MiniAppSubscribeServiceImpl.class;
            case 1649166536:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.contextservice.verify.FacialVerifyService")) {
                    return null;
                }
                return FacialVerifyServiceImpl.class;
            case 1890230148:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.customer.service.CustomerServiceManager")) {
                    return null;
                }
                return CustomerServiceManager.class;
            case 2003401912:
                if (!str.equals("com.bytedance.bdp.appbase.service.protocol.cloud.LiteCloudService")) {
                    return null;
                }
                return LiteCloudServiceImpl.class;
            case 2085912249:
                if (!str.equals("com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler")) {
                    return null;
                }
                return FeedbackLogHandler.class;
            default:
                return null;
        }
    }
}
