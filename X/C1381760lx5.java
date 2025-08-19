package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.v2.F2FActivityV2;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateActivity;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381760lx5 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        FragmentActivity fragmentActivity;
        List<Fragment> fragments;
        Fragment fragment;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        IExternalContactService contactService;
        if (!C1381380lwT.LIZ()) {
            return false;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            if (!(fragmentActivity instanceof Face2FaceAddFriendActivity) && !(fragmentActivity instanceof F2FActivityV2)) {
                IMProxy.get().getF2fService().getClass();
                if (!(fragmentActivity instanceof F2fGroupCreateActivity)) {
                    return false;
                }
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (supportFragmentManager != null && (fragments = supportFragmentManager.getFragments()) != null && (fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments)) != null && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null && contactService.isDialogCoverInF2fPage(fragment)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final SocialCampaignExpressParam LIZ(User user) {
        String uid;
        if (user == null || (uid = user.getUid()) == null || StringsKt__StringsKt.isBlank(uid) || user.getFollowStatus() != 0) {
            return null;
        }
        SocialCampaignExpressParam socialCampaignExpressParam = new SocialCampaignExpressParam("common", "f2f_activity_follow", user.getTaskToken());
        if (!socialCampaignExpressParam.LIZ()) {
            return null;
        }
        ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
        String json = GsonProtectorUtils.toJson(new Gson(), new C965510b7i("douyidou_activity_finish_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "others_homepage"), TuplesKt.to("finish_type", C1381780lx7.LIZ(user))), "douyidou_activity_finish_click", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "others_homepage"), TuplesKt.to("finish_type", C1381780lx7.LIZ(user)))));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        socialCampaignManager.LIZIZ(json);
        return socialCampaignExpressParam;
    }

    public static void LIZJ(Context context, String str) {
        if (context == null) {
            return;
        }
        boolean booleanQueryParameter = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                booleanQueryParameter = Uri.parse(str).getBooleanQueryParameter("enable_familiar_shake", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.f2f1", "opacpag", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            if (!booleanQueryParameter) {
                smartRouteBuildRoute.withParam("familiar_shake_toggle", 2);
            }
            smartRouteBuildRoute.open();
        }
    }
}
