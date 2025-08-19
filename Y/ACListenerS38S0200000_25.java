package Y;

import X.C0XNL;
import X.C1103920eix;
import X.C1108050epc;
import X.C1109050erE;
import X.C1109110erK;
import X.C1132930fTk;
import X.C1132940fTl;
import X.C1132950fTm;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1144440fmJ;
import X.InterfaceC1102410egW;
import X.InterfaceC1109120erL;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.legacy.bargain.BargainStartupShowDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ug.sdk.luckycat.impl.project.ProjectActivity;
import com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupActionExecutor;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupCloseButton;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.PlayletGuidanceBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.model.GuideWatchAllShowEndAction;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentButtonSwitchConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ACListenerS38S0200000_25 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$0(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$1(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$1(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$10(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$10(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$11(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$11(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$12(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$12(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$13(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$13(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$2(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$2(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$3(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$3(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$4(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$4(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$5(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$5(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$6(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$6(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$7(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$7(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$8(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$8(aCListenerS38S0200000_25, view);
        }
    }

    public static final void onClick$9(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS38S0200000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS38S0200000_25.class.getName());
            LIZ$9(aCListenerS38S0200000_25, view);
        }
    }

    public static void LIZ$0(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String simpleName;
        if (((C1109050erE) aCListenerS38S0200000_25.l0).LJI().length() > 0) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((BargainStartupShowDialog) aCListenerS38S0200000_25.l1).LIZ, ((C1109050erE) aCListenerS38S0200000_25.l0).LJI());
            BargainStartupShowDialog bargainStartupShowDialog = (BargainStartupShowDialog) aCListenerS38S0200000_25.l1;
            C1109050erE c1109050erE = (C1109050erE) aCListenerS38S0200000_25.l0;
            InterfaceC1109120erL interfaceC1109120erL = bargainStartupShowDialog.LJJIFFI;
            if (interfaceC1109120erL != null) {
                smartRouteBuildRoute.withCallback(new C1109110erK(c1109050erE.LJI(), interfaceC1109120erL));
            }
            smartRouteBuildRoute.open();
            BargainStartupShowDialog.InnerDialog innerDialog = ((BargainStartupShowDialog) aCListenerS38S0200000_25.l1).LIZIZ;
            if (innerDialog != null) {
                innerDialog.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.BargainStartupShowDialog$initMiniGameContentView$1$2", "com_bytedance_android_ug_legacy_bargain_BargainStartupShowDialog$initMiniGameContentView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLJI;
        String simpleName;
        C1103920eix c1103920eixLJII;
        String strLIZLLL;
        C1103920eix c1103920eixLJII2;
        aCListenerS38S0200000_25.getClass();
        InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLJI = c1103920eixLJII2.LJI()) == null) {
            strLJI = "";
        }
        InterfaceC1102410egW interfaceC1102410egW2 = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        if (interfaceC1102410egW2 != null && (c1103920eixLJII = interfaceC1102410egW2.LJII()) != null && (strLIZLLL = c1103920eixLJII.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        C1108050epc.LIZ(strLJI, str, "doing", "icon");
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS38S0200000_25.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.dyl3.DyliteVideoTaskNormalizedAdapter$showCapsule$1", "com_ss_android_ugc_pendant_base_dylite_video_task_DyliteVideoTaskNormalizedAdapter$showCapsule$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLJI;
        String simpleName;
        C1103920eix c1103920eixLJII;
        String strLIZLLL;
        C1103920eix c1103920eixLJII2;
        aCListenerS38S0200000_25.getClass();
        InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLJI = c1103920eixLJII2.LJI()) == null) {
            strLJI = "";
        }
        InterfaceC1102410egW interfaceC1102410egW2 = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        if (interfaceC1102410egW2 != null && (c1103920eixLJII = interfaceC1102410egW2.LJII()) != null && (strLIZLLL = c1103920eixLJII.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        C1108050epc.LIZ(strLJI, str, "doing", "capsule");
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS38S0200000_25.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.dyl3.DyliteVideoTaskNormalizedAdapter$showCapsule$2", "com_ss_android_ugc_pendant_base_dylite_video_task_DyliteVideoTaskNormalizedAdapter$showCapsule$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLIZJ;
        String simpleName;
        C1132950fTm c1132950fTmLJI;
        C1132930fTk c1132930fTkLJIIIIZZ;
        List<C1132940fTl> listLJIIIIZZ;
        C1132940fTl c1132940fTl;
        ((NormalizedPendantAdapter) aCListenerS38S0200000_25.l0).LJIJI("enhance_manual_first_reach_threshold");
        C1132980fTp c1132980fTpLIZJ = ((C1132990fTq) aCListenerS38S0200000_25.l1).LIZJ();
        if (c1132980fTpLIZJ == null || (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) == null || (c1132930fTkLJIIIIZZ = c1132950fTmLJI.LJIIIIZZ()) == null || (listLJIIIIZZ = c1132930fTkLJIIIIZZ.LJIIIIZZ()) == null || (c1132940fTl = (C1132940fTl) CollectionsKt___CollectionsKt.getOrNull(listLJIIIIZZ, 0)) == null || (strLIZJ = c1132940fTl.LIZJ()) == null) {
            strLIZJ = "";
        }
        HashMap map = new HashMap();
        map.put("bar_type", "capsule");
        map.put("maintext", strLIZJ);
        map.put("sectext", "");
        TrackerAttributionWrapper.LIZJ("read_progress_bar_show_bar_change_click", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mobBarChangeClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0", map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.nor3.com3.NormalizedPendantAdapter$onTaskDone$4", "com_ss_android_ugc_pendant_base_normalize_component_NormalizedPendantAdapter$onTaskDone$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        String simpleName;
        PopupAction popupAction;
        Set<Map.Entry<String, String>> setEntrySet;
        PopupV2Processor popupV2Processor = (PopupV2Processor) aCListenerS38S0200000_25.l0;
        popupV2Processor.LJI.mobCloseEvent(DialogCloseWay.CLOSE_BTN, popupV2Processor.LJII);
        if (((PopupV2Processor) aCListenerS38S0200000_25.l0).LJFF) {
            JSONObject jSONObject = new JSONObject();
            Map<String, String> logExtra = ((PopupV2Processor) aCListenerS38S0200000_25.l0).LIZIZ.getLogExtra();
            if (logExtra != null && (setEntrySet = logExtra.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("button_type", "close");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", jSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor", "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor$onImageRequestSuccess$2$1$3$1$1", "com_ss_android_ugc_aweme_goldbooster_popup_activity_PopupV2Processor$onImageRequestSuccess$2$1$3$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        PopupActionExecutor popupActionExecutor = new PopupActionExecutor(((PopupV2Processor) aCListenerS38S0200000_25.l0).LIZ, ((PopupCloseButton) aCListenerS38S0200000_25.l1).getAction(), ((PopupV2Processor) aCListenerS38S0200000_25.l0).LIZJ);
        List<PopupAction> list = popupActionExecutor.LIZIZ;
        if (list != null && (popupAction = list.get(0)) != null) {
            popupActionExecutor.LIZ(popupAction);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.act.PopupV2Processor$onImageRequestSuccess$2$1$3$1$1", "com_ss_android_ugc_aweme_goldbooster_popup_activity_PopupV2Processor$onImageRequestSuccess$2$1$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        String str;
        boolean z;
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS38S0200000_25.l0)) {
            PlayletGuidanceBottomActionDelegate playletGuidanceBottomActionDelegate = (PlayletGuidanceBottomActionDelegate) aCListenerS38S0200000_25.l1;
            playletGuidanceBottomActionDelegate.LJJI("bottom_double_button", "click_enter", (String) playletGuidanceBottomActionDelegate.LJIJI.getValue());
            PlayletGuidanceBottomActionDelegate playletGuidanceBottomActionDelegate2 = (PlayletGuidanceBottomActionDelegate) aCListenerS38S0200000_25.l1;
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = playletGuidanceBottomActionDelegate2.LJIJJLI();
            if (entertainmentButtonInfoLJIJJLI != null) {
                str = entertainmentButtonInfoLJIJJLI.schema;
            } else {
                str = null;
            }
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI2 = ((PlayletGuidanceBottomActionDelegate) aCListenerS38S0200000_25.l1).LJIJJLI();
            if (entertainmentButtonInfoLJIJJLI2 != null && (entertainmentButtonSwitchConfig = entertainmentButtonInfoLJIJJLI2.guideWatchAllSwitchConfig) != null && entertainmentButtonSwitchConfig.showEndAction == GuideWatchAllShowEndAction.ENTER_AND_PLAY_NEXT_EPISODE.getValue()) {
                z = true;
            } else {
                z = false;
            }
            PlayletGuidanceBottomActionDelegate.LJIIL(playletGuidanceBottomActionDelegate2, str, "guidance_double_bottom_button_click", z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.PlayletGuidanceBottomActionDelegate$onInitDoubleButton$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_PlayletGuidanceBottomActionDelegate$onInitDoubleButton$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        String str;
        String str2;
        String str3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS38S0200000_25.l0)) {
            PlayletGuidanceBottomActionDelegate playletGuidanceBottomActionDelegate = (PlayletGuidanceBottomActionDelegate) aCListenerS38S0200000_25.l1;
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI = playletGuidanceBottomActionDelegate.LJIJJLI();
            if (entertainmentButtonInfoLJIJJLI == null || (str = entertainmentButtonInfoLJIJJLI.richText) == null) {
                str = "";
            }
            playletGuidanceBottomActionDelegate.LJJI("bottom_one_button", "click_enter", str);
            PlayletGuidanceBottomActionDelegate playletGuidanceBottomActionDelegate2 = (PlayletGuidanceBottomActionDelegate) aCListenerS38S0200000_25.l1;
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI2 = playletGuidanceBottomActionDelegate2.LJIJJLI();
            if (entertainmentButtonInfoLJIJJLI2 != null) {
                str2 = entertainmentButtonInfoLJIJJLI2.schema;
            } else {
                str2 = null;
            }
            EntertainmentButtonInfo entertainmentButtonInfoLJIJJLI3 = ((PlayletGuidanceBottomActionDelegate) aCListenerS38S0200000_25.l1).LJIJJLI();
            if (entertainmentButtonInfoLJIJJLI3 != null && entertainmentButtonInfoLJIJJLI3.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM.getValue()) {
                str3 = "guidance_block_bottom_button_click";
            } else {
                str3 = "guidance_normal_bottom_button_click";
            }
            PlayletGuidanceBottomActionDelegate.LJIIL(playletGuidanceBottomActionDelegate2, str2, str3, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.PlayletGuidanceBottomActionDelegate$onInitSingleButton$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_PlayletGuidanceBottomActionDelegate$onInitSingleButton$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLJI;
        String simpleName;
        C1103920eix c1103920eixLJII;
        String strLIZLLL;
        C1103920eix c1103920eixLJII2;
        aCListenerS38S0200000_25.getClass();
        InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLJI = c1103920eixLJII2.LJI()) == null) {
            strLJI = "";
        }
        InterfaceC1102410egW interfaceC1102410egW2 = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        if (interfaceC1102410egW2 != null && (c1103920eixLJII = interfaceC1102410egW2.LJII()) != null && (strLIZLLL = c1103920eixLJII.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        C1108050epc.LIZ(strLJI, str, "done", "expand");
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS38S0200000_25.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.dyl3.DyliteVideoTaskNormalizedAdapter$showFinishExtend$finishExtendData$1", "com_ss_android_ugc_pendant_base_dylite_video_task_DyliteVideoTaskNormalizedAdapter$showFinishExtend$finishExtendData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLJI;
        String simpleName;
        C1103920eix c1103920eixLJII;
        String strLIZLLL;
        C1103920eix c1103920eixLJII2;
        aCListenerS38S0200000_25.getClass();
        InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLJI = c1103920eixLJII2.LJI()) == null) {
            strLJI = "";
        }
        InterfaceC1102410egW interfaceC1102410egW2 = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        if (interfaceC1102410egW2 != null && (c1103920eixLJII = interfaceC1102410egW2.LJII()) != null && (strLIZLLL = c1103920eixLJII.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        C1108050epc.LIZ(strLJI, str, "done", "icon");
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS38S0200000_25.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.dyl3.DyliteVideoTaskNormalizedAdapter$showFinishExtend$finishExtendData$2", "com_ss_android_ugc_pendant_base_dylite_video_task_DyliteVideoTaskNormalizedAdapter$showFinishExtend$finishExtendData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLJI;
        String simpleName;
        C1103920eix c1103920eixLJII;
        String strLIZLLL;
        C1103920eix c1103920eixLJII2;
        aCListenerS38S0200000_25.getClass();
        InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLJI = c1103920eixLJII2.LJI()) == null) {
            strLJI = "";
        }
        InterfaceC1102410egW interfaceC1102410egW2 = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        if (interfaceC1102410egW2 != null && (c1103920eixLJII = interfaceC1102410egW2.LJII()) != null && (strLIZLLL = c1103920eixLJII.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        C1108050epc.LIZ(strLJI, str, "wait", "expand");
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS38S0200000_25.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.dyl3.DyliteVideoTaskNormalizedAdapter$showStartExtend$1", "com_ss_android_ugc_pendant_base_dylite_video_task_DyliteVideoTaskNormalizedAdapter$showStartExtend$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) {
        String strLJI;
        String simpleName;
        C1103920eix c1103920eixLJII;
        String strLIZLLL;
        C1103920eix c1103920eixLJII2;
        aCListenerS38S0200000_25.getClass();
        InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        String str = "";
        if (interfaceC1102410egW == null || (c1103920eixLJII2 = interfaceC1102410egW.LJII()) == null || (strLJI = c1103920eixLJII2.LJI()) == null) {
            strLJI = "";
        }
        InterfaceC1102410egW interfaceC1102410egW2 = (InterfaceC1102410egW) aCListenerS38S0200000_25.l0;
        if (interfaceC1102410egW2 != null && (c1103920eixLJII = interfaceC1102410egW2.LJII()) != null && (strLIZLLL = c1103920eixLJII.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        C1108050epc.LIZ(strLJI, str, "wait", "icon");
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS38S0200000_25.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.dyl3.DyliteVideoTaskNormalizedAdapter$showStartExtend$2", "com_ss_android_ugc_pendant_base_dylite_video_task_DyliteVideoTaskNormalizedAdapter$showStartExtend$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        String str;
        String simpleName;
        Map<String, String> logExtra;
        PopupAction popupAction;
        Set<Map.Entry<String, String>> setEntrySet;
        Set<Map.Entry<String, String>> setEntrySet2;
        aCListenerS38S0200000_25.getClass();
        JSONObject jSONObject = new JSONObject();
        Map<String, String> logExtra2 = ((C1144440fmJ) aCListenerS38S0200000_25.l0).LIZLLL.getLogExtra();
        if (logExtra2 != null && (setEntrySet2 = logExtra2.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        Map<String, String> logExtra3 = ((WidgetWrapper) aCListenerS38S0200000_25.l1).getLogExtra();
        if (logExtra3 != null && (setEntrySet = logExtra3.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                jSONObject.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        jSONObject.put("position", "feed");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pop_click", jSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupContainerInflater", "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupContainerInflater$inflate$2$2", "com_ss_android_ugc_aweme_goldbooster_popup_activity_PopupContainerInflater$inflate$2$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        PopupActionExecutor popupActionExecutor = new PopupActionExecutor(((C1144440fmJ) aCListenerS38S0200000_25.l0).LIZIZ, ((WidgetWrapper) aCListenerS38S0200000_25.l1).getAction(), ((C1144440fmJ) aCListenerS38S0200000_25.l0).LIZJ);
        List<PopupAction> list = popupActionExecutor.LIZIZ;
        if (list != null && (popupAction = list.get(0)) != null) {
            popupActionExecutor.LIZ(popupAction);
        }
        PopupStruct popupStruct = ((C1144440fmJ) aCListenerS38S0200000_25.l0).LIZLLL;
        if (StringUtilsKt.isNonNullOrEmpty("open")) {
            str = "sdk_ug_resource_click";
        } else {
            str = "sdk_ug_resource_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (popupStruct != null && (logExtra = popupStruct.getLogExtra()) != null) {
            for (String str2 : logExtra.keySet()) {
                eventMapBuilderNewBuilder.appendParam(str2, logExtra.get(str2));
            }
        }
        eventMapBuilderNewBuilder.appendParam("page_type", "feed");
        if (StringUtilsKt.isNonNullOrEmpty("open")) {
            eventMapBuilderNewBuilder.appendParam("button_type", "open");
            eventMapBuilderNewBuilder.appendParam("button_name", "open");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupContainerInflater", "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupContainerInflater", "sendSDKPopupEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/goldbooster_api/popup/PopupStruct;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS38S0200000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.act.PopupContainerInflater$inflate$2$2", "com_ss_android_ugc_aweme_goldbooster_popup_activity_PopupContainerInflater$inflate$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(final ACListenerS38S0200000_25 aCListenerS38S0200000_25, View view) throws JSONException {
        String simpleName;
        String string = ((EditText) aCListenerS38S0200000_25.l0).getText().toString();
        if (TextUtils.isEmpty(string)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) aCListenerS38S0200000_25.l1, "数据为空", 0));
        } else {
            ILuckyCatLynxPopupService iLuckyCatLynxPopupService = (ILuckyCatLynxPopupService) UgServiceMgr.get(ILuckyCatLynxPopupService.class);
            if (iLuckyCatLynxPopupService == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) aCListenerS38S0200000_25.l1, "lynx service为空", 0));
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("lynx_schema", "");
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put(MiPushMessage.KEY_TITLE, jSONObject.optString(MiPushMessage.KEY_TITLE, ""));
                        jSONObject3.put("sub_title", jSONObject.optString("sub_title", ""));
                        jSONObject3.put("button_text", jSONObject.optString("button_text", ""));
                        jSONObject3.put("pic_url", jSONObject.optString("pic_url", ""));
                        jSONObject3.put("schema", jSONObject.optString("schema", ""));
                        jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject.optString(MiPushMessage.KEY_EXTRA, ""));
                        jSONObject3.put("popup_key", jSONObject.optString("popup_key", ""));
                        JSONObject jSONObject4 = new JSONObject();
                        if (jSONObject.optJSONObject("reward") != null) {
                            jSONObject4.put("amount_text", jSONObject.optJSONObject("reward").optString("amount_text", ""));
                            jSONObject4.put("unit_text", jSONObject.optJSONObject("reward").optString("unit_text", ""));
                        }
                        jSONObject3.put("reward", jSONObject4);
                        jSONObject2.put("popupData", jSONObject3);
                        if (TextUtils.isEmpty(strOptString)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) aCListenerS38S0200000_25.l1, "lynx schema 为空", 0));
                        } else {
                            iLuckyCatLynxPopupService.showPopup((ProjectActivity) aCListenerS38S0200000_25.l1, strOptString, jSONObject2, new ILynxPopupCallback() { // from class: X.0frT
                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onHide() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) this.LIZ.l1, "onHide", 0));
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onLoadSucceed() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) this.LIZ.l1, "onLoadSucceed", 0));
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onShow() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) this.LIZ.l1, "onShow", 0));
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onStartLoad() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) this.LIZ.l1, "onStartLoad", 0));
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onClose(int i) {
                                    ProjectActivity projectActivity = (ProjectActivity) this.LIZ.l1;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onClose type = ");
                                    sb.append(i);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectActivity, StringBuilderCache.release(sb), 0));
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onLoadFailed(int i, String str) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectActivity) this.LIZ.l1, "onLoadFailed", 0));
                                }
                            }, true);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$24", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$24__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        ProjectActivity projectActivity = (ProjectActivity) aCListenerS38S0200000_25.l1;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error = ");
                        sb.append(e.getMessage());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectActivity, StringBuilderCache.release(sb), 0));
                        if (!ReplayContext.LJFF.LIZIZ) {
                        } else {
                            return;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        }
        try {
            if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS38S0200000_25.toString());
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
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.project.ProjectActivity$24", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$24_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS38S0200000_25 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS38S0200000_25.LIZ$5(Y.ACListenerS38S0200000_25, android.view.View):void");
    }

    public ACListenerS38S0200000_25(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
