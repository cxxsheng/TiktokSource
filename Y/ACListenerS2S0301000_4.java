package Y;

import X.C08P0;
import X.C08P1;
import X.C08P2;
import X.C08Q5;
import X.C08QO;
import X.C08QP;
import X.C08RF;
import X.C08RG;
import X.C08UD;
import X.C096F;
import X.C0U51;
import X.C0WPO;
import X.C0XNL;
import X.C1002310c54;
import X.C1010630cIU;
import X.C1015280cPz;
import X.C1042810d8O;
import X.C1055870dTS;
import X.C1359880lNn;
import X.C1373505Ja;
import X.C1462500o3J;
import X.C166M;
import X.C16I3;
import X.C1909230zfq;
import X.C1AUP;
import X.C1HDR;
import X.C20743815zd;
import X.C207643167a;
import X.C20779316Cu;
import X.C20781216Dn;
import X.C20781416Dp;
import X.C2220208g9;
import X.C2220408gB;
import X.C2221008gH;
import X.C423560GcR;
import X.C423680Gcd;
import X.InterfaceC1462830o3q;
import X.InterfaceC1507250pDU;
import X.InterfaceC1615750s2U;
import X.InterfaceC2159108Re;
import X.InterfaceC2221108gI;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.gamecp.business.comment.CommentImageSummaryAdapter;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiBackendType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard.MultiPoiDetailViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECInnerProductCardViewHolder;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuUI;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewHistoryTextAdapter;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewTextTemplateAdapter;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextTemplateAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ACListenerS2S0301000_4 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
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
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$0(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$1(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$10(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$10(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$11(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$11(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$12(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$12(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$13(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$13(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$14(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$14(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$15(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$15(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$16(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$16(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$17(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$17(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$18(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$18(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$19(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$19(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$2(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$20(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$20(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$21(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$21(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$22(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$22(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$23(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$23(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$24(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$24(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$25(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$25(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$26(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$26(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$27(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$27(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$28(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$28(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$29(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$29(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$3(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$30(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$30(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$31(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$31(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$32(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$32(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$4(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$5(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$5(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$6(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$6(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$7(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$7(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$8(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$8(aCListenerS2S0301000_4, view);
        }
    }

    public static final void onClick$9(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS2S0301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0301000_4.class.getName());
            LIZ$9(aCListenerS2S0301000_4, view);
        }
    }

    public static void LIZ$10(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws Throwable {
        String simpleName;
        aCListenerS2S0301000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            InputMenuManagerNew inputMenuManagerNew = (InputMenuManagerNew) aCListenerS2S0301000_4.l0;
            ItemInputMenu itemInputMenu = (ItemInputMenu) aCListenerS2S0301000_4.l1;
            ServiceComponentSingleConf serviceComponentSingleConf = (ServiceComponentSingleConf) aCListenerS2S0301000_4.l2;
            inputMenuManagerNew.LIZ(itemInputMenu, serviceComponentSingleConf, serviceComponentSingleConf.LJFF(), "first", aCListenerS2S0301000_4.i3, -1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.men.InputMenuManagerNew$addMenuListNew$1$1", "com_ss_android_ugc_aweme_im_sdk_chat_menu_InputMenuManagerNew$addMenuListNew$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            C08UD c08ud = ((C1AUP) aCListenerS2S0301000_4.l1).a;
            Intrinsics.checkNotNull(aCListenerS2S0301000_4.l2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel");
            c08ud.LIZ(aCListenerS2S0301000_4.i3, (ComposeUserModel) aCListenerS2S0301000_4.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.CloneXComposeAdapter$onRealBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXComposeAdapter$onRealBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        InterfaceC2159108Re interfaceC2159108Re;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0) && (interfaceC2159108Re = ((C16I3) aCListenerS2S0301000_4.l1).k) != null) {
            interfaceC2159108Re.TH((MediaInfo) aCListenerS2S0301000_4.l2, aCListenerS2S0301000_4.i3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.int27.al.gal.PreviewPagerAdapter$PhotoVH$bind$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_interest_album_gallery_PreviewPagerAdapter$PhotoVH$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLILLIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$10$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$10$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLJIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$10$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$10$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLJIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$10$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$10$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLILLIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$14$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$14$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLILLIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$18$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$18$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLJIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$18$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$18$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLJIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$18$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$18$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0301000_4.l0)) {
            ((C423560GcR) aCListenerS2S0301000_4.l1).LLLLLILLIL(aCListenerS2S0301000_4.i3, ((C423680Gcd) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$22$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$22$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS2S0301000_4.l0;
        String simpleName = null;
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZ((View) aCListenerS2S0301000_4.l1, (C1462500o3J) aCListenerS2S0301000_4.l2, aCListenerS2S0301000_4.i3, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.OpenFeatureListItemViewHolderKt$bindIconViewHolder$3", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_OpenFeatureListItemViewHolderKt$bindIconViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        InterfaceC1462830o3q interfaceC1462830o3q = (InterfaceC1462830o3q) aCListenerS2S0301000_4.l0;
        String simpleName = null;
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZ((View) aCListenerS2S0301000_4.l1, (C1462500o3J) aCListenerS2S0301000_4.l2, aCListenerS2S0301000_4.i3, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.OpenFeatureTabListItemViewHolder$bindIconViewHolder$3", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_viewholder_OpenFeatureTabListItemViewHolder$bindIconViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        ECInnerProductCardViewHolder eCInnerProductCardViewHolder = (ECInnerProductCardViewHolder) aCListenerS2S0301000_4.l0;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCListenerS2S0301000_4.l1;
        String str = ((Aweme) aCListenerS2S0301000_4.l2).recommendInfo;
        if (str == null) {
            str = "";
        }
        eCInnerProductCardViewHolder.LJIIIZ(promotionProductStruct, str, aCListenerS2S0301000_4.i3, "product");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vie11.ECInnerProductCardViewHolder$bindProductCard$1$1", "com_ss_android_ugc_aweme_commerce_sdk_feed_viewholderdecorator_ECInnerProductCardViewHolder$bindProductCard$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        ECInnerProductCardViewHolder eCInnerProductCardViewHolder = (ECInnerProductCardViewHolder) aCListenerS2S0301000_4.l0;
        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aCListenerS2S0301000_4.l1;
        String str = ((Aweme) aCListenerS2S0301000_4.l2).recommendInfo;
        if (str == null) {
            str = "";
        }
        eCInnerProductCardViewHolder.LJIIIZ(promotionProductStruct, str, aCListenerS2S0301000_4.i3, "button");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vie11.ECInnerProductCardViewHolder$bindProductCard$1$2", "com_ss_android_ugc_aweme_commerce_sdk_feed_viewholderdecorator_ECInnerProductCardViewHolder$bindProductCard$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws Throwable {
        String simpleName;
        aCListenerS2S0301000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            InputMenuUI inputMenuUI = (InputMenuUI) aCListenerS2S0301000_4.l0;
            ItemInputMenu itemInputMenu = (ItemInputMenu) aCListenerS2S0301000_4.l1;
            ServiceComponentSingleConf serviceComponentSingleConf = (ServiceComponentSingleConf) aCListenerS2S0301000_4.l2;
            inputMenuUI.clickMenuItem(itemInputMenu, serviceComponentSingleConf, serviceComponentSingleConf.LJFF(), "first", aCListenerS2S0301000_4.i3, -1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.men.InputMenuUI$addMenuListNew$1$1", "com_ss_android_ugc_aweme_im_business_chat_feature_menu_InputMenuUI$addMenuListNew$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        String strRelease;
        C1055870dTS c1055870dTS = (C1055870dTS) aCListenerS2S0301000_4.l0;
        List<String> list = c1055870dTS.d;
        if (list != null) {
            BaseEmoji baseEmoji = (BaseEmoji) aCListenerS2S0301000_4.l1;
            C1042810d8O c1042810d8O = (C1042810d8O) aCListenerS2S0301000_4.l2;
            int i = aCListenerS2S0301000_4.i3;
            if (c1055870dTS.a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(baseEmoji.getText());
                int i2 = C1042810d8O.g;
                String text = baseEmoji.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                Resources resources = c1042810d8O.itemView.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                sb.append(C08RG.LIZ(resources, text));
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(baseEmoji.getText());
                sb2.append(baseEmoji.getText());
                sb2.append(baseEmoji.getText());
                strRelease = StringBuilderCache.release(sb2);
            }
            C08RF c08rf = c1055870dTS.e;
            if (c08rf != null) {
                c08rf.LIZ(i, strRelease, list, true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS2S0301000_4.toString());
                sb3.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.con2.qui1.QuickEmojiCommentAdapter$onBindViewHolder$2$1", "com_ss_android_ugc_aweme_comment_keyboard_controller_quickcomment_QuickEmojiCommentAdapter$onBindViewHolder$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        Function1<? super Integer, ? extends C1HDR> function1 = ((CommentImageSummaryAdapter) aCListenerS2S0301000_4.l0).e;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS2S0301000_4.i3));
        }
        ImageView imageView = ((C0WPO) aCListenerS2S0301000_4.l1).b;
        if (imageView != null && imageView.getVisibility() == 0) {
            Function1 function12 = (Function1) aCListenerS2S0301000_4.l2;
            final C0WPO c0wpo = (C0WPO) aCListenerS2S0301000_4.l1;
            function12.invoke(new InterfaceC1615750s2U() { // from class: X.08T9
                @Override // X.InterfaceC1615750s2U
                public final void onLoadStarted() {
                }

                @Override // X.InterfaceC1615750s2U
                public final void onLoadFailed() {
                    ImageView imageView2 = c0wpo.b;
                    if (imageView2 != null) {
                        UtilityKotlinExtentionsKt.LJIIJ(imageView2);
                    }
                }

                @Override // X.InterfaceC1615750s2U
                public final void onLoadSuccess() {
                    ImageView imageView2 = c0wpo.b;
                    if (imageView2 != null) {
                        UtilityKotlinExtentionsKt.LJIIIIZZ(imageView2);
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentImageSummaryAdapter$onBindViewHolder$2", "com_bytedance_android_gamecp_business_comment_CommentImageSummaryAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        ((C20779316Cu) aCListenerS2S0301000_4.l0).h2((Aweme) aCListenerS2S0301000_4.l1, ((PoiRankFeedPoiStruct) aCListenerS2S0301000_4.l2).getPoiInfo(), null, aCListenerS2S0301000_4.i3, "pic");
        Function1<Integer, Unit> function1 = ((C20779316Cu) aCListenerS2S0301000_4.l0).h;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS2S0301000_4.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.con4.ra.ui.inn1.PoiTradeDouRankListViewHolder$bindData$1$11", "com_ss_android_ugc_aweme_poi_content_rank_ui_inner_PoiTradeDouRankListViewHolder$bindData$1$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        boolean z;
        String str;
        String simpleName;
        int i = ((C20779316Cu) aCListenerS2S0301000_4.l0).g.get(aCListenerS2S0301000_4.i3);
        C20779316Cu c20779316Cu = (C20779316Cu) aCListenerS2S0301000_4.l0;
        Aweme aweme = (Aweme) aCListenerS2S0301000_4.l1;
        SimplePoiInfoStruct poiInfo = ((PoiRankFeedPoiStruct) aCListenerS2S0301000_4.l2).getPoiInfo();
        int i2 = aCListenerS2S0301000_4.i3;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        c20779316Cu.getClass();
        if (z) {
            str = "same_leaderboard_poi_extend";
        } else {
            str = "same_leaderboard_poi_extend_more";
        }
        C1002310c54.LIZJ(str, c20779316Cu.j2(aweme, poiInfo, null, i2, null, null));
        ((C20779316Cu) aCListenerS2S0301000_4.l0).g.put(aCListenerS2S0301000_4.i3, i + 3);
        Function1<Integer, Unit> function1 = ((C20779316Cu) aCListenerS2S0301000_4.l0).j;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS2S0301000_4.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.con4.ra.ui.inn1.PoiTradeDouRankListViewHolder$bindData$1$8", "com_ss_android_ugc_aweme_poi_content_rank_ui_inner_PoiTradeDouRankListViewHolder$bindData$1$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws JSONException {
        ((C20779316Cu) aCListenerS2S0301000_4.l0).h2(null, (SimplePoiInfoStruct) aCListenerS2S0301000_4.l1, (PoiStruct) aCListenerS2S0301000_4.l2, aCListenerS2S0301000_4.i3, "poi");
        String simpleName = null;
        PoiBundle poiBundleLJII = PoiMobUtils.LJII(null, (SimplePoiInfoStruct) aCListenerS2S0301000_4.l1, (PoiStruct) aCListenerS2S0301000_4.l2, null);
        poiBundleLJII.modalViewUrl = null;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20779316Cu) aCListenerS2S0301000_4.l0).itemView.getContext(), "//poi/detail");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJII);
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.con4.ra.ui.inn1.PoiTradeDouRankListViewHolder$generateOtherRankPoi$4", "com_ss_android_ugc_aweme_poi_content_rank_ui_inner_PoiTradeDouRankListViewHolder$generateOtherRankPoi$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        C20781416Dp c20781416Dp = (C20781416Dp) aCListenerS2S0301000_4.l0;
        Aweme aweme = (Aweme) aCListenerS2S0301000_4.l1;
        int i = aCListenerS2S0301000_4.i3;
        c20781416Dp.getClass();
        C1002310c54.LIZJ("inner_store_card_click", c20781416Dp.i2("poi", aweme, i));
        Aweme aweme2 = (Aweme) aCListenerS2S0301000_4.l2;
        PoiStruct poiStruct = aweme2.getPoiStruct();
        C20781416Dp c20781416Dp2 = (C20781416Dp) aCListenerS2S0301000_4.l0;
        PoiBundle poiBundleLJI = PoiMobUtils.LJI(aweme2, poiStruct, c20781416Dp2.b, c20781416Dp2.d);
        String simpleName = null;
        poiBundleLJI.modalViewUrl = null;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20781416Dp) aCListenerS2S0301000_4.l0).itemView.getContext(), "//poi/detail");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
        Function0<Unit> function0 = ((C20781416Dp) aCListenerS2S0301000_4.l0).g;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dou.ui.PoiTradeDouAwemeListViewHolderV1$bindData$1$2", "com_ss_android_ugc_aweme_poi_dou_ui_PoiTradeDouAwemeListViewHolderV1$bindData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        ((C20781216Dn) aCListenerS2S0301000_4.l0).h2("poi", (Aweme) aCListenerS2S0301000_4.l1, aCListenerS2S0301000_4.i3);
        Aweme aweme = (Aweme) aCListenerS2S0301000_4.l2;
        PoiStruct poiStruct = aweme.getPoiStruct();
        C20781216Dn c20781216Dn = (C20781216Dn) aCListenerS2S0301000_4.l0;
        PoiBundle poiBundleLJI = PoiMobUtils.LJI(aweme, poiStruct, c20781216Dn.b, c20781216Dn.d);
        String simpleName = null;
        poiBundleLJI.modalViewUrl = null;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20781216Dn) aCListenerS2S0301000_4.l0).itemView.getContext(), "//poi/detail");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
        Function0<Unit> function0 = ((C20781216Dn) aCListenerS2S0301000_4.l0).g;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dou.ui.PoiTradeDouAwemeListViewHolderV2$bindData$1$1", "com_ss_android_ugc_aweme_poi_dou_ui_PoiTradeDouAwemeListViewHolderV2$bindData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        ((C20781216Dn) aCListenerS2S0301000_4.l0).h2("pro", (Aweme) aCListenerS2S0301000_4.l1, aCListenerS2S0301000_4.i3);
        Aweme aweme = (Aweme) aCListenerS2S0301000_4.l2;
        PoiStruct poiStruct = aweme.getPoiStruct();
        C20781216Dn c20781216Dn = (C20781216Dn) aCListenerS2S0301000_4.l0;
        PoiBundle poiBundleLJI = PoiMobUtils.LJI(aweme, poiStruct, c20781216Dn.b, c20781216Dn.d);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20781216Dn) aCListenerS2S0301000_4.l0).itemView.getContext(), "//poi/detail");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
        Function0<Unit> function0 = ((C20781216Dn) aCListenerS2S0301000_4.l0).g;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dou.ui.PoiTradeDouAwemeListViewHolderV2$bindData$1$3", "com_ss_android_ugc_aweme_poi_dou_ui_PoiTradeDouAwemeListViewHolderV2$bindData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (((C2221008gH) aCListenerS2S0301000_4.l0).b.getVisibility() == 8) {
            ((C2221008gH) aCListenerS2S0301000_4.l0).b.setVisibility(0);
        }
        ((InterfaceC2221108gI) aCListenerS2S0301000_4.l1).LJIJJ(((C0U51) aCListenerS2S0301000_4.l2).c, aCListenerS2S0301000_4.i3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tem.NewTemplateListAdapter$bindNormalHolder$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_template_NewTemplateListAdapter$bindNormalHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        View view2;
        aCListenerS2S0301000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            View view3 = ((C1359880lNn) ((RecyclerView.ViewHolder) aCListenerS2S0301000_4.l0)).c;
            if (view3 != null && view3.getVisibility() == 8 && (view2 = ((C1359880lNn) ((RecyclerView.ViewHolder) aCListenerS2S0301000_4.l0)).c) != null) {
                view2.setVisibility(0);
            }
            NewHistoryTextAdapter newHistoryTextAdapter = (NewHistoryTextAdapter) aCListenerS2S0301000_4.l1;
            newHistoryTextAdapter.c.LIZ(newHistoryTextAdapter.a, aCListenerS2S0301000_4.i3 - 1, ((C2220408gB) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.NewHistoryTextAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_NewHistoryTextAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        View view2;
        aCListenerS2S0301000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            View view3 = ((C1359880lNn) ((RecyclerView.ViewHolder) aCListenerS2S0301000_4.l0)).c;
            if (view3 != null && view3.getVisibility() == 8 && (view2 = ((C1359880lNn) ((RecyclerView.ViewHolder) aCListenerS2S0301000_4.l0)).c) != null) {
                view2.setVisibility(0);
            }
            ((NewTextTemplateAdapter) aCListenerS2S0301000_4.l1).b.LIZIZ(aCListenerS2S0301000_4.i3 - 1, ((C2220208g9) aCListenerS2S0301000_4.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.NewTextTemplateAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_NewTextTemplateAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        if (((C08QP) ((RecyclerView.ViewHolder) aCListenerS2S0301000_4.l0)).b.getVisibility() == 8) {
            ((C08QP) ((RecyclerView.ViewHolder) aCListenerS2S0301000_4.l0)).b.setVisibility(0);
        }
        C08QO c08qo = ((CoverTextTemplateAdapter) aCListenerS2S0301000_4.l1).b;
        if (c08qo != null) {
            c08qo.LIZ(aCListenerS2S0301000_4.i3 - 1, (Effect) aCListenerS2S0301000_4.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tex.CoverTextTemplateAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_cover_text_CoverTextTemplateAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws JSONException {
        String simpleName;
        if (((NearbyLifeCardStruct) aCListenerS2S0301000_4.l0) != null) {
            C1010630cIU c1010630cIU = C1010630cIU.LIZ;
            Context context = ((MultiPoiDetailViewHolder) aCListenerS2S0301000_4.l1).LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SimplePoiInfoStruct simplePoiInfoStruct = (SimplePoiInfoStruct) aCListenerS2S0301000_4.l2;
            NearbyLifeCardStruct nearbyLifeCardStruct = (NearbyLifeCardStruct) aCListenerS2S0301000_4.l0;
            c1010630cIU.getClass();
            C1010630cIU.LIZIZ(context, simplePoiInfoStruct, nearbyLifeCardStruct);
        }
        C08Q5 c08q5 = ((MultiPoiDetailViewHolder) aCListenerS2S0301000_4.l1).LIZIZ;
        if (c08q5 != null) {
            c08q5.LLLLLJIL(2, aCListenerS2S0301000_4.i3, (SimplePoiInfoStruct) aCListenerS2S0301000_4.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.mul60.MultiPoiDetailViewHolder$setClickListener$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailViewHolder$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) throws JSONException {
        String simpleName;
        if (((NearbyLifeCardStruct) aCListenerS2S0301000_4.l0) != null) {
            C1010630cIU c1010630cIU = C1010630cIU.LIZ;
            Context context = ((MultiPoiDetailViewHolder) aCListenerS2S0301000_4.l1).LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SimplePoiInfoStruct simplePoiInfoStruct = (SimplePoiInfoStruct) aCListenerS2S0301000_4.l2;
            NearbyLifeCardStruct nearbyLifeCardStruct = (NearbyLifeCardStruct) aCListenerS2S0301000_4.l0;
            c1010630cIU.getClass();
            C1010630cIU.LIZIZ(context, simplePoiInfoStruct, nearbyLifeCardStruct);
        }
        C08Q5 c08q5 = ((MultiPoiDetailViewHolder) aCListenerS2S0301000_4.l1).LIZIZ;
        if (c08q5 != null) {
            c08q5.LLLLLJIL(3, aCListenerS2S0301000_4.i3, (SimplePoiInfoStruct) aCListenerS2S0301000_4.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.mul60.MultiPoiDetailViewHolder$setClickListener$3", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailViewHolder$setClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String simpleName;
        Function3<? super Integer, ? super Long, ? super String, Unit> function3 = ((C08P1) aCListenerS2S0301000_4.l0).b;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(aCListenerS2S0301000_4.i3), Long.valueOf(((C08P2) aCListenerS2S0301000_4.l1).LIZJ), ((C08P2) aCListenerS2S0301000_4.l1).LIZ);
        }
        C08P0 c08p0 = (C08P0) aCListenerS2S0301000_4.l2;
        c08p0.c = aCListenerS2S0301000_4.i3;
        c08p0.notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.ada.FollowingSystemGroupIconAdapter$SystemGroupIconSelectViewHolder$bind$1", "com_ss_android_ugc_aweme_following_group_adapter_FollowingSystemGroupIconAdapter$SystemGroupIconSelectViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String str;
        String str2;
        String str3;
        aCListenerS2S0301000_4.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("poi_id", ((SimplePoiInfoStruct) aCListenerS2S0301000_4.l0).getPoiId());
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", ((SimplePoiInfoStruct) aCListenerS2S0301000_4.l0).getPoiBackendType());
        PoiBundle poiBundle = (PoiBundle) aCListenerS2S0301000_4.l1;
        String simpleName = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
            if (str == null) {
                str = poiBundle.poiId;
            }
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_poi_id", str);
        PoiBundle poiBundle2 = (PoiBundle) aCListenerS2S0301000_4.l1;
        if (poiBundle2 != null) {
            str2 = poiBundle2.backendType;
            if (str2 == null) {
                str2 = poiBundle2.backendType;
            }
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_poi_backend_type", str2);
        PoiBundle poiBundle3 = (PoiBundle) aCListenerS2S0301000_4.l1;
        if (poiBundle3 != null) {
            str3 = poiBundle3.enterId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str3);
        eventMapBuilderNewBuilder.appendParam("order", aCListenerS2S0301000_4.i3 + 1);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("similar_poi_recommend_click", mapBuilder);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C20743815zd) aCListenerS2S0301000_4.l2).getContext(), "//poi/detail");
        C20743815zd c20743815zd = (C20743815zd) aCListenerS2S0301000_4.l2;
        SimplePoiInfoStruct simplePoiInfoStruct = (SimplePoiInfoStruct) aCListenerS2S0301000_4.l0;
        c20743815zd.getClass();
        C207643167a c207643167a = new C207643167a();
        c207643167a.LJII = simplePoiInfoStruct.getPoiId();
        c207643167a.LJIIIIZZ = simplePoiInfoStruct.getPoiBackendType();
        c207643167a.LJIILIIL = "poi_page";
        c207643167a.LJIIZILJ = true;
        PoiBundle poiBundleLJI = c207643167a.LJI();
        Intrinsics.checkNotNullExpressionValue(poiBundleLJI, "setup(...)");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiRecommendDitoItemView$bind$2", "com_ss_android_ugc_aweme_newdetail_component_PoiRecommendDitoItemView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS2S0301000_4 aCListenerS2S0301000_4, View view) {
        String str;
        String str2;
        String str3;
        String code;
        aCListenerS2S0301000_4.getClass();
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("poi_id", ((com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct) aCListenerS2S0301000_4.l0).getPoiId());
        c1909230zfq.LIZJ(((com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct) aCListenerS2S0301000_4.l0).getPoiBackendType(), "poi_backend_type");
        PoiBundle poiBundle = (PoiBundle) aCListenerS2S0301000_4.l1;
        String simpleName = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
            if (str == null) {
                str = poiBundle.poiId;
            }
        } else {
            str = null;
        }
        c1909230zfq.LJ("page_poi_id", str);
        PoiBundle poiBundle2 = (PoiBundle) aCListenerS2S0301000_4.l1;
        if (poiBundle2 != null) {
            str2 = poiBundle2.backendType;
            if (str2 == null) {
                str2 = poiBundle2.backendType;
            }
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("page_poi_backend_type", str2);
        PoiBundle poiBundle3 = (PoiBundle) aCListenerS2S0301000_4.l1;
        if (poiBundle3 != null) {
            str3 = poiBundle3.enterId;
        } else {
            str3 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str3);
        c1909230zfq.LIZ(aCListenerS2S0301000_4.i3 + 1, "order");
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("similar_poi_recommend_click", map);
        InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
        Context context = ((C096F) aCListenerS2S0301000_4.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C166M c166mLJFF = interfaceC1507250pDULJJJJI.LJFF(context, "//poi/detail");
        C096F c096f = (C096F) aCListenerS2S0301000_4.l2;
        com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct simplePoiInfoStruct = (com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct) aCListenerS2S0301000_4.l0;
        c096f.getClass();
        PoiBundle poiBundle4 = new PoiBundle();
        poiBundle4.poiId = simplePoiInfoStruct.getPoiId();
        PoiBackendType poiBackendType = simplePoiInfoStruct.getPoiBackendType();
        if (poiBackendType != null) {
            code = poiBackendType.getCode();
        } else {
            code = null;
        }
        poiBundle4.backendType = code;
        poiBundle4.from = "poi_page";
        poiBundle4.fromRecommendCard = true;
        c166mLJFF.LJ(poiBundle4);
        c166mLJFF.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0301000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiRecommendDitoItemView$bind$2", "com_bytedance_locallife_poi_newdetail_component_PoiRecommendDitoItemView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S0301000_4(int i, Object obj, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
        this.i3 = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS2S0301000_4(int r2, com.ss.android.ugc.aweme.feed.model.Aweme r3, X.C20779316Cu r4, com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            int r6 = 13 - r6
            if (r6 == 0) goto L13
            r0 = r1
            r0.l0 = r4
            r0.i3 = r2
            r0.l1 = r3
            r0.l2 = r5
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.l0 = r4
            r0.l1 = r3
            r0.l2 = r5
            r0.i3 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS2S0301000_4.<init>(int, com.ss.android.ugc.aweme.feed.model.Aweme, X.16Cu, com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct, int):void");
    }
}
