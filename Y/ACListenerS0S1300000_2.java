package Y;

import X.C0W6I;
import X.C0XNL;
import X.C12M5;
import X.C1373505Ja;
import X.C1460105gq;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2242561CjD;
import X.C2359291HGy;
import X.InterfaceC1838970xqW;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.liveinteract.LatestBanRecord;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.end.dynamic.SecurityDynamicGenerator;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswQQCreateOrInviteGroupEntrance;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.payment.guide.PaymentPaySuccessGuideUtil;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class ACListenerS0S1300000_2 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$0(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$1(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$10(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$11(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$2(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$3(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$4(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$5(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$6(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$7(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$8(aCListenerS0S1300000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS0S1300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1300000_2.class.getName());
            LIZ$9(aCListenerS0S1300000_2, view);
        }
    }

    public static void LIZ$4(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        ((ScheduledPublishBottomView) aCListenerS0S1300000_2.l1).LJJIFFI((FragmentActivity) aCListenerS0S1300000_2.l2, (DuxBasicPanel) aCListenerS0S1300000_2.l3, aCListenerS0S1300000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView$showReviewInfoPanel$2", "com_ss_android_ugc_aweme_ml_video_creation_impl_scheduledpublish_ScheduledPublishBottomView$showReviewInfoPanel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        ((ScheduledPublishBottomView) aCListenerS0S1300000_2.l1).LJJIFFI((FragmentActivity) aCListenerS0S1300000_2.l2, (DuxBasicPanel) aCListenerS0S1300000_2.l3, aCListenerS0S1300000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView$showReviewInfoPanel$4", "com_ss_android_ugc_aweme_ml_video_creation_impl_scheduledpublish_ScheduledPublishBottomView$showReviewInfoPanel$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$7(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1300000_2.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        PaymentPaySuccessGuideUtil paymentPaySuccessGuideUtil = PaymentPaySuccessGuideUtil.LIZ;
        Activity activity = (Activity) aCListenerS0S1300000_2.l2;
        String str = aCListenerS0S1300000_2.s0;
        C1460105gq c1460105gq = (C1460105gq) aCListenerS0S1300000_2.l3;
        paymentPaySuccessGuideUtil.getClass();
        PaymentPaySuccessGuideUtil.LIZ(activity, str, c1460105gq);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.gu.PaymentPaySuccessGuideUtil$showGuide$1$1$2", "com_ss_android_ugc_aweme_payment_guide_PaymentPaySuccessGuideUtil$showGuide$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        String banDetailSchema = ((ILatestBanRecord) ((C12M5) aCListenerS0S1300000_2.l1).LIZJ).getBanDetailSchema();
        if (banDetailSchema != null) {
            Context context = (Context) aCListenerS0S1300000_2.l2;
            BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS0S1300000_2.l3;
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, Uri.parse(banDetailSchema));
            bannedTipsDialog.dismiss();
        }
        HashMap map = new HashMap();
        map.put("ban_type", aCListenerS0S1300000_2.s0);
        map.put("click_position", "ban_detail");
        MiddlewareLiveLogger.inst().sendLog("audience_ban_feature_disable_popup_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.LinkBannedUtil$handleBanned$bannedTipsDialog$1$1", "com_bytedance_android_live_liveinteract_utils_LinkBannedUtil$handleBanned$bannedTipsDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        SecurityDynamicGenerator securityDynamicGenerator = (SecurityDynamicGenerator) aCListenerS0S1300000_2.l1;
        HashMap map = (HashMap) aCListenerS0S1300000_2.l2;
        securityDynamicGenerator.getClass();
        SecurityDynamicGenerator.LJFF(map);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((View) aCListenerS0S1300000_2.l3).getContext(), aCListenerS0S1300000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.dy.SecurityDynamicGenerator$bindData$1", "com_bytedance_android_livesdk_chatroom_end_dynamic_SecurityDynamicGenerator$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$10(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        String banDetailSchema = ((LatestBanRecord) ((C12M5) aCListenerS0S1300000_2.l1).LIZJ).getBanDetailSchema();
        if (banDetailSchema != null) {
            Context context = (Context) aCListenerS0S1300000_2.l2;
            BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS0S1300000_2.l3;
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, Uri.parse(banDetailSchema));
            bannedTipsDialog.dismiss();
        }
        HashMap map = new HashMap();
        map.put("ban_type", aCListenerS0S1300000_2.s0);
        map.put("click_position", "ban_detail");
        C2359291HGy.LIZLLL().sendLog("audience_ban_feature_disable_popup_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ut.RevLinkBannedUtil$handleBanned$bannedTipsDialog$1$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_utils_RevLinkBannedUtil$handleBanned$bannedTipsDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        aCListenerS0S1300000_2.getClass();
        C2242561CjD c2242561CjD = C2242561CjD.LIZIZ;
        Context context = (Context) aCListenerS0S1300000_2.l1;
        Bundle bundle = new Bundle();
        bundle.putBoolean("from_notification", true);
        c2242561CjD.LJFF(context, bundle, aCListenerS0S1300000_2.s0, (User) aCListenerS0S1300000_2.l2, 2);
        ((Function0) aCListenerS0S1300000_2.l3).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.lis.vie.MentionListCellViewHolder$bindClick$1", "com_ss_android_ugc_aweme_interaction_mention_list_viewholder_MentionListCellViewHolder$bindClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        SecurityDynamicGenerator securityDynamicGenerator = (SecurityDynamicGenerator) aCListenerS0S1300000_2.l1;
        HashMap map = (HashMap) aCListenerS0S1300000_2.l2;
        securityDynamicGenerator.getClass();
        SecurityDynamicGenerator.LJFF(map);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((ViewGroup) aCListenerS0S1300000_2.l3).getContext(), aCListenerS0S1300000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.dy.SecurityDynamicGenerator$initNoticeArea$1", "com_bytedance_android_livesdk_chatroom_end_dynamic_SecurityDynamicGenerator$initNoticeArea$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        aCListenerS0S1300000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((PswQQCreateOrInviteGroupEntrance) aCListenerS0S1300000_2.l1).setQQForShareGroup(view.getContext(), aCListenerS0S1300000_2.s0, (InterfaceC1838970xqW) aCListenerS0S1300000_2.l2, (Map) aCListenerS0S1300000_2.l3);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", aCListenerS0S1300000_2.s0);
            String str = (String) ((Map) aCListenerS0S1300000_2.l3).get("enter_from");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            c1849320y7D.LJJIFFI("enter_from", str);
            String str3 = (String) ((Map) aCListenerS0S1300000_2.l3).get("enter_method");
            if (str3 != null) {
                str2 = str3;
            }
            c1849320y7D.LJJIFFI("enter_method", str2);
            C1866710yZG.LJFF("group_qq_invite_click", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.ent.PswQQCreateOrInviteGroupEntrance$bindContentView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_entrance_PswQQCreateOrInviteGroupEntrance$bindContentView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        if (((ImageView) aCListenerS0S1300000_2.l1).isEnabled()) {
            ((ImageView) aCListenerS0S1300000_2.l1).setSelected(!r1.isSelected());
            if (((ImageView) aCListenerS0S1300000_2.l1).isSelected()) {
                ((AwemeAuthFragment) aCListenerS0S1300000_2.l2).selectCount++;
            } else {
                AwemeAuthFragment awemeAuthFragment = (AwemeAuthFragment) aCListenerS0S1300000_2.l2;
                awemeAuthFragment.selectCount--;
                if ((!StringsKt__StringsKt.isBlank(aCListenerS0S1300000_2.s0)) && CollectionsKt___CollectionsKt.contains((List) aCListenerS0S1300000_2.l3, view.getTag())) {
                    DuxToast.showText(view.getContext(), aCListenerS0S1300000_2.s0);
                }
            }
            ((AwemeAuthFragment) aCListenerS0S1300000_2.l2).updateConfirmButton();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AwemeAuthFragment$bindScopeItem$2", "com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment$bindScopeItem$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$8(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        PoiPublishExtension poiPublishExtension = (PoiPublishExtension) aCListenerS0S1300000_2.l1;
        String str = aCListenerS0S1300000_2.s0;
        poiPublishExtension.H = str;
        poiPublishExtension.LJJ(str, "continue");
        Function0 function0 = (Function0) aCListenerS0S1300000_2.l2;
        if (function0 != null) {
            function0.invoke();
        } else {
            ((PoiPublishExtension) aCListenerS0S1300000_2.l1).LJIJI(PoiPublishExtension.ClickSource.REPLACE);
        }
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1300000_2.l3).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$openConflictDialog$actionView$1$rightListener$1", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$openConflictDialog$actionView$1$rightListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS0S1300000_2 aCListenerS0S1300000_2, View view) {
        String simpleName;
        boolean z;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1300000_2.l1)) {
            int i = !((CommonItemView) aCListenerS0S1300000_2.l2).LJIIIZ() ? 1 : 0;
            CommonItemView commonItemView = (CommonItemView) aCListenerS0S1300000_2.l2;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            commonItemView.setChecked(z);
            ((IMPushSettingActivity) aCListenerS0S1300000_2.l3).j.put(aCListenerS0S1300000_2.s0, Boolean.valueOf(((CommonItemView) aCListenerS0S1300000_2.l2).LJIIIZ()));
            C0W6I c0w6i = ((IMPushSettingActivity) aCListenerS0S1300000_2.l3).b;
            if (c0w6i != null) {
                c0w6i.sendRequest(aCListenerS0S1300000_2.s0, Integer.valueOf(i));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.IMPushSettingActivity$processItem$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_setting_serverpush_ui_IMPushSettingActivity$processItem$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S1300000_2(C12M5 c12m5, Context context, BannedTipsDialog bannedTipsDialog, int i) {
        this.$t = i;
        this.l1 = c12m5;
        this.s0 = "pk";
        this.l2 = context;
        this.l3 = bannedTipsDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS0S1300000_2(Object obj, Context context, String str, User user, Function0<Unit> function0) {
        this.$t = function0;
        this.l1 = obj;
        this.s0 = context;
        this.l2 = str;
        this.l3 = user;
    }
}
