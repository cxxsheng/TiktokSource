package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.mangguo.answer.IMGuessFacialActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.abtest.ABLongArticle;
import com.ss.android.ugc.aweme.im.abtest.IMCloudGameSettings;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImInnerPushBlockListSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewActivity;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushSettingOpenState;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushOrVibrateExperiment;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.sessionlist.IFlowSessionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Cq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246801Cq3 {
    public static final C2246801Cq3 LIZ = new C2246801Cq3();

    public static Activity LJFF() {
        return C1740710vI2.LJ();
    }

    static {
        C2246851Cq8 c2246851Cq8 = C2246851Cq8.LIZ;
    }

    public static boolean LJII() {
        return NotificationManager.LIZ().LJJII(C1740710vI2.LJ());
    }

    public static boolean LJIILLIIL() {
        return NotificationManager.LIZ().isInRedPacket(C1740710vI2.LJ());
    }

    public static boolean LJIILL() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            ArrayList<String> arrayList = ImInnerPushBlockListSetting.LIZ;
            return ImInnerPushBlockListSetting.LIZ(Reflection.getOrCreateKotlinClass(currentActivity.getClass()).getSimpleName());
        }
        return false;
    }

    public static boolean LJIJJLI() {
        String str;
        AbstractC2246591Cpi abstractC2246591CpiLIZJ = com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager.LIZJ();
        if (abstractC2246591CpiLIZJ != null) {
            str = abstractC2246591CpiLIZJ.a;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "shake_a_shake") && com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager.LIZLLL(true)) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        try {
            if (!ComplianceServiceProvider.antiAddictionService().LJJJJZI()) {
                if (ComplianceServiceProvider.antiAddictionService().LJJJJL()) {
                    return true;
                }
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.leg.op.imi3", "isantadd1sho5", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean LJIIIIZZ() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Integer numValueOf;
        if (C1865790yXm.LJ()) {
            Activity activityLIZ = C1728540uyP.LIZ();
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && (numValueOf = Integer.valueOf(fragments.size())) != null && numValueOf.intValue() > 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIILJJIL() {
        if (ABImGlobalPlaneExp.LIZ()) {
            Activity activityLJFF = LJFF();
            if (activityLJFF instanceof FragmentActivity) {
                C1D5H c1d5h = C1D5H.LIZIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) activityLJFF;
                if (c1d5h.LIZLLL(fragmentActivity) && c1d5h.LIZ()) {
                    return true;
                }
                if (PlatformAbility.LIZIZ.getAwemeMain().isMainActivity(activityLJFF) && c1d5h.LJI(fragmentActivity) && c1d5h.LIZIZ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJJ() {
        boolean z;
        Activity activityLJFF = LJFF();
        if (activityLJFF == null) {
            return false;
        }
        String localClassName = activityLJFF.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        Activity activity = null;
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "RelationSelectActivity", false, 2, (Object) null)) {
            return false;
        }
        if (((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity instanceof FragmentActivity) {
            activity = previousActivity;
        }
        if (!C1865790yXm.LJIIJ(activity, z)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIZILJ() {
        if (InnerPushIssueFixSettings.fixUgNewPushSetting()) {
            NotificationManager.LIZ().LJIIJ();
        } else {
            if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ() == null) {
                return false;
            }
            if (!NotificationManager.LIZ().LJJIIJ()) {
                IMLog.i("check push: isImInnerPushOpen is false");
                return false;
            }
        }
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            IMLog.i("check push: isImReduction is true");
            return false;
        }
        DefaultFlavorService.LIZIZ().isImReduction();
        return true;
    }

    public static boolean LJIJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return ConversationExtKt.LLIILII(C1723450uqC.LIZ().LJII(message.getConversationId()));
    }

    public static boolean LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IFlowSessionService iFlowSessionService = (IFlowSessionService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IFlowSessionService.class));
        if (iFlowSessionService != null && iFlowSessionService.disableShowPush(activity)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(Activity activity) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        String str = "plugin.xground.ground.ui.CloudGameActivity";
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "plugin.xground.ground.ui.CloudGameActivity", false, 2, (Object) null)) {
            String localClassName2 = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
            C959490ay0 c959490ay0 = (C959490ay0) IMCloudGameSettings.LIZ.getValue();
            if (c959490ay0 != null && (strLIZ = c959490ay0.LIZ()) != null) {
                str = strLIZ;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) str, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJIIJJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "activity.IMConsultListActivity", false, 2, (Object) null)) {
            String localClassName2 = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "activity.IMHalfConsultListActivity", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJIILIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "ImSecuritySkyEyeActivity", false, 2, (Object) null)) {
            String localClassName2 = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "ImSecuritySkyEyeGlobalActivity", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZ(Message message) {
        PushSettingOpenState pushSettingOpenState;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!InnerPushIssueFixSettings.fixUgNewPushSetting()) {
            return true;
        }
        NotificationManager.LIZ().LJIIJ();
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ() != null) {
            if (NotificationManager.LIZ().LJJJJI() && NotificationManager.LIZ().LJJIJ()) {
                pushSettingOpenState = PushSettingOpenState.OPEN_ALL;
            } else if (NotificationManager.LIZ().LJJIJ()) {
                pushSettingOpenState = PushSettingOpenState.PRIVATE_ONLY;
            } else if (NotificationManager.LIZ().LJJJJI()) {
                pushSettingOpenState = PushSettingOpenState.GROUP_ONLY;
            } else {
                pushSettingOpenState = PushSettingOpenState.CLOSE_ALL;
            }
        } else {
            pushSettingOpenState = PushSettingOpenState.CLOSE_ALL;
        }
        if (pushSettingOpenState == PushSettingOpenState.OPEN_ALL) {
            return true;
        }
        if (pushSettingOpenState == PushSettingOpenState.PRIVATE_ONLY && message.getConversationType() != IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        if (pushSettingOpenState == PushSettingOpenState.GROUP_ONLY && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0148  */
    @kotlin.Deprecated(message = "计划废弃，横幅检查走 ImInnerPushCheckerCenter 这一套链路")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.innerpush.api.model.CheckResult LIZJ(X.C1745560vPr r10) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2246801Cq3.LIZJ(X.0vPr):com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }

    @Deprecated(message = "计划废弃，横幅检查走 ImInnerPushCheckerCenter 这一套链路")
    public final CheckResult LIZIZ(Message message) {
        boolean z;
        String conversationId;
        long index;
        Intent intent;
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push notice in invalid process, process name ");
            sb.append(processUtil.getCurrentProcessName());
            IMLog.i("InnerImPushManager", StringBuilderCache.release(sb));
            return new CheckResult(false, "main_process");
        }
        Activity activityLJFF = LJFF();
        if (activityLJFF == null) {
            return new CheckResult(false, "error");
        }
        if (LJIJ(activityLJFF, ImPushInLiveExperiment.LIZ())) {
            return new CheckResult(false, "live_playing");
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getLive().isFaceLiveSdkActivity(activityLJFF)) {
            return new CheckResult(false, "face_live");
        }
        if (LJI()) {
            return new CheckResult(false, "anti_addiction");
        }
        if (LJII()) {
            return new CheckResult(false, "change_picture");
        }
        if (LJIILLIIL()) {
            return new CheckResult(false, "red_pack");
        }
        if (platformAbility.getDsp().LIZLLL(activityLJFF)) {
            return new CheckResult(false, "in_dsp_music");
        }
        if (activityLJFF instanceof IMGuessFacialActivity) {
            return new CheckResult(false, "facial_guess");
        }
        if (MomentService.INSTANCE.LJJJJLI(activityLJFF)) {
            return new CheckResult(false, "moment");
        }
        String localClassName = activityLJFF.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        String conversationId2 = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "ImBulletActivity", false, 2, (Object) null)) {
            return new CheckResult(false, "im_bullet_activity");
        }
        if (platformAbility.getDetailFeed().LJI(activityLJFF) && activityLJFF.getIntent().getBooleanExtra("is_cf", false)) {
            return new CheckResult(false, "detail_feed");
        }
        if ((activityLJFF instanceof ImAvatarPreviewActivity) && (intent = ((AmeActivity) activityLJFF).getIntent()) != null && intent.getBooleanExtra("is_half", false)) {
            return new CheckResult(false, "half_im_avatar_preview");
        }
        C1865790yXm c1865790yXm = C1865790yXm.LIZ;
        if (((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!c1865790yXm.LIZ(z)) {
            return new CheckResult(false, "publish_notice_proxy");
        }
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        if (Intrinsics.areEqual(conversationId, IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService().LIZ())) {
            return new CheckResult(false, "top_chat_conversationid");
        }
        if (C1865790yXm.LJIIL()) {
            return new CheckResult(false, "publish_page");
        }
        if (LJIIIZ("", false)) {
            return new CheckResult(false, "chat_calling");
        }
        if (LJIJJLI()) {
            return new CheckResult(false, "shake_a_shake");
        }
        if (LJIIJ(activityLJFF)) {
            return new CheckResult(false, "cloud_game");
        }
        IImUtilService utilService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService();
        if (utilService != null && utilService.LIZ(activityLJFF)) {
            return new CheckResult(false, "share_merge");
        }
        String localClassName2 = activityLJFF.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "GroupAQActivity", false, 2, (Object) null)) {
            return new CheckResult(false, "group_aq");
        }
        Activity activityLJFF2 = LJFF();
        if (activityLJFF2 != null) {
            String localClassName3 = activityLJFF2.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName3, "getLocalClassName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "HuolongguoRedPacketActivity", false, 2, (Object) null)) {
                return new CheckResult(false, "huo_long_guo_group");
            }
        }
        if (LJIJJ()) {
            return new CheckResult(false, "msg_related_page");
        }
        if (PoiServiceImpl.LLJJJJLIIL().LLJILLL(LJFF())) {
            return new CheckResult(false, "life_service_ocr_scan");
        }
        if (message != null && !C2246851Cq8.LIZ.LIZIZ(message)) {
            return new CheckResult(false, "im_group_inner_push_freq_ctrl");
        }
        if (InnerPushIssueFixSettings.fixImPushMsgRead()) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (message != null) {
                conversationId2 = message.getConversationId();
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
            if (conversationLJII != null) {
                long readIndex = conversationLJII.getReadIndex();
                if (message != null) {
                    index = message.getIndex();
                } else {
                    index = 0;
                }
                if (readIndex > index) {
                    return new CheckResult(false, "read_index");
                }
            }
        }
        return new CheckResult(true, "");
    }

    public static boolean LJIIIZ(String conversationId, boolean z) {
        IIMXRtcProxy xrtcProxy;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && xrtcProxy.LJIIJJI()) {
            if (xrtcProxy.LIZ()) {
                if (TextUtils.isEmpty(conversationId) || !xrtcProxy.LIZLLL() || !Intrinsics.areEqual(xrtcProxy.LJJIIJ(), conversationId)) {
                    return false;
                }
            } else if (z && xrtcProxy.LJJI()) {
                if (!TextUtils.isEmpty(conversationId) && Intrinsics.areEqual(xrtcProxy.LJJIIJ(), conversationId)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean LJIIL(Message message, Long l) {
        Intrinsics.checkNotNullParameter(message, "message");
        if ((message.getMsgType() != 21 && message.getMsgType() != 110 && message.getMsgType() != 7 && message.getMsgType() != 2) || l == null) {
            return false;
        }
        Long lLIZIZ = PlatformAbility.LIZIZ.getLive().LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomUserId ");
        sb.append(lLIZIZ);
        sb.append(" groupOwner ");
        sb.append(l);
        IMLog.i(StringBuilderCache.release(sb));
        if (lLIZIZ == null || !Intrinsics.areEqual(l, lLIZIZ)) {
            return false;
        }
        int iLIZJ = C1731290v2q.LIZJ(message);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the aweType ");
        sb2.append(iLIZJ);
        IMLog.i(StringBuilderCache.release(sb2));
        if (message.getMsgType() == 21) {
            if (iLIZJ != 2105) {
                return false;
            }
            return true;
        }
        if (message.getMsgType() == 110) {
            if (iLIZJ != 11020 && iLIZJ != 11023 && iLIZJ != 11021 && iLIZJ != 11022) {
                return false;
            }
            return true;
        }
        if (message.getMsgType() == 7) {
            if (iLIZJ != 711) {
                return false;
            }
            return true;
        }
        if (message.getMsgType() != 2 || iLIZJ != 201) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIJ(android.app.Activity r7, boolean r8) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = 1
            r4 = 0
            r3 = 2
            java.lang.String r5 = "getLocalClassName(...)"
            r2 = 0
            if (r8 != 0) goto L2c
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LivePlayActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LivePlayActivityV2"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 == 0) goto L2c
        L2b:
            return r6
        L2c:
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LiveBroadcastActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.TransparentLiveBroadcastActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.landscape.LandscapeShareActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "detail.ui.LiveDetailActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LiveShortVideoActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LiveBgBroadcastActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 == 0) goto L93
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yMI r0 = r0.getLive()
            boolean r0 = r0.LJ()
            if (r0 != 0) goto L93
            return r6
        L93:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2246801Cq3.LJIJ(android.app.Activity, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.im.core.model.Conversation r4, com.bytedance.im.core.model.Message r5, boolean r6) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJLJJI(r4)
            if (r0 != 0) goto L15
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLIIIIL(r4)
            if (r0 == 0) goto L4b
        L15:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILJILJ(r4, r5)
            if (r0 == 0) goto L4b
            r1 = 1
        L1c:
            boolean r0 = r4.isMute()
            if (r0 == 0) goto L24
            if (r1 == 0) goto L4f
        L24:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJI(r4)
            if (r0 != 0) goto L4f
            if (r6 == 0) goto L48
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r4.getSettingInfo()
            if (r0 == 0) goto L49
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L49
            java.lang.String r0 = "a:s_awe_push_close"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L40:
            java.lang.String r0 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L4f
        L48:
            return r3
        L49:
            r1 = 0
            goto L40
        L4b:
            r1 = 0
            if (r4 == 0) goto L51
            goto L1c
        L4f:
            r3 = 0
            return r3
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2246801Cq3.LJ(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.Message, boolean):boolean");
    }

    @Deprecated(message = "计划废弃，横幅检查走 ImInnerPushCheckerCenter 这一套链路")
    public static void LJIL(final Message message, final PushCheckerScene scene, final Function1 callback, final boolean z) {
        boolean z2;
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ;
        GroupSplitBillContent groupSplitBillContent;
        BaseContent baseContentLJLIL;
        TransferGroupContent transferGroupContent;
        BaseContent baseContentLJLIL2;
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldAddToAssembleList, cid:");
        sb.append(message.getConversationId());
        sb.append(", ignoreMsgType:");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (LJIJI(message)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isMarkedAsInvalidB2CConversation:");
            sb2.append(message.getConversationId());
            IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb2));
            callback.invoke(new CheckResult(false, "invalid_b2c_session"));
            return;
        }
        if (!LIZ(message)) {
            callback.invoke(new CheckResult(false, "push_setting_switch"));
            return;
        }
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("push notice in invalid process, process name ");
            sb3.append(processUtil.getCurrentProcessName());
            IMLog.i("InnerImPushManager", StringBuilderCache.release(sb3));
            callback.invoke(new CheckResult(false, "main_process"));
            return;
        }
        if (LJII()) {
            callback.invoke(new CheckResult(false, "change_picture"));
            return;
        }
        if (LJIILL()) {
            callback.invoke(new CheckResult(false, "im_inner_push_black_list_setting"));
            IMLog.i("shouldAddToAssembleList isInBlackPage ");
            return;
        }
        if (LJIILLIIL()) {
            callback.invoke(new CheckResult(false, "red_pack"));
            return;
        }
        C1865790yXm c1865790yXm = C1865790yXm.LIZ;
        if (((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!c1865790yXm.LIZ(z2)) {
            callback.invoke(new CheckResult(false, "publish_notice_proxy"));
            return;
        }
        if (Intrinsics.areEqual(message.getConversationId(), IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService().LIZ())) {
            callback.invoke(new CheckResult(false, "top_chat_conversationid"));
            return;
        }
        if (LJIILJJIL()) {
            callback.invoke(new CheckResult(false, "im_top_window_open"));
            return;
        }
        if (InnerPushIssueFixSettings.fixImPushSenderSelf()) {
            if (message.getReadStatus() == 1 && scene != PushCheckerScene.ST_NOTICE) {
                callback.invoke(new CheckResult(false, "state_read"));
                return;
            } else if (message.isSelf() && scene != PushCheckerScene.ST_NOTICE) {
                callback.invoke(new CheckResult(false, "self_sender"));
                return;
            }
        }
        if (!z) {
            if (message.getMsgType() != 15 && message.getMsgType() != 160) {
                if (message.getMsgType() == 1001) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("filter_msg_type_");
                    sb4.append(message.getMsgType());
                    callback.invoke(new CheckResult(false, StringBuilderCache.release(sb4)));
                    return;
                }
                if ((message.getMsgType() == 73 || message.getMsgType() == 1017) && (iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ()) != null && !iIMXRtcProxyLJJJLZIJ.LJJJJJL()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("filter_msg_type_");
                    sb5.append(message.getMsgType());
                    callback.invoke(new CheckResult(false, StringBuilderCache.release(sb5)));
                    return;
                }
                if (message.getMsgType() == 90 && (iIMXRtcProxyLJJJLZIJ2 = IMXRtcProxyImpl.LJJJLZIJ()) != null && !iIMXRtcProxyLJJJLZIJ2.LJJJJLL()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("filter_msg_type_");
                    sb6.append(message.getMsgType());
                    callback.invoke(new CheckResult(false, StringBuilderCache.release(sb6)));
                    return;
                }
                if (!InnerPushIssueFixSettings.fixImPushSenderSelf()) {
                    if (message.getReadStatus() == 1 && scene != PushCheckerScene.ST_NOTICE) {
                        callback.invoke(new CheckResult(false, "state_read"));
                        return;
                    } else if (message.isSelf() && scene != PushCheckerScene.ST_NOTICE) {
                        callback.invoke(new CheckResult(false, "self_sender"));
                        return;
                    }
                }
                if (message.getMsgType() == 7 && (baseContentLJLIL2 = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && baseContentLJLIL2.getType() == 701) {
                    callback.invoke(new CheckResult(false, "say_hello_text"));
                    return;
                }
                if (message.getMsgType() == 149) {
                    BaseContent baseContentLJLIL3 = C1754270vdu.LIZIZ().LJLIL(message, true);
                    if ((baseContentLJLIL3 instanceof TransferGroupContent) && (transferGroupContent = (TransferGroupContent) baseContentLJLIL3) != null && transferGroupContent.isThirdParty()) {
                        callback.invoke(new CheckResult(false, "transfer_group_third_party"));
                        return;
                    }
                }
                if (message.getMsgType() == 168 && !ABLongArticle.LIZ()) {
                    callback.invoke(new CheckResult(false, "long_article"));
                    return;
                }
                if (message.getMsgType() == 107 && (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) {
                    if (baseContentLJLIL.getType() == 10703) {
                        callback.invoke(new CheckResult(false, "transfer_group_notice__third_party"));
                        return;
                    } else if (baseContentLJLIL.getType() == 10704) {
                        callback.invoke(new CheckResult(false, "group_split_bill_mention"));
                        return;
                    }
                }
                if (message.getMsgType() == 151) {
                    BaseContent baseContentLJLIL4 = C1754270vdu.LIZIZ().LJLIL(message, true);
                    if (!(baseContentLJLIL4 instanceof GroupSplitBillContent) || (groupSplitBillContent = (GroupSplitBillContent) baseContentLJLIL4) == null || !groupSplitBillContent.isPayer()) {
                        callback.invoke(new CheckResult(false, "group_split_bill_mention"));
                        return;
                    }
                }
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("filter_msg_type_");
                sb7.append(message.getMsgType());
                callback.invoke(new CheckResult(false, StringBuilderCache.release(sb7)));
                return;
            }
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:s_awe_push_close")) && scene != PushCheckerScene.ST_NOTICE) {
            callback.invoke(new CheckResult(false, "a:s_awe_push_close"));
            return;
        }
        if (!Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:s_awe_mix_push_enable")) && scene == PushCheckerScene.ST_NOTICE) {
            callback.invoke(new CheckResult(false, "a:s_awe_push_close"));
        } else if (message.getConversationType() == ConversationType.THREAD_CHAT.getValue()) {
            callback.invoke(new CheckResult(false, "thread_message"));
        } else {
            C1723450uqC.LIZ().LJIIIIZZ(message.getConversationId(), new IRequestListener<Conversation>() { // from class: X.1Cq6
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    boolean z3;
                    Function1<CheckResult, Unit> function1 = callback;
                    C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
                    Message message2 = message;
                    if (scene != PushCheckerScene.ST_NOTICE) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    function1.invoke(new CheckResult(C2246801Cq3.LJ(null, message2, z3), "conversation_unmute_state"));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Conversation conversation2 = conversation;
                    Long lValueOf = null;
                    boolean z3 = false;
                    if (conversation2 != null) {
                        if (!z && conversation2.getReadIndex() >= message.getIndex()) {
                            callback.invoke(new CheckResult(false, "read_index"));
                            return;
                        }
                        if (message.getMsgType() == 96 && conversation2.isSingleChat()) {
                            Function1<CheckResult, Unit> function1 = callback;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("filter_msg_type_");
                            sb8.append(message.getMsgType());
                            function1.invoke(new CheckResult(false, StringBuilderCache.release(sb8)));
                            return;
                        }
                        if (C1754270vdu.LJI().LJIILLIIL(conversation2)) {
                            callback.invoke(new CheckResult(false, "conversation_expired"));
                            return;
                        }
                        if (ABImFoldedBoxExp.isOpen() && conversation2.isFolded()) {
                            callback.invoke(new CheckResult(false, "im_group_fold_box_exp"));
                            return;
                        }
                        if (conversation2.isGroupChat()) {
                            C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
                            ConversationCoreInfo coreInfo = conversation2.getCoreInfo();
                            if (coreInfo != null) {
                                lValueOf = Long.valueOf(coreInfo.getOwner());
                            }
                            if (C2246801Cq3.LJIIL(message, lValueOf)) {
                                callback.invoke(new CheckResult(false, "ecommerce_msg_and_in_live_room"));
                                return;
                            }
                        }
                        if (SingleAIDoubleHelper.LJI(conversation2)) {
                            callback.invoke(new CheckResult(false, "im_single_aidouble_owner_mute"));
                            return;
                        } else if (C1754270vdu.LJ().shouldBlockFormatEntry(conversation2)) {
                            callback.invoke(new CheckResult(false, "im_single_format_not_support"));
                            return;
                        } else if (conversation2 != null && C562430Luw.LIZ(conversation2, message)) {
                            callback.invoke(new CheckResult(true, ""));
                            return;
                        }
                    }
                    Function1<CheckResult, Unit> function12 = callback;
                    C2246801Cq3 c2246801Cq32 = C2246801Cq3.LIZ;
                    Message message2 = message;
                    if (scene != PushCheckerScene.ST_NOTICE) {
                        z3 = true;
                    }
                    function12.invoke(new CheckResult(C2246801Cq3.LJ(conversation2, message2, z3), "conversation_unmute_state"));
                }
            });
        }
    }

    public static void LJJ(final Message message, final Function1 callback, Function0 function0, Boolean bool, PushCheckerScene pushCheckerScene, int i) {
        boolean z;
        boolean z2;
        GroupSplitBillContent groupSplitBillContent;
        BaseContent baseContentLJLIL;
        TransferGroupContent transferGroupContent;
        BaseContent baseContentLJLIL2;
        BaseContent baseContentLJLIL3;
        BaseContent baseContentLJLIL4;
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ;
        final PushCheckerScene scene = pushCheckerScene;
        final Function0 function02 = null;
        if ((i & 4) == 0) {
            function02 = function0;
        }
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 16) != 0) {
            scene = PushCheckerScene.DEFAULT;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LJIJI(message)) {
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldAddToMsgQueue, isMarkedAsInvalidB2CConversation:");
            sb.append(message.getConversationId());
            IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
            callback.invoke(new CheckResult(false, "invalid_b2c_session"));
            return;
        }
        if (!LIZ(message)) {
            callback.invoke(new CheckResult(false, "push_setting_switch"));
            return;
        }
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("push notice in invalid process, process name ");
            sb2.append(processUtil.getCurrentProcessName());
            IMLog.i("InnerImPushManager", StringBuilderCache.release(sb2));
            callback.invoke(new CheckResult(false, "main_process"));
            return;
        }
        if (bool == null && message.getReadStatus() == 1) {
            callback.invoke(new CheckResult(false, "state_read"));
            return;
        }
        if (message.isSelf() && scene != PushCheckerScene.ST_NOTICE) {
            callback.invoke(new CheckResult(false, "self_sender"));
            return;
        }
        if (LJIILJJIL()) {
            callback.invoke(new CheckResult(false, "im_top_window_open"));
            return;
        }
        if (message.getMsgType() == 78 && !TextUtils.equals(ProfileManager.VERSION, message.getExt().get("a:s_awe_dr_show_push"))) {
            z = true;
        } else {
            z = false;
        }
        if (message.getMsgType() != 15 && message.getMsgType() != 1013 && message.getMsgType() != 160 && message.getMsgType() != 1001 && !z && message.getMsgType() != 82) {
            if (CommonExtKt.LJJJ(message)) {
                String conversationId = message.getConversationId();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iLIZIZ = C572150MPi.LIZ().LIZIZ();
                List<Long> listLJJJJ = C1754050vdY.LJ().LJJJJ(conversationId);
                if (listLJJJJ == null) {
                    listLJJJJ = new ArrayList<>();
                }
                if (listLJJJJ.size() < iLIZIZ) {
                    listLJJJJ.add(Long.valueOf(jCurrentTimeMillis));
                } else if (listLJJJJ.size() == iLIZIZ && Math.abs(listLJJJJ.get(0).longValue() - jCurrentTimeMillis) > 1200000) {
                    listLJJJJ.remove(0);
                    listLJJJJ.add(Long.valueOf(jCurrentTimeMillis));
                } else {
                    IMLog.LIZIZ("InnerImPushManager", "sceenShotNotice arrive times");
                    callback.invoke(new CheckResult(false, "screen_shot_system_notice"));
                    return;
                }
                C1754050vdY.LJ().LJLL(conversationId, listLJJJJ);
            }
            if (message.getMsgType() != 73 && message.getMsgType() != 1017) {
                if (message.getMsgType() == 90 && (iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ()) != null && !iIMXRtcProxyLJJJLZIJ.LJJJJLL()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("filter_msg_type_");
                    sb3.append(message.getMsgType());
                    callback.invoke(new CheckResult(false, StringBuilderCache.release(sb3)));
                    return;
                }
                if (message.getMsgType() == 7 && SettingsManager.getInstance().getBooleanValue("im_greeting_message_push_disable", false) && (baseContentLJLIL4 = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && baseContentLJLIL4.getType() == 701) {
                    callback.invoke(new CheckResult(false, "say_hello_text"));
                    return;
                }
                if (C1705330uMy.LIZJ(message)) {
                    if (CommonExtKt.LJJJJ(message) && CommonExtKt.LJJJLIIL(message)) {
                        if (CommonExtKt.LJJJLIIL(message)) {
                            CommonExtKt.LJJJJZI(message);
                        }
                    } else {
                        callback.invoke(new CheckResult(false, "ai_stream_text"));
                        return;
                    }
                }
                if (message.getMsgType() == 79 && (baseContentLJLIL3 = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && baseContentLJLIL3.getType() == 7901) {
                    callback.invoke(new CheckResult(false, "game_invite"));
                    return;
                }
                if (Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:s_awe_push_close")) && scene != PushCheckerScene.ST_NOTICE) {
                    callback.invoke(new CheckResult(false, "a:s_awe_push_close"));
                    return;
                }
                if (!Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:s_awe_mix_push_enable")) && scene == PushCheckerScene.ST_NOTICE) {
                    callback.invoke(new CheckResult(false, "a:s_awe_push_close"));
                    return;
                }
                if (message.getConversationType() == ConversationType.THREAD_CHAT.getValue()) {
                    callback.invoke(new CheckResult(false, "thread_message"));
                    return;
                }
                if (message.getMsgType() == 1 && (baseContentLJLIL2 = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && baseContentLJLIL2.getType() == 143) {
                    callback.invoke(new CheckResult(false, "transfer_notice"));
                    return;
                }
                if (message.getMsgType() == 149) {
                    BaseContent baseContentLJLIL5 = C1754270vdu.LIZIZ().LJLIL(message, true);
                    if ((baseContentLJLIL5 instanceof TransferGroupContent) && (transferGroupContent = (TransferGroupContent) baseContentLJLIL5) != null && transferGroupContent.isThirdParty()) {
                        callback.invoke(new CheckResult(false, "transfer_group_third_party"));
                        return;
                    }
                }
                if (message.getMsgType() == 168 && !ABLongArticle.LIZ()) {
                    callback.invoke(new CheckResult(false, "long_article"));
                    return;
                }
                if (message.getMsgType() == 107 && (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) {
                    if (baseContentLJLIL.getType() == 10703) {
                        callback.invoke(new CheckResult(false, "transfer_group_notice__third_party"));
                        return;
                    } else if (baseContentLJLIL.getType() == 10704) {
                        callback.invoke(new CheckResult(false, "group_split_bill_mention"));
                        return;
                    }
                }
                if (message.getMsgType() == 151) {
                    BaseContent baseContentLJLIL6 = C1754270vdu.LIZIZ().LJLIL(message, true);
                    if (!(baseContentLJLIL6 instanceof GroupSplitBillContent) || (groupSplitBillContent = (GroupSplitBillContent) baseContentLJLIL6) == null || !groupSplitBillContent.isPayer()) {
                        callback.invoke(new CheckResult(false, "group_split_bill_mention"));
                        return;
                    }
                }
                if (!C2246851Cq8.LIZ.LIZIZ(message)) {
                    callback.invoke(new CheckResult(false, "im_group_inner_push_freq_ctrl"));
                    return;
                } else {
                    C1723450uqC.LIZ().LJIIIIZZ(message.getConversationId(), new IRequestListener<Conversation>() { // from class: X.1Cq5
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            boolean z3;
                            Function1<CheckResult, Unit> function1 = callback;
                            C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
                            Message message2 = message;
                            if (scene != PushCheckerScene.ST_NOTICE) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            function1.invoke(new CheckResult(C2246801Cq3.LJ(null, message2, z3), "conversation_unmute_state"));
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            Long lValueOf;
                            Conversation conversation2 = conversation;
                            boolean z3 = true;
                            if (conversation2 != null) {
                                Message message2 = message;
                                Function1<CheckResult, Unit> function1 = callback;
                                Function0<Boolean> function03 = function02;
                                if (message2.getMsgType() == 96 && conversation2.isSingleChat()) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("filter_msg_type_");
                                    sb4.append(message2.getMsgType());
                                    function1.invoke(new CheckResult(false, StringBuilderCache.release(sb4)));
                                    return;
                                }
                                if (function03 != null && C562430Luw.LIZ(conversation2, message2)) {
                                    function1.invoke(new CheckResult(true ^ function03.invoke().booleanValue(), "muted_mention"));
                                    return;
                                }
                                if (C1754270vdu.LJI().LJIILLIIL(conversation2)) {
                                    function1.invoke(new CheckResult(false, "conversation_expired"));
                                    return;
                                }
                                if (ABImFoldedBoxExp.isOpen() && conversation2.isFolded()) {
                                    function1.invoke(new CheckResult(false, "im_group_fold_box_exp"));
                                    return;
                                }
                                if (conversation2.isGroupChat()) {
                                    C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
                                    ConversationCoreInfo coreInfo = conversation2.getCoreInfo();
                                    if (coreInfo != null) {
                                        lValueOf = Long.valueOf(coreInfo.getOwner());
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (C2246801Cq3.LJIIL(message2, lValueOf)) {
                                        function1.invoke(new CheckResult(false, "ecommerce_msg_and_in_live_room"));
                                        return;
                                    }
                                }
                                if (SingleAIDoubleHelper.LJI(conversation2)) {
                                    function1.invoke(new CheckResult(false, "im_single_aidouble_owner_mute"));
                                    return;
                                } else if (C1754270vdu.LJ().shouldBlockFormatEntry(conversation2)) {
                                    function1.invoke(new CheckResult(false, "im_single_format_not_support"));
                                    return;
                                }
                            }
                            Function1<CheckResult, Unit> function12 = callback;
                            C2246801Cq3 c2246801Cq32 = C2246801Cq3.LIZ;
                            Message message3 = message;
                            if (scene == PushCheckerScene.ST_NOTICE) {
                                z3 = false;
                            }
                            function12.invoke(new CheckResult(C2246801Cq3.LJ(conversation2, message3, z3), "conversation_unmute_state"));
                        }
                    });
                    return;
                }
            }
            IIMXRtcProxy iIMXRtcProxyLJJJLZIJ2 = IMXRtcProxyImpl.LJJJLZIJ();
            if (iIMXRtcProxyLJJJLZIJ2 != null && iIMXRtcProxyLJJJLZIJ2.LJJJJJL()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (C1865790yXm.LJI()) {
                    callback.invoke(new CheckResult(true, ""));
                    return;
                } else {
                    callback.invoke(new CheckResult(false, "chat_call"));
                    return;
                }
            }
            callback.invoke(new CheckResult(false, "chat_call"));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("filter_msg_type_");
        sb4.append(message.getMsgType());
        callback.invoke(new CheckResult(false, StringBuilderCache.release(sb4)));
    }
}
