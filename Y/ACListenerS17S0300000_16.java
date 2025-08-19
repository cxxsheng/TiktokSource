package Y;

import X.AbstractC685480Qnv;
import X.C0QS1;
import X.C0QS2;
import X.C0QSS;
import X.C0RLO;
import X.C0U9G;
import X.C0XKU;
import X.C0XNL;
import X.C1328770kZc;
import X.C1342720kw7;
import X.C1342830kwI;
import X.C19604611gH;
import X.C19681011sb;
import X.C19864012h1;
import X.C2301671EwM;
import X.C2324361Frr;
import X.C680000Qf5;
import X.C680010Qf6;
import X.C685330Qng;
import X.C685430Qnq;
import X.C685440Qnr;
import X.C685450Qns;
import X.C693630R2o;
import X.InterfaceC2243381CkX;
import X.InterfaceC677120QaR;
import X.InterfaceC685500Qnx;
import X.InterfaceC830620WbR;
import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechActionMenu;
import com.ss.android.ugc.aweme.homepage.popview.dialog.bottom.BottomPopViewBuilder;
import com.ss.android.ugc.aweme.homepage.popview.dialog.center.CenterPopViewBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailState;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.ScanQRIntermediateScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.model.ChallengeGuide;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ACListenerS17S0300000_16 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$0(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$1(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$10(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$10(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$11(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$11(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$12(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$12(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$13(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$13(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$14(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$14(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$15(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$15(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$16(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$16(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$17(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$17(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$18(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$18(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$19(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$19(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$2(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$20(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$20(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$3(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$3(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$4(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$4(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$5(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$5(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$6(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$6(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$7(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$7(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$8(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$8(aCListenerS17S0300000_16, view);
        }
    }

    public static final void onClick$9(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS17S0300000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0300000_16.class.getName());
            LIZ$9(aCListenerS17S0300000_16, view);
        }
    }

    public static void LIZ$11(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        CenterPopViewBuilder centerPopViewBuilder = (CenterPopViewBuilder) aCListenerS17S0300000_16.l0;
        InterfaceC677120QaR interfaceC677120QaR = centerPopViewBuilder.LJIIIIZZ;
        if (interfaceC677120QaR == null || !interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS17S0300000_16.l1, centerPopViewBuilder.LJIIIZ)) {
            ((CenterPopViewBuilder) aCListenerS17S0300000_16.l0).LJIIJ(PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
            ((DuxAlertDialog) aCListenerS17S0300000_16.l2).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.cen.CenterPopViewBuilder$configDialogButton$1", "com_ss_android_ugc_aweme_homepage_popview_dialog_center_CenterPopViewBuilder$configDialogButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        CenterPopViewBuilder centerPopViewBuilder = (CenterPopViewBuilder) aCListenerS17S0300000_16.l0;
        InterfaceC677120QaR interfaceC677120QaR = centerPopViewBuilder.LJIILIIL;
        if (interfaceC677120QaR == null || !interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS17S0300000_16.l1, centerPopViewBuilder.LJIILJJIL)) {
            ((CenterPopViewBuilder) aCListenerS17S0300000_16.l0).LJIIJ(PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
            ((DuxAlertDialog) aCListenerS17S0300000_16.l2).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.cen.CenterPopViewBuilder$configDialogButton$2", "com_ss_android_ugc_aweme_homepage_popview_dialog_center_CenterPopViewBuilder$configDialogButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        CoverTemplateComponent coverTemplateComponent = (CoverTemplateComponent) aCListenerS17S0300000_16.l0;
        coverTemplateComponent.n = (C0U9G) aCListenerS17S0300000_16.l1;
        coverTemplateComponent.D0().Ka0((C0U9G) aCListenerS17S0300000_16.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tem.CoverTemplateComponent$templateItemClick$2$1$1", "com_ss_android_ugc_aweme_tools_infini_cover_template_CoverTemplateComponent$templateItemClick$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS17S0300000_16 aCListenerS17S0300000_16, final View view) {
        aCListenerS17S0300000_16.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0QRo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        View view2 = (View) aCListenerS17S0300000_16.l0;
        C2324361Frr c2324361Frr = (C2324361Frr) aCListenerS17S0300000_16.l1;
        c2324361Frr.LIZIZ.LJFF(c2324361Frr.LIZ, view2, (C2301671EwM) aCListenerS17S0300000_16.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS17S0300000_16.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ChatReceiveMoreCardViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ChatReceiveMoreCardViewBinder$ViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0300000_16.l0)) {
            View view2 = (View) aCListenerS17S0300000_16.l0;
            C0QS2 c0qs2 = (C0QS2) aCListenerS17S0300000_16.l1;
            C0QS1 c0qs1 = c0qs2.LIZLLL;
            if (c0qs1 != null) {
                c0qs1.LIZ(view2, c0qs2, ((VisualSpeechActionMenu) aCListenerS17S0300000_16.l2).LIZJ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.w.VisualSpeechActionMenu$produceItemView$lambda$11$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_visual_speech_ui_widget_VisualSpeechActionMenu$produceItemView$lambda$11$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        InterfaceC677120QaR interfaceC677120QaR = ((BottomPopViewBuilder) aCListenerS17S0300000_16.l0).LJIILL;
        if (interfaceC677120QaR != null) {
            interfaceC677120QaR.LIZ((C19864012h1) aCListenerS17S0300000_16.l1, PopViewClickType.CLOSE);
        }
        ((BottomPopViewBuilder) aCListenerS17S0300000_16.l0).LJIIJ(PopViewCloseType.CLOSE_BY_X_BTN);
        ((DuxBasicPanel) aCListenerS17S0300000_16.l2).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.bot.BottomPopViewBuilder$build$1$1$1", "com_ss_android_ugc_aweme_homepage_popview_dialog_bottom_BottomPopViewBuilder$build$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        ((BaseGameDetailWidget) aCListenerS17S0300000_16.l0).sendIntent(new C0QSS(Reflection.getOrCreateKotlinClass(((BaseGameDetailWidget) aCListenerS17S0300000_16.l0).getClass()).getSimpleName(), 0));
        ((View.OnClickListener) aCListenerS17S0300000_16.l1).onClick((View) aCListenerS17S0300000_16.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.BaseGameDetailWidgetKt$monitorClickListener$1", "com_bytedance_android_gamecp_business_gamedetail_component_BaseGameDetailWidgetKt$monitorClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6 = (AudienceGameDetailInfoWidgetV6) aCListenerS17S0300000_16.l0;
        View view2 = (View) aCListenerS17S0300000_16.l1;
        C19681011sb c19681011sb = (C19681011sb) aCListenerS17S0300000_16.l2;
        audienceGameDetailInfoWidgetV6.getClass();
        if (view2 != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LIZ.LJIIL(view2, GPTrackAction.CLICK, MapsKt__MapsKt.emptyMap(), new HashMap(), false, 0.0f);
        }
        String strLJII = c19681011sb.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        Context context = audienceGameDetailInfoWidgetV6.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C0XKU.LIZ(context, strLJII, C19604611gH.LIZ(strLJII));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV6$renderOfficialAccountDesc$1$3", "com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_AudienceGameDetailInfoWidgetV6$renderOfficialAccountDesc$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        BottomPopViewBuilder bottomPopViewBuilder = (BottomPopViewBuilder) aCListenerS17S0300000_16.l0;
        InterfaceC677120QaR interfaceC677120QaR = bottomPopViewBuilder.LJIILIIL;
        if (interfaceC677120QaR == null || !interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS17S0300000_16.l1, bottomPopViewBuilder.LJIILJJIL)) {
            ((BottomPopViewBuilder) aCListenerS17S0300000_16.l0).LJIIJ(PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
            ((DuxBasicPanel) aCListenerS17S0300000_16.l2).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.bot.BottomPopViewBuilder$configDoubleActionView$2", "com_ss_android_ugc_aweme_homepage_popview_dialog_bottom_BottomPopViewBuilder$configDoubleActionView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        boolean z = ((C680000Qf5) aCListenerS17S0300000_16.l0).LJFF;
        if (!z) {
            Context context = (Context) aCListenerS17S0300000_16.l1;
            CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f1173e7));
        } else {
            Function1<? super Boolean, Boolean> function1 = ((C680010Qf6) aCListenerS17S0300000_16.l2).LJIIIIZZ;
            if (function1 == null || !function1.invoke(Boolean.valueOf(z)).booleanValue()) {
                final C680000Qf5 c680000Qf5 = (C680000Qf5) aCListenerS17S0300000_16.l0;
                C680010Qf6 c680010Qf6 = (C680010Qf6) aCListenerS17S0300000_16.l2;
                c680000Qf5.LIZIZ.animate().rotationBy(-180).setDuration(200L).withStartAction(new Runnable() { // from class: X.0Qf4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c680000Qf5.LIZIZ.setEnabled(false);
                    }
                }).withEndAction(new Runnable() { // from class: X.0Qf3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c680000Qf5.LIZIZ.setRotation(0.0f);
                        c680000Qf5.LIZIZ.setEnabled(true);
                    }
                }).start();
                Function1<? super View, Unit> function12 = c680010Qf6.LJI;
                if (function12 != null) {
                    function12.invoke(c680000Qf5.LIZIZ);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.due.DuetCameraReverseView$initView$3", "com_ss_android_ugc_aweme_shortvideo_duet_DuetCameraReverseView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        ((View) aCListenerS17S0300000_16.l0).clearFocus();
        LinearLayout linearLayout = ((ChapterDetailEditScene) aCListenerS17S0300000_16.l1).j;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, (View) aCListenerS17S0300000_16.l0);
        }
        ((ChapterDetailEditScene) aCListenerS17S0300000_16.l1).getUiActions().LJFF.invoke(((ChapterDetailEditScene) aCListenerS17S0300000_16.l1).l);
        ((ChapterDetailEditScene) aCListenerS17S0300000_16.l1).LLJJJIL((List) aCListenerS17S0300000_16.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha42.edi.ChapterDetailEditScene$addKnowledgeView$1", "com_ss_android_ugc_aweme_shortvideo_edit_chapterdetail_edit_ChapterDetailEditScene$addKnowledgeView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        C0RLO c0rlo = ((ScanQRIntermediateScene) aCListenerS17S0300000_16.l0).j;
        if (c0rlo != null) {
            c0rlo.SK((QRCodeItem) aCListenerS17S0300000_16.l1, false, ScanMobHelper.LIZIZ(), ScanMobHelper.LIZJ(), false);
        }
        ScanMobHelper.LJIILJJIL(((ArrayList) aCListenerS17S0300000_16.l2).size(), ScanMobHelper.LIZIZ(), ScanMobHelper.LIZJ(), "click_code");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.qr.ScanQRIntermediateScene$showMultiGreenDot$3$1$1", "com_ss_android_ugc_aweme_shortvideo_scan_qrcode_ScanQRIntermediateScene$showMultiGreenDot$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        C685330Qng c685330Qng;
        AbstractC685480Qnv abstractC685480Qnv;
        int adapterPosition = ((C685430Qnq) aCListenerS17S0300000_16.l0).getAdapterPosition();
        if (adapterPosition != -1 && (abstractC685480Qnv = (c685330Qng = (C685330Qng) ((ArrayList) ((C685450Qns) aCListenerS17S0300000_16.l1).b).get(adapterPosition)).f) != null) {
            View view2 = (View) aCListenerS17S0300000_16.l2;
            Intrinsics.checkNotNullParameter(view2, "view");
            if (abstractC685480Qnv.LIZIZ) {
                abstractC685480Qnv.LIZIZ = false;
                TimonTransmit.android_view_View_postDelayed(view2, abstractC685480Qnv.LIZJ, abstractC685480Qnv.LIZ);
                abstractC685480Qnv.LIZIZ(view2, c685330Qng);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.to.refactory.RecordToolbarAdapter$FilterViewHolder$1", "com_ss_android_ugc_gamora_recorder_toolbar_refactory_RecordToolbarAdapter$FilterViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        int adapterPosition = ((C685440Qnr) aCListenerS17S0300000_16.l0).getAdapterPosition();
        if (adapterPosition != -1) {
            C685330Qng c685330Qng = (C685330Qng) ((ArrayList) ((C685450Qns) aCListenerS17S0300000_16.l1).b).get(adapterPosition);
            AbstractC685480Qnv abstractC685480Qnv = c685330Qng.f;
            if (!c685330Qng.e) {
                if (abstractC685480Qnv != null) {
                    abstractC685480Qnv.LIZ(c685330Qng);
                }
            } else {
                InterfaceC685500Qnx interfaceC685500Qnx = c685330Qng.k;
                if (interfaceC685500Qnx != null) {
                    interfaceC685500Qnx.LIZ(((C685440Qnr) aCListenerS17S0300000_16.l0).a);
                }
                if (abstractC685480Qnv != null) {
                    View view2 = (View) aCListenerS17S0300000_16.l2;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (abstractC685480Qnv.LIZIZ) {
                        abstractC685480Qnv.LIZIZ = false;
                        TimonTransmit.android_view_View_postDelayed(view2, abstractC685480Qnv.LIZJ, abstractC685480Qnv.LIZ);
                        abstractC685480Qnv.LIZIZ(view2, c685330Qng);
                    }
                    int i = c685330Qng.a;
                    if (i != 1) {
                        if (i != 15) {
                            ((C685330Qng) ((ArrayList) ((C685450Qns) aCListenerS17S0300000_16.l1).b).get(adapterPosition)).p = c685330Qng.p;
                        } else {
                            ((C685450Qns) aCListenerS17S0300000_16.l1).e = c685330Qng.p;
                        }
                    } else {
                        ((C685450Qns) aCListenerS17S0300000_16.l1).d = c685330Qng.p;
                    }
                    if (c685330Qng.i) {
                        ((C685440Qnr) aCListenerS17S0300000_16.l0).a.setImageResource(c685330Qng.c);
                        c685330Qng.i = false;
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.to.refactory.RecordToolbarAdapter$ViewHolder$1", "com_ss_android_ugc_gamora_recorder_toolbar_refactory_RecordToolbarAdapter$ViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        aCListenerS17S0300000_16.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Context context = ((CommerceChallengeGuideLayout) aCListenerS17S0300000_16.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String openUrl = ((ChallengeGuide) aCListenerS17S0300000_16.l1).getOpenUrl();
            if (openUrl == null) {
                openUrl = "";
            }
            C1328770kZc.LIZ(context, openUrl, true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tag_id", ((ChallengeGuide) aCListenerS17S0300000_16.l1).getChallengeId());
            eventMapBuilderNewBuilder.appendParam("prop_id", ((NewFaceStickerBean) aCListenerS17S0300000_16.l2).id);
            eventMapBuilderNewBuilder.appendParam("enter_from", "prop_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout", "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout$showGuide$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceChallengeGuideLayout$showGuide$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.CommerceChallengeGuideLayout$showGuide$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceChallengeGuideLayout$showGuide$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        aCListenerS17S0300000_16.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Context context = ((CommerceChallengeGuideLayout) aCListenerS17S0300000_16.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String openUrl = ((ChallengeGuide) aCListenerS17S0300000_16.l1).getOpenUrl();
            if (openUrl == null) {
                openUrl = "";
            }
            C1328770kZc.LIZ(context, openUrl, true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tag_id", ((ChallengeGuide) aCListenerS17S0300000_16.l1).getChallengeId());
            eventMapBuilderNewBuilder.appendParam("music_id", ((Music) aCListenerS17S0300000_16.l2).getId());
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout", "com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout$showGuide$4", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceChallengeGuideLayout$showGuide$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.CommerceChallengeGuideLayout$showGuide$4", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceChallengeGuideLayout$showGuide$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        aCListenerS17S0300000_16.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((DanmakuActionBubble) aCListenerS17S0300000_16.l0).LIZJ();
            DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aCListenerS17S0300000_16.l0;
            IDanmakuController iDanmakuController = (IDanmakuController) aCListenerS17S0300000_16.l1;
            InterfaceC830620WbR interfaceC830620WbR = (InterfaceC830620WbR) aCListenerS17S0300000_16.l2;
            DanmakuActionBubble.LIZIZ(danmakuActionBubble, iDanmakuController, interfaceC830620WbR, !interfaceC830620WbR.isDigg() ? 1 : 0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initDiggActionOld$2", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initDiggActionOld$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0300000_16.l0) && ((DanmakuActionBubble) aCListenerS17S0300000_16.l1).LIZ()) {
            ((IDanmakuController) aCListenerS17S0300000_16.l2).LIZJ(IDanmakuController.Command.DISLIKE, ((DanmakuActionBubble) aCListenerS17S0300000_16.l1).LIZIZ);
            ((DanmakuActionBubble) aCListenerS17S0300000_16.l1).getClass();
            ((DanmakuActionBubble) aCListenerS17S0300000_16.l1).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initDislikeAction$lambda$21$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initDislikeAction$lambda$21$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        String simpleName;
        BottomPopViewBuilder bottomPopViewBuilder = (BottomPopViewBuilder) aCListenerS17S0300000_16.l0;
        InterfaceC677120QaR interfaceC677120QaR = bottomPopViewBuilder.LJIIIIZZ;
        if (interfaceC677120QaR == null || !interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS17S0300000_16.l1, bottomPopViewBuilder.LJIIIZ)) {
            ((BottomPopViewBuilder) aCListenerS17S0300000_16.l0).LJIIJ(PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
            ((DuxBasicPanel) aCListenerS17S0300000_16.l2).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.bot.BottomPopViewBuilder$configDoubleActionView$1", "com_ss_android_ugc_aweme_homepage_popview_dialog_bottom_BottomPopViewBuilder$configDoubleActionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        AiPortraitModelListResponse aiPortraitModelListResponsePeekContent;
        AiPortraitModelListResponse aiPortraitModelListResponsePeekContent2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0300000_16.l0)) {
            if (((AiProfileModelResponse) aCListenerS17S0300000_16.l1).getModel() != null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C1342720kw7) aCListenerS17S0300000_16.l2).a, "//tools/ai_creation/lora/multi/portrait/switch");
                smartRouteBuildRoute.withParam("force_dark", false);
                smartRouteBuildRoute.withParam("ai_entrance", "prop_page");
                smartRouteBuildRoute.withParam("enter_from", "prop_page");
                smartRouteBuildRoute.withParam("shoot_way", "prop_page");
                AiProfileModelResponse aiProfileModelResponse = (AiProfileModelResponse) aCListenerS17S0300000_16.l1;
                if (!(aiProfileModelResponse instanceof Parcelable)) {
                    aiProfileModelResponse = null;
                }
                smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) aiProfileModelResponse);
                C1342720kw7 c1342720kw7 = (C1342720kw7) aCListenerS17S0300000_16.l2;
                C693630R2o<AiPortraitModelListResponse> multiPortraitDataList = ((MovieDetailState) BaseJediView.DefaultImpls.LIZIZ(c1342720kw7, c1342720kw7.c)).getMultiPortraitDataList();
                if (multiPortraitDataList != null) {
                    aiPortraitModelListResponsePeekContent2 = multiPortraitDataList.peekContent();
                } else {
                    aiPortraitModelListResponsePeekContent2 = null;
                }
                if (!(aiPortraitModelListResponsePeekContent2 instanceof Parcelable)) {
                    aiPortraitModelListResponsePeekContent2 = null;
                }
                smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponsePeekContent2);
                smartRouteBuildRoute.open();
            } else {
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(((C1342720kw7) aCListenerS17S0300000_16.l2).a, "//tools/ai_creation/portrait");
                smartRouteBuildRoute2.withParam("enter_from", "prop_detail_page");
                smartRouteBuildRoute2.withParam("shoot_way", "prop_page");
                AiProfileModelResponse aiProfileModelResponse2 = (AiProfileModelResponse) aCListenerS17S0300000_16.l1;
                if (!(aiProfileModelResponse2 instanceof Parcelable)) {
                    aiProfileModelResponse2 = null;
                }
                smartRouteBuildRoute2.withParam("ai_creation_lora_portrait_data", (Parcelable) aiProfileModelResponse2);
                C1342720kw7 c1342720kw72 = (C1342720kw7) aCListenerS17S0300000_16.l2;
                C693630R2o<AiPortraitModelListResponse> multiPortraitDataList2 = ((MovieDetailState) BaseJediView.DefaultImpls.LIZIZ(c1342720kw72, c1342720kw72.c)).getMultiPortraitDataList();
                if (multiPortraitDataList2 != null) {
                    aiPortraitModelListResponsePeekContent = multiPortraitDataList2.peekContent();
                } else {
                    aiPortraitModelListResponsePeekContent = null;
                }
                if (!(aiPortraitModelListResponsePeekContent instanceof Parcelable)) {
                    aiPortraitModelListResponsePeekContent = null;
                }
                smartRouteBuildRoute2.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponsePeekContent);
                smartRouteBuildRoute2.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.w.hal1.MovieUnderHeaderInteractiveWidget$showAIPortrait$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_movie_widget_half_MovieUnderHeaderInteractiveWidget$showAIPortrait$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS17S0300000_16 aCListenerS17S0300000_16, View view) {
        AiPortraitModelListResponse aiPortraitModelListResponsePeekContent;
        AiPortraitModelListResponse aiPortraitModelListResponsePeekContent2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0300000_16.l0)) {
            if (((AiProfileModelResponse) aCListenerS17S0300000_16.l1).getModel() != null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C1342830kwI) aCListenerS17S0300000_16.l2).a, "//tools/ai_creation/lora/multi/portrait/switch");
                smartRouteBuildRoute.withParam("force_dark", false);
                smartRouteBuildRoute.withParam("ai_entrance", "prop_page");
                smartRouteBuildRoute.withParam("enter_from", "prop_page");
                smartRouteBuildRoute.withParam("shoot_way", "prop_page");
                AiProfileModelResponse aiProfileModelResponse = (AiProfileModelResponse) aCListenerS17S0300000_16.l1;
                if (!(aiProfileModelResponse instanceof Parcelable)) {
                    aiProfileModelResponse = null;
                }
                smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) aiProfileModelResponse);
                C1342830kwI c1342830kwI = (C1342830kwI) aCListenerS17S0300000_16.l2;
                C693630R2o<AiPortraitModelListResponse> multiPortraitDataList = ((StickerPropDetailState) BaseJediView.DefaultImpls.LIZIZ(c1342830kwI, c1342830kwI.b)).getMultiPortraitDataList();
                if (multiPortraitDataList != null) {
                    aiPortraitModelListResponsePeekContent2 = multiPortraitDataList.peekContent();
                } else {
                    aiPortraitModelListResponsePeekContent2 = null;
                }
                if (!(aiPortraitModelListResponsePeekContent2 instanceof Parcelable)) {
                    aiPortraitModelListResponsePeekContent2 = null;
                }
                smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponsePeekContent2);
                smartRouteBuildRoute.open();
            } else {
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(((C1342830kwI) aCListenerS17S0300000_16.l2).a, "//tools/ai_creation/portrait");
                smartRouteBuildRoute2.withParam("enter_from", "prop_detail_page");
                smartRouteBuildRoute2.withParam("shoot_way", "prop_page");
                AiProfileModelResponse aiProfileModelResponse2 = (AiProfileModelResponse) aCListenerS17S0300000_16.l1;
                if (!(aiProfileModelResponse2 instanceof Parcelable)) {
                    aiProfileModelResponse2 = null;
                }
                smartRouteBuildRoute2.withParam("ai_creation_lora_portrait_data", (Parcelable) aiProfileModelResponse2);
                C1342830kwI c1342830kwI2 = (C1342830kwI) aCListenerS17S0300000_16.l2;
                C693630R2o<AiPortraitModelListResponse> multiPortraitDataList2 = ((StickerPropDetailState) BaseJediView.DefaultImpls.LIZIZ(c1342830kwI2, c1342830kwI2.b)).getMultiPortraitDataList();
                if (multiPortraitDataList2 != null) {
                    aiPortraitModelListResponsePeekContent = multiPortraitDataList2.peekContent();
                } else {
                    aiPortraitModelListResponsePeekContent = null;
                }
                if (!(aiPortraitModelListResponsePeekContent instanceof Parcelable)) {
                    aiPortraitModelListResponsePeekContent = null;
                }
                smartRouteBuildRoute2.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponsePeekContent);
                smartRouteBuildRoute2.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0300000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.StickerUnderHeaderInteractiveWidget$showAIPortrait$lambda$11$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_sticker_prop_widget_StickerUnderHeaderInteractiveWidget$showAIPortrait$lambda$11$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS17S0300000_16(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
