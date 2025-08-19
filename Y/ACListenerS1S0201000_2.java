package Y;

import X.AbstractC1079100e4v;
import X.AbstractC1707310uQA;
import X.C05GK;
import X.C05PL;
import X.C05PM;
import X.C05VN;
import X.C05YM;
import X.C0CVW;
import X.C0U9G;
import X.C0XNL;
import X.C0YK7;
import X.C0YK8;
import X.C0YKA;
import X.C0YKB;
import X.C1002310c54;
import X.C1003050c6G;
import X.C1074550dxa;
import X.C1203530hJc;
import X.C1263404qD;
import X.C1263904qI;
import X.C1276104sG;
import X.C1290904ue;
import X.C13323053e;
import X.C13428057f;
import X.C13429057g;
import X.C1352205Av;
import X.C1370705Hy;
import X.C1373505Ja;
import X.C1386305Ny;
import X.C1386405Nz;
import X.C1433005cT;
import X.C144S;
import X.C1498005mx;
import X.C1726060uuP;
import X.C1866710yZG;
import X.C19465910z0;
import X.C19466010z1;
import X.C19UQ;
import X.C19UW;
import X.C20605615dL;
import X.C20781216Dn;
import X.C20781416Dp;
import X.C20781516Dq;
import X.C21379518es;
import X.C21379918ew;
import X.C218000lz;
import X.C2187001Abn;
import X.C2242951Cjq;
import X.C2243081Ck3;
import X.C297860BfB;
import X.C3192015n;
import X.C572400MQh;
import X.C772210UAu;
import X.C826470WNm;
import X.InterfaceC1256204p3;
import X.InterfaceC1272404rf;
import X.InterfaceC1297504vi;
import X.InterfaceC1370605Hx;
import X.InterfaceC1818706xa;
import X.InterfaceC21589019Uf;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.LiveDialog;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog.ReplayDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentStatsLayout;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.PanelItemStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchWord;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view.CommonSubscribeSubcategoryChannelView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiState;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionArticleUIModel;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.payment.adapter.FeedPaymentCardTagAdapter;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateTagStruct;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity;
import com.ss.android.ugc.aweme.poi.ugc.UgcListPopupHelper;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcPopupSimplifyInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.second_page.NewUserSecondPageAdapter;
import com.ss.android.ugc.aweme.share.commentpanel.OutSideModel;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.SuggestOneWord;
import defpackage.d2;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ACListenerS1S0201000_2 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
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
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$0(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$1(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$10(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$11(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$12(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$13(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$14(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$15(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$16(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$17(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$18(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$19(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$2(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$20(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$21(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$22(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$23(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$24(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$25(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$26(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$27(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$27(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$28(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$28(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$29(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$29(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$3(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$30(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$30(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$31(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$31(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$32(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$32(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$33(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$33(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$34(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$34(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$35(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$35(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$36(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$36(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$37(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$37(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$38(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$38(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$39(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$39(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$4(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$40(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$40(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$41(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$41(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$42(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$42(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$43(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$43(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$44(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$44(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$45(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$45(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$46(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$46(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$47(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$47(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$48(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$48(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$49(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$49(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$5(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$50(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$50(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$51(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$51(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$52(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$52(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$53(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$53(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$54(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$54(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$55(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$55(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$56(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$56(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$6(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$7(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$8(aCListenerS1S0201000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS1S0201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0201000_2.class.getName());
            LIZ$9(aCListenerS1S0201000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        DialogInterface.OnClickListener onClickListener = ((C826470WNm) aCListenerS1S0201000_2.l0).LIZIZ;
        if (onClickListener != null) {
            onClickListener.onClick((LiveDialog) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.LiveDialog$3", "com_bytedance_android_gamecp_common_ui_LiveDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        DialogInterface.OnClickListener onClickListener = ((C1276104sG) aCListenerS1S0201000_2.l0).LIZIZ;
        if (onClickListener != null) {
            onClickListener.onClick((ReplayDialog) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ba.v.di.ReplayDialog$setButton$1", "com_bytedance_android_livesdk_chatroom_vs_base_base_view_dialog_ReplayDialog$setButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            C21379918ew.LIZJ(aCListenerS1S0201000_2.i2, ((C21379518es) aCListenerS1S0201000_2.l0).LJIILJJIL(), "return");
            ((RedPacketDetailPanel) aCListenerS1S0201000_2.l1).LIZJ.closePanel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.pa.RedPacketDetailPanel$initListener$1", "com_ss_android_ugc_aweme_base_redpacket_panel_RedPacketDetailPanel$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        InterfaceC1297504vi interfaceC1297504vi = (InterfaceC1297504vi) aCListenerS1S0201000_2.l0;
        if (interfaceC1297504vi != null) {
            interfaceC1297504vi.LIZ((AbstractC1079100e4v) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.ada.CommentMediaAdapter$ViewHolder$1", "com_ss_android_ugc_aweme_commerce_sdk_commentlist_adapter_CommentMediaAdapter$ViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$15(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C1290904ue) aCListenerS1S0201000_2.l0).b.invoke(((List) aCListenerS1S0201000_2.l1).get(aCListenerS1S0201000_2.i2), Integer.valueOf(aCListenerS1S0201000_2.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.gra3.SearchAdLoopBannerAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_commercialize_graphics_SearchAdLoopBannerAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C0YKB) aCListenerS1S0201000_2.l0).L2((SearchAggregateCommodity) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchAlbumCommodityDoubleViewHolder$setOnClickListener$2", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchAlbumCommodityDoubleViewHolder$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C0YKB) aCListenerS1S0201000_2.l0).L2((SearchAggregateCommodity) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchAlbumCommodityDoubleViewHolder$setOnClickListener$3", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchAlbumCommodityDoubleViewHolder$setOnClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C0YK7 c0yk7 = (C0YK7) aCListenerS1S0201000_2.l0;
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) aCListenerS1S0201000_2.l1;
        int i = aCListenerS1S0201000_2.i2;
        int i2 = C0YK7.V0;
        c0yk7.Z2("", i, searchAggregateCommodity);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchProductOnlyDoubleViewHolder$setOnClickListener$2", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchProductOnlyDoubleViewHolder$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C0YKA) aCListenerS1S0201000_2.l0).L2((SearchAggregateCommodity) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchAlbumCommoditySingleViewHolder$setOnClickListener$2", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchAlbumCommoditySingleViewHolder$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        IImageModel iImageModel = (IImageModel) aCListenerS1S0201000_2.l0;
        if (iImageModel != null) {
            C1263904qI c1263904qI = (C1263904qI) aCListenerS1S0201000_2.l1;
            int i = aCListenerS1S0201000_2.i2;
            Function2<? super Integer, ? super IImageModel, Unit> function2 = c1263904qI.b;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), iImageModel);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.imagepreview.PreviewItemAdapter$onBindViewHolder$1", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_PreviewItemAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C0YKA) aCListenerS1S0201000_2.l0).L2((SearchAggregateCommodity) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchAlbumCommoditySingleViewHolder$setOnClickListener$3", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchAlbumCommoditySingleViewHolder$setOnClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C0YK8 c0yk8 = (C0YK8) aCListenerS1S0201000_2.l0;
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) aCListenerS1S0201000_2.l1;
        int i = aCListenerS1S0201000_2.i2;
        int i2 = C0YK8.Z;
        c0yk8.Z2("", i, searchAggregateCommodity);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchProductOnlySingleViewHolder$setOnClickListener$2", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchProductOnlySingleViewHolder$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((RecommendListener) aCListenerS1S0201000_2.l0).LJIIJJI((SearchWord) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.HangingWordsContainerLayout$bindData$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_recommend_HangingWordsContainerLayout$bindData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C05GK c05gk = (C05GK) aCListenerS1S0201000_2.l0;
        if (c05gk != null) {
            c05gk.LIZ(aCListenerS1S0201000_2.i2, (C19UQ) aCListenerS1S0201000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterDetailViewHolder$bind$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterDetailViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C05GK c05gk = (C05GK) aCListenerS1S0201000_2.l0;
        if (c05gk != null) {
            c05gk.LIZ(aCListenerS1S0201000_2.i2, (C19UQ) aCListenerS1S0201000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterViewHolder$bind$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$26(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        PopupWindow popupWindow = (PopupWindow) ((Ref.ObjectRef) aCListenerS1S0201000_2.l0).element;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popupWindow);
        }
        ((Function1) aCListenerS1S0201000_2.l1).invoke(Integer.valueOf(aCListenerS1S0201000_2.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ut.LongPressPanelUtils$showPlaySpeedPopover$menuLayout$1$1$1", "com_ss_android_ugc_aweme_feed_long_press_panel_utils_LongPressPanelUtils$showPlaySpeedPopover$menuLayout$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        if (aCListenerS1S0201000_2.i2 > 0) {
            C19466010z1 c19466010z1 = (C19466010z1) aCListenerS1S0201000_2.l0;
            Intrinsics.checkNotNull(view);
            c19466010z1.D2(view, (User) aCListenerS1S0201000_2.l1, true, true);
        } else {
            C19466010z1 c19466010z12 = (C19466010z1) aCListenerS1S0201000_2.l0;
            Intrinsics.checkNotNull(view);
            c19466010z12.r2(view, (User) aCListenerS1S0201000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rec19.unr1.UnreadRecentUpdateAdapter$UnreadRecentUpdateViewHolder$onBindUser$1", "com_ss_android_ugc_aweme_following_recent_unread_UnreadRecentUpdateAdapter$UnreadRecentUpdateViewHolder$onBindUser$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        Function1 function1;
        DuxRadio duxRadioD1 = ((CommonSubscribeSubcategoryChannelView) aCListenerS1S0201000_2.l0).D1(aCListenerS1S0201000_2.i2);
        if (duxRadioD1 != null && duxRadioD1.isEnabled() && (function1 = (Function1) aCListenerS1S0201000_2.l1) != null) {
            function1.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.v.CommonSubscribeSubcategoryChannelView$initChannelViews$onClickListener$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_view_CommonSubscribeSubcategoryChannelView$initChannelViews$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        DialogInterface.OnClickListener onClickListener = ((C297860BfB) aCListenerS1S0201000_2.l0).LIZIZ;
        if (onClickListener != null) {
            onClickListener.onClick((com.bytedance.android.livesdk.widget.LiveDialog) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.LiveDialog$3", "com_bytedance_android_livesdk_widget_LiveDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        SubscriptionCardUIModel subscriptionCardUIModel = (SubscriptionCardUIModel) aCListenerS1S0201000_2.l0;
        int i = aCListenerS1S0201000_2.i2;
        if (subscriptionCardUIModel != null) {
            C1866710yZG.LJFF("enterprise_head_click", C1498005mx.LIZ(subscriptionCardUIModel, i));
        }
        Function1 function1 = (Function1) aCListenerS1S0201000_2.l1;
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionCardViewHolder$bindData$2", "com_ss_android_ugc_aweme_im_sdk_module_subscription_SubscriptionCardViewHolder$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        SubscriptionCardUIModel subscriptionCardUIModel = (SubscriptionCardUIModel) aCListenerS1S0201000_2.l0;
        int i = aCListenerS1S0201000_2.i2;
        if (subscriptionCardUIModel != null) {
            C1866710yZG.LJFF("enterprise_name_click", C1498005mx.LIZ(subscriptionCardUIModel, i));
        }
        Function1 function1 = (Function1) aCListenerS1S0201000_2.l1;
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionCardViewHolder$bindData$3", "com_ss_android_ugc_aweme_im_sdk_module_subscription_SubscriptionCardViewHolder$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C13323053e) aCListenerS1S0201000_2.l0).a.invoke((SubscriptionCardUIModel) aCListenerS1S0201000_2.l1, Integer.valueOf(aCListenerS1S0201000_2.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionCardViewHolder$bindTopBar$2", "com_ss_android_ugc_aweme_im_sdk_module_subscription_SubscriptionCardViewHolder$bindTopBar$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((IMContact) aCListenerS1S0201000_2.l0).setType(22);
        Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = ((RelationMemberViewHolder) aCListenerS1S0201000_2.l1).b;
        if (function3 != null) {
            Integer numValueOf = Integer.valueOf(aCListenerS1S0201000_2.i2);
            Intrinsics.checkNotNull(view);
            function3.invoke(3, numValueOf, view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.RelationMemberViewHolder$showExpandRecommendFans$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_RelationMemberViewHolder$showExpandRecommendFans$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((FeedPaymentCardTagAdapter) aCListenerS1S0201000_2.l0).d.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2), Integer.valueOf(((C1352205Av) aCListenerS1S0201000_2.l1).LIZ));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.ada.FeedPaymentCardTagAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_payment_adapter_FeedPaymentCardTagAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        Function2<StatTagItem, Integer, Unit> onItemClickListener = ((CommentStatsLayout) aCListenerS1S0201000_2.l0).getOnItemClickListener();
        if (onItemClickListener != null) {
            onItemClickListener.invoke((StatTagItem) aCListenerS1S0201000_2.l1, Integer.valueOf(aCListenerS1S0201000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentStatsLayout$bindStatsViews$1$1$1", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentStatsLayout$bindStatsViews$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C20781216Dn) aCListenerS1S0201000_2.l0).h2("pic", (Aweme) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        Function1<Integer, Unit> function1 = ((C20781216Dn) aCListenerS1S0201000_2.l0).f;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dou.ui.PoiTradeDouAwemeListViewHolderV2$bindData$1$2", "com_ss_android_ugc_aweme_poi_dou_ui_PoiTradeDouAwemeListViewHolderV2$bindData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((PoiAlbumTagLayout) aCListenerS1S0201000_2.l0).LIZJ(aCListenerS1S0201000_2.i2, (Function1) aCListenerS1S0201000_2.l1);
        PoiAlbumHorizontalTag poiAlbumHorizontalTag = ((PoiAlbumTagLayout) aCListenerS1S0201000_2.l0).e;
        if (poiAlbumHorizontalTag != null) {
            poiAlbumHorizontalTag.setSelectedPos(aCListenerS1S0201000_2.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumTagLayout$setData$1$1", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumTagLayout$setData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        final C20605615dL c20605615dL = (C20605615dL) aCListenerS1S0201000_2.l0;
        final int i = aCListenerS1S0201000_2.i2;
        final UgcListPopupHelper ugcListPopupHelper = (UgcListPopupHelper) aCListenerS1S0201000_2.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15dP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<T> list = c20605615dL.mItems;
                Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                Iterator it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((UgcPopupSimplifyInfo) it.next()).isSelected()) {
                        if (i2 != -1) {
                            ((UgcPopupSimplifyInfo) c20605615dL.mItems.get(i2)).setSelected(false);
                            notifyItemChanged(i2);
                        }
                    } else {
                        i2++;
                    }
                }
                ((UgcPopupSimplifyInfo) c20605615dL.mItems.get(i)).setSelected(true);
                notifyItemChanged(i);
                PopupWindow popupWindow = ugcListPopupHelper.LJ;
                if (popupWindow != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                }
                UgcPopupSimplifyInfo ugcPopupSimplifyInfo = (UgcPopupSimplifyInfo) c20605615dL.mItems.get(i);
                DitoUgcRateListActivity ditoUgcRateListActivity = ugcListPopupHelper.LIZ;
                if (ditoUgcRateListActivity != null) {
                    String id = ugcPopupSimplifyInfo.getId();
                    String name = ugcPopupSimplifyInfo.getName();
                    String poiScore = ugcPopupSimplifyInfo.getPoiScore();
                    if (!Intrinsics.areEqual(ditoUgcRateListActivity.h, id)) {
                        ditoUgcRateListActivity.h = id;
                        DmtTextView dmtTextView = ditoUgcRateListActivity.i;
                        if (dmtTextView != null) {
                            dmtTextView.setText(name);
                        }
                        C167V c167v = ditoUgcRateListActivity.j;
                        if (c167v != null) {
                            String str = ditoUgcRateListActivity.n;
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            c167v.h = str;
                        }
                        C167V c167v2 = ditoUgcRateListActivity.j;
                        if (c167v2 != null) {
                            c167v2.LJJ(id);
                        }
                    }
                    ditoUgcRateListActivity.Y3("click_specific_poi", poiScore);
                }
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.UgcListPopupHelper$1$onBindBasicViewHolder$1", "com_ss_android_ugc_aweme_poi_ugc_UgcListPopupHelper$1$onBindBasicViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C1386405Nz) aCListenerS1S0201000_2.l0).c.setChecked(true);
        C1386305Ny c1386305Ny = (C1386305Ny) aCListenerS1S0201000_2.l1;
        c1386305Ny.b.setValue(c1386305Ny.a.get(aCListenerS1S0201000_2.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileEditNicknameAdapter$ViewHolder$bindData$1", "com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameAdapter$ViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        Function2<Integer, d2, Unit> function2 = ((C1203530hJc) aCListenerS1S0201000_2.l0).b;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2), (d2) aCListenerS1S0201000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.BottomAgentAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_BottomAgentAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((NewUserSecondPageAdapter) aCListenerS1S0201000_2.l0).d.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2), (C0CVW) aCListenerS1S0201000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sec7.NewUserSecondPageAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_second_page_NewUserSecondPageAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C1433005cT c1433005cT;
        Function1<? super OutSideModel, Unit> function1;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0201000_2.l0) && (function1 = (c1433005cT = (C1433005cT) aCListenerS1S0201000_2.l1).b) != null) {
            OutSideModel outSideModel = c1433005cT.a.get(aCListenerS1S0201000_2.i2);
            Intrinsics.checkNotNullExpressionValue(outSideModel, "get(...)");
            function1.invoke(outSideModel);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.ada.CopiedLinkToThirdAppAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_share_socialpanel_adapter_CopiedLinkToThirdAppAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C05PM) aCListenerS1S0201000_2.l0).LLLLL(aCListenerS1S0201000_2.i2);
        ((C05PL) aCListenerS1S0201000_2.l1).b.setChecked(((C05PM) aCListenerS1S0201000_2.l0).LLLLJI(aCListenerS1S0201000_2.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.mor.sha.MultiImageAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_teen_commonfeed_more_share_MultiImageAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C05PM) aCListenerS1S0201000_2.l0).LLLLL(aCListenerS1S0201000_2.i2);
        ((C05PL) aCListenerS1S0201000_2.l1).b.setChecked(((C05PM) aCListenerS1S0201000_2.l0).LLLLJI(aCListenerS1S0201000_2.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.mor.sha.MultiImageAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_teen_commonfeed_more_share_MultiImageAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C05YM) aCListenerS1S0201000_2.l0).LJIJJ(((CoverNewTemplateListAdapter) aCListenerS1S0201000_2.l1).b, aCListenerS1S0201000_2.i2 - 1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tem.CoverNewTemplateListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_cover_template_CoverNewTemplateListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C772210UAu) aCListenerS1S0201000_2.l0).a.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2), (C0U9G) aCListenerS1S0201000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima1.ui.InfiniTemplateListAdapter$onBindViewHolder$4", "com_ss_android_ugc_aweme_tools_infini_imagetemplate_ui_InfiniTemplateListAdapter$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((Dialog) aCListenerS1S0201000_2.l0).dismiss();
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS1S0201000_2.l1;
        if (onClickListener != null) {
            onClickListener.onClick((Dialog) aCListenerS1S0201000_2.l0, aCListenerS1S0201000_2.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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

    public static void LIZ$56(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        Function2 function2 = (Function2) aCListenerS1S0201000_2.l0;
        if (function2 != null) {
            function2.invoke((C1003050c6G) aCListenerS1S0201000_2.l1, Integer.valueOf(aCListenerS1S0201000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.tabmenu.vh.NearbyTabPopupMenuBtnItemVH$bind$1", "com_ss_android_ugc_aweme_bizmodule_common_tabmenu_vh_NearbyTabPopupMenuBtnItemVH$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((InterfaceC1272404rf) aCListenerS1S0201000_2.l0).LIZ((C2187001Abn) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.ProfileNaviStarterAvatarListAdapter$ViewHolder$initViewHolder$2", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviStarterAvatarListAdapter$ViewHolder$initViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((InterfaceC1256204p3) aCListenerS1S0201000_2.l0).onItemClick((PanelItemStruct) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.pa.LifeMallTopToolsPanelItemView$bind$3", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_panel_LifeMallTopToolsPanelItemView$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C1074550dxa) aCListenerS1S0201000_2.l0).LLLLIL((SuggestOneWord) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.photodetail.indesc.RelatedSearchBarPresenter$RelatedSearchAdapter$processedOnBindViewHolder$1", "com_ss_android_ugc_aweme_base_module_photodetail_indesc_RelatedSearchBarPresenter$RelatedSearchAdapter$processedOnBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C1074550dxa) aCListenerS1S0201000_2.l0).LLLLIL((SuggestOneWord) aCListenerS1S0201000_2.l1, aCListenerS1S0201000_2.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.photodetail.indesc.RelatedSearchBarPresenter$RelatedSearchAdapter$processedOnBindViewHolder$2", "com_ss_android_ugc_aweme_base_module_photodetail_indesc_RelatedSearchBarPresenter$RelatedSearchAdapter$processedOnBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            C21379918ew.LIZJ(aCListenerS1S0201000_2.i2, ((C21379518es) aCListenerS1S0201000_2.l0).LJIILJJIL(), "profit");
            SmartRouter.buildRoute(((RedPacketDetailPanel) aCListenerS1S0201000_2.l1).LIZ, ((C21379518es) aCListenerS1S0201000_2.l0).LJIIIZ()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.pa.RedPacketDetailPanel$initListener$2", "com_ss_android_ugc_aweme_base_redpacket_panel_RedPacketDetailPanel$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        String aid;
        aCListenerS1S0201000_2.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        C144S c144s = (C144S) aCListenerS1S0201000_2.l0;
        if (jUptimeMillis - c144s.d >= 1500) {
            c144s.d = SystemClock.uptimeMillis();
            Function2<Integer, String, Unit> function2 = ((C144S) aCListenerS1S0201000_2.l0).b.get(aCListenerS1S0201000_2.i2).LJI;
            if (function2 != null) {
                Integer numValueOf = Integer.valueOf(aCListenerS1S0201000_2.i2);
                Aweme aweme = ((C144S) aCListenerS1S0201000_2.l0).b.get(aCListenerS1S0201000_2.i2).LIZLLL;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                function2.invoke(numValueOf, aid);
            }
            ((ECVideoBoxForGiftList) aCListenerS1S0201000_2.l1).enterDetail(MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", ((C144S) aCListenerS1S0201000_2.l0).b.get(aCListenerS1S0201000_2.i2).LIZIZ)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.EcomGiftListAdapter$onBindViewHolder$1$2", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomgiftlist_EcomGiftListAdapter$onBindViewHolder$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        Function2<Integer, String, Unit> function2 = ((C144S) aCListenerS1S0201000_2.l0).b.get(aCListenerS1S0201000_2.i2).LJI;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2), "");
        }
        IExternalMiscService miscService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService();
        Context context = ((RecyclerView.ViewHolder) aCListenerS1S0201000_2.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        miscService.LJIIL(context);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.EcomGiftListAdapter$onBindViewHolder$4", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomgiftlist_EcomGiftListAdapter$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) throws Resources.NotFoundException {
        ActivityResultCaller activityResultCaller;
        InterfaceC21589019Uf interfaceC21589019Uf;
        ActivityResultCaller activityResultCaller2;
        InterfaceC21589019Uf interfaceC21589019Uf2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0201000_2.l0)) {
            ChapterRecommendListDialogFragment chapterRecommendListDialogFragment = (ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1;
            chapterRecommendListDialogFragment.currentSelectedIndex = aCListenerS1S0201000_2.i2;
            LinearLayout linearLayout = chapterRecommendListDialogFragment.llChapterTabs;
            Intrinsics.checkNotNull(linearLayout);
            int childCount = linearLayout.getChildCount();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= childCount) {
                    break;
                }
                LinearLayout linearLayout2 = ((ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1).llChapterTabs;
                Intrinsics.checkNotNull(linearLayout2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i);
                if (i != ((ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1).currentSelectedIndex) {
                    z = false;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(z);
                C19UW c19uw = ((ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1).vpAdapter;
                if (c19uw != null) {
                    activityResultCaller2 = (Fragment) c19uw.c.get(Integer.valueOf(i));
                } else {
                    activityResultCaller2 = null;
                }
                if ((activityResultCaller2 instanceof InterfaceC21589019Uf) && (interfaceC21589019Uf2 = (InterfaceC21589019Uf) activityResultCaller2) != null) {
                    interfaceC21589019Uf2.setNestedScrollingEnabled(false);
                }
                i++;
            }
            ViewPager viewPager = ((ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1).vpContent;
            if (viewPager != null) {
                viewPager.setCurrentItem(aCListenerS1S0201000_2.i2, false);
            }
            C19UW c19uw2 = ((ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1).vpAdapter;
            if (c19uw2 != null) {
                activityResultCaller = (Fragment) c19uw2.c.get(Integer.valueOf(aCListenerS1S0201000_2.i2));
            } else {
                activityResultCaller = null;
            }
            if ((activityResultCaller instanceof InterfaceC21589019Uf) && (interfaceC21589019Uf = (InterfaceC21589019Uf) activityResultCaller) != null) {
                interfaceC21589019Uf.setNestedScrollingEnabled(true);
            }
            ViewPager viewPager2 = ((ChapterRecommendListDialogFragment) aCListenerS1S0201000_2.l1).vpContent;
            if (viewPager2 != null) {
                viewPager2.requestLayout();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterRecommendListDialogFragment$initChapterTab$lambda$11$lambda$10$lambda$9$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterRecommendListDialogFragment$initChapterTab$lambda$11$lambda$10$lambda$9$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        if (!C3192015n.LIZ) {
            if (aCListenerS1S0201000_2.i2 <= 0 && C218000lz.LIZ) {
                C19465910z0 c19465910z0 = (C19465910z0) aCListenerS1S0201000_2.l0;
                Intrinsics.checkNotNull(view);
                c19465910z0.r2(view, (User) aCListenerS1S0201000_2.l1);
            } else {
                C19465910z0 c19465910z02 = (C19465910z0) aCListenerS1S0201000_2.l0;
                Intrinsics.checkNotNull(view);
                c19465910z02.D2(view, (User) aCListenerS1S0201000_2.l1, false, C218000lz.LIZ);
            }
        } else {
            C19465910z0 c19465910z03 = (C19465910z0) aCListenerS1S0201000_2.l0;
            Intrinsics.checkNotNull(view);
            c19465910z03.r2(view, (User) aCListenerS1S0201000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rec19.RecentUpdateAdapter$RecentUpdateViewHolder$onBindUser$1", "com_ss_android_ugc_aweme_following_recent_RecentUpdateAdapter$RecentUpdateViewHolder$onBindUser$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$30(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Function1<AbstractC1707310uQA, Unit> click = ((GeneralReplyEmojiState) aCListenerS1S0201000_2.l0).getClick();
            if (click != 0) {
                click.invoke(((List) aCListenerS1S0201000_2.l1).get(aCListenerS1S0201000_2.i2));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gif3.replyemoji.GeneralReplyEmojiCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_gif_replyemoji_GeneralReplyEmojiCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        ((C05VN) aCListenerS1S0201000_2.l0).b.invoke((C572400MQh) aCListenerS1S0201000_2.l1);
        C05VN c05vn = (C05VN) aCListenerS1S0201000_2.l0;
        int i = c05vn.c;
        int i2 = aCListenerS1S0201000_2.i2;
        c05vn.c = i2;
        c05vn.notifyItemChanged(i2);
        ((C05VN) aCListenerS1S0201000_2.l0).notifyItemChanged(i);
        C05VN c05vn2 = (C05VN) aCListenerS1S0201000_2.l0;
        c05vn2.notifyItemChanged(c05vn2.c);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.con.pag.mul11.fi.PickerFilterUI$FilterAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_im_picker_rips_container_page_multi_filter_PickerFilterUI$FilterAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        String jumpUrl = ((SubscriptionArticleUIModel) aCListenerS1S0201000_2.l0).getJumpUrl();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click for jump:");
        sb.append(jumpUrl);
        sb.append(' ');
        IMLog.i("SubscriptionMessage", StringBuilderCache.release(sb));
        SubscriptionCardUIModel subscriptionCardUIModel = (SubscriptionCardUIModel) aCListenerS1S0201000_2.l1;
        int i = aCListenerS1S0201000_2.i2;
        if (subscriptionCardUIModel != null) {
            C1866710yZG.LJFF("box_message_card_click", C1498005mx.LIZIZ(subscriptionCardUIModel, i));
        }
        C1726060uuP.LIZIZ(jumpUrl, "subscription_bind_data");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionCardViewHolder$bindData$1", "com_ss_android_ugc_aweme_im_sdk_module_subscription_SubscriptionCardViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C20781516Dq c20781516Dq = (C20781516Dq) aCListenerS1S0201000_2.l0;
        Aweme aweme = (Aweme) aCListenerS1S0201000_2.l1;
        int i = aCListenerS1S0201000_2.i2;
        c20781516Dq.getClass();
        C1002310c54.LIZJ("inner_store_card_click", c20781516Dq.i2("pic", aweme, i));
        Function1<Integer, Unit> function1 = ((C20781516Dq) aCListenerS1S0201000_2.l0).g;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dou.ui.PoiTradeDouAwemeListAdapter$PoiTradeDouAwemeListViewHolder$bindData$1$3", "com_ss_android_ugc_aweme_poi_dou_ui_PoiTradeDouAwemeListAdapter$PoiTradeDouAwemeListViewHolder$bindData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C20781416Dp c20781416Dp = (C20781416Dp) aCListenerS1S0201000_2.l0;
        Aweme aweme = (Aweme) aCListenerS1S0201000_2.l1;
        int i = aCListenerS1S0201000_2.i2;
        c20781416Dp.getClass();
        C1002310c54.LIZJ("inner_store_card_click", c20781416Dp.i2("pic", aweme, i));
        Function1<Integer, Unit> function1 = ((C20781416Dp) aCListenerS1S0201000_2.l0).f;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS1S0201000_2.i2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dou.ui.PoiTradeDouAwemeListViewHolderV1$bindData$1$3", "com_ss_android_ugc_aweme_poi_dou_ui_PoiTradeDouAwemeListViewHolderV1$bindData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        PoiTagRateTagStruct poiTagRateTagStruct;
        ((CheckedTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS1S0201000_2.l0, R.id.yui)).toggle();
        Map<View, PoiTagRateTagStruct> map = ((C13428057f) aCListenerS1S0201000_2.l1).LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS1S0201000_2.l0, R.id.yui);
        String simpleName = null;
        if (((CheckedTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS1S0201000_2.l0, R.id.yui)).isChecked()) {
            poiTagRateTagStruct = ((C13428057f) aCListenerS1S0201000_2.l1).LIZJ.get(aCListenerS1S0201000_2.i2);
        } else {
            poiTagRateTagStruct = null;
        }
        map.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, poiTagRateTagStruct);
        Function0<Unit> function0 = ((C13428057f) aCListenerS1S0201000_2.l1).LJ;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.com4.CommentTagAutoWarpAdapter$getItemView$1$1", "com_ss_android_ugc_aweme_poi_ui_comment_CommentTagAutoWarpAdapter$getItemView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        PoiTagRateTagStruct poiTagRateTagStruct;
        ((CheckedTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS1S0201000_2.l0, R.id.yui)).toggle();
        Map<View, PoiTagRateTagStruct> map = ((C13429057g) aCListenerS1S0201000_2.l1).LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS1S0201000_2.l0, R.id.yui);
        String simpleName = null;
        if (((CheckedTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS1S0201000_2.l0, R.id.yui)).isChecked()) {
            poiTagRateTagStruct = ((C13429057g) aCListenerS1S0201000_2.l1).LJFF.get(aCListenerS1S0201000_2.i2);
        } else {
            poiTagRateTagStruct = null;
        }
        map.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, poiTagRateTagStruct);
        Function0<Unit> function0 = ((C13429057g) aCListenerS1S0201000_2.l1).LJ;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.com4.CommentTagAutoWarpWithFixedItemViewAdapter$getItemView$1$1", "com_ss_android_ugc_aweme_poi_ui_comment_CommentTagAutoWarpWithFixedItemViewAdapter$getItemView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        C1370705Hy c1370705Hy = (C1370705Hy) aCListenerS1S0201000_2.l0;
        if (c1370705Hy.a != aCListenerS1S0201000_2.i2) {
            InterfaceC1370605Hx interfaceC1370605Hx = c1370705Hy.c;
            if (interfaceC1370605Hx != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) aCListenerS1S0201000_2.l1;
                Intrinsics.checkNotNull(simpleDraweeView);
                interfaceC1370605Hx.LIZ(simpleDraweeView, aCListenerS1S0201000_2.i2);
            }
            C1370705Hy c1370705Hy2 = (C1370705Hy) aCListenerS1S0201000_2.l0;
            int i = c1370705Hy2.a;
            c1370705Hy2.a = aCListenerS1S0201000_2.i2;
            c1370705Hy2.notifyItemChanged(i);
            C1370705Hy c1370705Hy3 = (C1370705Hy) aCListenerS1S0201000_2.l0;
            c1370705Hy3.notifyItemChanged(c1370705Hy3.a);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vec1.w.ima23.ImageCoverSeekContainer$ImageCoverAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_widget_images_ImageCoverSeekContainer$ImageCoverAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        InterfaceC1818706xa interfaceC1818706xa = ((C1263404qD) ((List) aCListenerS1S0201000_2.l0).get(aCListenerS1S0201000_2.i2)).LIZJ;
        if (interfaceC1818706xa != null) {
            interfaceC1818706xa.LIZ((CommonAlertDialog) aCListenerS1S0201000_2.l1);
        }
        if (((C1263404qD) ((List) aCListenerS1S0201000_2.l0).get(aCListenerS1S0201000_2.i2)).LIZ) {
            ((CommonAlertDialog) aCListenerS1S0201000_2.l1).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.uic.modaldialog.CommonAlertDialog$addVerticalActionView$1", "com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog$addVerticalActionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS1S0201000_2 aCListenerS1S0201000_2, View view) {
        String simpleName;
        aCListenerS1S0201000_2.getClass();
        IMLog.LIZIZ("LightInteractionHelper", "click send btn");
        ((C2242951Cjq) aCListenerS1S0201000_2.l1).LJIILL(aCListenerS1S0201000_2.i2, (C2243081Ck3) aCListenerS1S0201000_2.l0, true);
        DuxBasicPanel duxBasicPanel = ((C2242951Cjq) aCListenerS1S0201000_2.l1).LJJ;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismissAllowingStateLoss();
        }
        ((C2242951Cjq) aCListenerS1S0201000_2.l1).LJIIL("notify_heart_thanks_popup_click", "send");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.lig17.LightInteractionHelper$3", "com_ss_android_ugc_aweme_socialnotice_view_lightinteractive_LightInteractionHelper$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0201000_2(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
