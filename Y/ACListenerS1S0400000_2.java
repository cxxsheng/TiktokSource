package Y;

import X.AnonymousClass0528;
import X.C052Y;
import X.C054E;
import X.C054F;
import X.C054I;
import X.C054J;
import X.C05FF;
import X.C05ME;
import X.C0VSS;
import X.C0XNL;
import X.C1030130cnw;
import X.C1109750esM;
import X.C126C;
import X.C1373505Ja;
import X.C1450505fI;
import X.C1849090y6q;
import X.C1853940yEf;
import X.C1DRD;
import X.C1ETO;
import X.C1ETW;
import X.C2260271DSc;
import X.C430550Gni;
import X.C553070Lfq;
import X.C553100Lft;
import X.C553110Lfu;
import X.C581760Ml1;
import X.C635680Opn;
import X.C675440QUp;
import X.C739390Ssg;
import X.InterfaceC1272504rg;
import X.InterfaceC13467058s;
import X.InterfaceC197516129n;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentDeleteConfirmDialog;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserAdapter;
import com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserViewHolder;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.PageJumper;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.llm.assist.RAKeyWordsListView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketEmojiInfo;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem.NewSystemCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditItemViewHolder;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ACListenerS1S0400000_2 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
        }
    }

    public static final void onClick$0(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$0(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$1(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$10(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$11(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$12(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$13(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$14(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$15(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$16(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$17(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$18(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$19(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$2(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$20(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$21(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$22(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$23(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$24(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$25(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$26(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$27(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$27(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$28(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$28(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$29(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$29(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$3(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$30(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$30(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$31(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$31(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$32(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$32(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$33(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$33(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$4(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$5(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$6(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$7(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$8(aCListenerS1S0400000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS1S0400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0400000_2.class.getName());
            LIZ$9(aCListenerS1S0400000_2, view);
        }
    }

    public static void LIZ$13(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        DuxToast.showText((Context) aCListenerS1S0400000_2.l0, ((ConvertPopupInfo) aCListenerS1S0400000_2.l1).getCancelToast());
        ((DuxBasicPanel) aCListenerS1S0400000_2.l2).dismiss();
        ((FeedConvertFeedbackSheetComponent) aCListenerS1S0400000_2.l3).LJJLIIIJJIZ("otherclick", FreeSpaceBox.TYPE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.bot2.FeedConvertFeedbackSheetComponent$showConfirmDialog$3$1$1", "com_ss_android_ugc_aweme_commercialize_bottomsheet_FeedConvertFeedbackSheetComponent$showConfirmDialog$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            DuxPopover duxPopover = ((FavoritesSubFragmentVideoList) aCListenerS1S0400000_2.l1).B;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            ((Function1) aCListenerS1S0400000_2.l2).invoke((View) aCListenerS1S0400000_2.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$initMenuView$wrapClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_ui_video_sub_FavoritesSubFragmentVideoList$initMenuView$wrapClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        C05FF onKeywordItemClick;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0) && (onKeywordItemClick = ((RAKeyWordsListView) aCListenerS1S0400000_2.l1).getOnKeywordItemClick()) != null) {
            onKeywordItemClick.LIZIZ((C1ETO) aCListenerS1S0400000_2.l2, (C1ETW) aCListenerS1S0400000_2.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.llm.ass36.RAKeyWordsListView$bindKeyWords$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_llm_assist_RAKeyWordsListView$bindKeyWords$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aCListenerS1S0400000_2.l0;
        Intrinsics.checkNotNull(view);
        gamePromoteCommentDetailAdapterV2.LLLLLZ(((GamePromoteCommentDetailViewHolder) aCListenerS1S0400000_2.l1).getAdapterPosition(), view);
        GameDetailTrackV2.LIZJ(false);
        ((CommentDeleteConfirmDialog) aCListenerS1S0400000_2.l2).dismiss();
        ((Dialog) aCListenerS1S0400000_2.l3).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.com4.GamePromoteCommentDetailAdapterV2$showDeleteActionSheet$2$onItemSelected$1", "com_bytedance_android_gamecp_business_gamedetail_view_comment_GamePromoteCommentDetailAdapterV2$showDeleteActionSheet$2$onItemSelected$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            ((NewSystemCellUI) aCListenerS1S0400000_2.l1).onFullClick((Message) aCListenerS1S0400000_2.l2, (SystemContent) aCListenerS1S0400000_2.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.newsystem.NewSystemCellUI$bindFullClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_newsystem_NewSystemCellUI$bindFullClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            ((NewSystemCellUI) aCListenerS1S0400000_2.l1).onFullClick((Message) aCListenerS1S0400000_2.l2, (SystemContent) aCListenerS1S0400000_2.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.newsystem.NewSystemCellUI$bindFullClickListener$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_newsystem_NewSystemCellUI$bindFullClickListener$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            ((C581760Ml1) aCListenerS1S0400000_2.l1).o4((Message) aCListenerS1S0400000_2.l2, (SystemContent) aCListenerS1S0400000_2.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sys3.NewSystemViewHolder$bindFullClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_system_NewSystemViewHolder$bindFullClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            ((C581760Ml1) aCListenerS1S0400000_2.l1).o4((Message) aCListenerS1S0400000_2.l2, (SystemContent) aCListenerS1S0400000_2.l3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sys3.NewSystemViewHolder$bindFullClickListener$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_system_NewSystemViewHolder$bindFullClickListener$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        ((InterfaceC1272504rg) aCListenerS1S0400000_2.l0).LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C126C) aCListenerS1S0400000_2.l1, (View) aCListenerS1S0400000_2.l2);
        ((C126C) aCListenerS1S0400000_2.l1).LIZLLL((InterfaceC197516129n) aCListenerS1S0400000_2.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.g.cl.hy.CGLynxCard$showErrorView$1", "com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxCard$showErrorView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS1S0400000_2.l0, 800L)) {
            PageJumper pageJumper = PageJumper.LIZ;
            Context context = (Context) aCListenerS1S0400000_2.l1;
            FeedScene feedScene = (FeedScene) aCListenerS1S0400000_2.l2;
            Aweme aweme = (Aweme) aCListenerS1S0400000_2.l3;
            pageJumper.getClass();
            PageJumper.LIZ(context, feedScene, aweme);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.c2.con1.car.pre.UserInfoClickPresenter$onBindData$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_hangout_feed_c2_config_card_presenter_UserInfoClickPresenter$onBindData$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$9(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        ((SearchSynthesisBulletActivity) aCListenerS1S0400000_2.l0).W4((List) ((Ref.ObjectRef) aCListenerS1S0400000_2.l1).element, (ArrayList) aCListenerS1S0400000_2.l2, (DuxBasicPanel) ((Ref.ObjectRef) aCListenerS1S0400000_2.l3).element);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$createReportOption$1$singleSelectionPanelView$1$1$2", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$createReportOption$1$singleSelectionPanelView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        Long lValueOf;
        aCListenerS1S0400000_2.getClass();
        GameDetailTrackV2.LIZJ(false);
        CommentReplyListView commentReplyListView = (CommentReplyListView) aCListenerS1S0400000_2.l0;
        Intrinsics.checkNotNull(view);
        EvaluationInfo evaluationInfo = ((CommentDetail) aCListenerS1S0400000_2.l1).h;
        String simpleName = null;
        if (evaluationInfo != null) {
            lValueOf = Long.valueOf(evaluationInfo.a);
        } else {
            lValueOf = null;
        }
        commentReplyListView.getClass();
        CommentReplyListView.LIZJ(view, lValueOf);
        ((CommentDeleteConfirmDialog) aCListenerS1S0400000_2.l2).dismiss();
        ((Dialog) aCListenerS1S0400000_2.l3).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentReplyListView$initOptions$1$1$2$onItemSelected$1", "com_bytedance_android_gamecp_business_comment_CommentReplyListView$initOptions$1$1$2$onItemSelected$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        Long lValueOf;
        Long lValueOf2;
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        CommentReplyListView commentReplyListView = (CommentReplyListView) aCListenerS1S0400000_2.l0;
        Intrinsics.checkNotNull(view);
        EvaluationInfo evaluationInfo = ((CommentDetail) aCListenerS1S0400000_2.l1).h;
        String simpleName = null;
        if (evaluationInfo != null) {
            lValueOf = Long.valueOf(evaluationInfo.a);
        } else {
            lValueOf = null;
        }
        commentReplyListView.getClass();
        CommentReplyListView.LIZJ(view, lValueOf);
        CommentReplyListView commentReplyListView2 = (CommentReplyListView) aCListenerS1S0400000_2.l0;
        EvaluationInfo evaluationInfo2 = ((CommentDetail) aCListenerS1S0400000_2.l1).h;
        if (evaluationInfo2 != null) {
            lValueOf2 = Long.valueOf(evaluationInfo2.a);
        } else {
            lValueOf2 = null;
        }
        commentReplyListView2.getClass();
        if (lValueOf2 != null && lValueOf2.longValue() != 0 && (gamePromoteCommentViewModel = commentReplyListView2.f) != null) {
            gamePromoteCommentViewModel.al1(String.valueOf(lValueOf2), new ALambdaS833S0100000_2(commentReplyListView2, 11));
        }
        ((CommentDeleteConfirmDialog) aCListenerS1S0400000_2.l2).dismiss();
        ((Dialog) aCListenerS1S0400000_2.l3).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentReplyListView$initOptions$1$1$2$onItemSelected$2", "com_bytedance_android_gamecp_business_comment_CommentReplyListView$initOptions$1$1$2$onItemSelected$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        Function2<? super DetailPromotion, ? super Integer, Unit> function2;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0) && (function2 = ((C1030130cnw) aCListenerS1S0400000_2.l1).b) != null) {
            DetailPromotion detailPromotion = (DetailPromotion) aCListenerS1S0400000_2.l2;
            function2.invoke(detailPromotion, Integer.valueOf(((List) aCListenerS1S0400000_2.l3).indexOf(detailPromotion) + 1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.car.ECMultiProCardVPAdapter$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_card_ECMultiProCardVPAdapter$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        DuxToast.showText((FragmentActivity) aCListenerS1S0400000_2.l0, ((ConvertPopupInfo) aCListenerS1S0400000_2.l1).getConfirmToast());
        DuxPopupNotice duxPopupNotice = ((FeedConvertFeedbackSheetComponent) aCListenerS1S0400000_2.l2).F;
        String simpleName = null;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS1S0400000_2.l3);
        if (awemeRawAdLIZIZ != null) {
            awemeRawAdLIZIZ.setHasConfirmOrderCenterTips(true);
        }
        ((FeedConvertFeedbackSheetComponent) aCListenerS1S0400000_2.l2).LJJLIIIJL("otherclick", "confirm");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.bot2.FeedConvertFeedbackSheetComponent$showConfirmTips$1$1$2$1", "com_ss_android_ugc_aweme_commercialize_bottomsheet_FeedConvertFeedbackSheetComponent$showConfirmTips$1$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        DuxToast.showText((FragmentActivity) aCListenerS1S0400000_2.l0, ((ConvertPopupInfo) aCListenerS1S0400000_2.l1).getCancelToast());
        DuxPopupNotice duxPopupNotice = ((FeedConvertFeedbackSheetComponent) aCListenerS1S0400000_2.l2).F;
        String simpleName = null;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS1S0400000_2.l3);
        if (awemeRawAdLIZIZ != null) {
            awemeRawAdLIZIZ.setHasConfirmOrderCenterTips(true);
        }
        ((FeedConvertFeedbackSheetComponent) aCListenerS1S0400000_2.l2).LJJLIIIJL("otherclick", FreeSpaceBox.TYPE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.bot2.FeedConvertFeedbackSheetComponent$showConfirmTips$1$1$3$1", "com_ss_android_ugc_aweme_commercialize_bottomsheet_FeedConvertFeedbackSheetComponent$showConfirmTips$1$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        final int adapterPosition;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0) && (adapterPosition = ((C054J) aCListenerS1S0400000_2.l1).getAdapterPosition()) >= 0 && adapterPosition < ((C054I) aCListenerS1S0400000_2.l2).getItemCount() && ((C054I) aCListenerS1S0400000_2.l2).d.invoke(Integer.valueOf(adapterPosition), ((C054I) aCListenerS1S0400000_2.l2).a.get(adapterPosition)).booleanValue()) {
            C054I c054i = (C054I) aCListenerS1S0400000_2.l2;
            int i = c054i.b;
            c054i.b = adapterPosition;
            c054i.notifyItemChanged(i);
            C054I c054i2 = (C054I) aCListenerS1S0400000_2.l2;
            c054i2.notifyItemChanged(c054i2.b);
            View view2 = (View) aCListenerS1S0400000_2.l3;
            final C054I c054i3 = (C054I) aCListenerS1S0400000_2.l2;
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.054H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView = c054i3.c;
                    if (recyclerView != null) {
                        recyclerView.smoothScrollToPosition(adapterPosition);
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
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiDetailTagAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dito_poi_component_PoiDetailTagAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        C05ME c05me = (C05ME) aCListenerS1S0400000_2.l0;
        String schema = ((PreviewExitGuideData) aCListenerS1S0400000_2.l1).getSchema();
        Bundle bundle = (Bundle) aCListenerS1S0400000_2.l2;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (schema == null) {
            c05me.getClass();
        } else {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c05me.getContext(), schema);
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
        ((Function0) aCListenerS1S0400000_2.l3).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.pageguide.PreviewPageGuideView$bindData$3", "com_ss_android_ugc_aweme_feed_widget_pageguide_PreviewPageGuideView$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$18(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        aCListenerS1S0400000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            ((RedPacketSpringDetailHeaderViewHolder) aCListenerS1S0400000_2.l0).J2((RedPacketEmojiInfo) aCListenerS1S0400000_2.l1, (String) ((Ref.ObjectRef) aCListenerS1S0400000_2.l2).element, (IMMember) ((Ref.ObjectRef) aCListenerS1S0400000_2.l3).element);
            ((View) ((RedPacketSpringDetailHeaderViewHolder) aCListenerS1S0400000_2.l0).q.getValue()).setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailHeaderViewHolder$bindEmoji$4$1", "com_ss_android_ugc_aweme_fund_redpacket_vh_RedPacketSpringDetailHeaderViewHolder$bindEmoji$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$19(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        aCListenerS1S0400000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            ((RedPacketSpringDetailHeaderViewHolder) aCListenerS1S0400000_2.l0).J2((RedPacketEmojiInfo) aCListenerS1S0400000_2.l1, (String) ((Ref.ObjectRef) aCListenerS1S0400000_2.l2).element, (IMMember) ((Ref.ObjectRef) aCListenerS1S0400000_2.l3).element);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailHeaderViewHolder$bindEmoji$6$1", "com_ss_android_ugc_aweme_fund_redpacket_vh_RedPacketSpringDetailHeaderViewHolder$bindEmoji$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        if (StringExtKt.isNotNullOrEmpty(((C052Y) aCListenerS1S0400000_2.l0).LIZJ())) {
            SmartRouter.buildRoute((FragmentActivity) aCListenerS1S0400000_2.l1, ((C052Y) aCListenerS1S0400000_2.l0).LIZJ()).open();
        }
        ((C1109750esM) aCListenerS1S0400000_2.l2).LIZIZ("go");
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS1S0400000_2.l3).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.bac20.IncentiveBackTask$showBottomSnackbar$1$2$1", "com_ss_android_ugc_aweme_goldbooster_taskpage_backincentive_IncentiveBackTask$showBottomSnackbar$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$25(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        aCListenerS1S0400000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((C553070Lfq) aCListenerS1S0400000_2.l0).f.invoke((C553100Lft) aCListenerS1S0400000_2.l1, ((Ref.ObjectRef) aCListenerS1S0400000_2.l2).element, Integer.valueOf(((C553110Lfu) aCListenerS1S0400000_2.l3).getAdapterPosition()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.wallpapersettingpage.WallpaperRecommendAdapter$onBindViewHolder$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_wallpapersettingpage_WallpaperRecommendAdapter$onBindViewHolder$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        aCListenerS1S0400000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (!AccountProxyService.userService().isLogin()) {
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", ((Aweme) aCListenerS1S0400000_2.l0).getAid());
                Bundle bundle = c0vss.LIZ;
                final Context context = (Context) aCListenerS1S0400000_2.l1;
                String str = ((LandscapeActivityVM) aCListenerS1S0400000_2.l2).g1;
                final C1450505fI c1450505fI = (C1450505fI) aCListenerS1S0400000_2.l3;
                final Aweme aweme = (Aweme) aCListenerS1S0400000_2.l0;
                AccountProxyService.showLogin(context, str, "long_press", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.05Oj
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        c1450505fI.T(context, aweme);
                    }
                });
            } else {
                ((C1450505fI) aCListenerS1S0400000_2.l3).T((Context) aCListenerS1S0400000_2.l1, (Aweme) aCListenerS1S0400000_2.l0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.modulesv2.AddWatchLaterPresenter$onBind$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modulesv2_AddWatchLaterPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS1S0400000_2.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        ((MergedOriginMusicListNewStyleFragment) aCListenerS1S0400000_2.l1).hW((FragmentActivity) aCListenerS1S0400000_2.l2, (Track) aCListenerS1S0400000_2.l3);
        ((MergedOriginMusicListNewStyleFragment) aCListenerS1S0400000_2.l1).PV().LJIIIIZZ(((Track) aCListenerS1S0400000_2.l3).getId());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.MergedOriginMusicListNewStyleFragment$checkBuildCollectNotice$1$1$1", "com_ss_android_ugc_aweme_music_MergedOriginMusicListNewStyleFragment$checkBuildCollectNotice$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS1S0400000_2.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        ((MergedOriginMusicListNewStyleFragment) aCListenerS1S0400000_2.l1).hW((FragmentActivity) aCListenerS1S0400000_2.l2, (Track) aCListenerS1S0400000_2.l3);
        ((MergedOriginMusicListNewStyleFragment) aCListenerS1S0400000_2.l1).PV().LJIIIIZZ(((Track) aCListenerS1S0400000_2.l3).getId());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.MergedOriginMusicListNewStyleFragment$checkBuildCollectNotice$1$2$1", "com_ss_android_ugc_aweme_music_MergedOriginMusicListNewStyleFragment$checkBuildCollectNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS1S0400000_2.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        ((LunaOriginMusicListFragment) aCListenerS1S0400000_2.l1).KV((FragmentActivity) aCListenerS1S0400000_2.l2, (Track) aCListenerS1S0400000_2.l3);
        ((LunaOriginMusicListFragment) aCListenerS1S0400000_2.l1).OV().LJIIIIZZ(((Track) aCListenerS1S0400000_2.l3).getId());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.lun.LunaOriginMusicListFragment$checkBuildCollectNotice$1$1$1", "com_ss_android_ugc_aweme_music_luna_LunaOriginMusicListFragment$checkBuildCollectNotice$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        int adapterPosition;
        EvaluationInfo evaluationInfo;
        Long lValueOf;
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aCListenerS1S0400000_2.l0;
        Intrinsics.checkNotNull(view);
        gamePromoteCommentDetailAdapterV2.LLLLLZ(((GamePromoteCommentDetailViewHolder) aCListenerS1S0400000_2.l1).getAdapterPosition(), view);
        ((CommentDeleteConfirmDialog) aCListenerS1S0400000_2.l2).dismiss();
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV22 = (GamePromoteCommentDetailAdapterV2) aCListenerS1S0400000_2.l0;
        GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder = (GamePromoteCommentDetailViewHolder) aCListenerS1S0400000_2.l1;
        gamePromoteCommentDetailAdapterV22.getClass();
        GameDetailTrackV2.LIZJ(true);
        ArrayList<CommentDetail> arrayList = gamePromoteCommentDetailAdapterV22.c;
        String simpleName = null;
        if (arrayList != null && (adapterPosition = gamePromoteCommentDetailViewHolder.getAdapterPosition()) >= 0 && (evaluationInfo = arrayList.get(adapterPosition).h) != null && (lValueOf = Long.valueOf(evaluationInfo.a)) != null && lValueOf.longValue() != 0 && (gamePromoteCommentViewModel = gamePromoteCommentDetailAdapterV22.f5481m) != null) {
            gamePromoteCommentViewModel.al1(String.valueOf(lValueOf), new ALambdaS527S0200000_2(gamePromoteCommentDetailAdapterV22, lValueOf, 1));
        }
        ((Dialog) aCListenerS1S0400000_2.l3).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.com4.GamePromoteCommentDetailAdapterV2$showDeleteActionSheet$2$onItemSelected$2", "com_bytedance_android_gamecp_business_gamedetail_view_comment_GamePromoteCommentDetailAdapterV2$showDeleteActionSheet$2$onItemSelected$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS1S0400000_2.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        ((LunaOriginMusicListFragment) aCListenerS1S0400000_2.l1).KV((FragmentActivity) aCListenerS1S0400000_2.l2, (Track) aCListenerS1S0400000_2.l3);
        ((LunaOriginMusicListFragment) aCListenerS1S0400000_2.l1).OV().LJIIIIZZ(((Track) aCListenerS1S0400000_2.l3).getId());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.lun.LunaOriginMusicListFragment$checkBuildCollectNotice$1$2$1", "com_ss_android_ugc_aweme_music_luna_LunaOriginMusicListFragment$checkBuildCollectNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            Context context = ((CoCreatorEditItemViewHolder) aCListenerS1S0400000_2.l1).b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1DRD c1drd = new C1DRD();
            String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f1171cb);
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = strLIZJ;
            c2260271DSc.LJIIL = 0;
            c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1171c9), new DialogInterface.OnClickListener() { // from class: X.05Uf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            String strLIZJ2 = C739390Ssg.LIZJ(R.string.__res_0x7f1171ca);
            final C430550Gni c430550Gni = (C430550Gni) aCListenerS1S0400000_2.l2;
            final CoCreatorModel coCreatorModel = (CoCreatorModel) aCListenerS1S0400000_2.l3;
            final CoCreatorEditItemViewHolder coCreatorEditItemViewHolder = (CoCreatorEditItemViewHolder) aCListenerS1S0400000_2.l1;
            c1drd.LIZIZ(strLIZJ2, new DialogInterface.OnClickListener() { // from class: X.05YZ
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ArrayList arrayList;
                    Integer numValueOf;
                    C430550Gni c430550Gni2 = c430550Gni;
                    CoCreatorModel coCreator = coCreatorModel;
                    c430550Gni2.getClass();
                    Intrinsics.checkNotNullParameter(coCreator, "coCreator");
                    List<CoCreatorModel> value = c430550Gni2.a.getValue();
                    Integer numValueOf2 = null;
                    if (value != null) {
                        arrayList = new ArrayList();
                        for (Object obj : value) {
                            if (!Intrinsics.areEqual(((CoCreatorModel) obj).getUserId(), coCreator.getUserId())) {
                                arrayList.add(obj);
                            }
                        }
                        numValueOf = Integer.valueOf(arrayList.size());
                    } else {
                        arrayList = null;
                        numValueOf = null;
                    }
                    List<CoCreatorModel> value2 = c430550Gni2.a.getValue();
                    if (value2 != null) {
                        numValueOf2 = Integer.valueOf(value2.size());
                    }
                    if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        c430550Gni2.a.setValue(arrayList);
                    }
                    CoCreateMobParam coCreateMobParam = coCreatorEditItemViewHolder.d;
                    if (coCreateMobParam != null) {
                        CoCreateMob.LIZLLL(coCreateMobParam, coCreatorModel.getUserId());
                    }
                }
            });
            CreativeStyleDialogFactory.LIZ(context, 1807, c1drd).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.cre20.CoCreatorEditItemViewHolder$onBind$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorEditItemViewHolder$onBind$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0)) {
            boolean z = !((DmtSettingSwitch) aCListenerS1S0400000_2.l1).isChecked();
            if (((BasePublishSwitchSettingItem) aCListenerS1S0400000_2.l2).LJJIIZ((DisplayPosition) aCListenerS1S0400000_2.l3, z)) {
                BasePublishSwitchSettingItem.LJJIII((BasePublishSwitchSettingItem) aCListenerS1S0400000_2.l2, null, z, null, 111);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.ba.BasePublishSwitchSettingItem$onCreateView$1$invoke$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_base_BasePublishSwitchSettingItem$onCreateView$1$invoke$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        InterfaceC13467058s interfaceC13467058s = ((C1849090y6q) aCListenerS1S0400000_2.l0).LJIILLIIL;
        if (interfaceC13467058s != null) {
            View view2 = (View) aCListenerS1S0400000_2.l1;
            Intrinsics.checkNotNull(view2);
            ImageView imageView = (ImageView) aCListenerS1S0400000_2.l2;
            Intrinsics.checkNotNull(imageView);
            interfaceC13467058s.LIZ(view2, imageView, (C1853940yEf) aCListenerS1S0400000_2.l3);
        }
        if (((C1853940yEf) aCListenerS1S0400000_2.l3).LJIIIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1849090y6q) aCListenerS1S0400000_2.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.po.FeedPopupWindow$initItemView$1$1$2", "com_ss_android_ugc_aweme_im_sdk_feed_popup_FeedPopupWindow$initItemView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        aCListenerS1S0400000_2.getClass();
        if ((!C635680Opn.LIZ().booleanValue() || ((LiveSearchUserAdapter) aCListenerS1S0400000_2.l0).d) && !((Ref.BooleanRef) aCListenerS1S0400000_2.l1).element) {
            ((LiveSearchUserViewHolder) aCListenerS1S0400000_2.l2).h2().setSelected(!r0.h2().isSelected());
            Function3<? super User, ? super LiveSearchUserViewHolder, ? super Boolean, Unit> function3 = ((LiveSearchUserAdapter) aCListenerS1S0400000_2.l0).b;
            User user = (User) aCListenerS1S0400000_2.l3;
            LiveSearchUserViewHolder liveSearchUserViewHolder = (LiveSearchUserViewHolder) aCListenerS1S0400000_2.l2;
            function3.invoke(user, liveSearchUserViewHolder, Boolean.valueOf(liveSearchUserViewHolder.h2().isSelected()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.ada.LiveSearchUserAdapter$onBindViewHolder$1", "com_bytedance_android_live_search_impl_search_adapter_LiveSearchUserAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        String simpleName;
        final int adapterPosition;
        if (!AnonymousClass0528.LIZ((View) aCListenerS1S0400000_2.l0) && (adapterPosition = ((C054F) aCListenerS1S0400000_2.l1).getAdapterPosition()) >= 0 && adapterPosition < ((C054E) aCListenerS1S0400000_2.l2).getItemCount() && ((C054E) aCListenerS1S0400000_2.l2).d.invoke(Integer.valueOf(adapterPosition), ((C054E) aCListenerS1S0400000_2.l2).a.get(adapterPosition)).booleanValue()) {
            C054E c054e = (C054E) aCListenerS1S0400000_2.l2;
            int i = c054e.b;
            c054e.b = adapterPosition;
            c054e.notifyItemChanged(i);
            C054E c054e2 = (C054E) aCListenerS1S0400000_2.l2;
            c054e2.notifyItemChanged(c054e2.b);
            View view2 = (View) aCListenerS1S0400000_2.l3;
            final C054E c054e3 = (C054E) aCListenerS1S0400000_2.l2;
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.054D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView = c054e3.c;
                    if (recyclerView != null) {
                        recyclerView.smoothScrollToPosition(adapterPosition);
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
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.PoiDetailTagAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_dito_poi_component_PoiDetailTagAdapter$onCreateViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS1S0400000_2 aCListenerS1S0400000_2, View view) {
        Function2 function2;
        String string;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0400000_2.l0) && (function2 = (Function2) aCListenerS1S0400000_2.l1) != null) {
            CharSequence text = ((DuxTextView) aCListenerS1S0400000_2.l2).getText();
            if (text != null) {
                string = text.toString();
            } else {
                string = null;
            }
            function2.invoke(string, Integer.valueOf(((C675440QUp) aCListenerS1S0400000_2.l3).getAdapterPosition()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.hol.AlbumSearchTagViewHolder$_init_$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_album_als_search_holder_AlbumSearchTagViewHolder$_init_$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0400000_2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj4;
        this.l2 = obj2;
        this.l3 = obj3;
    }

    public ACListenerS1S0400000_2(View view, DmtSettingSwitch dmtSettingSwitch, BasePublishSwitchSettingItem basePublishSwitchSettingItem, DisplayPosition displayPosition, int i, int i2) {
        this.$t = i2;
        this.l0 = view;
        this.l1 = dmtSettingSwitch;
        this.l2 = basePublishSwitchSettingItem;
        this.l3 = displayPosition;
    }
}
