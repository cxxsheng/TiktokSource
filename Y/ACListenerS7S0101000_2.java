package Y;

import X.AbstractActivityC817640Vvb;
import X.AbstractActivityC817670Vve;
import X.C058K;
import X.C05BR;
import X.C05D2;
import X.C05D3;
import X.C05FR;
import X.C05IM;
import X.C05J3;
import X.C05JL;
import X.C05N5;
import X.C0GSJ;
import X.C0N56;
import X.C0N5E;
import X.C0OEV;
import X.C0R2Z;
import X.C0RTO;
import X.C0XNL;
import X.C0Y8Z;
import X.C1046630dEY;
import X.C10793043w;
import X.C10794043x;
import X.C1099804Bt;
import X.C1243404mz;
import X.C1263704qG;
import X.C1264104qK;
import X.C1289004uL;
import X.C1297390jl0;
import X.C1300704wE;
import X.C13432057j;
import X.C13434057l;
import X.C1358860lM9;
import X.C1366290lY8;
import X.C1371305Ie;
import X.C1373505Ja;
import X.C1376405Kd;
import X.C1410405Xf;
import X.C1427705bc;
import X.C1427905be;
import X.C1428205bh;
import X.C1447350nes;
import X.C144S;
import X.C1478005jj;
import X.C1509505oo;
import X.C1617960s63;
import X.C165W;
import X.C1726060uuP;
import X.C1831560xeZ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19713911xu;
import X.C19714111xw;
import X.C1HDQ;
import X.C1HE2;
import X.C207595165e;
import X.C21379918ew;
import X.C421380GXl;
import X.C870030Xxu;
import X.C871160Xzj;
import X.InterfaceC1045840dDH;
import X.InterfaceC1046640dEZ;
import X.InterfaceC1255904p0;
import X.InterfaceC1410305Xe;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.view.internal.pager.MediaSelectMainPagerView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockSelectFragment;
import com.ss.android.ugc.aweme.dsp.tabs.MDTopTabView;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarMultiTab;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.ActivePublicGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.detail.adapter.BadMemberListAdapterOld;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelSceneFullScreen;
import com.ss.android.ugc.aweme.shortvideo.cocreate.ui.CoCreatorRoleSelectRecyclerView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenListProgressBar;
import com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work.TeenMineWorkViewHolder;
import com.ss.android.ugc.aweme.teen.profile.intro.datamodel.TeenGuidePageAgeScopeInfoItem;
import com.ss.android.ugc.aweme.teen.profile.intro.datamodel.TeenGuidePageConfItem;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.adapter.TeenRecommendWorkAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.a3;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ACListenerS7S0101000_2 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
            case 76:
                onClick$76(this, view);
                break;
        }
    }

    public ACListenerS7S0101000_2(C1046630dEY c1046630dEY, int i) {
        this.$t = i;
        this.l0 = c1046630dEY;
        this.i1 = 1;
    }

    public static final void onClick$0(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$0(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$1(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$10(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$11(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$12(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$13(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$14(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$15(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$16(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$17(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$18(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$19(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$2(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$20(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$21(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$22(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$23(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$24(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$25(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$26(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$27(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$27(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$28(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$28(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$29(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$29(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$3(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$30(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$30(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$31(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$31(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$32(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$32(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$33(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$33(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$34(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$34(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$35(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$35(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$36(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$36(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$37(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$37(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$38(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$38(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$39(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$39(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$4(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$40(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$40(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$41(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$41(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$42(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$42(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$43(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$43(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$44(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$44(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$45(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$45(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$46(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$46(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$47(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$47(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$48(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$48(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$49(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$49(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$5(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$50(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$50(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$51(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$51(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$52(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$52(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$53(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$53(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$54(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$54(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$55(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$55(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$56(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$56(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$57(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$57(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$58(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$58(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$59(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$59(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$6(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$60(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$60(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$61(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$61(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$62(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$62(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$63(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$63(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$64(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$64(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$65(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$65(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$66(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$66(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$67(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$67(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$68(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$68(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$69(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$69(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$7(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$70(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$70(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$71(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$71(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$72(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$72(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$73(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$73(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$74(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$74(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$74(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$75(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$75(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$75(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$76(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$76(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$76(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$8(aCListenerS7S0101000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS7S0101000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0101000_2.class.getName());
            LIZ$9(aCListenerS7S0101000_2, view);
        }
    }

    public static void LIZ$1(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        C19713911xu c19713911xu = (C19713911xu) aCListenerS7S0101000_2.l0;
        Function1<? super C19714111xw, Unit> function1 = c19713911xu.c;
        if (function1 != null) {
            function1.invoke(((ArrayList) c19713911xu.b).get(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.CommentEditorLabelAdapter$onBindViewHolder$1", "com_bytedance_android_gamecp_business_comment_adapter_CommentEditorLabelAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C1366290lY8) aCListenerS7S0101000_2.l0).LIZLLL(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.pop.men.DuxPopoverFilterMenuView$addPopoverItems$1$1", "com_bytedance_dux_popover_menu_DuxPopoverFilterMenuView$addPopoverItems$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        FeedListProgressBar feedListProgressBar;
        int i;
        int i2;
        Function1<? super Boolean, Unit> function1;
        boolean z;
        aCListenerS7S0101000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (i = (feedListProgressBar = (FeedListProgressBar) aCListenerS7S0101000_2.l0).c) != (i2 = aCListenerS7S0101000_2.i1) && (function1 = feedListProgressBar.q) != null) {
            if (i2 > i) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.ui.api.FeedListProgressBar$createStoryProgressBar$1$1", "com_bytedance_ies_ugc_aweme_horizon_ui_api_FeedListProgressBar$createStoryProgressBar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            C21379918ew.LIZJ(aCListenerS7S0101000_2.i1, Boolean.FALSE, "return");
            ((RedPacketDetailPanel) aCListenerS7S0101000_2.l0).LIZJ.closePanel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.pa.RedPacketDetailPanel$initRetryPageListener$1", "com_ss_android_ugc_aweme_base_redpacket_panel_RedPacketDetailPanel$initRetryPageListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        C1046630dEY c1046630dEY = (C1046630dEY) aCListenerS7S0101000_2.l0;
        if (c1046630dEY != null) {
            InterfaceC1046640dEZ<InterfaceC1045840dDH> interfaceC1046640dEZ = c1046630dEY.c.get(Integer.valueOf(aCListenerS7S0101000_2.i1));
            if (interfaceC1046640dEZ != null) {
                interfaceC1046640dEZ.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.CommentDuxComponent$showActionGuideDialog$1$2$1", "com_ss_android_ugc_aweme_comment_ui_CommentDuxComponent$showActionGuideDialog$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C1HE2) aCListenerS7S0101000_2.l0).LIZIZ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.TransferLayout$4", "com_ss_android_ugc_aweme_commerce_sdk_gallery_transfer_TransferLayout$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C1358860lM9) aCListenerS7S0101000_2.l0).LLLLIL(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.bot13.OptionListViewHolder$bind$3", "com_ss_android_ugc_aweme_commercialize_views_bottomdialog_OptionListViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((TimeLockSelectFragment) aCListenerS7S0101000_2.l0).changeTimeLimit(aCListenerS7S0101000_2.i1, 15);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TimeLockSelectFragment$initView$1", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_fragment_TimeLockSelectFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((TimeLockSelectFragment) aCListenerS7S0101000_2.l0).changeTimeLimit(aCListenerS7S0101000_2.i1, 30);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TimeLockSelectFragment$initView$2", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_fragment_TimeLockSelectFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((TimeLockSelectFragment) aCListenerS7S0101000_2.l0).changeTimeLimit(aCListenerS7S0101000_2.i1, 40);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.TimeLockSelectFragment$initView$3", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_fragment_TimeLockSelectFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C1HDQ) aCListenerS7S0101000_2.l0).LIZIZ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.TransferLayout$4", "com_bytedance_android_gamecp_business_gallery_transfer_TransferLayout$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((Function1) aCListenerS7S0101000_2.l0).invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com3.gal.SearchPhotoVH$bindData$3", "com_ss_android_ugc_aweme_component_gallery_SearchPhotoVH$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        C0Y8Z c0y8z = (C0Y8Z) aCListenerS7S0101000_2.l0;
        int i = aCListenerS7S0101000_2.i1;
        Intrinsics.checkNotNull(view);
        c0y8z.LLLLIL(i, view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.AwemeCardListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_discover_alading_AwemeCardListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function2<Integer, View, Unit> function2 = ((C871160Xzj) aCListenerS7S0101000_2.l0).a;
        if (function2 != null) {
            Integer numValueOf = Integer.valueOf(aCListenerS7S0101000_2.i1);
            Intrinsics.checkNotNull(view);
            function2.invoke(numValueOf, view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.NewSlidePhotosAdapter$BaseSlideViewHolder$onBind$1$1", "com_ss_android_ugc_aweme_discover_widget_NewSlidePhotosAdapter$BaseSlideViewHolder$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C870030Xxu) aCListenerS7S0101000_2.l0).a.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchRecyclerImageAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_discover_widget_SearchRecyclerImageAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<Integer, Unit> function1 = ((C1243404mz) aCListenerS7S0101000_2.l0).a;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.DownloadListViewHolder$bind$1", "com_ss_android_ugc_aweme_enterprise_downloadlist_DownloadListViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<Integer, Unit> function1 = ((C1243404mz) aCListenerS7S0101000_2.l0).b;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.DownloadListViewHolder$bind$2", "com_ss_android_ugc_aweme_enterprise_downloadlist_DownloadListViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        StoryListProgressBar storyListProgressBar;
        int i;
        int i2;
        Function1<? super Boolean, Unit> function1;
        boolean z;
        aCListenerS7S0101000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (i = (storyListProgressBar = (StoryListProgressBar) aCListenerS7S0101000_2.l0).c) != (i2 = aCListenerS7S0101000_2.i1) && (function1 = storyListProgressBar.s) != null) {
            if (i2 > i) {
                z = true;
            } else {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar$createStoryProgressBar$1$2", "com_ss_android_ugc_aweme_familiar_feed_api_ui_StoryListProgressBar$createStoryProgressBar$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function2<? super Integer, ? super Boolean, Unit> function2 = ((FamiliarTitleBarMultiTab) aCListenerS7S0101000_2.l0).k;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1), Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.FamiliarTitleBarMultiTab$bindPagers$1$1$1", "com_ss_android_ugc_aweme_familiar_innerview_titlebar_FamiliarTitleBarMultiTab$bindPagers$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$29(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        C05J3.LIZIZ(aCListenerS7S0101000_2.i1, "close");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS7S0101000_2.l0).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.urgereply.UrgeReplyUtils$tryShowGuideDialog$1$1", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_urgereply_UrgeReplyUtils$tryShowGuideDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$30(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        C05J3.LIZIZ(aCListenerS7S0101000_2.i1, "button");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS7S0101000_2.l0).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.urgereply.UrgeReplyUtils$tryShowGuideDialog$content$1$3$1", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_urgereply_UrgeReplyUtils$tryShowGuideDialog$content$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Function1<Integer, Unit> click = ((FansGroupEmojiReplyState) aCListenerS7S0101000_2.l0).getClick();
            if (click != null) {
                click.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.FansGroupEmojiReplyCellUI$onBindState$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_FansGroupEmojiReplyCellUI$onBindState$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Function1<Integer, Unit> click = ((ReplyEmojiState) aCListenerS7S0101000_2.l0).getClick();
            if (click != null) {
                click.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.ReplyEmojiCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_ReplyEmojiCellUI$onBindState$lambda$1$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((ActivePublicGroupDialog) aCListenerS7S0101000_2.l0).setItemSelected(aCListenerS7S0101000_2.i1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.ActivePublicGroupDialog$initView$lambda$2$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_publc_ActivePublicGroupDialog$initView$lambda$2$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<? super Integer, Unit> function1 = ((C1289004uL) aCListenerS7S0101000_2.l0).b;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lab4.ui.DouLabDetailActivity$DouLabImageDetailAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_lab_ui_DouLabDetailActivity$DouLabImageDetailAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C10793043w) aCListenerS7S0101000_2.l0).setSelectIndex(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.MorePanelSelectorView$initChildViews$1$1", "com_ss_android_ugc_aweme_longervideo_landscape_view_MorePanelSelectorView$initChildViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((Function1) aCListenerS7S0101000_2.l0).invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.PoiPhotoTransitionPagerAdapter$PhotoVH$bindData$3", "com_ss_android_ugc_aweme_poi_photodraweeview_PoiPhotoTransitionPagerAdapter$PhotoVH$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C0OEV) aCListenerS7S0101000_2.l0).b.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sea1.PoiSearchTypeSelectAdapter$PoiSearchTypeSelectViewHolder$bind$1", "com_ss_android_ugc_aweme_poi_search_searchbar_PoiSearchTypeSelectAdapter$PoiSearchTypeSelectViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C1617960s63) aCListenerS7S0101000_2.l0).LJJ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.por.PortraitShareAdapter$getView$7", "com_bytedance_android_live_portrait_PortraitShareAdapter$getView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        C1376405Kd c1376405Kd = (C1376405Kd) aCListenerS7S0101000_2.l0;
        c1376405Kd.b.LIZ(c1376405Kd.a[aCListenerS7S0101000_2.i1]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.com4.CommentRateSubtitleAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_poi_ui_comment_CommentRateSubtitleAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        C05D3 c05d3 = (C05D3) aCListenerS7S0101000_2.l0;
        C05D2 c05d2 = c05d3.x;
        if (c05d2 != null) {
            c05d2.onItemClick(view, (String) c05d3.mItems.get(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.PickCollegeAdapter$1", "com_ss_android_ugc_aweme_profile_ui_PickCollegeAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C421380GXl) aCListenerS7S0101000_2.l0).LLLLJI(aCListenerS7S0101000_2.i1, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.ada.AICreationArtStyleAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_adapter_AICreationArtStyleAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        final C0GSJ c0gsj = (C0GSJ) aCListenerS7S0101000_2.l0;
        final int i = c0gsj.g;
        if (i == -1) {
            i = 0;
        }
        final int i2 = aCListenerS7S0101000_2.i1;
        c0gsj.g = i2;
        RecyclerView recyclerView = c0gsj.i;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.05cG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0gsj.notifyItemChanged(i2);
                    c0gsj.notifyItemChanged(i);
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSwitchPanelAdapter$CommonPortraitViewHolder$bind$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSwitchPanelAdapter$CommonPortraitViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        final C0GSJ c0gsj = (C0GSJ) aCListenerS7S0101000_2.l0;
        final int i = c0gsj.g;
        if (i == -1) {
            i = 0;
        }
        final int i2 = aCListenerS7S0101000_2.i1;
        c0gsj.g = i2;
        RecyclerView recyclerView = c0gsj.i;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.05cH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0gsj.notifyItemChanged(i2);
                    c0gsj.notifyItemChanged(i);
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSwitchPanelAdapter$LoadingPortraitViewHolder$bind$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSwitchPanelAdapter$LoadingPortraitViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) throws Resources.NotFoundException {
        ViewPager viewPager = ((AICreationCreatePanelSceneFullScreen) aCListenerS7S0101000_2.l0).g;
        String simpleName = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(aCListenerS7S0101000_2.i1, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelSceneFullScreen$initTabLayout$2$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelSceneFullScreen$initTabLayout$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<? super Integer, Unit> function1 = ((CoCreatorRoleSelectRecyclerView) aCListenerS7S0101000_2.l0).c;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.ui.CoCreatorRoleSelectRecyclerView$MyAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_shortvideo_cocreate_ui_CoCreatorRoleSelectRecyclerView$MyAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<? super Integer, Unit> function1 = ((C0R2Z) aCListenerS7S0101000_2.l0).d;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        ((C0R2Z) aCListenerS7S0101000_2.l0).LLLLIL(aCListenerS7S0101000_2.i1);
        ((C0R2Z) aCListenerS7S0101000_2.l0).notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.the.ada.ThemeTitleAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_shortvideo_dylite_theme_adapter_ThemeTitleAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function2<? super Integer, ? super String, Unit> function2 = ((C1264104qK) aCListenerS7S0101000_2.l0).b;
        if (function2 != null) {
            Integer numValueOf = Integer.valueOf(aCListenerS7S0101000_2.i1);
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(((C1264104qK) aCListenerS7S0101000_2.l0).a, aCListenerS7S0101000_2.i1);
            if (orNull == null) {
                orNull = "";
            }
            function2.invoke(numValueOf, orNull);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.ima25.ImageItemAdapter$onBindViewHolder$1", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepicker_ImageItemAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<? super Integer, Unit> function1 = ((TeenRecommendWorkAdapter) aCListenerS7S0101000_2.l0).x;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.ui.ada.TeenRecommendWorkAdapter$onBindBasicViewHolder$1", "com_ss_android_ugc_aweme_teen_recommendfeed_ui_adapter_TeenRecommendWorkAdapter$onBindBasicViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        C1410405Xf c1410405Xf = (C1410405Xf) aCListenerS7S0101000_2.l0;
        InterfaceC1410305Xe interfaceC1410305Xe = c1410405Xf.a;
        int i = aCListenerS7S0101000_2.i1;
        interfaceC1410305Xe.LJIILL(i, (String) ((ArrayList) c1410405Xf.c).get(i));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tex.CoverTitleListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_cover_text_CoverTitleListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((InterfaceC1255904p0) aCListenerS7S0101000_2.l0).onItemClick(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.sou3.SoundEffectViewHolder$bind$1", "com_ss_android_ugc_aweme_tools_infini_music_soundeffect_SoundEffectViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((InterfaceC1255904p0) aCListenerS7S0101000_2.l0).LIZ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.sou3.SoundEffectViewHolder$bind$2", "com_ss_android_ugc_aweme_tools_infini_music_soundeffect_SoundEffectViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) throws Resources.NotFoundException {
        ViewPager viewPager = ((AICreationScene) aCListenerS7S0101000_2.l0).d;
        String simpleName = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(aCListenerS7S0101000_2.i1, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AICreationScene$addTabs$1", "com_ss_android_ugc_gamora_recorder_aicreation_AICreationScene$addTabs$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((Function1) aCListenerS7S0101000_2.l0).invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits41.ChannelCardViewNew41$setClickItem$1$1", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits41_ChannelCardViewNew41$setClickItem$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!C1428205bh.LIZ(view, 1200L)) {
            C1427705bc c1427705bc = (C1427705bc) aCListenerS7S0101000_2.l0;
            c1427705bc.a.onChannelClicked(c1427705bc.f.get(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ui.bar6.ShareChannelAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_sharer_ui_bar_ShareChannelAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!C1428205bh.LIZ(view, 1200L)) {
            C1427905be c1427905be = (C1427905be) aCListenerS7S0101000_2.l0;
            c1427905be.a.onChannelClicked(c1427905be.b.get(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ui.sideslip.SideslipShareChannelAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_sharer_ui_sideslip_SideslipShareChannelAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1 function1 = (Function1) aCListenerS7S0101000_2.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.fee2.CoiFeedBackView$bindData$1$1$1", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_feedback_CoiFeedBackView$bindData$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        C1099804Bt.b = aCListenerS7S0101000_2.i1;
        ((C1099804Bt) aCListenerS7S0101000_2.l0).notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.mir6.v.ada.BrowseRecyclerViewAdapter$onBindViewHolder$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_mirror_view_adapter_BrowseRecyclerViewAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((AbstractActivityC817640Vvb) aCListenerS7S0101000_2.l0).LJIIJ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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

    public static void LIZ$66(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C0RTO) aCListenerS7S0101000_2.l0).b.onItemClick(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.mim1.personalEffect.PersonalEffectViewHolder$bind$1", "com_ss_android_ugc_aweme_sticker_types_mimoji_personalEffect_PersonalEffectViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$67(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((AbstractActivityC817670Vve) aCListenerS7S0101000_2.l0).LJI(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdopen.im.BaseBDWebAuthorizeActivity$3", "com_bytedance_sdk_account_bdopen_impl_BaseBDWebAuthorizeActivity$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C1447350nes) aCListenerS7S0101000_2.l0).b.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.livesource.bro.pre2.w.focus.CardScrollerAdapter$onBindViewHolder$1", "com_bytedance_android_livesource_broadcast_preview_widget_focus_CardScrollerAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        int i = aCListenerS7S0101000_2.i1;
        C13434057l c13434057l = (C13434057l) aCListenerS7S0101000_2.l0;
        if (i != c13434057l.c) {
            c13434057l.b.LIZ(i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.vip.ada.EmojiBubbleAdapter$onBindViewHolder$1", "com_bytedance_android_live_vip_adapter_EmojiBubbleAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        aCListenerS7S0101000_2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0N5E c0n5e = (C0N5E) aCListenerS7S0101000_2.l0;
        int i = aCListenerS7S0101000_2.i1;
        int i2 = ChannelBaseVH.g;
        String simpleName = null;
        c0n5e.i2(i, jCurrentTimeMillis, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.vie.Channel41VH$1$1", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_viewholder_Channel41VH$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C13432057j) aCListenerS7S0101000_2.l0).b.LIZIZ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.vip.ada.EmojiScriptAdapter$onBindViewHolder$1", "com_bytedance_android_live_vip_adapter_EmojiScriptAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$72(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((Function1) aCListenerS7S0101000_2.l0).invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gal.PhotoViewHolder$bindData$3", "com_ss_android_ugc_aweme_gallery_PhotoViewHolder$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$73(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) throws Resources.NotFoundException {
        String simpleName;
        ViewPager viewPager = ((MDTopTabView) aCListenerS7S0101000_2.l0).e;
        if (viewPager != null) {
            viewPager.setCurrentItem(aCListenerS7S0101000_2.i1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.tab3.MDTopTabView$addNewTab$itemView$1$1", "com_ss_android_ugc_aweme_dsp_tabs_MDTopTabView$addNewTab$itemView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$74(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((C10794043x) aCListenerS7S0101000_2.l0).setSelectIndex(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.v.MorePanelSelectorView$initChildViews$1$1", "com_ss_android_ugc_aweme_back_ground_play_view_MorePanelSelectorView$initChildViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$75(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1 function1 = (Function1) aCListenerS7S0101000_2.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.com3.PoiAddressEntryListView$bindData$2$2", "com_bytedance_locallife_host_poi_view_tempo_component_PoiAddressEntryListView$bindData$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$76(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        C058K c058k = ((BadMemberListAdapterOld) aCListenerS7S0101000_2.l0).a;
        String simpleName = null;
        if (c058k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            c058k = null;
        }
        c058k.LIZ(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.ada.BadMemberListAdapterOld$onBindViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_detail_adapter_BadMemberListAdapterOld$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        ((MediaSelectMainPagerView) aCListenerS7S0101000_2.l0).LIZLLL(aCListenerS7S0101000_2.i1, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.v.in.pager.MediaSelectMainPagerView$initTabLayout$1$1", "com_bytedance_creativex_mediaimport_view_internal_pager_MediaSelectMainPagerView$initTabLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        String str;
        String jumpUrl = ((GroupMemberLabelStruct) aCListenerS7S0101000_2.l0).getJumpUrl();
        if (IMExtensionsKt.isNonNullOrEmpty(jumpUrl)) {
            if (aCListenerS7S0101000_2.i1 == 1) {
                str = "group_chat";
            } else {
                str = "group_chat_member_list";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jumpUrl);
            sb.append("&enter_from=");
            sb.append(str);
            C1726060uuP.LIZIZ(StringBuilderCache.release(sb), "high_value_fans_rule_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.man.GroupMemberTagHelper$bindHighFansTag$listener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_manager_GroupMemberTagHelper$bindHighFansTag$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$21(Y.ACListenerS7S0101000_2 r8, android.view.View r9) {
        /*
            java.lang.Object r3 = r8.l0
            com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity r3 = (com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity) r3
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            java.lang.Object r5 = r8.l0
            com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity r5 = (com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity) r5
            int r1 = r8.i1
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r5.getClass()
            r4 = 0
            r6 = 0
            if (r0 == 0) goto L5b
            r0.intValue()
            int r0 = r0.intValue()
            int r0 = r0 / 1000
            int r0 = r0 / 60
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L5b
            int r0 = r1.intValue()
        L36:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7[r6] = r0
            r0 = 2131821410(0x7f110362, float:1.9275562E38)
            java.lang.String r1 = r5.getString(r0, r7)
            X.1DSc r0 = r2.LIZ
            r0.LIZ = r1
            r0 = 2131821414(0x7f110366, float:1.927557E38)
            java.lang.String r0 = r5.getString(r0)
            r2.LIZIZ(r0, r4)
            r0 = 1201(0x4b1, float:1.683E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r0, r2)
            r0.show()
            goto L5e
        L5b:
            r0 = 15
            goto L36
        L5e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Laa
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto Lb6
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Laa
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Laa
            if (r0 == 0) goto Lb6
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Laa
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Laa
            r2.<init>()     // Catch: java.lang.Exception -> Laa
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Laa
            r2.append(r0)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Laa
            r2.append(r0)     // Catch: java.lang.Exception -> Laa
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Laa
            if (r9 == 0) goto L97
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Laa
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Laa
        L97:
            r2.append(r4)     // Catch: java.lang.Exception -> Laa
            r2.append(r1)     // Catch: java.lang.Exception -> Laa
            r2.append(r3)     // Catch: java.lang.Exception -> Laa
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Laa
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Laa
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Laa
            return
        Laa:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.dav.AdvancedEditorActivity$setupComponents$2$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_davinci_AdvancedEditorActivity$setupComponents$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS7S0101000_2.LIZ$21(Y.ACListenerS7S0101000_2, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS7S0101000_2 r9, android.view.View r10) {
        /*
            r9.getClass()
            r8 = 1
            if (r10 == 0) goto L1f
            java.util.WeakHashMap<android.view.View, java.lang.Long> r7 = X.C1265704qa.LIZ
            java.lang.Object r2 = r7.get(r10)
            java.lang.Long r2 = (java.lang.Long) r2
            long r5 = java.lang.System.nanoTime()
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 / r0
            if (r2 != 0) goto L42
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r7.put(r10, r0)
        L1f:
            java.lang.Object r2 = r9.l0
            com.bytedance.android.horizon.progress.view.RectListProgressBar r2 = (com.bytedance.android.horizon.progress.view.RectListProgressBar) r2
            int r1 = r2.c
            int r0 = r9.i1
            if (r1 == r0) goto L56
            kotlin.jvm.functions.Function1 r2 = r2.getOnProgressBarSelected()
            if (r2 == 0) goto L56
            int r1 = r9.i1
            java.lang.Object r0 = r9.l0
            com.bytedance.android.horizon.progress.view.RectListProgressBar r0 = (com.bytedance.android.horizon.progress.view.RectListProgressBar) r0
            int r0 = r0.c
            if (r1 > r0) goto L3a
            r8 = 0
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            r2.invoke(r0)
            goto L56
        L42:
            long r0 = r2.longValue()
            long r3 = r5 - r0
            r1 = 1200(0x4b0, double:5.93E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L56
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r7.put(r10, r0)
            goto L1f
        L56:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> La5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La5
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Exception -> La5
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> La5
            if (r10 == 0) goto L88
            goto L8a
        L88:
            r0 = 0
            goto L92
        L8a:
            java.lang.Class r0 = r10.getClass()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> La5
        L92:
            r2.append(r0)     // Catch: java.lang.Exception -> La5
            r2.append(r1)     // Catch: java.lang.Exception -> La5
            r2.append(r3)     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> La5
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> La5
            r0.LIZ(r1)     // Catch: java.lang.Exception -> La5
            return
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.hor.progress.v.RectListProgressBar$createItemProgressBar$$inlined$apply$lambda$1"
            java.lang.String r2 = "com_bytedance_android_horizon_progress_view_RectListProgressBar$createItemProgressBar$$inlined$apply$lambda$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS7S0101000_2.LIZ$3(Y.ACListenerS7S0101000_2, android.view.View):void");
    }

    public static void LIZ$35(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        if (((C1478005jj) aCListenerS7S0101000_2.l0).c.contains(Integer.valueOf(aCListenerS7S0101000_2.i1))) {
            ((C1478005jj) aCListenerS7S0101000_2.l0).c.remove(Integer.valueOf(aCListenerS7S0101000_2.i1));
        } else {
            ((C1478005jj) aCListenerS7S0101000_2.l0).c.add(Integer.valueOf(aCListenerS7S0101000_2.i1));
        }
        ((C1478005jj) aCListenerS7S0101000_2.l0).notifyItemChanged(aCListenerS7S0101000_2.i1);
        C1478005jj c1478005jj = (C1478005jj) aCListenerS7S0101000_2.l0;
        Function1<? super AdFeedbackTag, Unit> function1 = c1478005jj.a;
        if (function1 != null) {
            function1.invoke(c1478005jj.b.get(aCListenerS7S0101000_2.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.fee2.LiveFeedbackManagerImpl$LiveFeedbackReasonAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_live_ad_feedback_LiveFeedbackManagerImpl$LiveFeedbackReasonAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String string;
        Bundle extras;
        aCListenerS7S0101000_2.getClass();
        HashMap map = new HashMap();
        map.put("click_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("immerse_playlet_icon_click", map, "com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment", "com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment$initBottomView$5", "com_ss_android_ugc_aweme_playlet_cinema_PlayletCinemaFragment$initBottomView$5__onClick$___twin___", "(Landroid/view/View;)V", "0");
        C05FR.LIZIZ.put(Integer.valueOf(aCListenerS7S0101000_2.i1), Boolean.FALSE);
        FragmentActivity fragmentActivityRequireActivity = ((PlayletCinemaFragment) aCListenerS7S0101000_2.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Intent intent = ((PlayletCinemaFragment) aCListenerS7S0101000_2.l0).requireActivity().getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("previous_page")) == null) {
            string = "";
        }
        String simpleName = null;
        C1297390jl0.LIZ(fragmentActivityRequireActivity, string, ((PlayletCinemaFragment) aCListenerS7S0101000_2.l0).requireActivity().getIntent().getBooleanExtra("need_show_top_tab", false), true, null);
        ((PlayletCinemaFragment) aCListenerS7S0101000_2.l0).requireActivity().finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.PlayletCinemaFragment$initBottomView$5", "com_ss_android_ugc_aweme_playlet_cinema_PlayletCinemaFragment$initBottomView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) ((C1509505oo) aCListenerS7S0101000_2.l0).d).iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(new C207595165e(0, 0L, string, 0, 0, null, null, null, 508));
        }
        new PoiPreviewDialog(((C1509505oo) aCListenerS7S0101000_2.l0).a, new C165W(arrayList, null, null, null, false, null, null, null, 2046), true, R.drawable.__res_0x7f084d2d, null, null).show(aCListenerS7S0101000_2.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.up.ChooseImageAdapter$bindImageViewHolder$1", "com_ss_android_ugc_aweme_poi_ui_upload_ChooseImageAdapter$bindImageViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function2<Integer, a3, Unit> function2 = ((C1263704qG) aCListenerS7S0101000_2.l0).c;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aCListenerS7S0101000_2.i1), ((C1263704qG) aCListenerS7S0101000_2.l0).b.get(aCListenerS7S0101000_2.i1));
        }
        ((C1263704qG) aCListenerS7S0101000_2.l0).d = Integer.valueOf(aCListenerS7S0101000_2.i1);
        ((C1263704qG) aCListenerS7S0101000_2.l0).notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.GenresAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_GenresAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        Function1<Boolean, Unit> onProgressBarSelected;
        boolean z;
        aCListenerS7S0101000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            TeenListProgressBar teenListProgressBar = (TeenListProgressBar) aCListenerS7S0101000_2.l0;
            if (teenListProgressBar.c != aCListenerS7S0101000_2.i1 && (onProgressBarSelected = teenListProgressBar.getOnProgressBarSelected()) != null) {
                if (aCListenerS7S0101000_2.i1 > ((TeenListProgressBar) aCListenerS7S0101000_2.l0).c) {
                    z = true;
                } else {
                    z = false;
                }
                onProgressBarSelected.invoke(Boolean.valueOf(z));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar$createStoryProgressBar$1$2", "com_ss_android_ugc_aweme_teen_commonfeed_photos_widget_TeenListProgressBar$createStoryProgressBar$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        MutableLiveData<Integer> mutableLiveData;
        aCListenerS7S0101000_2.getClass();
        Boolean boolLIZIZ = UiExtKt.LIZIZ(view);
        if (boolLIZIZ != null) {
            boolLIZIZ.booleanValue();
            C1300704wE c1300704wE = (C1300704wE) ((TeenMineWorkViewHolder) aCListenerS7S0101000_2.l0).h.getValue();
            if (c1300704wE != null && (mutableLiveData = c1300704wE.a) != null) {
                mutableLiveData.setValue(Integer.valueOf(aCListenerS7S0101000_2.i1));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.awe113.min73.wor19.TeenMineWorkViewHolder$bind$1", "com_ss_android_ugc_aweme_teen_profile_awemelist_mine_work_TeenMineWorkViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String title;
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenGuidePageAgeScopeInfoItem teenAgeScopeInfo = ((TeenGuidePageConfItem) aCListenerS7S0101000_2.l0).getTeenAgeScopeInfo();
        if (teenAgeScopeInfo == null || (title = teenAgeScopeInfo.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("selected_age", title);
        eventMapBuilderNewBuilder.appendParam("position", aCListenerS7S0101000_2.i1 + 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_content_landing_page_click_content", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.intro.TeenViewHolder", "com.ss.android.ugc.aweme.teen.profile.intro.TeenViewHolder$bind$1$1$1", "com_ss_android_ugc_aweme_teen_profile_intro_TeenViewHolder$bind$1$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.int14.TeenViewHolder$bind$1$1$1", "com_ss_android_ugc_aweme_teen_profile_intro_TeenViewHolder$bind$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$54(Y.ACListenerS7S0101000_2 r9, android.view.View r10) {
        /*
            java.lang.Object r0 = r9.l0
            X.0SN2 r0 = (X.C0SN2) r0
            androidx.fragment.app.FragmentActivity r3 = com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r0)
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            java.lang.Object r5 = r9.l0
            X.0SN2 r5 = (X.C0SN2) r5
            int r1 = r9.i1
            androidx.fragment.app.FragmentActivity r7 = com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r5)
            r0 = 1
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r4 = 0
            r8 = 0
            if (r0 == 0) goto L64
            r0.intValue()
            int r0 = r0.intValue()
            int r0 = r0 / 1000
            int r0 = r0 / 60
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L64
            int r0 = r1.intValue()
        L3b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r8] = r0
            r0 = 2131821410(0x7f110362, float:1.9275562E38)
            java.lang.String r1 = r7.getString(r0, r6)
            X.1DSc r0 = r2.LIZ
            r0.LIZ = r1
            androidx.fragment.app.FragmentActivity r1 = com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r5)
            r0 = 2131821414(0x7f110366, float:1.927557E38)
            java.lang.String r0 = r1.getString(r0)
            r2.LIZIZ(r0, r4)
            r0 = 1201(0x4b1, float:1.683E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r0, r2)
            r0.show()
            goto L67
        L64:
            r0 = 15
            goto L3b
        L67:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb3
            if (r0 == 0) goto Lbf
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb3
            if (r0 == 0) goto Lbf
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb3
            r2.<init>()     // Catch: java.lang.Exception -> Lb3
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb3
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Exception -> Lb3
            r2.append(r0)     // Catch: java.lang.Exception -> Lb3
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb3
            if (r10 == 0) goto La0
            java.lang.Class r0 = r10.getClass()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb3
        La0:
            r2.append(r4)     // Catch: java.lang.Exception -> Lb3
            r2.append(r1)     // Catch: java.lang.Exception -> Lb3
            r2.append(r3)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb3
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb3
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb3
            return
        Lb3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.adv.v2.scenes.ConsoleScene$createConsoleBar$1$2"
            java.lang.String r2 = "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_scenes_ConsoleScene$createConsoleBar$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS7S0101000_2.LIZ$54(Y.ACListenerS7S0101000_2, android.view.View):void");
    }

    public static void LIZ$55(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        aCListenerS7S0101000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C05BR c05br = (C05BR) aCListenerS7S0101000_2.l0;
            c05br.b.LIZ(((RecCoverTitleBean) ((ArrayList) ((C05BR) aCListenerS7S0101000_2.l0).c).get(aCListenerS7S0101000_2.i1)).getId(), ((RecCoverTitleBean) ((ArrayList) c05br.c).get(aCListenerS7S0101000_2.i1)).getContent());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.RecommendTitleAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_RecommendTitleAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        Integer value;
        FragmentActivity fragmentActivity;
        C05IM c05im;
        List<String> mutableList;
        FragmentActivity fragmentActivity2;
        C05IM c05im2;
        MutableLiveData<Integer> mutableLiveData;
        aCListenerS7S0101000_2.getClass();
        C1371305Ie c1371305Ie = (C1371305Ie) aCListenerS7S0101000_2.l0;
        c1371305Ie.getClass();
        Context context = c1371305Ie.itemView.getContext();
        String simpleName = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && (c05im2 = (C05IM) ViewModelProviders.of(fragmentActivity2).get(C05IM.class)) != null && (mutableLiveData = c05im2.b) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (C1831560xeZ.LIZ(((C1371305Ie) aCListenerS7S0101000_2.l0).itemView.getContext(), value)) {
            C1371305Ie c1371305Ie2 = (C1371305Ie) aCListenerS7S0101000_2.l0;
            c1371305Ie2.getClass();
            Context context2 = c1371305Ie2.itemView.getContext();
            if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (c05im = (C05IM) ViewModelProviders.of(fragmentActivity).get(C05IM.class)) != null) {
                int i = aCListenerS7S0101000_2.i1;
                c05im.c = true;
                List<String> value2 = c05im.a.getValue();
                if (value2 != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2);
                    if (mutableList != null) {
                        mutableList.remove(i);
                    }
                } else {
                    mutableList = null;
                }
                c05im.a.setValue(mutableList);
                String str = C1848800y6N.LIZ;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("click_type", "delete");
                C1866710yZG.LJFF("click_keywords_settings", c1849320y7D.builder());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.pri16.ada.KeyWordViewHolder$bind$2", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_adapter_KeyWordViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String simpleName;
        if (((C05N5) aCListenerS7S0101000_2.l0).LJ.isGroupExpanded(aCListenerS7S0101000_2.i1)) {
            ((C05N5) aCListenerS7S0101000_2.l0).LJ.collapseGroup(aCListenerS7S0101000_2.i1);
        } else {
            ((C05N5) aCListenerS7S0101000_2.l0).LJ.expandGroup(aCListenerS7S0101000_2.i1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.dia1.ada.PoorExpandableListViewAdapter$getGroupView$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_diagnose_adapter_PoorExpandableListViewAdapter$getGroupView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        boolean z;
        Function0<Boolean> function0 = ((C0N56) aCListenerS7S0101000_2.l0).i;
        if (function0 != null && !function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z) {
            ((C0N56) aCListenerS7S0101000_2.l0).i2(aCListenerS7S0101000_2.i1, System.currentTimeMillis(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.vie.leg8.Channel31LiveVH$1$1", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_viewholder_legou_Channel31LiveVH$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS7S0101000_2 aCListenerS7S0101000_2, View view) {
        String aid;
        String simpleName;
        String aid2;
        Iterator<C05JL> it = ((C144S) aCListenerS7S0101000_2.l0).b.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().LJ) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i > -1) {
            ((C144S) aCListenerS7S0101000_2.l0).b.get(i).LJ = false;
            ((C144S) aCListenerS7S0101000_2.l0).notifyItemChanged(i, "click");
        }
        int i2 = aCListenerS7S0101000_2.i1;
        String str = "";
        if (i2 != i) {
            ((C144S) aCListenerS7S0101000_2.l0).b.get(i2).LJ = true;
            ((C144S) aCListenerS7S0101000_2.l0).notifyItemChanged(aCListenerS7S0101000_2.i1, "click");
            Function3<Integer, String, String, Unit> function3 = ((C144S) aCListenerS7S0101000_2.l0).b.get(aCListenerS7S0101000_2.i1).LJFF;
            if (function3 != null) {
                Integer numValueOf = Integer.valueOf(aCListenerS7S0101000_2.i1);
                Aweme aweme = ((C144S) aCListenerS7S0101000_2.l0).b.get(aCListenerS7S0101000_2.i1).LIZLLL;
                if (aweme != null && (aid2 = aweme.getAid()) != null) {
                    str = aid2;
                }
                function3.invoke(numValueOf, str, "selected");
            }
        } else {
            Function3<Integer, String, String, Unit> function32 = ((C144S) aCListenerS7S0101000_2.l0).b.get(i2).LJFF;
            if (function32 != null) {
                Integer numValueOf2 = Integer.valueOf(aCListenerS7S0101000_2.i1);
                Aweme aweme2 = ((C144S) aCListenerS7S0101000_2.l0).b.get(aCListenerS7S0101000_2.i1).LIZLLL;
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    str = aid;
                }
                function32.invoke(numValueOf2, str, "unselected");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0101000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.EcomGiftListAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomgiftlist_EcomGiftListAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S0101000_2(int i, Object obj, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
