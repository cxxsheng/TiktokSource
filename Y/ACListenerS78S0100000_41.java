package Y;

import X.C0XNL;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433614qh;
import X.C20486414zD;
import X.C376090Ei4;
import X.InterfaceC559030LpS;
import android.app.Dialog;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardUI;
import com.bytedance.android.format.model.CommodityData;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCommonPendantView;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.test.TestMainActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi;
import com.ss.android.ugc.aweme.notification.view.NotificationRecyclerView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ACListenerS78S0100000_41 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
        }
    }

    public ACListenerS78S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS78S0100000_41, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS78S0100000_41.class.getName());
            LIZ$0(aCListenerS78S0100000_41, view);
        }
    }

    public static final void onClick$1(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS78S0100000_41, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS78S0100000_41.class.getName());
            LIZ$1(aCListenerS78S0100000_41, view);
        }
    }

    public static final void onClick$2(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS78S0100000_41, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS78S0100000_41.class.getName());
            LIZ$2(aCListenerS78S0100000_41, view);
        }
    }

    public static final void onClick$3(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS78S0100000_41, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS78S0100000_41.class.getName());
            LIZ$3(aCListenerS78S0100000_41, view);
        }
    }

    public static void LIZ$0(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        String productId;
        aCListenerS78S0100000_41.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            FormatLivePromotionCardUI formatLivePromotionCardUI = (FormatLivePromotionCardUI) aCListenerS78S0100000_41.l0;
            formatLivePromotionCardUI.updateVisibility(8, formatLivePromotionCardUI.commodityData, "manual");
            FormatLivePromotionCardLogic logic = ((FormatLivePromotionCardUI) aCListenerS78S0100000_41.l0).getLogic();
            Pair[] pairArr = new Pair[1];
            CommodityData commodityData = ((FormatLivePromotionCardUI) aCListenerS78S0100000_41.l0).commodityData;
            if (commodityData != null) {
                productId = commodityData.getProductId();
            } else {
                productId = null;
            }
            pairArr[0] = TuplesKt.to("commodity_id", String.valueOf(productId));
            logic.log("avatar_live_card_close", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS78S0100000_41.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.promotioncard.FormatLivePromotionCardUI$onViewCreated$1", "com_bytedance_android_format_live_rips_interaction_cleanscreen_promotioncard_FormatLivePromotionCardUI$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        String strLJIIIZ;
        LuckyCommonPendantView luckyCommonPendantView = (LuckyCommonPendantView) aCListenerS78S0100000_41.l0;
        String simpleName = null;
        if (luckyCommonPendantView.c == TimerTaskPendantState.FINISHED && (strLJIIIZ = luckyCommonPendantView.f.LJIIIZ()) != null) {
            C20486414zD.LIZ(((LuckyCommonPendantView) aCListenerS78S0100000_41.l0).l, "trying");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onclick: ");
            sb.append(strLJIIIZ);
            LuckyDogLogger.i("LuckyCommonPendantView", StringBuilderCache.release(sb));
            if (strLJIIIZ.length() > 0) {
                if (LuckyDogSDK.openSchema(((LuckyCommonPendantView) aCListenerS78S0100000_41.l0).getContext(), strLJIIIZ)) {
                    C20486414zD.LIZ(((LuckyCommonPendantView) aCListenerS78S0100000_41.l0).l, "success");
                }
                QmiHandler.removeCallbacksAndMessages2(((LuckyCommonPendantView) aCListenerS78S0100000_41.l0).b, null);
                ((LuckyCommonPendantView) aCListenerS78S0100000_41.l0).j.invoke();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS78S0100000_41.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView$initPendant$1", "com_bytedance_ug_sdk_luckydog_task_tasktimer_view_LuckyCommonPendantView$initPendant$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        String centerTitleBarText;
        GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aCListenerS78S0100000_41.l0;
        generalNoticeContentUI.hasClickUnreadTipsView = true;
        NotificationRecyclerView notificationRecyclerView = generalNoticeContentUI.mRecyclerView;
        if (notificationRecyclerView != null) {
            notificationRecyclerView.scrollToPosition(Math.min(generalNoticeContentUI.generalNoticeParams.LJI, 99));
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        IGeneralNoticeTitleLogicApi iGeneralNoticeTitleApi = ((GeneralNoticeContentUI) aCListenerS78S0100000_41.l0).getIGeneralNoticeTitleApi();
        String simpleName = null;
        if (iGeneralNoticeTitleApi != null) {
            centerTitleBarText = iGeneralNoticeTitleApi.getCenterTitleBarText();
        } else {
            centerTitleBarText = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("account_type", centerTitleBarText);
        c1849320y7D.LJIL(((GeneralNoticeContentUI) aCListenerS78S0100000_41.l0).generalNoticeParams.LJI, "show_cnt");
        C1866710yZG.LJFF("unread_message_click", c1849320y7D.builder());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS78S0100000_41.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeContentUI$initData$1", "com_ss_android_ugc_aweme_notification_general_view_rips_GeneralNoticeContentUI$initData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS78S0100000_41 aCListenerS78S0100000_41, View view) {
        String simpleName;
        aCListenerS78S0100000_41.getClass();
        C376090Ei4.LIZ().getClass();
        StringBuilder sb = new StringBuilder();
        for (int i : SDKManager.o.getIIMUtilService().getCommonUtil().c1()) {
            sb.append("inbox type: ");
            sb.append(i);
            sb.append("\n本地混链水位: ");
            sb.append(C20433614qh.LJIJI().j2(i));
            sb.append("\n本地混链区间: ");
            sb.append(SDKManager.o.getIIMManagerService().getRecentLinkRangeManager().LLIIJLIL(i));
            sb.append("\n");
        }
        sb.append("混链请求历史:\n");
        sb.append(C20433614qh.LJIJJLI().s1());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TextView textView = new TextView((TestMainActivity) aCListenerS78S0100000_41.l0);
        textView.setText(string);
        TextViewCompat.setAutoSizeTextTypeWithDefaults(textView, 1);
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 10, 18, 1, 2);
        textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((TestMainActivity) aCListenerS78S0100000_41.l0).getResources(), R.color.white));
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        textView.setTextIsSelectable(true);
        Dialog dialogShowDmtDialog = new DmtDialog.Builder((TestMainActivity) aCListenerS78S0100000_41.l0).create().showDmtDialog();
        dialogShowDmtDialog.setCancelable(false);
        dialogShowDmtDialog.setCanceledOnTouchOutside(true);
        dialogShowDmtDialog.setContentView(textView);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS78S0100000_41.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.tes.TestMainActivity$initListener$16", "com_ss_android_ugc_aweme_im_test_TestMainActivity$initListener$16_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
