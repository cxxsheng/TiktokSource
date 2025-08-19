package Y;

import X.AbstractC1407010mbo;
import X.AbstractC549350LZq;
import X.AbstractC549530La8;
import X.C0M4M;
import X.C0M4N;
import X.C0ME3;
import X.C0S6A;
import X.C0VSS;
import X.C0XNL;
import X.C10731041m;
import X.C1081940e9V;
import X.C165N;
import X.C165U;
import X.C1687710tuY;
import X.C1729670v0E;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1740800vIB;
import X.C1754270vdu;
import X.C1838560xpr;
import X.C1842120xvb;
import X.C1848800y6N;
import X.C1848990y6g;
import X.C1866920yZb;
import X.C192277104a;
import X.C19458410xn;
import X.C19458510xo;
import X.C20646215jt;
import X.C21331418Td;
import X.C2200971AyK;
import X.C2200991AyM;
import X.C2217181BjN;
import X.C2217191BjO;
import X.C2217211BjQ;
import X.C2217431Bjm;
import X.C424370Gdk;
import X.C549360LZr;
import X.C549390LZu;
import X.C555090Lj6;
import X.C559510LqE;
import X.C559520LqF;
import X.C565330Lzc;
import X.C568650MBw;
import X.C576790Md0;
import X.InterfaceC1897460zMr;
import X.InterfaceC550150Lb8;
import X.InterfaceC562310Luk;
import X.InterfaceC562330Lum;
import X.InterfaceC562340Lun;
import X.InterfaceC568770MCi;
import X.RunnableC1856130yIC;
import Y.ACListenerS14S0300000_13;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailStatusPresenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.closefriends.notes.NotesDataCenter;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MsgReportEvent;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.StrangerCanSendPicComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mix.service.IMixInternalService;
import com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerSmallCard;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.modules.videoInfo.mix.MixListDialog;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterListScrollView;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public class ACListenerS14S0300000_13 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onClick$0(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$0(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$1(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$10(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$10(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$11(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$11(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$12(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$12(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$13(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$13(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$14(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$14(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$15(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$15(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$16(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$16(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$17(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$17(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$18(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$18(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$19(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$19(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$2(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$20(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$20(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$21(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$21(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$22(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$22(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$23(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$23(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$24(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$24(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$25(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$25(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$26(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$26(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$27(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$27(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$28(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$28(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$29(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$29(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$3(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$3(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$4(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$4(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$5(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$5(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$6(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$6(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$7(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$7(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$8(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$8(aCListenerS14S0300000_13, view);
        }
    }

    public static final void onClick$9(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS14S0300000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0300000_13.class.getName());
            LIZ$9(aCListenerS14S0300000_13, view);
        }
    }

    public static void LIZ$19(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        aCListenerS14S0300000_13.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && !((C549360LZr) ((AbstractC549350LZq) aCListenerS14S0300000_13.l0)).k) {
            ((C555090Lj6) aCListenerS14S0300000_13.l1).z.b.setValue((Aweme) aCListenerS14S0300000_13.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.mix1.MixListAdapter$onBindNormalViewHolder$1", "com_ss_android_ugc_aweme_modules_videoInfo_mix_MixListAdapter$onBindNormalViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        InterfaceC550150Lb8 interfaceC550150Lb8;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0) && (interfaceC550150Lb8 = ((C165N) aCListenerS14S0300000_13.l1).b) != null) {
            interfaceC550150Lb8.LJII((C20646215jt) aCListenerS14S0300000_13.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        InterfaceC550150Lb8 interfaceC550150Lb8;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0) && (interfaceC550150Lb8 = ((C165N) aCListenerS14S0300000_13.l1).b) != null) {
            interfaceC550150Lb8.LJII((C20646215jt) aCListenerS14S0300000_13.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadImageViewHolder$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        InterfaceC550150Lb8 interfaceC550150Lb8;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0) && (interfaceC550150Lb8 = ((C165U) aCListenerS14S0300000_13.l1).b) != null) {
            interfaceC550150Lb8.LJII((C20646215jt) aCListenerS14S0300000_13.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        InterfaceC550150Lb8 interfaceC550150Lb8;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0) && (interfaceC550150Lb8 = ((C165U) aCListenerS14S0300000_13.l1).b) != null) {
            interfaceC550150Lb8.LJII((C20646215jt) aCListenerS14S0300000_13.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadVideoViewHolder$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        ((C0S6A) aCListenerS14S0300000_13.l0).f.invoke((UtteranceWithWords) aCListenerS14S0300000_13.l1, (UtteranceWithWords) aCListenerS14S0300000_13.l2, Boolean.TRUE);
        C0S6A c0s6a = (C0S6A) aCListenerS14S0300000_13.l0;
        c0s6a.d.LJJIJL.invoke(c0s6a.l);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleEditAdapter$onBindViewHolder$6", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleEditAdapter$onBindViewHolder$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        InterfaceC568770MCi interfaceC568770MCi = ((C1848990y6g) aCListenerS14S0300000_13.l0).LJIIIZ;
        if (interfaceC568770MCi != null) {
            View view2 = (View) aCListenerS14S0300000_13.l1;
            Intrinsics.checkNotNull(view2);
            interfaceC568770MCi.LIZ(view2);
        }
        if (((C1729670v0E) aCListenerS14S0300000_13.l2).LJII) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1848990y6g) aCListenerS14S0300000_13.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.OnlyOnceChoosePopupWindow$initItemView$1$1$2", "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_OnlyOnceChoosePopupWindow$initItemView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0)) {
            if (!NetworkUtils.isNetworkAvailable((Context) aCListenerS14S0300000_13.l1)) {
                DmtToast.makeNeutralToast((Context) aCListenerS14S0300000_13.l1, R.string.__res_0x7f11b48d).show();
            } else {
                ((LearningBookDetailStatusPresenter) aCListenerS14S0300000_13.l2).a0().n.setValue(C192277104a.LIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.pre.LearningBookDetailStatusPresenter$buildView$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_book_book_presenter_LearningBookDetailStatusPresenter$buildView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        List<C2217181BjN> listLJ;
        C2217181BjN c2217181BjN;
        Function1 function1;
        C2217211BjQ c2217211BjQLIZJ = ((C2217191BjO) aCListenerS14S0300000_13.l0).LIZJ();
        if (c2217211BjQLIZJ != null && (listLJ = c2217211BjQLIZJ.LJ()) != null && (c2217181BjN = listLJ.get(((C2217431Bjm) aCListenerS14S0300000_13.l1).getAdapterPosition())) != null && (function1 = (Function1) aCListenerS14S0300000_13.l2) != null) {
            function1.invoke(c2217181BjN);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.ChapterAdapter$ChapterViewHolder$bind$1", "com_ss_android_ugc_aweme_bullet_reader_ChapterAdapter$ChapterViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS14S0300000_13.l0, 500L)) {
            View view2 = (View) aCListenerS14S0300000_13.l0;
            C1838560xpr c1838560xpr = (C1838560xpr) aCListenerS14S0300000_13.l1;
            C1842120xvb c1842120xvb = c1838560xpr.e;
            if (c1842120xvb != null) {
                c1838560xpr.h2(c1842120xvb, "button");
                AbstractC549530La8 abstractC549530La8 = (AbstractC549530La8) aCListenerS14S0300000_13.l2;
                if ((abstractC549530La8 instanceof AbstractC549530La8) && abstractC549530La8 != null) {
                    abstractC549530La8.LJIILJJIL(view2, c1842120xvb);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.lis.con4.vie.ButtonViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_picker_rips_list_content_viewholder_ButtonViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        AdapterController adapterController = (AdapterController) aCListenerS14S0300000_13.l0;
        String simpleName = null;
        if (((SessionInfo) aCListenerS14S0300000_13.l1) != null && adapterController != null) {
            Message messageZ2 = ((ShareLiveViewHolder) aCListenerS14S0300000_13.l2).Z2();
            SessionInfo sessionInfo = (SessionInfo) aCListenerS14S0300000_13.l1;
            Context context = ((ShareLiveViewHolder) aCListenerS14S0300000_13.l2).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Worker.postWorker(new RunnableC1856130yIC(messageZ2, sessionInfo, adapterController, context));
            ShareLiveViewHolder.L4((ShareLiveViewHolder) aCListenerS14S0300000_13.l2, "livesdk_live_sharecard_click", null, "follow_icon", 2);
        }
        Context context2 = ((ShareLiveViewHolder) aCListenerS14S0300000_13.l2).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C576790Md0.LJIIIZ(((ShareLiveViewHolder) aCListenerS14S0300000_13.l2).Z2(), context2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.l.ShareLiveViewHolder$setOnClickListeners$1", "com_ss_android_ugc_aweme_im_sdk_chat_refactor_vh_live_ShareLiveViewHolder$setOnClickListeners$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        aCListenerS14S0300000_13.getClass();
        if (!C1866920yZb.LIZ(((View) aCListenerS14S0300000_13.l0).getContext())) {
            C1754270vdu.LIZ().getProxy();
            IMContact iMContact = ((C1081940e9V) aCListenerS14S0300000_13.l1).c;
            if (iMContact != null) {
                ((SharePanelViewModel) aCListenerS14S0300000_13.l2).LJI(iMContact, true, 0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.vie.SharePanelHeadMoreViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_viewholder_SharePanelHeadMoreViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        View view2;
        ViewGroup viewGroup;
        aCListenerS14S0300000_13.getClass();
        String simpleName = null;
        if (MLVBannerListExp.LIZ()) {
            DuxImageView duxImageView = ((MLChannelBannerSmallCard) aCListenerS14S0300000_13.l0).g;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                duxImageView = null;
            }
            DuxToast.showText(duxImageView.getContext(), "反馈成功，将减少此类内容展示");
        }
        C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) aCListenerS14S0300000_13.l1;
        if (c2ItemViewHolder != null && (view2 = c2ItemViewHolder.itemView) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rgc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C10731041m c10731041m = new C10731041m(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10731041m, R.id.cm9), new ACListenerS40S0100000_2(view2, 3182));
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                viewGroup.addView(c10731041m, new ViewGroup.LayoutParams(view2.getWidth(), view2.getHeight()));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kwc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            if (MLVBannerListExp.LIZJ()) {
                Keva keva = RealTimeBannerUtils.LIZ;
                RealTimeBannerUtils.LIZ(((Aweme) aCListenerS14S0300000_13.l2).getAid());
            } else {
                MLChannelFirstBannerUtils.LJIJ(true);
            }
            Aweme aweme = MLChannelFirstBannerUtils.LIZ;
            MLChannelFirstBannerUtils.LIZJ((Aweme) aCListenerS14S0300000_13.l2, "mediumvideo_client_banner_close");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.MLChannelBannerSmallCard$onBindData$1$2", "com_ss_android_ugc_aweme_ml_video_channel_card_MLChannelBannerSmallCard$onBindData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        String aid;
        Aweme aweme = ((MLChannelStaticCardModel) aCListenerS14S0300000_13.l0).a;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch, dislike delete action, isDeleted = false, aid = ");
            sb.append(aid);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            ((AbsDoubleColumnHolder) aCListenerS14S0300000_13.l1).w2((View) aCListenerS14S0300000_13.l2);
            AbsDoubleColumnHolder absDoubleColumnHolder = (AbsDoubleColumnHolder) aCListenerS14S0300000_13.l1;
            C0M4N c0m4n = absDoubleColumnHolder.h;
            if (c0m4n != null) {
                c0m4n.wM(new C0M4M(absDoubleColumnHolder.i, aid, false));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.hol.AbsDoubleColumnHolder$addDeletedMaskLayer$1", "com_ss_android_ugc_aweme_ml_video_channel_card_holder_AbsDoubleColumnHolder$addDeletedMaskLayer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        aCListenerS14S0300000_13.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Rect rect = new Rect();
            View view2 = ((NormalVideoCardHolder) aCListenerS14S0300000_13.l0).i.getView();
            if (view2 != null) {
                view2.getGlobalVisibleRect(rect);
            }
            Rect rect2 = new Rect();
            ((DuxImageView) aCListenerS14S0300000_13.l1).getGlobalVisibleRect(rect2);
            Point point = new Point();
            point.x = rect2.left + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            point.y = rect2.centerY();
            NormalVideoCardHolder normalVideoCardHolder = (NormalVideoCardHolder) aCListenerS14S0300000_13.l0;
            C0M4N c0m4n = normalVideoCardHolder.h;
            if (c0m4n != null) {
                Aweme aweme = (Aweme) aCListenerS14S0300000_13.l2;
                View itemView = normalVideoCardHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c0m4n.Ej0(new C2200971AyK(aweme, itemView, ((NormalVideoCardHolder) aCListenerS14S0300000_13.l0).getAdapterPosition(), point, rect, ((NormalVideoCardHolder) aCListenerS14S0300000_13.l0).i, null, 2, 64), false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.hol.NormalVideoCardHolder$bindMoreBtn$2", "com_ss_android_ugc_aweme_ml_video_channel_card_holder_NormalVideoCardHolder$bindMoreBtn$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        String aid;
        Aweme aweme = ((MLChannelStaticCardModel) aCListenerS14S0300000_13.l0).a;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch, dislike delete action, isDeleted = false, aid = ");
            sb.append(aid);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            ((C1687710tuY) aCListenerS14S0300000_13.l1).w2((View) aCListenerS14S0300000_13.l2);
            C1687710tuY c1687710tuY = (C1687710tuY) aCListenerS14S0300000_13.l1;
            C0M4N c0m4n = c1687710tuY.h;
            if (c0m4n != null) {
                c0m4n.wM(new C0M4M(c1687710tuY.i, aid, false));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v1.car.hol.PadGridNormalVideoCardHolder$addDeletedMaskLayer$1", "com_ss_android_ugc_aweme_ml_video_channel_pad_v1_card_holder_PadGridNormalVideoCardHolder$addDeletedMaskLayer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0)) {
            IMixInternalService iMixInternalService = (IMixInternalService) aCListenerS14S0300000_13.l1;
            FragmentActivity activity = ((MixListDialog) aCListenerS14S0300000_13.l2).getActivity();
            C549390LZu c549390LZu = ((MixListDialog) aCListenerS14S0300000_13.l2).mixViewModel;
            if (c549390LZu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mixViewModel");
                c549390LZu = null;
            }
            iMixInternalService.LJ(activity, c549390LZu.a.getValue());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mod1.vid27.mix1.MixListDialog$initTitleRemind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_modules_videoInfo_mix_MixListDialog$initTitleRemind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        IMomentPublishManager iMomentPublishManager;
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS14S0300000_13.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        Set<AbstractC1407010mbo> set = NotesDataCenter.LIZ;
        Activity activity = (Activity) aCListenerS14S0300000_13.l1;
        IMomentPublishModel iMomentPublishModel = (IMomentPublishModel) aCListenerS14S0300000_13.l2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (iMomentPublishModel != null && (iMomentPublishManager = (IMomentPublishManager) NotesDataCenter.LJFF.getValue()) != null) {
            iMomentPublishManager.commitRetryTask(activity, iMomentPublishModel);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.not8.MomentNotesServiceImpl$showPublishFailSnackbar$1$2$1", "com_ss_android_ugc_aweme_closefriends_notes_MomentNotesServiceImpl$showPublishFailSnackbar$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0)) {
            View view2 = (View) aCListenerS14S0300000_13.l0;
            Lazy lazy = PostTabHolderHelper.LIZ;
            Aweme aweme = (Aweme) aCListenerS14S0300000_13.l1;
            PostTabHolderHelper.LIZIZ(aweme, new ALambdaS312S0300000_38((C19458510xo) aCListenerS14S0300000_13.l2, view2, aweme, 6), new ALambdaS312S0300000_38((C19458510xo) aCListenerS14S0300000_13.l2, view2, (Aweme) aCListenerS14S0300000_13.l1, 7));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.SingleStyleImageViewHolder$addOnClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_profile_adapter_SingleStyleImageViewHolder$addOnClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0)) {
            View view2 = (View) aCListenerS14S0300000_13.l0;
            Lazy lazy = PostTabHolderHelper.LIZ;
            Aweme aweme = (Aweme) aCListenerS14S0300000_13.l1;
            PostTabHolderHelper.LIZIZ(aweme, new ALambdaS312S0300000_38((C19458410xn) aCListenerS14S0300000_13.l2, view2, aweme, 8), new ALambdaS312S0300000_38((C19458410xn) aCListenerS14S0300000_13.l2, view2, (Aweme) aCListenerS14S0300000_13.l1, 9));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.WaterfallImageViewHolder$addOnClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_profile_adapter_WaterfallImageViewHolder$addOnClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0)) {
            InterfaceC1897460zMr interfaceC1897460zMr = ((IChapterListScrollView) aCListenerS14S0300000_13.l1).d;
            if (interfaceC1897460zMr != null) {
                interfaceC1897460zMr.LJII(2, ((ChapterDetail) aCListenerS14S0300000_13.l2).getTimestamp());
            }
            ((IChapterListScrollView) aCListenerS14S0300000_13.l1).LIZ((ChapterDetail) aCListenerS14S0300000_13.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.bro24.IChapterListScrollView$addChapter$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_browse_IChapterListScrollView$addChapter$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        aCListenerS14S0300000_13.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Rect rect = new Rect();
            View view2 = ((C568650MBw) aCListenerS14S0300000_13.l0).getPageContext().getFragment().getView();
            if (view2 != null) {
                view2.getGlobalVisibleRect(rect);
            }
            Rect rect2 = new Rect();
            ((DuxImageView) aCListenerS14S0300000_13.l1).getGlobalVisibleRect(rect2);
            Point point = new Point();
            point.x = rect2.left + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            point.y = rect2.centerY();
            C0ME3 pageContext = ((C568650MBw) aCListenerS14S0300000_13.l0).getPageContext();
            Aweme aweme = (Aweme) aCListenerS14S0300000_13.l2;
            View view3 = ((C568650MBw) aCListenerS14S0300000_13.l0).a;
            Intrinsics.checkNotNull(view3);
            pageContext.M70(new C2200991AyM(aweme, view3, ((C568650MBw) aCListenerS14S0300000_13.l0).getCardContext().LJFF(), point, rect, ((C568650MBw) aCListenerS14S0300000_13.l0).getPageContext().getFragment(), 2), IDispatcher.EventType.NONE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.car.com.mor.MoreBtnPresenter$onBindData$1", "com_ss_android_ugc_aweme_ml_video_channel_newarch_card_common_more_MoreBtnPresenter$onBindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$29(Y.ACListenerS14S0300000_13 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            X.0MbI r0 = (X.C575730MbI) r0
            com.ss.android.ugc.aweme.enterprise.messagecard.model.image.MicroAppInfoModel r0 = r0.LIZLLL
            r4 = 0
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.getSchema()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3a
            com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy r0 = com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy.inst()
            com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService r3 = r0.getService()
            java.lang.Object r0 = r5.l1
            X.0MbK r0 = (X.C575750MbK) r0
            android.content.Context r2 = r0.getContext()
            java.lang.Object r0 = r5.l0
            X.0MbI r0 = (X.C575730MbI) r0
            com.ss.android.ugc.aweme.enterprise.messagecard.model.image.MicroAppInfoModel r0 = r0.LIZLLL
            if (r0 == 0) goto L68
            java.lang.String r1 = r0.getSchema()
        L2f:
            com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams r0 = new com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams
            r0.<init>()
            boolean r0 = r3.openMiniApp(r2, r1, r0)
            if (r0 != 0) goto L5b
        L3a:
            java.lang.Object r0 = r5.l0
            X.0MbI r0 = (X.C575730MbI) r0
            java.lang.String r0 = r0.LIZJ
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r5.l1
            X.0MbK r0 = (X.C575750MbK) r0
            android.content.Context r1 = r0.getContext()
            java.lang.Object r0 = r5.l0
            X.0MbI r0 = (X.C575730MbI) r0
            java.lang.String r0 = r0.LIZJ
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
        L5b:
            java.lang.Object r1 = r5.l2
            X.0clW r1 = (X.InterfaceC1028630clW) r1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.LIZ(r0)
            goto L6a
        L68:
            r1 = r4
            goto L2f
        L6a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb6
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb6
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc2
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb6
            r2.<init>()     // Catch: java.lang.Exception -> Lb6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb6
            r2.append(r0)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lb6
            r2.append(r0)     // Catch: java.lang.Exception -> Lb6
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb6
            if (r6 == 0) goto La3
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Lb6
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb6
        La3:
            r2.append(r4)     // Catch: java.lang.Exception -> Lb6
            r2.append(r1)     // Catch: java.lang.Exception -> Lb6
            r2.append(r3)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb6
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb6
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb6
            return
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.en.mes2.v.ima.EnterpriseImageCardView$setData$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_enterprise_messagecard_view_image_EnterpriseImageCardView$setData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS14S0300000_13.LIZ$29(Y.ACListenerS14S0300000_13, android.view.View):void");
    }

    public static void LIZ$3(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS14S0300000_13.l0)) {
            List<Aweme> data = ((C565330Lzc) aCListenerS14S0300000_13.l1).b.dataContext().currentData().getData();
            ListIterator<Aweme> listIterator = data.listIterator(data.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    String aid2 = listIterator.previous().getAid();
                    Aweme aweme = (Aweme) aCListenerS14S0300000_13.l2;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid2, aid)) {
                        int iNextIndex = listIterator.nextIndex();
                        if (iNextIndex > -1) {
                            ((C565330Lzc) aCListenerS14S0300000_13.l1).a.dismiss();
                            ((C565330Lzc) aCListenerS14S0300000_13.l1).b.getFeedContext().feedViewPagerContext().LJIILJJIL(iNextIndex);
                        }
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
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.epi.TeemAlbumItemListAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_compliance_protection_teenintropage_episode_TeemAlbumItemListAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String str;
        String str2;
        String simpleName;
        String str3;
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aCListenerS14S0300000_13.l0;
        if (emojiDetailParams.LJJIFFI == EmojiDetailParams.Scene.COMMENT) {
            str = "short_video_comment_emoji";
        } else {
            str = "vip_group_emoji";
        }
        if (emojiDetailParams.LIZLLL == 0) {
            str2 = emojiDetailParams.LJIIJ;
        } else {
            str2 = "video_emoji";
        }
        Context context = ((TextView) aCListenerS14S0300000_13.l1).getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_redirect?entry=vip_emoji_send&url_query=request_page%3D");
        sb.append(str);
        sb.append("%26sec_author_id%3D");
        sb.append(((EmojiDetailParams) aCListenerS14S0300000_13.l0).LIZIZ.getAuthorId());
        sb.append("%26emoji_id%3D");
        sb.append(((EmojiDetailParams) aCListenerS14S0300000_13.l0).LJJ);
        sb.append("%26request_page%3Demoji%26second_request_page%3D");
        sb.append(str2);
        sb.append("%26user_id%3D");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
        String authorId = ((EmojiDetailParams) aCListenerS14S0300000_13.l0).LIZIZ.getAuthorId();
        String str4 = "";
        if (authorId == null) {
            authorId = "";
        }
        EmojiDetailParams emojiDetailParams2 = (EmojiDetailParams) aCListenerS14S0300000_13.l0;
        if (emojiDetailParams2 != null && (str3 = emojiDetailParams2.LJIIJ) != null) {
            str4 = str3;
        }
        C1740800vIB.LIZIZ(authorId, str4, "main");
        ((Function0) aCListenerS14S0300000_13.l2).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarHeadVh$bindOperationLayout$2$1", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarHeadVh$bindOperationLayout$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aCListenerS14S0300000_13.l0;
        if (emojiDetailParams.LJJI) {
            DuxToast.showText(((TextView) aCListenerS14S0300000_13.l1).getContext(), R.string.__res_0x7f112b23);
            Function0<Unit> function0 = ((EmojiDetailParams) aCListenerS14S0300000_13.l0).LJJIIJ;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Function1<? super BaseEmoji, Unit> function1 = emojiDetailParams.LJJIII;
            if (function1 != null) {
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZLLL = ((EmojiDetailParams) aCListenerS14S0300000_13.l0).LIZIZ;
                function1.invoke(baseEmoji);
            }
        }
        String authorId = ((EmojiDetailParams) aCListenerS14S0300000_13.l0).LIZIZ.getAuthorId();
        String str = "";
        if (authorId == null) {
            authorId = "";
        }
        String str2 = ((EmojiDetailParams) aCListenerS14S0300000_13.l0).LJIIJ;
        if (str2 != null) {
            str = str2;
        }
        C1740800vIB.LIZIZ(authorId, str, "all_emoji");
        ((Function0) aCListenerS14S0300000_13.l2).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarHeadVh$bindOperationLayout$3$1", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarHeadVh$bindOperationLayout$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(final ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) throws Resources.NotFoundException {
        String simpleName;
        aCListenerS14S0300000_13.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 300L)) {
            if (!com.ss.android.common.util.NetworkUtils.isNetworkAvailable(((Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l2).b)) {
                DmtToast.makeNegativeToast(((Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l2).b, R.string.network_unavailable).show();
            } else if (!AccountProxyService.userService().isLogin()) {
                String string = ((Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l2).b.getResources().getString(R.string.__res_0x7f113151);
                Face2FaceFollowUserBlock face2FaceFollowUserBlock = (Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l2;
                FragmentActivity fragmentActivity = face2FaceFollowUserBlock.b;
                String enterFrom = face2FaceFollowUserBlock.c.getEnterFrom();
                String enterMethod = ((Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l2).c.getEnterMethod();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                Bundle bundle = c0vss.LIZ;
                final User user = (User) aCListenerS14S0300000_13.l0;
                final InterfaceC562310Luk interfaceC562310Luk = (InterfaceC562310Luk) aCListenerS14S0300000_13.l1;
                AccountProxyService.showLogin(fragmentActivity, enterFrom, enterMethod, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0Luh
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        ACListenerS14S0300000_13 aCListenerS14S0300000_132 = this.a;
                        User user2 = user;
                        InterfaceC562310Luk interfaceC562310Luk2 = interfaceC562310Luk;
                        aCListenerS14S0300000_132.getClass();
                        if (AccountProxyService.userService().isLogin()) {
                            ((Face2FaceFollowUserBlock) aCListenerS14S0300000_132.l2).LIZIZ(user2, interfaceC562310Luk2);
                        }
                    }
                });
            } else {
                ((Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l2).LIZIZ((User) aCListenerS14S0300000_13.l0, (InterfaceC562310Luk) aCListenerS14S0300000_13.l1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.Face2FaceFollowUserBlock$2", "com_ss_android_ugc_aweme_face2face_ui_Face2FaceFollowUserBlock$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String simpleName;
        StrangerCanSendPicComponent strangerCanSendPicComponent = (StrangerCanSendPicComponent) aCListenerS14S0300000_13.l0;
        Conversation conversation = strangerCanSendPicComponent.h;
        if (conversation != null) {
            Message message = (Message) aCListenerS14S0300000_13.l1;
            View view2 = (View) aCListenerS14S0300000_13.l2;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(message.getMsgId()));
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ReportMsgUtil.LIZLLL(new MsgReportEvent(listListOf, conversationId, "chat", "icon"), strangerCanSendPicComponent.g, strangerCanSendPicComponent.getActivity());
            if (view2 != null) {
                view2.setVisibility(8);
            }
            message.addLocalExt("msg_reported", ProfileManager.VERSION);
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            String str = C1848800y6N.LIZ;
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C1848800y6N.LLILL(conversationId2, "private", "chat", "icon");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.str3.StrangerCanSendPicComponent$showReportWarningIfShould$1", "com_ss_android_ugc_aweme_im_business_chat_feature_stranger_StrangerCanSendPicComponent$showReportWarningIfShould$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) throws Resources.NotFoundException {
        String simpleName;
        aCListenerS14S0300000_13.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 300L)) {
            if (!com.ss.android.common.util.NetworkUtils.isNetworkAvailable(((com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0).c)) {
                DmtToast.makeNegativeToast(((com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0).c, R.string.network_unavailable).show();
            } else if (!AccountProxyService.userService().isLogin()) {
                String string = ((com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0).c.getResources().getString(R.string.__res_0x7f113151);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock face2FaceFollowUserBlock = (com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0;
                FragmentActivity fragmentActivity = face2FaceFollowUserBlock.c;
                InterfaceC562330Lum interfaceC562330Lum = face2FaceFollowUserBlock.b;
                Intrinsics.checkNotNull(interfaceC562330Lum);
                interfaceC562330Lum.getEnterFrom();
                Intrinsics.checkNotNull("face_to_face_follow");
                ((com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0).b.getEnterMethod();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                Bundle bundle = c0vss.LIZ;
                final com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock face2FaceFollowUserBlock2 = (com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0;
                final User user = (User) aCListenerS14S0300000_13.l1;
                final InterfaceC562340Lun interfaceC562340Lun = (InterfaceC562340Lun) aCListenerS14S0300000_13.l2;
                AccountProxyService.showLogin(fragmentActivity, "face_to_face_follow", "", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0Lul
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        if (AccountProxyService.userService().isLogin()) {
                            face2FaceFollowUserBlock2.LIZ(user, interfaceC562340Lun);
                        }
                    }
                });
            } else {
                ((com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock) aCListenerS14S0300000_13.l0).LIZ((User) aCListenerS14S0300000_13.l1, (InterfaceC562340Lun) aCListenerS14S0300000_13.l2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.t.Face2FaceFollowUserBlock$bind$2", "com_ss_android_ugc_aweme_im_face2face_group_tools_Face2FaceFollowUserBlock$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS14S0300000_13 aCListenerS14S0300000_13, View view) {
        String strLIZ;
        String id;
        AnchorInfo anchorInfo;
        boolean z;
        String id2;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        Aweme awemeLIZ = C559510LqE.LIZ(((IMDetailFeedContextImpl) aCListenerS14S0300000_13.l0).LJIIJJI());
        String simpleName = null;
        if (!(awemeLIZ instanceof Aweme)) {
            awemeLIZ = null;
        }
        Message message = (Message) aCListenerS14S0300000_13.l1;
        if (message != null) {
            strLIZ = C1731290v2q.LIZ(view.getContext(), message, awemeLIZ);
        } else {
            strLIZ = null;
        }
        String strLIZIZ = C1731290v2q.LIZIZ((Message) aCListenerS14S0300000_13.l1, awemeLIZ);
        if (awemeLIZ != null && (anchorInfo3 = awemeLIZ.getAnchorInfo()) != null) {
            id = anchorInfo3.getId();
        } else {
            id = null;
        }
        if (!TextUtils.isEmpty(id) || !TextUtils.isEmpty(strLIZ)) {
            if (awemeLIZ != null) {
                if (awemeLIZ.getAnchorInfo() == null) {
                    if (awemeLIZ != null) {
                        AnchorInfo anchorInfo4 = new AnchorInfo();
                        anchorInfo4.setId(strLIZ);
                        awemeLIZ.setAnchorInfo(anchorInfo4);
                    }
                } else {
                    AnchorInfo anchorInfo5 = awemeLIZ.getAnchorInfo();
                    if (anchorInfo5 != null) {
                        id2 = anchorInfo5.getId();
                    } else {
                        id2 = null;
                    }
                    if (TextUtils.isEmpty(id2) && (anchorInfo2 = awemeLIZ.getAnchorInfo()) != null) {
                        anchorInfo2.setId(strLIZ);
                    }
                }
            }
            if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ) && awemeLIZ != null) {
                awemeLIZ.effectSocialData = strLIZIZ;
            }
            C559520LqF c559520LqF = (C559520LqF) aCListenerS14S0300000_13.l2;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C559520LqF c559520LqF2 = (C559520LqF) aCListenerS14S0300000_13.l2;
            if (awemeLIZ != null) {
                anchorInfo = awemeLIZ.getAnchorInfo();
            } else {
                anchorInfo = null;
            }
            c559520LqF2.getClass();
            if (anchorInfo != null && C424370Gdk.LIZJ(anchorInfo) && PlatformAbility.LIZIZ.getAvTools().LJIILIIL("im")) {
                z = true;
            } else {
                z = false;
            }
            Message message2 = (Message) aCListenerS14S0300000_13.l1;
            SessionInfo sessionInfoLJFF = c559520LqF.LIZIZ.LJFF();
            if (sessionInfoLJFF != null) {
                PlatformAbility.LIZIZ.getCamera().LIZLLL(context, sessionInfoLJFF, awemeLIZ, message2, z);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0300000_13.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.f.com3.PhotoSameComponent$bindShootBtn$2", "com_ss_android_ugc_aweme_im_innerstream_impl_feed_component_PhotoSameComponent$bindShootBtn$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS14S0300000_13(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
        this.l2 = obj3;
    }
}
