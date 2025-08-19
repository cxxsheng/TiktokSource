package Y;

import X.AbstractC1902620zVB;
import X.C028L;
import X.C0E4G;
import X.C0XNL;
import X.C1002310c54;
import X.C12EX;
import X.C1345780l13;
import X.C1748680vUt;
import X.C1881240ywh;
import X.C1899260zPl;
import X.C1902590zV8;
import X.C1902610zVA;
import X.C2344691GjY;
import X.C2352821Gwf;
import X.InterfaceC1028630clW;
import X.InterfaceC1882570yyq;
import X.InterfaceC1902600zV9;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveDebugMessageUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainEvent;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragment;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.OpenLiveVideoTalkFragmentNew;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.uikit.flowlayout.TagFlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ixigua.videomanage.view.CreateTabRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerNetErrorView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.custominfoinput.EnterpriseCustomInformationInputView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating.EnterpriseServiceRatingView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.ScoreModule;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes32.dex */
public class ACListenerS74S0100000_37 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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

    public ACListenerS74S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$0(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$1(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$1(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$10(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$10(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$11(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$11(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$12(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$12(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$13(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$13(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$14(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$14(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$15(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$15(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$16(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$16(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$17(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$17(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$18(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$18(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$19(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$19(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$2(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$2(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$20(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$20(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$3(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$3(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$4(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$4(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$5(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$5(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$6(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$6(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$7(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$7(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$8(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$8(aCListenerS74S0100000_37, view);
        }
    }

    public static final void onClick$9(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS74S0100000_37, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS74S0100000_37.class.getName());
            LIZ$9(aCListenerS74S0100000_37, view);
        }
    }

    public static void LIZ$0(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        aCListenerS74S0100000_37.getClass();
        C1345780l13.LIZIZ().LIZ();
        CreateTabRecyclerView createTabRecyclerView = ((C2352821Gwf) aCListenerS74S0100000_37.l0).f4937m;
        if (createTabRecyclerView != null) {
            createTabRecyclerView.LJ();
        }
        ((C2352821Gwf) aCListenerS74S0100000_37.l0).zV();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$1(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        FormatLiveExplainServiceLogic explainServiceLogic = ((FormatLiveDebugMessageUI) aCListenerS74S0100000_37.l0).getExplainServiceLogic();
        if (explainServiceLogic != null) {
            FormatLiveExplainEvent formatLiveExplainEvent = new FormatLiveExplainEvent();
            formatLiveExplainEvent.LIZIZ(FormatLiveExplainEvent.EventType.START);
            formatLiveExplainEvent.LIZIZ = "";
            formatLiveExplainEvent.LIZJ = true;
            explainServiceLogic.LJIIZILJ(formatLiveExplainEvent);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.FormatLiveDebugMessageUI$onViewCreated$3", "com_bytedance_android_format_live_rips_interaction_nocleanscreen_FormatLiveDebugMessageUI$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        InterfaceC1902600zV9 interfaceC1902600zV9 = ((C1902610zVA) ((AbstractC1902620zVB) aCListenerS74S0100000_37.l0)).LJIIIZ;
        if (interfaceC1902600zV9 != null) {
            C1902590zV8 c1902590zV8 = (C1902590zV8) interfaceC1902600zV9;
            c1902590zV8.LIZ.f4937m.LJJIFFI();
            c1902590zV8.LIZ.EV();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$20(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        InterfaceC1902600zV9 interfaceC1902600zV9 = ((C1902610zVA) ((AbstractC1902620zVB) aCListenerS74S0100000_37.l0)).LJIIIZ;
        if (interfaceC1902600zV9 != null) {
            C1902590zV8 c1902590zV8 = (C1902590zV8) interfaceC1902600zV9;
            c1902590zV8.LIZ.f4937m.LJJIFFI();
            c1902590zV8.LIZ.EV();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$3(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        FormatLiveExplainServiceLogic explainServiceLogic = ((FormatLiveDebugMessageUI) aCListenerS74S0100000_37.l0).getExplainServiceLogic();
        if (explainServiceLogic != null) {
            FormatLiveExplainEvent formatLiveExplainEvent = new FormatLiveExplainEvent();
            formatLiveExplainEvent.LIZIZ(FormatLiveExplainEvent.EventType.END);
            explainServiceLogic.LJIIZILJ(formatLiveExplainEvent);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.FormatLiveDebugMessageUI$onViewCreated$5", "com_bytedance_android_format_live_rips_interaction_nocleanscreen_FormatLiveDebugMessageUI$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        int i = openLiveVideoTalkFragmentNew.scene;
        if (i != 8) {
            if (i == 12) {
                openLiveVideoTalkFragmentNew.uiLayout = 2;
            }
        } else {
            openLiveVideoTalkFragmentNew.uiLayout = 7;
        }
        openLiveVideoTalkFragmentNew.setLayoutChecked(openLiveVideoTalkFragmentNew.uiLayout);
        InterfaceC1882570yyq interfaceC1882570yyq = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).callback;
        String simpleName = null;
        if (interfaceC1882570yyq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            interfaceC1882570yyq = null;
        }
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew2 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        interfaceC1882570yyq.LIZ(openLiveVideoTalkFragmentNew2.scene, openLiveVideoTalkFragmentNew2.uiLayout, openLiveVideoTalkFragmentNew2.autoOpen);
        ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("seat_fit");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$onViewCreated$5", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragmentNew$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        int i = openLiveVideoTalkFragmentNew.scene;
        if (i != 8) {
            if (i == 12) {
                openLiveVideoTalkFragmentNew.uiLayout = 5;
            }
        } else {
            openLiveVideoTalkFragmentNew.uiLayout = 1;
        }
        openLiveVideoTalkFragmentNew.setLayoutChecked(openLiveVideoTalkFragmentNew.uiLayout);
        InterfaceC1882570yyq interfaceC1882570yyq = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).callback;
        String simpleName = null;
        if (interfaceC1882570yyq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            interfaceC1882570yyq = null;
        }
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew2 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        interfaceC1882570yyq.LIZ(openLiveVideoTalkFragmentNew2.scene, openLiveVideoTalkFragmentNew2.uiLayout, openLiveVideoTalkFragmentNew2.autoOpen);
        ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("seat_fit");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$onViewCreated$6", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragmentNew$onViewCreated$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        int i;
        LivePromotionListViewModel livePromotionListViewModelLLJJL = ((LivePromotionListGroupPresenter) aCListenerS74S0100000_37.l0).LLJJL();
        if (livePromotionListViewModelLLJJL.il1().LJIJ == 0) {
            i = 4;
        } else {
            i = livePromotionListViewModelLLJJL.il1().LJIJ;
        }
        C0E4G<C2344691GjY> c0e4g = livePromotionListViewModelLLJJL.f6851t;
        String simpleName = null;
        if (c0e4g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listing");
            c0e4g = null;
        }
        c0e4g.LIZIZ.invoke(Integer.valueOf(i));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.pre.LivePromotionListGroupPresenter$initViews$1$1", "com_bytedance_android_livesdk_livecommerce_promotionlist_presenter_LivePromotionListGroupPresenter$initViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        AdXPlayerNetErrorView adXPlayerNetErrorView = (AdXPlayerNetErrorView) aCListenerS74S0100000_37.l0;
        String simpleName = null;
        if (adXPlayerNetErrorView.b) {
            if (NetworkUtils.isNetworkAvailable(adXPlayerNetErrorView.getContext())) {
                C1881240ywh.LIZ.onReceiveXPlayerEvent(new PlayerEvent(286261255, null));
            } else {
                C12EX.LJIIJ(R.string.__res_0x7f11b9b3, ((AdXPlayerNetErrorView) aCListenerS74S0100000_37.l0).getContext());
            }
        } else if (NetworkUtils.isNetworkAvailable(adXPlayerNetErrorView.getContext())) {
            C1881240ywh.LIZ.onReceiveXPlayerEvent(new PlayerEvent(286261252, null));
        } else {
            C12EX.LJIIJ(R.string.__res_0x7f11b9b3, ((AdXPlayerNetErrorView) aCListenerS74S0100000_37.l0).getContext());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerNetErrorView$bind$2", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerNetErrorView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        PoiBundle poiBundle;
        PoiUgcCommentHeaderView poiUgcCommentHeaderView = (PoiUgcCommentHeaderView) aCListenerS74S0100000_37.l0;
        if (!poiUgcCommentHeaderView.L && (poiBundle = poiUgcCommentHeaderView.z) != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            PoiUgcCommentHeaderView.LJJJLIIL((PoiUgcCommentHeaderView) aCListenerS74S0100000_37.l0, null, null, null, null, "click_head_bar", 15);
            ((PoiUgcCommentHeaderView) aCListenerS74S0100000_37.l0).LJJJLL("click_poi_comment_module", "click_head_bar");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiUgcCommentHeaderView$handleCommentHeader$2", "com_ss_android_ugc_aweme_newdetail_component_PoiUgcCommentHeaderView$handleCommentHeader$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String str;
        String scoreValue;
        HashMap<String, String> map;
        aCListenerS74S0100000_37.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1899260zPl c1899260zPl = (C1899260zPl) aCListenerS74S0100000_37.l0;
            if (c1899260zPl.h) {
                c1899260zPl.LJFF("arrow");
            }
            ((C1899260zPl) aCListenerS74S0100000_37.l0).LJ("rule");
            C1899260zPl c1899260zPl2 = (C1899260zPl) aCListenerS74S0100000_37.l0;
            c1899260zPl2.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            PoiBundle poiBundle = c1899260zPl2.b;
            if (poiBundle != null) {
                str = poiBundle.poiId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str);
            ScoreModule scoreModule = c1899260zPl2.f;
            if (scoreModule != null) {
                scoreValue = scoreModule.getScoreValue();
            } else {
                scoreValue = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_score", scoreValue);
            PoiBundle poiBundle2 = c1899260zPl2.b;
            if (poiBundle2 != null) {
                map = poiBundle2.ugcMobParams;
            } else {
                map = null;
            }
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("click_poi_score_module_rule", mapBuilder);
            ((C1899260zPl) aCListenerS74S0100000_37.l0).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.PoiUgcScoreView$bindRightImg$1$1", "com_ss_android_ugc_aweme_poi_ugc_ui_PoiUgcScoreView$bindRightImg$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        aCListenerS74S0100000_37.getClass();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        FormatLiveExplainServiceLogic explainServiceLogic = ((FormatLiveDebugMessageUI) aCListenerS74S0100000_37.l0).getExplainServiceLogic();
        if (explainServiceLogic != null) {
            FormatLiveExplainEvent formatLiveExplainEvent = new FormatLiveExplainEvent();
            formatLiveExplainEvent.LIZ(strValueOf);
            formatLiveExplainEvent.LIZIZ(FormatLiveExplainEvent.EventType.START);
            formatLiveExplainEvent.LIZIZ = "(哈哈哈，模拟模拟)";
            formatLiveExplainEvent.LIZLLL = true;
            formatLiveExplainEvent.LIZJ = false;
            explainServiceLogic.LJIIZILJ(formatLiveExplainEvent);
        }
        FormatLiveExplainServiceLogic explainServiceLogic2 = ((FormatLiveDebugMessageUI) aCListenerS74S0100000_37.l0).getExplainServiceLogic();
        if (explainServiceLogic2 != null) {
            FormatLiveExplainEvent formatLiveExplainEvent2 = new FormatLiveExplainEvent();
            formatLiveExplainEvent2.LIZ(strValueOf);
            formatLiveExplainEvent2.LIZIZ(FormatLiveExplainEvent.EventType.START);
            formatLiveExplainEvent2.LIZIZ = "测试字幕测试字幕测试字幕测试字幕测试";
            formatLiveExplainEvent2.LIZJ = false;
            explainServiceLogic2.LJIIZILJ(formatLiveExplainEvent2);
        }
        FormatLiveExplainServiceLogic explainServiceLogic3 = ((FormatLiveDebugMessageUI) aCListenerS74S0100000_37.l0).getExplainServiceLogic();
        if (explainServiceLogic3 != null) {
            FormatLiveExplainEvent formatLiveExplainEvent3 = new FormatLiveExplainEvent();
            formatLiveExplainEvent3.LIZ(strValueOf);
            formatLiveExplainEvent3.LIZIZ(FormatLiveExplainEvent.EventType.START);
            formatLiveExplainEvent3.LIZIZ = "(模拟模拟)";
            formatLiveExplainEvent3.LIZLLL = true;
            formatLiveExplainEvent3.LIZJ = false;
            explainServiceLogic3.LJIIZILJ(formatLiveExplainEvent3);
        }
        FormatLiveExplainServiceLogic explainServiceLogic4 = ((FormatLiveDebugMessageUI) aCListenerS74S0100000_37.l0).getExplainServiceLogic();
        if (explainServiceLogic4 != null) {
            FormatLiveExplainEvent formatLiveExplainEvent4 = new FormatLiveExplainEvent();
            formatLiveExplainEvent4.LIZ(strValueOf);
            formatLiveExplainEvent4.LIZIZ(FormatLiveExplainEvent.EventType.START);
            formatLiveExplainEvent4.LIZIZ = "测试字幕测试字幕测试字幕测试字幕测试";
            formatLiveExplainEvent4.LIZLLL = false;
            formatLiveExplainEvent4.LIZJ = false;
            explainServiceLogic4.LJIIZILJ(formatLiveExplainEvent4);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.FormatLiveDebugMessageUI$onViewCreated$4", "com_bytedance_android_format_live_rips_interaction_nocleanscreen_FormatLiveDebugMessageUI$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        String simpleName = null;
        if (openLiveVideoTalkFragmentNew.scene != 8) {
            ImageView guestLinkModeIv = openLiveVideoTalkFragmentNew.getGuestLinkModeIv();
            if (guestLinkModeIv != null) {
                guestLinkModeIv.setBackgroundResource(R.drawable.__res_0x7f08728b);
            }
            ImageView talkRoomModeIv = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).getTalkRoomModeIv();
            if (talkRoomModeIv != null) {
                talkRoomModeIv.setBackground(null);
            }
            ImageView guestLinkModeIv2 = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).getGuestLinkModeIv();
            int i = 1;
            if (guestLinkModeIv2 != null) {
                guestLinkModeIv2.setSelected(true);
            }
            ImageView talkRoomModeIv2 = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).getTalkRoomModeIv();
            if (talkRoomModeIv2 != null) {
                talkRoomModeIv2.setSelected(false);
            }
            OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew2 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
            openLiveVideoTalkFragmentNew2.scene = 8;
            if (openLiveVideoTalkFragmentNew2.uiLayout == 2) {
                i = 7;
            }
            openLiveVideoTalkFragmentNew2.uiLayout = i;
            openLiveVideoTalkFragmentNew2.updateLayoutTextInfo();
            OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew3 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
            openLiveVideoTalkFragmentNew3.setLayoutChecked(openLiveVideoTalkFragmentNew3.uiLayout);
            InterfaceC1882570yyq interfaceC1882570yyq = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).callback;
            if (interfaceC1882570yyq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                interfaceC1882570yyq = null;
            }
            OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew4 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
            interfaceC1882570yyq.LIZ(openLiveVideoTalkFragmentNew4.scene, openLiveVideoTalkFragmentNew4.uiLayout, openLiveVideoTalkFragmentNew4.autoOpen);
            ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("layout");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$onViewCreated$2", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragmentNew$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        int i;
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        String simpleName = null;
        if (openLiveVideoTalkFragmentNew.scene != 12) {
            ImageView guestLinkModeIv = openLiveVideoTalkFragmentNew.getGuestLinkModeIv();
            if (guestLinkModeIv != null) {
                guestLinkModeIv.setBackground(null);
            }
            ImageView talkRoomModeIv = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).getTalkRoomModeIv();
            if (talkRoomModeIv != null) {
                talkRoomModeIv.setBackgroundResource(R.drawable.__res_0x7f08728b);
            }
            ImageView guestLinkModeIv2 = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).getGuestLinkModeIv();
            if (guestLinkModeIv2 != null) {
                guestLinkModeIv2.setSelected(false);
            }
            ImageView talkRoomModeIv2 = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).getTalkRoomModeIv();
            if (talkRoomModeIv2 != null) {
                talkRoomModeIv2.setSelected(true);
            }
            OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew2 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
            openLiveVideoTalkFragmentNew2.scene = 12;
            if (openLiveVideoTalkFragmentNew2.uiLayout == 1) {
                i = 5;
            } else {
                i = 2;
            }
            openLiveVideoTalkFragmentNew2.uiLayout = i;
            openLiveVideoTalkFragmentNew2.updateLayoutTextInfo();
            OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew3 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
            openLiveVideoTalkFragmentNew3.setLayoutChecked(openLiveVideoTalkFragmentNew3.uiLayout);
            InterfaceC1882570yyq interfaceC1882570yyq = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).callback;
            if (interfaceC1882570yyq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                interfaceC1882570yyq = null;
            }
            OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew4 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
            interfaceC1882570yyq.LIZ(openLiveVideoTalkFragmentNew4.scene, openLiveVideoTalkFragmentNew4.uiLayout, openLiveVideoTalkFragmentNew4.autoOpen);
            ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("layout");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$onViewCreated$3", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragmentNew$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        openLiveVideoTalkFragmentNew.uiLayout = 102;
        openLiveVideoTalkFragmentNew.setLayoutChecked(102);
        InterfaceC1882570yyq interfaceC1882570yyq = ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).callback;
        String simpleName = null;
        if (interfaceC1882570yyq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            interfaceC1882570yyq = null;
        }
        OpenLiveVideoTalkFragmentNew openLiveVideoTalkFragmentNew2 = (OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0;
        interfaceC1882570yyq.LIZ(openLiveVideoTalkFragmentNew2.scene, openLiveVideoTalkFragmentNew2.uiLayout, openLiveVideoTalkFragmentNew2.autoOpen);
        ((OpenLiveVideoTalkFragmentNew) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("seat_fit");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragmentNew$onViewCreated$4", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragmentNew$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        EnterpriseCustomInformationInputView enterpriseCustomInformationInputView;
        C1748680vUt content;
        Module moduleLIZ;
        String secSender;
        String string;
        String str;
        Long lValueOf;
        InterfaceC1028630clW enterpriseMessageCardAction = ((EnterpriseCustomInformationInputView) aCListenerS74S0100000_37.l0).getEnterpriseMessageCardAction();
        if (enterpriseMessageCardAction != null) {
            enterpriseMessageCardAction.LIZIZ();
        }
        InterfaceC1028630clW enterpriseMessageCardAction2 = ((EnterpriseCustomInformationInputView) aCListenerS74S0100000_37.l0).getEnterpriseMessageCardAction();
        if (enterpriseMessageCardAction2 != null) {
            enterpriseMessageCardAction2.LIZ(new HashMap<>());
        }
        String jumpUrl = ((EnterpriseCustomInformationInputView) aCListenerS74S0100000_37.l0).getJumpUrl();
        String simpleName = null;
        if (jumpUrl != null && (content = (enterpriseCustomInformationInputView = (EnterpriseCustomInformationInputView) aCListenerS74S0100000_37.l0).getContent()) != null && (moduleLIZ = content.LIZ("container_detail")) != null) {
            try {
                String json = GsonUtil.toJson(moduleLIZ);
                List<String> list = C028L.LIZ;
                Pair[] pairArr = new Pair[5];
                Message message = enterpriseCustomInformationInputView.getMessage();
                if (message != null) {
                    secSender = message.getSecSender();
                } else {
                    secSender = null;
                }
                pairArr[0] = TuplesKt.to("sec_from_uid", secSender);
                Message message2 = enterpriseCustomInformationInputView.getMessage();
                if (message2 != null) {
                    string = Long.valueOf(message2.getConversationShortId()).toString();
                } else {
                    string = null;
                }
                pairArr[1] = TuplesKt.to("conv_short_id", string);
                C1748680vUt content2 = enterpriseCustomInformationInputView.getContent();
                if (content2 != null) {
                    str = content2.LIZ;
                } else {
                    str = null;
                }
                pairArr[2] = TuplesKt.to("card_id", str);
                Message message3 = enterpriseCustomInformationInputView.getMessage();
                if (message3 != null) {
                    lValueOf = Long.valueOf(message3.getMsgId());
                } else {
                    lValueOf = null;
                }
                pairArr[3] = TuplesKt.to("message_id", String.valueOf(lValueOf));
                pairArr[4] = TuplesKt.to("module", json);
                SmartRouter.buildRoute(enterpriseCustomInformationInputView.getContext(), C028L.LIZ(jumpUrl, MapsKt__MapsKt.mapOf(pairArr), null, 12)).open();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.custominfoinput.EnterpriseCustomInformationInputView$resetToOriginState$2", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_custominfoinput_EnterpriseCustomInformationInputView$resetToOriginState$2__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.mes2.v.cus4.custominfoinput.EnterpriseCustomInformationInputView$resetToOriginState$2", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_custominfoinput_EnterpriseCustomInformationInputView$resetToOriginState$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$15(Y.ACListenerS74S0100000_37 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS74S0100000_37.LIZ$15(Y.ACListenerS74S0100000_37, android.view.View):void");
    }

    public static void LIZ$16(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        String simpleName;
        Set<Integer> selectedList;
        List listFilterNotNull;
        InterfaceC1028630clW enterpriseMessageCardAction = ((EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0).getEnterpriseMessageCardAction();
        if (enterpriseMessageCardAction != null) {
            enterpriseMessageCardAction.LIZ(new HashMap<>());
        }
        ((EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0).L1();
        ((EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0).I1();
        Button button = ((EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0).getButton();
        if (button != null) {
            button.setVisibility(8);
        }
        Message message = ((EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0).getMessage();
        if (message != null) {
            message.addLocalExt("temp_saved_button", "true");
        }
        IMProxy.get().getMessageService().LJIIJ(((EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0).getMessage());
        EnterpriseServiceRatingView enterpriseServiceRatingView = (EnterpriseServiceRatingView) aCListenerS74S0100000_37.l0;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("level_comment", String.valueOf(enterpriseServiceRatingView.r)));
        TagFlowLayout<String> tagFlowLayout = enterpriseServiceRatingView.getTagFlowLayout();
        if (tagFlowLayout != null && (selectedList = tagFlowLayout.getSelectedList()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(selectedList)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(mapMutableMapOf.put(((ArrayList) enterpriseServiceRatingView.f9716t).get(((Number) it.next()).intValue()), ProfileManager.VERSION));
            }
        }
        enterpriseServiceRatingView.H1("btn_submit", mapMutableMapOf, new ALambdaS893S0100000_9(enterpriseServiceRatingView, 159), false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ser8.EnterpriseServiceRatingView$initButton$1", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_servicerating_EnterpriseServiceRatingView$initButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$4(Y.ACListenerS74S0100000_37 r10, android.view.View r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS74S0100000_37.LIZ$4(Y.ACListenerS74S0100000_37, android.view.View):void");
    }

    public static void LIZ$5(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        int i;
        String simpleName = null;
        if (((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getScene() != 8) {
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.ntl).setBackgroundResource(R.drawable.__res_0x7f08728b);
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.mx9).setBackground(null);
            boolean z = true;
            ((ImageView) ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.ntl)).setSelected(true);
            ((ImageView) ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.mx9)).setSelected(false);
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).setScene(8);
            OpenLiveVideoTalkFragment openLiveVideoTalkFragment = (OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0;
            if (openLiveVideoTalkFragment.getUiLayout() == 2) {
                i = 7;
            } else {
                i = 1;
            }
            openLiveVideoTalkFragment.setUiLayout(i);
            Switch r2 = (Switch) ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.zos);
            OpenLiveVideoTalkFragment openLiveVideoTalkFragment2 = (OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0;
            boolean z2 = openLiveVideoTalkFragment2.isTest1;
            int uiLayout = openLiveVideoTalkFragment2.getUiLayout();
            if (!z2 ? uiLayout != 7 : uiLayout != 1) {
                z = false;
            }
            r2.setChecked(z);
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getCallback().LIZ(((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getScene(), ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getUiLayout(), ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getAutoOpen());
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("layout");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragment$onViewCreated$2", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS74S0100000_37 aCListenerS74S0100000_37, View view) {
        int i;
        String simpleName = null;
        if (((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getScene() != 12) {
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.ntl).setBackground(null);
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.mx9).setBackgroundResource(R.drawable.__res_0x7f08728b);
            boolean z = true;
            ((ImageView) ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.mx9)).setSelected(true);
            ((ImageView) ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.ntl)).setSelected(false);
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).setScene(12);
            OpenLiveVideoTalkFragment openLiveVideoTalkFragment = (OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0;
            if (openLiveVideoTalkFragment.getUiLayout() == 7) {
                i = 2;
            } else {
                i = 5;
            }
            openLiveVideoTalkFragment.setUiLayout(i);
            Switch r2 = (Switch) ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0)._$_findCachedViewById(R.id.zos);
            OpenLiveVideoTalkFragment openLiveVideoTalkFragment2 = (OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0;
            boolean z2 = openLiveVideoTalkFragment2.isTest1;
            int uiLayout = openLiveVideoTalkFragment2.getUiLayout();
            if (!z2 ? uiLayout != 2 : uiLayout != 5) {
                z = false;
            }
            r2.setChecked(z);
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getCallback().LIZ(((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getScene(), ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getUiLayout(), ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).getAutoOpen());
            ((OpenLiveVideoTalkFragment) aCListenerS74S0100000_37.l0).sendLogLayoutSwitch("layout");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS74S0100000_37.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.di.fra.OpenLiveVideoTalkFragment$onViewCreated$3", "com_bytedance_android_live_liveinteract_interact_audience_dialog_fragment_OpenLiveVideoTalkFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
