package Y;

import X.AnonymousClass0528;
import X.AnonymousClass0595;
import X.C050A;
import X.C054Z;
import X.C0L1S;
import X.C0VSS;
import X.C0XNL;
import X.C0ZAP;
import X.C1030900cpB;
import X.C1373505Ja;
import X.C1707300uQ9;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C192426109t;
import X.C1954007eJ;
import X.C2261751DXu;
import X.C2264081Dcp;
import X.C565400Lzj;
import X.C835770Wjk;
import X.C926510a6o;
import X.C926730a7A;
import X.InterfaceC13345054a;
import X.InterfaceC1477705jg;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.broadcast.dialog.PreviewCommonBlockDialog;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.view.LiveOnlineAvatarView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.dsl.view.VideoPlayViewProvider;
import com.bytedance.android.livesdk.chatroom.end.LandscapeFullPlayVideoActivity;
import com.bytedance.android.livesdk.chatroom.end.dynamic.SecurityDynamicGenerator;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonBubble;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopDymallRecommendPresenter;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestPhotoViewHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel$upsertWatchLaterData$1;
import com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableTransformBarView;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.DescView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes23.dex */
public class ACListenerS0S1200000_2 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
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
        }
    }

    public static final void onClick$0(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$0(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$1(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$10(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$11(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$12(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$13(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$14(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$15(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$16(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$17(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$18(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$19(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$2(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$20(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$21(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$22(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$23(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$24(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$25(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$26(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$27(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$27(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$28(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$28(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$29(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$29(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$3(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$30(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$30(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$31(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$31(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$32(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$32(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$33(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$33(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$34(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$34(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$35(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$35(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$36(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$36(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$37(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$37(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$38(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$38(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$39(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$39(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$4(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$40(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$40(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$41(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$41(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$5(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$6(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$7(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$8(aCListenerS0S1200000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS0S1200000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1200000_2.class.getName());
            LIZ$9(aCListenerS0S1200000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1200000_2.l1)) {
            SmartRouter.buildRoute(((View) aCListenerS0S1200000_2.l2).getContext(), aCListenerS0S1200000_2.s0).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.FormatLiveBottomNoticeUI$onViewCreated$$inlined$setDebounceClickListener$1", "com_bytedance_android_format_live_rips_interaction_nocleanscreen_FormatLiveBottomNoticeUI$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        if (!AnonymousClass0528.LIZ((View) aCListenerS0S1200000_2.l1)) {
            SmartRouter.buildRoute(((View) aCListenerS0S1200000_2.l2).getContext(), aCListenerS0S1200000_2.s0).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.chsi_auth.ChsiAuthCenterDialogFragment$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_chsi_auth_ChsiAuthCenterDialogFragment$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1200000_2.l1)) {
            ((C1030900cpB) aCListenerS0S1200000_2.l2).h2(aCListenerS0S1200000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediumCollectViewHolderV2$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolderV2$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1200000_2.l1)) {
            ((C1030900cpB) aCListenerS0S1200000_2.l2).h2(aCListenerS0S1200000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediumCollectViewHolderV2$bindView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_favorites_viewholder_MediumCollectViewHolderV2$bindView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS0S1200000_2 r4, android.view.View r5) {
        /*
            java.lang.Object r3 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardCellUI r3 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardCellUI) r3
            java.lang.Object r2 = r4.l2
            android.view.View r2 = (android.view.View) r2
            com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel r1 = r3.getViewModel()
            if (r1 == 0) goto L1b
            java.lang.String r0 = r4.s0
            boolean r1 = r1.il1(r0)
            r0 = 1
            if (r1 != r0) goto L1b
        L17:
            r3.setCheck(r2, r0)
            goto L1d
        L1b:
            r0 = 0
            goto L17
        L1d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L6c
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L78
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L6c
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L78
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L6c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6c
            r2.<init>()     // Catch: java.lang.Exception -> L6c
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6c
            r2.append(r0)     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L6c
            r2.append(r0)     // Catch: java.lang.Exception -> L6c
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L6c
            if (r5 == 0) goto L4f
            goto L51
        L4f:
            r0 = 0
            goto L59
        L51:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L6c
        L59:
            r2.append(r0)     // Catch: java.lang.Exception -> L6c
            r2.append(r1)     // Catch: java.lang.Exception -> L6c
            r2.append(r3)     // Catch: java.lang.Exception -> L6c
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L6c
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L6c
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L6c
            return
        L6c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardCellUI$bindInvitee$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_recommendgroupinvitecard_RecommendGroupInviteCardCellUI$bindInvitee$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S1200000_2.LIZ$18(Y.ACListenerS0S1200000_2, android.view.View):void");
    }

    public static void LIZ$23(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String aid;
        String simpleName;
        aCListenerS0S1200000_2.getClass();
        Aweme aweme = ((ScheduledPublishBottomView) aCListenerS0S1200000_2.l1).a;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C2264081Dcp.LIZIZ(aid, aCListenerS0S1200000_2.s0, "close");
        ((DuxBasicPanel) aCListenerS0S1200000_2.l2).dismissAllowingStateLoss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView$showReviewInfoPanel$1", "com_ss_android_ugc_aweme_ml_video_creation_impl_scheduledpublish_ScheduledPublishBottomView$showReviewInfoPanel$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder = (ChooseMusicGeneralViewHolder) aCListenerS0S1200000_2.l1;
        chooseMusicGeneralViewHolder.b.LJII((MusicBuzModel) aCListenerS0S1200000_2.l2, chooseMusicGeneralViewHolder);
        SmartRouter.buildRoute(((ChooseMusicGeneralViewHolder) aCListenerS0S1200000_2.l1).itemView.getContext(), aCListenerS0S1200000_2.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.ada.vie.ChooseMusicGeneralViewHolder$showAndBindImageTag$1$1$1", "com_ss_android_ugc_aweme_music_uipack_adapter_viewholder_ChooseMusicGeneralViewHolder$showAndBindImageTag$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$25(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        InterfaceC1477705jg interfaceC1477705jg;
        C926510a6o c926510a6o = (C926510a6o) aCListenerS0S1200000_2.l1;
        T t2 = c926510a6o.a;
        if (t2 != 0 && (interfaceC1477705jg = c926510a6o.C) != null) {
            interfaceC1477705jg.onClick((View) aCListenerS0S1200000_2.l2, (Aweme) t2, aCListenerS0S1200000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.NearbyStaggeredGridLiveViewHolder$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_NearbyStaggeredGridLiveViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$26(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        InterfaceC1477705jg interfaceC1477705jg = (InterfaceC1477705jg) aCListenerS0S1200000_2.l1;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClick(view, (Aweme) ((C926730a7A) aCListenerS0S1200000_2.l2).a, aCListenerS0S1200000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.PoiRegionViewHolder$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_PoiRegionViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((PlayableTransformBarView) aCListenerS0S1200000_2.l1).D1((AwemeRawAd) aCListenerS0S1200000_2.l2, aCListenerS0S1200000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableTransformBarView$setTransformBarClickListener$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableTransformBarView$setTransformBarClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$29(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((PoiPublishExtension) aCListenerS0S1200000_2.l1).LJJ(aCListenerS0S1200000_2.s0, "quit");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1200000_2.l2).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$openConflictDialog$2", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$openConflictDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$30(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((PoiPublishExtension) aCListenerS0S1200000_2.l1).LJJ(aCListenerS0S1200000_2.s0, "quit");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1200000_2.l2).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$openConflictDialog$5", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$openConflictDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$31(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((PoiPublishExtension) aCListenerS0S1200000_2.l1).LJJ(aCListenerS0S1200000_2.s0, "pending");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1200000_2.l2).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$openConflictDialog$actionView$1$leftListener$1", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$openConflictDialog$actionView$1$leftListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        String str = aCListenerS0S1200000_2.s0;
        if (str != null) {
            HostProxy.getHostService().getActionHandleService().handle((Context) aCListenerS0S1200000_2.l2, C835770Wjk.LIZIZ(str));
        }
        InterfaceC13345054a action = ((C054Z) aCListenerS0S1200000_2.l1).getAction();
        if (action != null) {
            action.onClick();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.promotelist.PermissionView$3", "com_bytedance_android_gamecp_business_promotelist_PermissionView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((DescView) aCListenerS0S1200000_2.l1).LIZ((Aweme) aCListenerS0S1200000_2.l2, aCListenerS0S1200000_2.s0, "detail_blank");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.DescView$bind$1", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_DescView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((DescView) aCListenerS0S1200000_2.l1).LIZ((Aweme) aCListenerS0S1200000_2.l2, aCListenerS0S1200000_2.s0, "detail_text");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.DescView$bind$2", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_DescView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((DescView) aCListenerS0S1200000_2.l1).LIZ((Aweme) aCListenerS0S1200000_2.l2, aCListenerS0S1200000_2.s0, "detail_text");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.DescView$bind$3", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_DescView$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((DescView) aCListenerS0S1200000_2.l1).LIZ((Aweme) aCListenerS0S1200000_2.l2, aCListenerS0S1200000_2.s0, "detail_text");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.DescView$bind$4", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_DescView$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((DescView) aCListenerS0S1200000_2.l1).LIZ((Aweme) aCListenerS0S1200000_2.l2, aCListenerS0S1200000_2.s0, "detail_check");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.DescView$bind$5", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_DescView$bind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        VideoPlayViewProvider videoPlayViewProvider = (VideoPlayViewProvider) aCListenerS0S1200000_2.l1;
        Map map = (Map) aCListenerS0S1200000_2.l2;
        String str = aCListenerS0S1200000_2.s0;
        videoPlayViewProvider.getClass();
        VideoPlayViewProvider.LIZJ(str, "video_pause", map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dsl.v.VideoPlayViewProvider$bindPropData$3", "com_bytedance_android_livesdk_chatroom_dsl_view_VideoPlayViewProvider$bindPropData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        SecurityDynamicGenerator securityDynamicGenerator = (SecurityDynamicGenerator) aCListenerS0S1200000_2.l1;
        Map map = (Map) aCListenerS0S1200000_2.l2;
        String str = aCListenerS0S1200000_2.s0;
        securityDynamicGenerator.getClass();
        SecurityDynamicGenerator.LJ(str, "video_pause", map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.dy.SecurityDynamicGenerator$initPlayerView$3", "com_bytedance_android_livesdk_chatroom_end_dynamic_SecurityDynamicGenerator$initPlayerView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((ECShopDymallRecommendPresenter) aCListenerS0S1200000_2.l1).LLJJL(aCListenerS0S1200000_2.s0, (StoreV2ProductItemVO) aCListenerS0S1200000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ECShopDymallRecommendPresenter$attachToView$5$1$1", "com_bytedance_android_shopping_store_hybridproduct_presenter_ECShopDymallRecommendPresenter$attachToView$5$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        Function2<? super Integer, ? super String, Unit> function2 = ((C565400Lzj) aCListenerS0S1200000_2.l1).LIZJ;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(((InterestPhotoViewHolder) aCListenerS0S1200000_2.l2).getAdapterPosition()), aCListenerS0S1200000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.int27.al.gal.InterestPhotoViewHolder$onBind$2", "com_bytedance_ies_ugc_aweme_interest_album_gallery_InterestPhotoViewHolder$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        String str = aCListenerS0S1200000_2.s0;
        if (str != null && str.length() != 0 && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)) != null) {
            iBaseLiveActionHandler.handle(((PreviewCommonBlockDialog) aCListenerS0S1200000_2.l1).getContext(), aCListenerS0S1200000_2.s0);
        }
        Function0 function0 = (Function0) aCListenerS0S1200000_2.l2;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.PreviewCommonBlockDialog$initButton$1", "com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog$initButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        aCListenerS0S1200000_2.getClass();
        String simpleName = null;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog((Context) aCListenerS0S1200000_2.l1);
        } else {
            Context context = (Context) aCListenerS0S1200000_2.l1;
            String str = aCListenerS0S1200000_2.s0;
            final C0ZAP c0zap = (C0ZAP) aCListenerS0S1200000_2.l2;
            AccountProxyService.showLogin(context, str, "search_freq_control", null, new AccountProxyService.OnLoginCallback() { // from class: X.0YZ8
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C0ZHL c0zhlB0;
                    C874120YAt c874120YAt;
                    Object obj;
                    Object next;
                    if (AccountProxyService.userService().isLogin() && (c0zhlB0 = c0zap.B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            obj = null;
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C0Z4H) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next instanceof C0Z4H) {
                            obj = next;
                        }
                        C0Z4H c0z4h = (C0Z4H) obj;
                        if (c0z4h != null) {
                            c0z4h.LJJLIIIJL(new C1172030gUo(SearchRequestTrigger.LOGIN_SUCCESS).LIZIZ(), new HashMap());
                        }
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
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.VideoStatusViewModule$getLoginNeed$loginStatus$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_status_VideoStatusViewModule$getLoginNeed$loginStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$12(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        Context context;
        aCListenerS0S1200000_2.getClass();
        ALog.i("DyLiteHomePageSettingDialog", "setOnLeftBtnClickListener is called.");
        DyLiteHomePageSettingDialog dyLiteHomePageSettingDialog = (DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l1;
        String str = aCListenerS0S1200000_2.s0;
        DuxBasicPanel duxBasicPanel = (DuxBasicPanel) ((Ref.ObjectRef) aCListenerS0S1200000_2.l2).element;
        dyLiteHomePageSettingDialog.getClass();
        String simpleName = null;
        if (Intrinsics.areEqual(str, "select")) {
            if (duxBasicPanel != null) {
                duxBasicPanel.dismissAllowingStateLoss();
            }
        } else if (Intrinsics.areEqual(str, "notice")) {
            if (duxBasicPanel != null) {
                context = duxBasicPanel.getContext();
            } else {
                context = null;
            }
            dyLiteHomePageSettingDialog.LJ(context, "top_right", new ALambdaS833S0100000_2(duxBasicPanel, 215));
        }
        ((DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l1).LIZ("left");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl8.set.DyLiteHomePageSettingDialog$showLuckyBagPanel$1$1", "com_ss_android_ugc_aweme_dylite_homepage_setting_setting_DyLiteHomePageSettingDialog$showLuckyBagPanel$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$13(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        Context context;
        aCListenerS0S1200000_2.getClass();
        ALog.i("DyLiteHomePageSettingDialog", "setOnRightBtnClickListener is called.");
        DyLiteHomePageSettingDialog dyLiteHomePageSettingDialog = (DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l1;
        String str = aCListenerS0S1200000_2.s0;
        DuxBasicPanel duxBasicPanel = (DuxBasicPanel) ((Ref.ObjectRef) aCListenerS0S1200000_2.l2).element;
        dyLiteHomePageSettingDialog.getClass();
        String simpleName = null;
        if (Intrinsics.areEqual(str, "select")) {
            if (duxBasicPanel != null) {
                context = duxBasicPanel.getContext();
            } else {
                context = null;
            }
            dyLiteHomePageSettingDialog.LJ(context, "bottom", new ALambdaS833S0100000_2(duxBasicPanel, 216));
        } else if (Intrinsics.areEqual(str, "notice")) {
            if (duxBasicPanel != null) {
                duxBasicPanel.dismissAllowingStateLoss();
            }
            dyLiteHomePageSettingDialog.LIZLLL(str);
        }
        ((DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l1).LIZ("right");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl8.set.DyLiteHomePageSettingDialog$showLuckyBagPanel$1$2", "com_ss_android_ugc_aweme_dylite_homepage_setting_setting_DyLiteHomePageSettingDialog$showLuckyBagPanel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$14(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        aCListenerS0S1200000_2.getClass();
        ALog.i("DyLiteHomePageSettingDialog", "setOnCloseClickListener is called.");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1200000_2.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        ((DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l2).LIZ("close");
        ((DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l2).LIZLLL(aCListenerS0S1200000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl8.set.DyLiteHomePageSettingDialog$showLuckyBagPanel$3$1", "com_ss_android_ugc_aweme_dylite_homepage_setting_setting_DyLiteHomePageSettingDialog$showLuckyBagPanel$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$15(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        aCListenerS0S1200000_2.getClass();
        ALog.i("DyLiteHomePageSettingDialog", "setOutsideClickListener is called.");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS0S1200000_2.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        ((DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l2).LIZ("blank");
        ((DyLiteHomePageSettingDialog) aCListenerS0S1200000_2.l2).LIZLLL(aCListenerS0S1200000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl8.set.DyLiteHomePageSettingDialog$showLuckyBagPanel$4", "com_ss_android_ugc_aweme_dylite_homepage_setting_setting_DyLiteHomePageSettingDialog$showLuckyBagPanel$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String conversationId;
        aCListenerS0S1200000_2.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            C1726060uuP.LIZIZ(aCListenerS0S1200000_2.s0, "init_show_and_click");
            BaseContent baseContent = (BaseContent) aCListenerS0S1200000_2.l1;
            Message message = (Message) aCListenerS0S1200000_2.l2;
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("hit_words", C1854550yFe.LLIIZ(baseContent.getExtContent()));
            C1866710yZG.LJFF("im_block_click", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ut.TextReceiveInvalidViewHolder$initShowAndClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_utils_TextReceiveInvalidViewHolder$initShowAndClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        aCListenerS0S1200000_2.getClass();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema((Context) aCListenerS0S1200000_2.l1, Uri.parse(((CommonBubble) aCListenerS0S1200000_2.l2).getSchema()));
        }
        C1954007eJ.LIZLLL(aCListenerS0S1200000_2.s0, (CommonBubble) aCListenerS0S1200000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.BroadcastPopUpManager$directShowPopup$1", "com_bytedance_android_live_broadcast_BroadcastPopUpManager$directShowPopup$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$20(Y.ACListenerS0S1200000_2 r4, android.view.View r5) {
        /*
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.RecommendGroupInviteCardViewHolder r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.RecommendGroupInviteCardViewHolder) r0
            java.lang.Object r2 = r4.l2
            android.view.View r2 = (android.view.View) r2
            com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel r1 = r0.p4()
            if (r1 == 0) goto L26
            java.lang.String r0 = r4.s0
            boolean r0 = r1.il1(r0)
            r1 = 1
            if (r0 != r1) goto L26
        L17:
            r0 = 2131382845(0x7f0a523d, float:1.8386047E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.dux.widget.DuxCheckBox r0 = (com.bytedance.dux.widget.DuxCheckBox) r0
            if (r0 == 0) goto L28
            r0.setChecked(r1)
            goto L28
        L26:
            r1 = 0
            goto L17
        L28:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L77
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L83
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L77
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L83
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L77
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L77
            r2.<init>()     // Catch: java.lang.Exception -> L77
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L77
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L77
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L77
            if (r5 == 0) goto L5a
            goto L5c
        L5a:
            r0 = 0
            goto L64
        L5c:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L77
        L64:
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            r2.append(r1)     // Catch: java.lang.Exception -> L77
            r2.append(r3)     // Catch: java.lang.Exception -> L77
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L77
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L77
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L77
            return
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.RecommendGroupInviteCardViewHolder$bindInvitee$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_group_RecommendGroupInviteCardViewHolder$bindInvitee$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S1200000_2.LIZ$20(Y.ACListenerS0S1200000_2, android.view.View):void");
    }

    public static void LIZ$21(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((DuxBasicPanel) aCListenerS0S1200000_2.l1).dismiss();
        ((C050A) aCListenerS0S1200000_2.l2).onCloseClick();
        String str = aCListenerS0S1200000_2.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_page");
        eventMapBuilderNewBuilder.appendParam("button_name", "add_lvideo_homepage");
        eventMapBuilderNewBuilder.appendParam("section", "off");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent", "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent$showSpecificAddDialog$1", "com_ss_android_ugc_aweme_lvideo_theater_guide_TheaterGuideComponent$showSpecificAddDialog$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.gu.TheaterGuideComponent$showSpecificAddDialog$1", "com_ss_android_ugc_aweme_lvideo_theater_guide_TheaterGuideComponent$showSpecificAddDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        aCListenerS0S1200000_2.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (!AccountProxyService.userService().isLogin()) {
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", ((Aweme) aCListenerS0S1200000_2.l1).getAid());
                Bundle bundle = c0vss.LIZ;
                Context context = ((ActionPanel) aCListenerS0S1200000_2.l2).getContext();
                final String str = aCListenerS0S1200000_2.s0;
                final ActionPanel actionPanel = (ActionPanel) aCListenerS0S1200000_2.l2;
                final Aweme aweme = (Aweme) aCListenerS0S1200000_2.l1;
                AccountProxyService.showLogin(context, str, "long_press", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.05PP
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        ActionPanel actionPanel2 = actionPanel;
                        Aweme aweme2 = aweme;
                        String str2 = str;
                        actionPanel2.getClass();
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ActionPanel$upsertWatchLaterData$1(aweme2, actionPanel2, str2, null), 3, null);
                    }
                });
            } else {
                ActionPanel actionPanel2 = (ActionPanel) aCListenerS0S1200000_2.l2;
                Aweme aweme2 = (Aweme) aCListenerS0S1200000_2.l1;
                String str2 = aCListenerS0S1200000_2.s0;
                actionPanel2.getClass();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ActionPanel$upsertWatchLaterData$1(aweme2, actionPanel2, str2, null), 3, null);
            }
            ((ActionPanel) aCListenerS0S1200000_2.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.dis1.ui.ActionPanel$initWatchLaterBtn$2", "com_ss_android_ugc_aweme_ml_video_channel_dislike_ui_ActionPanel$initWatchLaterBtn$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS0S1200000_2 aCListenerS0S1200000_2, final View view) {
        aCListenerS0S1200000_2.getClass();
        String simpleName = null;
        if (!AccountProxyService.userService().isLogin()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String str = aCListenerS0S1200000_2.s0;
            final PadVideoCollectRepository padVideoCollectRepository = (PadVideoCollectRepository) aCListenerS0S1200000_2.l1;
            final C192426109t c192426109t = (C192426109t) aCListenerS0S1200000_2.l2;
            AccountProxyService.showLogin(currentActivity, str, "", null, new AccountProxyService.OnLoginCallback() { // from class: X.05Oi
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    if (!NoDoubleClickUtils.isDoubleClick(view)) {
                        padVideoCollectRepository.LIZ(c192426109t);
                    }
                }
            });
        } else if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((PadVideoCollectRepository) aCListenerS0S1200000_2.l1).LIZ((C192426109t) aCListenerS0S1200000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.ut.PadChannelToolUtils$setHolderCollectFunc$2$1", "com_ss_android_ugc_aweme_pad_impl_channel_utils_PadChannelToolUtils$setHolderCollectFunc$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        aCListenerS0S1200000_2.getClass();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema((Context) aCListenerS0S1200000_2.l1, Uri.parse(((CommonBubble) aCListenerS0S1200000_2.l2).getSchema()));
        }
        C1954007eJ.LIZLLL(aCListenerS0S1200000_2.s0, (CommonBubble) aCListenerS0S1200000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.BroadcastPopUpManager$realShow$1", "com_bytedance_android_live_broadcast_BroadcastPopUpManager$realShow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        String str;
        aCListenerS0S1200000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Context context = ((View) aCListenerS0S1200000_2.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (((C2261751DXu) aCListenerS0S1200000_2.l2).b > 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C0L1S.LIZ(context, str, aCListenerS0S1200000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.ShortVideoViewHolder$1", "com_ss_android_ugc_aweme_profile_adapter_ShortVideoViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        if (view == null) {
            aCListenerS0S1200000_2.getClass();
        } else if (Intrinsics.areEqual(aCListenerS0S1200000_2.s0, "im_push")) {
            if (((SettingChatProtocolActivity) aCListenerS0S1200000_2.l1).X3()) {
                boolean zIsChecked = ((SettingBottomPushSwitchDialog) aCListenerS0S1200000_2.l2).isChecked(view);
                if (zIsChecked) {
                    ((SettingChatProtocolActivity) aCListenerS0S1200000_2.l1).h4(zIsChecked);
                } else {
                    ((SettingChatProtocolActivity) aCListenerS0S1200000_2.l1).j4(zIsChecked);
                }
            }
        } else if (Intrinsics.areEqual(aCListenerS0S1200000_2.s0, "im_voip_push") && !PlatformAbility.LIZIZ.getAccount().LJI() && ((SettingChatProtocolActivity) aCListenerS0S1200000_2.l1).X3()) {
            boolean zIsChecked2 = ((SettingBottomPushSwitchDialog) aCListenerS0S1200000_2.l2).isChecked(view);
            if (zIsChecked2) {
                ((SettingChatProtocolActivity) aCListenerS0S1200000_2.l1).d4(zIsChecked2);
            } else {
                ((SettingChatProtocolActivity) aCListenerS0S1200000_2.l1).k4(zIsChecked2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$getImCallItemClick$mListener$1", "com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity$getImCallItemClick$mListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        C1707300uQ9 c1707300uQ9 = (C1707300uQ9) aCListenerS0S1200000_2.l1;
        RemoteImageView view2 = (RemoteImageView) aCListenerS0S1200000_2.l2;
        c1707300uQ9.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(view2, 52));
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HRV3 interactor is ");
        sb.append(((C1707300uQ9) aCListenerS0S1200000_2.l1).LJ);
        IMLog.LIZIZ("guyan", StringBuilderCache.release(sb));
        LikeClickInteractor likeClickInteractor = ((C1707300uQ9) aCListenerS0S1200000_2.l1).LJ;
        if (likeClickInteractor != null) {
            Context context = ((RemoteImageView) aCListenerS0S1200000_2.l2).getContext();
            String str = aCListenerS0S1200000_2.s0;
            Intrinsics.checkNotNull(str);
            likeClickInteractor.LIZJ(context, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.ope12.HadesGroupOperatorName$refreshItemUI$5$1", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_operator_HadesGroupOperatorName$refreshItemUI$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        ((XrRoomInfo) aCListenerS0S1200000_2.l1).getClass();
        String str = aCListenerS0S1200000_2.s0;
        if (Intrinsics.areEqual(str, "setRemoteVolume") || Intrinsics.areEqual(str, "setBackgroundVolume")) {
            String.valueOf(((AnonymousClass0595) aCListenerS0S1200000_2.l2).c.getText());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.inf7.XrDebugInfoAdapter$XrDebugInfoViewHolder$bindData$1", "com_bytedance_android_xr_business_helper_info_XrDebugInfoAdapter$XrDebugInfoViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        Function0<Unit> onClickAvatarCb = ((LiveOnlineAvatarView) aCListenerS0S1200000_2.l1).getOnClickAvatarCb();
        if (onClickAvatarCb != null) {
            onClickAvatarCb.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_room?room_id=");
        sb.append(aCListenerS0S1200000_2.s0);
        sb.append("&enter_from_merge=chat&enter_method=ktv_friend_live_link");
        String strRelease = StringBuilderCache.release(sb);
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(((HSImageView) aCListenerS0S1200000_2.l2).getContext(), Uri.parse(strRelease));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.LiveOnlineAvatarView$setRoomId$1$1", "com_bytedance_android_live_ktv_common_view_LiveOnlineAvatarView$setRoomId$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS0S1200000_2 aCListenerS0S1200000_2, View view) {
        String simpleName;
        HashMap map;
        String str = aCListenerS0S1200000_2.s0;
        if (str != null && (map = (HashMap) aCListenerS0S1200000_2.l1) != null) {
            ((LandscapeFullPlayVideoActivity) aCListenerS0S1200000_2.l2).getClass();
            map.put("click_position", "video_pause");
            if (str.length() > 0) {
                MiddlewareLiveLogger.inst().sendLog(str, map, Room.class);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1200000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LandscapeFullPlayVideoActivity$onCreate$playView$1$2", "com_bytedance_android_livesdk_chatroom_end_LandscapeFullPlayVideoActivity$onCreate$playView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S1200000_2(Context context, CommonBubble commonBubble, int i) {
        this.$t = i;
        this.l1 = context;
        this.l2 = commonBubble;
        this.s0 = "create_page";
    }

    public ACListenerS0S1200000_2(PlayableTransformBarView playableTransformBarView, AwemeRawAd awemeRawAd, int i) {
        this.$t = i;
        this.l1 = playableTransformBarView;
        this.l2 = awemeRawAd;
        this.s0 = "empty";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS0S1200000_2(com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog r2, com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog r3, java.lang.String r4, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.dux.panel.DuxBasicPanel> r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 12: goto L10;
                case 13: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l1 = r4
            r0.l2 = r2
            r0.s0 = r3
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.l1 = r2
            r0.s0 = r3
            r0.l2 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S1200000_2.<init>(com.ss.android.ugc.aweme.dylite_homepage_setting.setting.DyLiteHomePageSettingDialog, java.lang.String, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }

    public ACListenerS0S1200000_2(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
