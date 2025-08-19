package X;

import O.O;
import X.C2245571Co4;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMFastReplyEnterHalfChatExp;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushHandler;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.IMNotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NearbyInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationWindow;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.SocialInteractionInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Coq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246051Coq extends C20530315Fa implements IExternalInnerPushService {
    public static final C2246051Coq LIZ = new C2246051Coq();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIJLIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIZ() {
        SwitchNetNoticeHelper.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJFF() {
        NoticeInnerPushManager.INSTANCE.stopTask();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJIILIIL() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        return C2246801Cq3.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJIILJJIL() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        return C2246801Cq3.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJIILLIIL() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        return C2246801Cq3.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJIJI() {
        ImFastReplyFragment.Companion.getClass();
        return ImFastReplyFragment.isReplyShowing;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJIJJ() {
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        return C2246801Cq3.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJJII() {
        IMNotificationManager.LIZJ.getClass();
        return C2246621Cpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIII() {
        C1355370lGW.LIZJ(InAppPushMetricsCollect.LIZIZ, "duration_notice_delay");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJJIL() {
        return NotificationManager.LIZLLL(true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final String getInnerPushEnterFrom() {
        return C2245971Coi.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void vibrateOnceWithInnerPush() {
        VibrateManager.LIZLLL(null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final String LJ() {
        DefaultFlavorService.LIZIZ().LJ();
        return "snssdk1128";
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJIJ() {
        PushGuideManager.LIZ.getClass();
        return PushGuideManager.LJFF("homepage_familiar");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJJ() {
        return PushGuideManager.LIZ.LIZJ("homepage_familiar");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final Observable LJJJ() {
        PushGuideManager.LIZ.getClass();
        return PushGuideManager.LJIIJJI("play_self_video");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean isInnerPushShowing() {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false).isInnerPushShowing();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJII() {
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("homepage_familiar");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJIILLIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIFFI() {
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("homepage_familiar");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJJIJIIJIL() {
        NotificationWindow notificationWindow = IMNotificationManager.LIZJ.LIZ;
        if ((notificationWindow == null || !notificationWindow.a) && !NotificationManager.LIZLLL(false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LIZ() {
        C2245581Co5.LIZIZ();
        BirthDayWishPushHandler.Companion.getClass();
        if (!C1754140vdh.LIZJ(null)) {
            PitayaCoreFactory.getCore(String.valueOf(C840820Wrt.LIZIZ())).registerMessageHandler("birthday_wish", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushHandler$Companion$onPitayaPluginInstall$1
                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                public JSONObject onMessage(JSONObject message) {
                    String strOptString;
                    Intrinsics.checkNotNullParameter(message, "message");
                    try {
                        strOptString = message.optString("trigger");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.mes2.bir.BirthDayWishPushHandler$Companion$onPitayaPluginInstall$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                        strOptString = "";
                    }
                    IMLog.LIZ(O.C("onPitayaPluginInstall trigger ", strOptString));
                    if (Intrinsics.areEqual(strOptString, "birthday_wish")) {
                        if (C2245571Co4.LIZ().getPass()) {
                            return new JSONObject("{ \"result\": true }");
                        }
                        return new JSONObject("{ \"result\": false }");
                    }
                    return new JSONObject("{ \"result\": true }");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LIZIZ() {
        boolean zIsNotificationMessageQueueEmpty;
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            zIsNotificationMessageQueueEmpty = C2246251CpA.c.LIZIZ.isEmpty();
        } else {
            zIsNotificationMessageQueueEmpty = ImInnerPushManager.INSTANCE.isNotificationMessageQueueEmpty();
        }
        if (zIsNotificationMessageQueueEmpty && NoticeInnerPushManager.INSTANCE.isNotificationMessageQueueEmpty()) {
            STFinishNoticeHelper.a.getClass();
            if (STFinishNoticeHelper.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIIIIZZ() {
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            Task.call(CallableC2246061Cor.a, Task.UI_THREAD_EXECUTOR);
        } else {
            ImInnerPushManager.INSTANCE.stopTask();
        }
        STFinishNoticeHelper.a.getClass();
        Task.call(CallableC2246071Cos.a, Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIIJ() {
        IMNotificationManager iMNotificationManager = IMNotificationManager.LIZJ;
        iMNotificationManager.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            NotificationWindow notificationWindow = iMNotificationManager.LIZ;
            if (notificationWindow != null && notificationWindow.a && notificationWindow.isLivePush()) {
                IBannerWindow.DefaultImpls.dismiss$default(notificationWindow, null, false, null, 7, null);
                iMNotificationManager.LIZ = null;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIL(int i) {
        InAppPushMetricsCollect.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIIJZLJL(boolean z) {
        LiveInnerPushHelper.LIZ.getClass();
        LiveInnerPushHelper.LJ = z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LIZLLL(String pushType) {
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        IMNotificationManager.LIZJ.LIZLLL(pushType, "native_from_trigger");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJI(String str) {
        IMNotificationManager.LIZJ.getClass();
        return IMNotificationManager.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIJJLI(boolean z) {
        C1754050vdY.LJ().LIZ.storeBoolean("key_mt_inner_push_switch_on", z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJJIJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        return C2246801Cq3.LJIJ(activity, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIJIL(AbstractC2246591Cpi content) {
        Intrinsics.checkNotNullParameter(content, "content");
        NotificationManager.LJFF(content);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final ImageRequest LJIIIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ImageRequestBuilder imageRequestBuilderLJJIFFI = ImFrescoHelper.LJJIFFI(ImFrescoHelper.LIZ, url, null, null, null, null, false, false, false, false, null, null, 2016);
        if (imageRequestBuilderLJJIFFI != null) {
            return imageRequestBuilderLJJIFFI.build();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJI(NoticePushMessage noticePushMessage) {
        if (noticePushMessage == null) {
            return;
        }
        noticePushMessage.setSourceType("push");
        C2246031Coo.LIZLLL(noticePushMessage);
        String inAppPushType = noticePushMessage.getInAppPushType();
        if (Intrinsics.areEqual(inAppPushType, "11")) {
            IMNotificationManager.LIZJ.LIZJ(noticePushMessage);
        } else if (Intrinsics.areEqual(inAppPushType, "13")) {
            NearbyInnerPushManager.onGetLifeServiceActNoticeMessage(noticePushMessage);
        } else {
            NoticeInnerPushManager.INSTANCE.onGetNoticeMessage(noticePushMessage);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LIZJ(boolean z) {
        if (z) {
            if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
                C2246251CpA.a.LIZ(0L, false, false, true, new TraceLog(System.currentTimeMillis()));
                STFinishNoticeHelper.a.getClass();
                STFinishNoticeHelper.LJIILIIL();
            } else {
                ImInnerPushManager.INSTANCE.showAggregatedNotification(true, false, false, new TraceLog(System.currentTimeMillis()));
                STFinishNoticeHelper.a.getClass();
                STFinishNoticeHelper.LJIIL();
            }
            NoticeInnerPushManager.INSTANCE.showAggregatedNotification(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final boolean LJJIIZ(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        return C2246801Cq3.LJIJ(activity, z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIILL(Bundle bundle, String str, String str2) {
        C16ET c16etLIZ = C1726060uuP.LIZ(str, str2);
        c16etLIZ.LIZLLL(bundle);
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIIZILJ(SocialNotificationContent socialNotificationContent, DuxTextView duxTextView, Function1 function1) {
        Lazy lazy = SocialInteractionInnerPushManager.LIZ;
        if (!(socialNotificationContent instanceof SocialNotificationContent)) {
            socialNotificationContent = null;
        }
        SocialInteractionInnerPushManager.LIZ(socialNotificationContent, duxTextView, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJIIL(FragmentActivity activity, C1848030y58 fastReplyParams, SocialNotificationContent notificationContent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fastReplyParams, "fastReplyParams");
        Intrinsics.checkNotNullParameter(notificationContent, "notificationContent");
        if (notificationContent.isImMsgPush() && notificationContent.getConversationId() != null && IMFastReplyEnterHalfChatExp.LIZ(1)) {
            IImShareService shareService = IMInternalProxy.get().getShareService();
            String conversationId = notificationContent.getConversationId();
            Intrinsics.checkNotNull(conversationId);
            shareService.LJLJJLL(activity, fastReplyParams, conversationId, null);
            return;
        }
        C1848140y5J c1848140y5J = ImFastReplyFragment.Companion;
        C2246141Coz c2246141Coz = new C2246141Coz(fastReplyParams, notificationContent);
        c1848140y5J.getClass();
        C1848140y5J.LIZ(activity, c2246141Coz);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIJL(C815610VsK configV2, String enterFrom, String toastType, RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(configV2, "configV2");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        C2246441CpT.LJIIIIZZ(configV2, enterFrom, toastType, remindEvent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIJIIJI(IMContact iMContact, Context context, View view, String str, Function0<Unit> defaultToast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultToast, "defaultToast");
        C1847660y4X.LIZ(iMContact, context, str, defaultToast);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService
    public final void LJJIIZI(Context context, String str, String str2, String str3, String str4, String str5, String str6, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        FriendActiveActionHelper.Companion.LJ(context, str, str2, str3, str4, str5, str6, view);
    }
}
