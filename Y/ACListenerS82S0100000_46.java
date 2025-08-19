package Y;

import X.AbstractC2194381Anh;
import X.AnimationAnimationListenerC2183441AQp;
import X.C0MRZ;
import X.C0O4A;
import X.C0XNL;
import X.C1098904Bk;
import X.C10UV;
import X.C1363370lTQ;
import X.C1373505Ja;
import X.C1440650nU4;
import X.C14OX;
import X.C1723450uqC;
import X.C1827920xYh;
import X.C1882520yyl;
import X.C19258310Fu;
import X.C1AI1;
import X.C1AM1;
import X.C1AM2;
import X.C1AY4;
import X.C1AYB;
import X.C1AYH;
import X.C1AYN;
import X.C1AZ2;
import X.C1BN7;
import X.C1BRZ;
import X.C1BUP;
import X.C20300714Os;
import X.C2181321AIl;
import X.C2181751AKc;
import X.C2182331AMi;
import X.C2182511ANa;
import X.C2182981AOv;
import X.C2182991AOw;
import X.C2183631ARi;
import X.C2185271AXq;
import X.C2186281Aad;
import X.C2186741AbN;
import X.C2187001Abn;
import X.C2187041Abr;
import X.C2187081Abv;
import X.C2187571Aci;
import X.C2187591Ack;
import X.C2187861AdB;
import X.C2188011AdQ;
import X.C2188291Ads;
import X.C2189121AfD;
import X.C2189381Afd;
import X.C2189431Afi;
import X.C2189551Afu;
import X.C2189661Ag5;
import X.C2190161Agt;
import X.C2190321Ah9;
import X.C2190371AhE;
import X.C2190381AhF;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2192911AlK;
import X.C2193291Alw;
import X.C2194581Ao1;
import X.C2199591Aw6;
import X.C2207911BMs;
import X.C418600GMt;
import X.C685560Qo3;
import X.C713310Rri;
import X.C829490WZc;
import X.InterfaceC2181411AIu;
import X.InterfaceC2183321AQd;
import X.InterfaceC2186311Aag;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import X.InterfaceC2192231AkE;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2199861AwX;
import X.InterfaceC2209031BRa;
import X.InterfaceC790530Usy;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.method.ScrollingMovementMethod;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.LearningMidVideoCardHolder;
import com.bytedance.ies.ugc.aweme.learning.utils.PageJumper;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorCategoryListAdapter;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.CheckableImageButton;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.adjust.ui.ImageAdjustmentView;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellComponent;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicInfoPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.MusicLunaActivity;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragment;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListActivity;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment;
import com.ss.android.ugc.aweme.dsp.collect.OtherCollectActivity;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.EntranceUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.minibar.MiniBarUtil;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistEditBottomFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistShootBottomFragment;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropImageView;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropOverlayView;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import com.ss.android.ugc.aweme.interaction.clonex.compose.LightInteractView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistActivity;
import com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService;
import com.ss.android.ugc.aweme.miniluna.minibar.MinibarSceneTag;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.MusicListContext;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog;
import com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustScene;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniPinchImageView;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.TimeEditLayoutV2;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS52S0301000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ACListenerS82S0100000_46 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final float LIZIZ$45(float f) {
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    public static final void onClick$42(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ((UpdateAvatarDialog) aCListenerS82S0100000_46.l0).lambda$initAvatarView$9(view);
    }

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
        }
    }

    public ACListenerS82S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$0(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$1(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$1(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$10(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$10(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$11(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$11(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$12(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$12(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$13(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$13(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$14(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$14(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$15(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$15(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$16(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$16(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$17(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$17(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$18(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$18(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$19(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$19(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$2(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$2(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$20(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$20(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$21(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$21(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$22(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$22(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$23(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$23(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$24(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$24(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$25(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$25(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$27(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$26(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$28(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$27(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$29(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$28(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$3(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$3(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$30(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$29(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$31(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$30(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$32(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$31(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$33(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$32(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$34(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$33(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$35(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$34(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$36(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$35(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$37(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$36(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$38(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$37(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$39(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$38(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$4(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$4(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$40(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$39(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$41(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$40(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$43(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$41(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$44(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$42(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$45(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$43(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$46(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$44(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$47(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$46(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$5(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$5(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$6(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$6(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$7(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$7(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$8(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$8(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$9(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS82S0100000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS82S0100000_46.class.getName());
            LIZ$9(aCListenerS82S0100000_46, view);
        }
    }

    public static final void onClick$48(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        C2199591Aw6 c2199591Aw6 = (C2199591Aw6) aCListenerS82S0100000_46.l0;
        if (c2199591Aw6.r != null) {
            MDMediaStruct mDMediaStruct = c2199591Aw6.s;
            if (mDMediaStruct != null && mDMediaStruct.getFoldMusicInfo() != null) {
                c2199591Aw6.f4596t.Ub(c2199591Aw6, c2199591Aw6.r, !c2199591Aw6.s.getFoldMusicInfo().isMainData());
            } else {
                c2199591Aw6.f4596t.Ub(c2199591Aw6, c2199591Aw6.r, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$26(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) throws Resources.NotFoundException {
        C2182511ANa c2182511ANa = (C2182511ANa) aCListenerS82S0100000_46.l0;
        C713310Rri c713310Rri = (C713310Rri) c2182511ANa.LIZJ.getValue();
        if (c713310Rri != null && c713310Rri.LJI == 0) {
            return;
        }
        c2182511ANa.LJIJI.setCurrentItem(((Integer) view.getTag()).intValue());
        Fragment fragment = c2182511ANa.LJJIJIIJI.c;
        if (fragment == null || !(fragment instanceof C1AI1)) {
            return;
        }
        boolean z = c2182511ANa.LJJJJLI.c;
        C1827920xYh c1827920xYh = ((C1AI1) fragment).h;
        if (c1827920xYh == null) {
            return;
        }
        ((EffectModel) ((ArrayList) c1827920xYh.a).get(1)).isEnabled = z;
        c1827920xYh.notifyItemChanged(1);
    }

    public static void LIZ$0(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        LearningMidVideoCardHolder learningMidVideoCardHolder = (LearningMidVideoCardHolder) aCListenerS82S0100000_46.l0;
        Aweme aweme = learningMidVideoCardHolder.c;
        if (aweme != null) {
            Context context = learningMidVideoCardHolder.r2().getContext();
            Intrinsics.checkNotNull(context);
            C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
            c19258310Fu.LIZJ = "homepage_learn";
            c19258310Fu.LIZIZ.put("outer_type", "big_card");
            PageJumper.LIZJ(context, c19258310Fu.LIZ(), aweme, learningMidVideoCardHolder.q2().LJIIL);
            IPlayerManager iPlayerManager = learningMidVideoCardHolder.q2().LJIIL;
            if (iPlayerManager != null) {
                iPlayerManager.isPlaying();
            }
            LearningMob.LJ(learningMidVideoCardHolder.h.getScene(), aweme, learningMidVideoCardHolder.k2().Yk1(), learningMidVideoCardHolder.k2().Zk1(), "big_card", LearningMob.LIZIZ(learningMidVideoCardHolder.j2(), learningMidVideoCardHolder.d));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.vie.LearningMidVideoCardHolder$onBind$2", "com_bytedance_ies_ugc_aweme_learning_feed_card_viewholder_LearningMidVideoCardHolder$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        IMiniBarService miniBarUtil;
        MDLunaDataSource mDLunaDataSource;
        C2194581Ao1 c2194581Ao1LIZJ = ((MusicPlayHelper) aCListenerS82S0100000_46.l0).g.LIZJ();
        IPlayable lunaOriginData = null;
        if ((c2194581Ao1LIZJ instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1LIZJ) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        C2189121AfD c2189121AfD = new C2189121AfD(MinibarSceneTag.SEARCH, view);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniBarService.class, false);
        if (serviceFromMap != null) {
            miniBarUtil = (IMiniBarService) serviceFromMap;
        } else {
            miniBarUtil = new MiniBarUtil();
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        miniBarUtil.LIZ(context, lunaOriginData, ((MusicPlayHelper) aCListenerS82S0100000_46.l0).hl1(), c2189121AfD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS82S0100000_46.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.MusicPlayHelper$bindMinibar$1$3", "com_ss_android_ugc_aweme_discover_helper_MusicPlayHelper$bindMinibar$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        String str;
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0;
        feedCreateMusicPlaylistFragment.getClass();
        try {
            SongListInfo value = C2188011AdQ.LIZJ.getValue();
            if (value != null) {
                PageContext pageContext = feedCreateMusicPlaylistFragment.e;
                if (pageContext == null || (str = pageContext.a) == null) {
                    str = "feed_anchor_playlist_video_create_page";
                }
                new MusicPlaylistEditBottomFragment(value, feedCreateMusicPlaylistFragment, "settings", str, true, null, false).show(feedCreateMusicPlaylistFragment.requireFragmentManager(), feedCreateMusicPlaylistFragment.getTag());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.fee97", "stmoredbotfr", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$initView$2$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        Object second;
        PageContext pageContextLIZ;
        C2187861AdB c2187861AdB;
        MobParam mobParam;
        String str;
        MobParam mobParam2;
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0;
        feedCreateMusicPlaylistFragment.getClass();
        Pair pair = new Pair(feedCreateMusicPlaylistFragment.getContext(), C2188011AdQ.LIZJ.getValue());
        Object first = pair.getFirst();
        String simpleName = null;
        if (first != null && (second = pair.getSecond()) != null) {
            SongListInfo songListInfo = (SongListInfo) second;
            Context context = (Context) first;
            PageContext pageContext = feedCreateMusicPlaylistFragment.e;
            if (pageContext != null) {
                PageContext.CREATOR.getClass();
                pageContextLIZ = C2191591AjC.LIZ(pageContext);
                PageContext pageContext2 = feedCreateMusicPlaylistFragment.e;
                if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                    mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
                } else {
                    mobParam = null;
                }
                pageContextLIZ.c = mobParam;
                if (mobParam != null) {
                    String enterFrom = mobParam.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = "";
                    }
                    mobParam.setPreviousPage(enterFrom);
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    PageContext pageContext3 = feedCreateMusicPlaylistFragment.e;
                    if (pageContext3 == null || (str = pageContext3.a) == null) {
                        str = "feed_anchor_playlist_video_create_page";
                    }
                    mobParam3.setEnterFrom(str);
                }
                MobParam mobParam4 = pageContextLIZ.c;
                if (mobParam4 != null) {
                    mobParam4.setEnterMethod("cover");
                }
            } else {
                pageContextLIZ = null;
            }
            C2187591Ack.LIZ(context, songListInfo, pageContextLIZ, false);
            FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = feedCreateMusicPlaylistFragment.HV();
            if (feedCreateMusicPlaylistFragmentViewModelHV != null && (c2187861AdB = feedCreateMusicPlaylistFragmentViewModelHV.j) != null && c2187861AdB.LIZJ) {
                feedCreateMusicPlaylistFragmentViewModelHV.cl1(c2187861AdB);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$initView$3", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        Object second;
        PageContext pageContextLIZ;
        MobParam mobParam;
        String previousPage;
        String str;
        aCListenerS82S0100000_46.getClass();
        Pair pair = new Pair(((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).getContext(), "kTempMusicPlaylistID");
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0;
        Object first = pair.getFirst();
        String simpleName = null;
        if (first != null && (second = pair.getSecond()) != null) {
            String str2 = (String) second;
            Context context = (Context) first;
            PageContext pageContext = feedCreateMusicPlaylistFragment.e;
            if (pageContext != null) {
                PageContext.CREATOR.getClass();
                pageContextLIZ = C2191591AjC.LIZ(pageContext);
                MobParam mobParam2 = pageContextLIZ.c;
                if (mobParam2 != null) {
                    mobParam2.setEnterMethod("playlist_add_more");
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    mobParam3.setEmpty(C2188011AdQ.LIZIZ());
                }
                MobParam mobParam4 = pageContextLIZ.c;
                String str3 = "";
                if (mobParam4 != null) {
                    PageContext pageContext2 = feedCreateMusicPlaylistFragment.e;
                    if (pageContext2 == null || (str = pageContext2.a) == null) {
                        str = "";
                    }
                    mobParam4.setEnterFrom(str);
                }
                MobParam mobParam5 = pageContextLIZ.c;
                if (mobParam5 != null) {
                    PageContext pageContext3 = feedCreateMusicPlaylistFragment.e;
                    if (pageContext3 != null && (mobParam = pageContext3.c) != null && (previousPage = mobParam.getPreviousPage()) != null) {
                        str3 = previousPage;
                    }
                    mobParam5.setPreviousPage(str3);
                }
            } else {
                pageContextLIZ = null;
            }
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = feedCreateMusicPlaylistFragment.I;
            if (feedAnchorPlaylistVideoCreatePageReportData != null) {
                feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
            } else {
                feedAnchorPlaylistVideoCreatePageReportData = null;
            }
            C2187571Aci.LIZ(context, str2, 2, pageContextLIZ, null, feedAnchorPlaylistVideoCreatePageReportData, false, 176);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$initView$4", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        DmtToast.makeNeutralToast(((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).getContext(), ((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).getString(R.string.__res_0x7f116059)).show();
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = ((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).I;
        String simpleName = null;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        MusicLoggerUtil.LJIIZILJ("kTempMusicPlaylistID", "歌单内至少需有一首歌", "shoot", mapLIZJ, feedAnchorPlaylistVideoCreatePageReportData, "create_playlist");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$bindSelectList$1$2", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$bindSelectList$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        DmtToast.makeNeutralToast(((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).getContext(), ((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).getString(R.string.__res_0x7f116059)).show();
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = ((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).I;
        String simpleName = null;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        MusicLoggerUtil.LJIIZILJ("kTempMusicPlaylistID", "歌单内至少需有一首歌", "auto_product", mapLIZJ, feedAnchorPlaylistVideoCreatePageReportData, "create_playlist");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$bindSelectList$1$3", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$bindSelectList$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0;
        feedCreateMusicPlaylistFragment.getClass();
        try {
            new MusicPlaylistShootBottomFragment("kTempMusicPlaylistID", feedCreateMusicPlaylistFragment, false).show(feedCreateMusicPlaylistFragment.requireFragmentManager(), feedCreateMusicPlaylistFragment.getTag());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.fee97", "cpla5vibus", "java/lang/Exception", ProfileManager.VERSION);
        }
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = ((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).I;
        String simpleName = null;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        MusicLoggerUtil.LJIIZILJ("kTempMusicPlaylistID", "available", "shoot", mapLIZJ, feedAnchorPlaylistVideoCreatePageReportData, "create_playlist");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$bindSelectList$1$5", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$bindSelectList$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV;
        FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0;
        Context context = feedCreateMusicPlaylistFragment.getContext();
        if (context != null && (feedCreateMusicPlaylistFragmentViewModelHV = feedCreateMusicPlaylistFragment.HV()) != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Yk1(new ALambdaS518S0200000_46(feedCreateMusicPlaylistFragment, context, 33), new ALambdaS886S0100000_2(feedCreateMusicPlaylistFragment, 196));
        }
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = ((FeedCreateMusicPlaylistFragment) aCListenerS82S0100000_46.l0).I;
        String simpleName = null;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        MusicLoggerUtil.LJIIZILJ("kTempMusicPlaylistID", "available", "auto_product", mapLIZJ, feedAnchorPlaylistVideoCreatePageReportData, "create_playlist");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedCreateMusicPlaylistFragment$bindSelectList$1$6", "com_ss_android_ugc_aweme_dsp_anchor_FeedCreateMusicPlaylistFragment$bindSelectList$1$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String stringExtra;
        PageContext pageContextLIZ;
        AbstractC2194381Anh abstractC2194381Anh;
        String str;
        MinibarLogicCenter minibarLogicCenter;
        MobParam mobParam;
        String str2;
        MobParam mobParam2;
        MinibarLogicCenter minibarLogicCenter2;
        OtherCollectActivity otherCollectActivity = (OtherCollectActivity) aCListenerS82S0100000_46.l0;
        C2189551Afu c2189551Afu = otherCollectActivity.l;
        if (c2189551Afu != null && (minibarLogicCenter2 = c2189551Afu.e) != null) {
            minibarLogicCenter2.LJFF(otherCollectActivity);
        }
        OtherCollectActivity otherCollectActivity2 = (OtherCollectActivity) aCListenerS82S0100000_46.l0;
        Bundle bundle = new Bundle();
        Intent intent = ((OtherCollectActivity) aCListenerS82S0100000_46.l0).getIntent();
        String str3 = "";
        if (intent == null || (stringExtra = intent.getStringExtra("KEY_SINGLE_PLAYER_PAGE_TITLE")) == null) {
            stringExtra = "";
        }
        C2189431Afi.LJIIIIZZ(bundle, "KEY_SINGLE_PLAYER_PAGE_TITLE", stringExtra);
        PageContext pageContext = ((OtherCollectActivity) aCListenerS82S0100000_46.l0).c;
        String simpleName = null;
        if (pageContext != null) {
            PageContext.CREATOR.getClass();
            pageContextLIZ = C2191591AjC.LIZ(pageContext);
            OtherCollectActivity otherCollectActivity3 = (OtherCollectActivity) aCListenerS82S0100000_46.l0;
            PageContext pageContext2 = otherCollectActivity3.c;
            if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
            } else {
                mobParam = null;
            }
            pageContextLIZ.c = mobParam;
            if (mobParam != null) {
                PageContext pageContext3 = otherCollectActivity3.c;
                if (pageContext3 != null && (str2 = pageContext3.a) != null) {
                    str3 = str2;
                }
                mobParam.setEnterFrom(str3);
            }
        } else {
            pageContextLIZ = null;
        }
        C2189431Afi.LJII(bundle, "EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
        C2189551Afu c2189551Afu2 = ((OtherCollectActivity) aCListenerS82S0100000_46.l0).l;
        if (c2189551Afu2 != null && (minibarLogicCenter = c2189551Afu2.e) != null) {
            abstractC2194381Anh = minibarLogicCenter.k;
        } else {
            abstractC2194381Anh = null;
        }
        if (abstractC2194381Anh instanceof C2192911AlK) {
            str = "TYPE_CONTROLLER_MAIN";
        } else {
            str = "TYPE_CONTROLLER_SUB";
        }
        C2189431Afi.LJIIIIZZ(bundle, "KEY_PLAY_CONTROLLER_TYPE", str);
        otherCollectActivity2.c4(bundle, "click_button_bar");
        OtherCollectActivity otherCollectActivity4 = (OtherCollectActivity) aCListenerS82S0100000_46.l0;
        C2188291Ads.LIZIZ(otherCollectActivity4, bundle, otherCollectActivity4.n);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.OtherCollectActivity$setupMinibar$1$1", "com_ss_android_ugc_aweme_dsp_collect_OtherCollectActivity$setupMinibar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        C2189551Afu c2189551Afu = ((OtherCollectActivity) aCListenerS82S0100000_46.l0).l;
        String simpleName = null;
        if (c2189551Afu != null && (minibarLogicCenter = c2189551Afu.e) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null) {
            current = abstractC2194381Anh.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        C2189121AfD c2189121AfD = new C2189121AfD(MinibarSceneTag.NORMAL, view);
        MiniBarUtil miniBarUtil = new MiniBarUtil();
        OtherCollectActivity otherCollectActivity = (OtherCollectActivity) aCListenerS82S0100000_46.l0;
        miniBarUtil.LIZ(otherCollectActivity, lunaOriginData, otherCollectActivity.c, c2189121AfD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.OtherCollectActivity$setupMinibar$1$3", "com_ss_android_ugc_aweme_dsp_collect_OtherCollectActivity$setupMinibar$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        MDCollectFragment mDCollectFragment = (MDCollectFragment) aCListenerS82S0100000_46.l0;
        C2189661Ag5 c2189661Ag5 = mDCollectFragment.q;
        if (c2189661Ag5 != null) {
            c2189661Ag5.o = mDCollectFragment;
        }
        mDCollectFragment.showLoadingView();
        ((MDCollectFragment) aCListenerS82S0100000_46.l0).zV();
        MDPageKey mDPageKey = ((MDCollectFragment) aCListenerS82S0100000_46.l0).d;
        if (mDPageKey != null) {
            EntranceUtils entranceUtils = EntranceUtils.LIZ;
            String str = C2191621AjF.LIZJ(mDPageKey).LJ;
            entranceUtils.getClass();
            EntranceUtils.LIZ(mDPageKey, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.MDCollectFragment$mLoadErrorObserver$1$1", "com_ss_android_ugc_aweme_dsp_collect_MDCollectFragment$mLoadErrorObserver$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        C2190161Agt c2190161Agt = ((MusicLunaActivity) aCListenerS82S0100000_46.l0).h;
        String simpleName = null;
        if (c2190161Agt != null && (minibarLogicCenter = c2190161Agt.g) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null) {
            current = abstractC2194381Anh.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        C2189121AfD c2189121AfD = new C2189121AfD(MinibarSceneTag.NORMAL, view);
        MiniBarUtil miniBarUtil = new MiniBarUtil();
        MusicLunaActivity musicLunaActivity = (MusicLunaActivity) aCListenerS82S0100000_46.l0;
        miniBarUtil.LIZ(musicLunaActivity, lunaOriginData, musicLunaActivity.c, c2189121AfD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.MusicLunaActivity$setupMinibar$1$3", "com_ss_android_ugc_aweme_dsp_MusicLunaActivity$setupMinibar$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        BaseUserPlaylistViewModel baseUserPlaylistViewModel = ((UserPlaylistActivity) aCListenerS82S0100000_46.l0).w;
        String simpleName = null;
        if (baseUserPlaylistViewModel != null && (minibarLogicCenter = baseUserPlaylistViewModel.f) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null) {
            current = abstractC2194381Anh.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        C2189121AfD c2189121AfD = new C2189121AfD(MinibarSceneTag.NORMAL, view);
        MiniBarUtil miniBarUtil = new MiniBarUtil();
        UserPlaylistActivity userPlaylistActivity = (UserPlaylistActivity) aCListenerS82S0100000_46.l0;
        miniBarUtil.LIZ(userPlaylistActivity, lunaOriginData, userPlaylistActivity.c, c2189121AfD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.userplaylist.UserPlaylistActivity$initView$2$3", "com_ss_android_ugc_aweme_dsp_playlist_userplaylist_UserPlaylistActivity$initView$2$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        int size;
        DspParam dspParam;
        int iGl1;
        MDPlayerBaseViewModel mDPlayerBaseViewModel;
        PageParam pageParam;
        String disableDeleteBtnQueueName;
        DspPlaylist dspPlaylistLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = ((MDBasePlayerFragment) aCListenerS82S0100000_46.l0).LJLLLL();
        if (abstractC2194381AnhLJLLLL != null && (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL.LJIILIIL()) != null && (listLIZIZ = dspPlaylistLJIILIIL.LIZIZ()) != null) {
            size = listLIZIZ.size();
        } else {
            size = 0;
        }
        String simpleName = null;
        if (size > 0) {
            MDBasePlayerFragment mDBasePlayerFragment = (MDBasePlayerFragment) aCListenerS82S0100000_46.l0;
            if (mDBasePlayerFragment.z == null) {
                FragmentActivity fragmentActivityRequireActivity = ((MDBasePlayerFragment) aCListenerS82S0100000_46.l0).requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                mDBasePlayerFragment.z = new MDPlayQueueDialog(fragmentActivityRequireActivity, ((MDBasePlayerFragment) aCListenerS82S0100000_46.l0).LJLLLL(), ((MDBasePlayerFragment) aCListenerS82S0100000_46.l0).n);
            }
            MDBasePlayerFragment mDBasePlayerFragment2 = (MDBasePlayerFragment) aCListenerS82S0100000_46.l0;
            MDPlayQueueDialog mDPlayQueueDialog = mDBasePlayerFragment2.z;
            if (mDPlayQueueDialog != null) {
                mDPlayQueueDialog.setOnCleanListener(mDBasePlayerFragment2);
                mDPlayQueueDialog.setEnableSplit(mDBasePlayerFragment2.IV());
                mDPlayQueueDialog.setEnablePlayModeSwitch(mDBasePlayerFragment2.JV());
                Bundle arguments = mDBasePlayerFragment2.getArguments();
                if (arguments != null) {
                    dspParam = (DspParam) arguments.getParcelable("EXTRA_KEY_DSP_PARAM");
                } else {
                    dspParam = null;
                }
                if ((dspParam instanceof DspParam) && dspParam != null && (pageParam = dspParam.getPageParam()) != null && (disableDeleteBtnQueueName = pageParam.getDisableDeleteBtnQueueName()) != null) {
                    mDPlayQueueDialog.setDisableDeleteBtnQueueName(disableDeleteBtnQueueName);
                }
                C1363370lTQ c1363370lTQ = mDBasePlayerFragment2.f;
                if ((c1363370lTQ instanceof MDPlayerBaseViewModel) && (mDPlayerBaseViewModel = (MDPlayerBaseViewModel) c1363370lTQ) != null) {
                    iGl1 = mDPlayerBaseViewModel.gl1();
                } else {
                    iGl1 = 6;
                }
                mDPlayQueueDialog.setLoadMoreSize(iGl1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(mDPlayQueueDialog);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.ba.MDBasePlayerFragment$initView$1", "com_ss_android_ugc_aweme_dsp_playpage_base_MDBasePlayerFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        String str;
        aCListenerS82S0100000_46.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            RedPacketDetailPanel redPacketDetailPanel = (RedPacketDetailPanel) aCListenerS82S0100000_46.l0;
            redPacketDetailPanel.getClass();
            String detailPageMoreSchema = IMRedPacketCoverConfig.LIZ().getDetailPageMoreSchema();
            if (detailPageMoreSchema == null) {
                detailPageMoreSchema = "aweme://lynxview_popup/?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fmore-page%2Ftemplate.js&height_percent=100&width_percent=100&gravity=bottom&block_back_press=1&should_full_screen=1&mask_bg_color=00000033&use_screen_height=1&bdx_tag=spring_rp_send_lynx&bdx_launch_mode=remove_same_page";
            }
            C1440650nU4 c1440650nU4 = new C1440650nU4(detailPageMoreSchema);
            c1440650nU4.LIZLLL("merchant_id", "1200006765");
            c1440650nU4.LIZIZ(Constants.APP_ID, AppContextManager.INSTANCE.getAppId());
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(redPacketDetailPanel.LJJIJ().e.LIZ);
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            c1440650nU4.LIZLLL("chat_type", str);
            c1440650nU4.LIZLLL("redpacket_product_type", "私信红包");
            c1440650nU4.LIZLLL("page_name", "redpacket_detail");
            String strLJ = c1440650nU4.LJ();
            redPacketDetailPanel.LJJIL("chat_redpacket_detail_more_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_name", "redpacket_detail")));
            C0MRZ.LIZIZ("RedPacketDetailPanel", "more btn click");
            FragmentActivity fragmentActivity = redPacketDetailPanel.a;
            Intrinsics.checkNotNull(strLJ);
            C1AZ2.LIZIZ(fragmentActivity, strLJ, "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pa.RedPacketDetailPanel$refreshByData$2", "com_ss_android_ugc_aweme_fund_redpacket_panel_RedPacketDetailPanel$refreshByData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        RedPacketOverDuePanel redPacketOverDuePanel = (RedPacketOverDuePanel) aCListenerS82S0100000_46.l0;
        RedPacketOpenResponse redPacketOpenResponse = (RedPacketOpenResponse) ((LiveData) redPacketOverDuePanel.LJJI().h.getValue()).getValue();
        if (redPacketOpenResponse != null) {
            C0MRZ.LIZJ("SpringRedPacketOverDuePanel", "openDetailPanel by open");
            redPacketOverDuePanel.LJJIIJZLJL(C1AYH.LIZ(redPacketOpenResponse));
        } else {
            RedPacketDetailResponse value = redPacketOverDuePanel.LJJI().ql1().getValue();
            if (value != null) {
                C0MRZ.LIZJ("SpringRedPacketOverDuePanel", "openDetailPanel by detail");
                redPacketOverDuePanel.LJJIIJZLJL(value);
            } else {
                C0MRZ.LIZJ("SpringRedPacketOverDuePanel", "openDetailPanel fetch detail");
                redPacketOverDuePanel.LJJI().ql1().observe(redPacketOverDuePanel.a, new C1882520yyl(new ALambdaS930S0100000_46(redPacketOverDuePanel, 433)));
                ((LiveData) redPacketOverDuePanel.LJJI().j.getValue()).observe(redPacketOverDuePanel.a, new C1882520yyl(new ALambdaS930S0100000_46(redPacketOverDuePanel, 434)));
                redPacketOverDuePanel.LJJI().sl1();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pa.RedPacketOverDuePanel$initView$1", "com_ss_android_ugc_aweme_fund_redpacket_panel_RedPacketOverDuePanel$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String coverId;
        RedPacketInfo redPacketInfoLJJZZI;
        RedPacketDetailPanel redPacketDetailPanel = (RedPacketDetailPanel) aCListenerS82S0100000_46.l0;
        String simpleName = null;
        if (redPacketDetailPanel.T) {
            RedPacketCoverManageViewModel redPacketCoverManageViewModelLJIL = redPacketDetailPanel.LJIL();
            RedPacketDetailResponse value = ((RedPacketDetailPanel) aCListenerS82S0100000_46.l0).LJJIJ().ql1().getValue();
            if (value != null && (redPacketInfoLJJZZI = value.LJJZZI()) != null) {
                coverId = redPacketInfoLJJZZI.getCoverId();
            } else {
                coverId = null;
            }
            int status = RedPacketCoverManageRequest.OptType.RECEIVE.getStatus();
            Lazy<LruCache<String, RedPacketCoverManageResponse>> lazy = RedPacketCoverManageViewModel.d;
            redPacketCoverManageViewModelLJIL.Zk1(status, coverId, true);
        } else {
            redPacketDetailPanel.LJJJJI();
        }
        RedPacketDetailPanel redPacketDetailPanel2 = (RedPacketDetailPanel) aCListenerS82S0100000_46.l0;
        redPacketDetailPanel2.LJJIL("chat_redpacket_recv_page_fullcover_button_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_name", redPacketDetailPanel2.LJJIIJZLJL().getText().toString())));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pa.RedPacketDetailPanel$reFreshDiyView$1", "com_ss_android_ugc_aweme_fund_redpacket_panel_RedPacketDetailPanel$reFreshDiyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).v2();
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).u2();
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).z2("single");
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        ProfileNaviEditorViewModel profileNaviEditorViewModel = categoryViewHolder.c;
        InterfaceC2187131Ac0 interfaceC2187131Ac0 = categoryViewHolder.g;
        String simpleName = null;
        if (interfaceC2187131Ac0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCategory");
            interfaceC2187131Ac0 = null;
        }
        if (profileNaviEditorViewModel.nl1(interfaceC2187131Ac0.getGroupId()) != null) {
            ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder2 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
            ProfileNaviEditorViewModel profileNaviEditorViewModel2 = categoryViewHolder2.c;
            InterfaceC2187131Ac0 interfaceC2187131Ac02 = categoryViewHolder2.g;
            if (interfaceC2187131Ac02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                interfaceC2187131Ac02 = null;
            }
            C2187081Abv c2187081AbvSl1 = profileNaviEditorViewModel2.sl1(interfaceC2187131Ac02);
            if (c2187081AbvSl1 != null) {
                c2187081AbvSl1.LIZJ = null;
                InterfaceC2187131Ac0 interfaceC2187131Ac03 = categoryViewHolder2.g;
                if (interfaceC2187131Ac03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac03 = null;
                }
                String groupId = interfaceC2187131Ac03.getGroupId();
                if (groupId == null) {
                    InterfaceC2187131Ac0 interfaceC2187131Ac04 = categoryViewHolder2.g;
                    if (interfaceC2187131Ac04 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                        interfaceC2187131Ac04 = null;
                    }
                    groupId = interfaceC2187131Ac04.getKey();
                }
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                    concurrentHashMap.put(groupId, c2187081AbvSl1);
                }
                InterfaceC2187131Ac0 interfaceC2187131Ac05 = categoryViewHolder2.g;
                if (interfaceC2187131Ac05 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac05 = null;
                }
                categoryViewHolder2.s2(interfaceC2187131Ac05, -1);
            }
        }
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder3 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder3.o.setBackground(categoryViewHolder3.h);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).t2("single");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$4", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$33(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        LifecycleOwner viewLifecycleOwner;
        C1BN7 c1bn7;
        C1BUP c1bup;
        InterfaceC790530Usy interfaceC790530Usy;
        MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aCListenerS82S0100000_46.l0;
        mPFBottomTabComponent.getClass();
        boolean z = view instanceof InterfaceC2209031BRa;
        if (z && (interfaceC790530Usy = mPFBottomTabComponent.p) != null) {
            interfaceC790530Usy.LIZ(11, ((InterfaceC2209031BRa) view).getCurrentTabId());
        }
        Set<C1BRZ> set = mPFBottomTabComponent.f10371t;
        if (set != null) {
            Iterator<C1BRZ> it = set.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
        }
        String simpleName = null;
        if (z) {
            String currentTabId = ((InterfaceC2209031BRa) view).getCurrentTabId();
            IBusinessEnterEventConsumer.Companion companion = IBusinessEnterEventConsumer.j1;
            Fragment fragment = mPFBottomTabComponent.getFragment();
            if (fragment != null) {
                viewLifecycleOwner = fragment.getViewLifecycleOwner();
            } else {
                viewLifecycleOwner = null;
            }
            companion.getClass();
            IBusinessEnterEventConsumer.Companion.LIZ(viewLifecycleOwner).onCustomEvent(currentTabId, IBusinessEnterEventConsumer.Event.CLICK);
            C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(mPFBottomTabComponent.e, currentTabId);
            if (c2207911BMsLIZLLL != null) {
                c1bn7 = c2207911BMsLIZLLL.LJI;
            } else {
                c1bn7 = null;
            }
            if ((c1bn7 instanceof C1BUP) && (c1bup = (C1BUP) c1bn7) != null) {
                c1bup.LJIILJJIL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
                sb.append(',');
                if (view != 0) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.bot.MPFBottomTabComponent$buildTabViews$1", "com_ss_android_ugc_aweme_homepage_tab_bottom_MPFBottomTabComponent$buildTabViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        final CropImageView cropImageView = ((EditPreviewStickerSceneV2) aCListenerS82S0100000_46.l0).p;
        String simpleName = null;
        if (cropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
            cropImageView = null;
        }
        CropOverlayView cropOverlayView = cropImageView.f10914m;
        Intrinsics.checkNotNull(cropOverlayView);
        cropOverlayView.LIZIZ(false);
        cropImageView.s = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(320L);
        final float fMin = Math.min(cropImageView.l.getHeight() / cropImageView.f10914m.getCropWindowRect().width(), cropImageView.l.getWidth() / cropImageView.f10914m.getCropWindowRect().height());
        ValueAnimator valueAnimator = cropImageView.s;
        if (valueAnimator != null) {
            valueAnimator.setRepeatCount(0);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1AQX
                public final /* synthetic */ int b = 90;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Object animatedValue = animator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    float f = 1.0f - ((1.0f - fMin) * fFloatValue);
                    float f2 = 0 + (this.b * fFloatValue);
                    cropImageView.f10914m.setScaleX(f);
                    cropImageView.f10914m.setScaleY(f);
                    cropImageView.f10914m.setRotation(f2);
                    cropImageView.k.setRotation(f2);
                    cropImageView.k.setScaleX(f);
                    cropImageView.k.setScaleY(f);
                }
            });
            valueAnimator.start();
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.1AQa
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ int b = 90;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ValueAnimator valueAnimator2 = cropImageView.s;
                    if (valueAnimator2 != null) {
                        valueAnimator2.removeAllListeners();
                    }
                    cropImageView.s = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    int i;
                    boolean z;
                    float fWidth;
                    float fHeight;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    cropImageView.f10914m.setScaleX(1.0f);
                    cropImageView.f10914m.setScaleY(1.0f);
                    cropImageView.f10914m.setRotation(0.0f);
                    cropImageView.k.setRotation(0.0f);
                    cropImageView.k.setScaleX(1.0f);
                    cropImageView.k.setScaleY(1.0f);
                    cropImageView.f10914m.LIZIZ(true);
                    CropImageView cropImageView2 = cropImageView;
                    int i2 = this.b;
                    cropImageView2.getClass();
                    if (i2 < 0) {
                        i = (i2 % 360) + 360;
                    } else {
                        i = i2 % 360;
                    }
                    if (46 <= i && (i < 135 || (216 <= i && i < 305))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    RectF rectF = C1899160zPb.LIZJ;
                    CropOverlayView cropOverlayView2 = cropImageView2.f10914m;
                    Intrinsics.checkNotNull(cropOverlayView2);
                    rectF.set(cropOverlayView2.getCropWindowRect());
                    if (z) {
                        fWidth = rectF.height();
                    } else {
                        fWidth = rectF.width();
                    }
                    float f = fWidth / 2.0f;
                    if (z) {
                        fHeight = rectF.width();
                    } else {
                        fHeight = rectF.height();
                    }
                    float f2 = fHeight / 2.0f;
                    if (z) {
                        boolean z2 = cropImageView2.v;
                        cropImageView2.v = cropImageView2.w;
                        cropImageView2.w = z2;
                    }
                    cropImageView2.n.invert(cropImageView2.o);
                    float[] fArr = C1899160zPb.LIZLLL;
                    fArr[0] = rectF.centerX();
                    fArr[1] = rectF.centerY();
                    fArr[2] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[4] = 1.0f;
                    fArr[5] = 0.0f;
                    cropImageView2.o.mapPoints(fArr);
                    cropImageView2.u = (cropImageView2.u + i2) % 360;
                    cropImageView2.LJIIIZ(cropImageView2.getWidth(), cropImageView2.getHeight(), false, false);
                    Matrix matrix = cropImageView2.n;
                    float[] fArr2 = C1899160zPb.LJ;
                    matrix.mapPoints(fArr2, fArr);
                    float fSqrt = cropImageView2.z / ((float) Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
                    cropImageView2.z = fSqrt;
                    cropImageView2.z = Math.max(fSqrt, 1.0f);
                    cropImageView2.LJIIIZ(cropImageView2.getWidth(), cropImageView2.getHeight(), false, false);
                    cropImageView2.n.mapPoints(fArr2, fArr);
                    float fSqrt2 = (float) Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
                    float f3 = f * fSqrt2;
                    float f4 = f2 * fSqrt2;
                    float f5 = fArr2[0];
                    float f6 = fArr2[1];
                    rectF.set(f5 - f3, f6 - f4, f5 + f3, f6 + f4);
                    CropOverlayView cropOverlayView3 = cropImageView2.f10914m;
                    if (cropOverlayView3.y) {
                        cropOverlayView3.setCropWindowRect(C1899160zPb.LIZIZ);
                        cropOverlayView3.LIZLLL();
                        cropOverlayView3.invalidate();
                    }
                    cropImageView2.f10914m.setCropWindowRect(rectF);
                    cropImageView2.LJIIIZ(cropImageView2.getWidth(), cropImageView2.getHeight(), false, false);
                    cropImageView2.z = Math.min(cropImageView2.l.getWidth() / (cropImageView2.f10914m.getCropWindowRect().width() / cropImageView2.z), cropImageView2.l.getHeight() / (cropImageView2.f10914m.getCropWindowRect().height() / cropImageView2.z));
                    cropImageView2.LJIIIZ(cropImageView2.getWidth(), cropImageView2.getHeight(), false, false);
                    cropImageView2.LJIJI();
                    InterfaceC2183321AQd interfaceC2183321AQd = cropImageView2.e;
                    if (interfaceC2183321AQd != null) {
                        interfaceC2183321AQd.LIZLLL(true);
                    }
                    InterfaceC2183321AQd interfaceC2183321AQd2 = cropImageView2.e;
                    if (interfaceC2183321AQd2 != null) {
                        interfaceC2183321AQd2.LIZIZ();
                    }
                    cropImageView.invalidate();
                }
            });
        }
        EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aCListenerS82S0100000_46.l0;
        CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV2.f, editPreviewStickerSceneV2.c, "rotate");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.sce.EditPreviewStickerSceneV2$initView$6", "com_ss_android_ugc_aweme_infoSticker_customsticker_scene_EditPreviewStickerSceneV2$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        LightInteractView lightInteractView;
        C2183631ARi c2183631ARi;
        aCListenerS82S0100000_46.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (c2183631ARi = (lightInteractView = (LightInteractView) aCListenerS82S0100000_46.l0).r) != null) {
            if (c2183631ARi.LIZ.LIZJ) {
                InterfaceC2181411AIu onBtnClickListener = lightInteractView.getOnBtnClickListener();
                if (onBtnClickListener != null) {
                    Intrinsics.checkNotNull(view);
                    onBtnClickListener.LIZ(view, c2183631ARi.LIZ, ((LightInteractView) aCListenerS82S0100000_46.l0).p);
                }
                LightInteractView lightInteractView2 = (LightInteractView) aCListenerS82S0100000_46.l0;
                lightInteractView2.p = false;
                View view2 = lightInteractView2.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                InterfaceC2181411AIu onBtnClickListener2 = lightInteractView.getOnBtnClickListener();
                if (onBtnClickListener2 != null) {
                    Intrinsics.checkNotNull(view);
                    onBtnClickListener2.LIZJ(view, c2183631ARi.LIZ);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.LightInteractView$1", "com_ss_android_ugc_aweme_interaction_clonex_compose_LightInteractView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        LightInteractView lightInteractView;
        C2183631ARi c2183631ARi;
        ComposeUserModel composeUserModel;
        aCListenerS82S0100000_46.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (c2183631ARi = (lightInteractView = (LightInteractView) aCListenerS82S0100000_46.l0).r) != null && (composeUserModel = c2183631ARi.LIZ) != null) {
            if (composeUserModel.LIZJ) {
                InterfaceC2181411AIu onBtnClickListener = lightInteractView.getOnBtnClickListener();
                if (onBtnClickListener != null) {
                    Intrinsics.checkNotNull(view);
                    onBtnClickListener.LIZIZ(view, composeUserModel);
                }
                LightInteractView lightInteractView2 = (LightInteractView) aCListenerS82S0100000_46.l0;
                lightInteractView2.q = false;
                View view2 = lightInteractView2.h;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else if (composeUserModel.LJI()) {
                InterfaceC2181411AIu onBtnClickListener2 = ((LightInteractView) aCListenerS82S0100000_46.l0).getOnBtnClickListener();
                if (onBtnClickListener2 != null) {
                    Intrinsics.checkNotNull(view);
                    onBtnClickListener2.LIZLLL(view, composeUserModel);
                }
            } else {
                InterfaceC2181411AIu onBtnClickListener3 = ((LightInteractView) aCListenerS82S0100000_46.l0).getOnBtnClickListener();
                if (onBtnClickListener3 != null) {
                    Intrinsics.checkNotNull(view);
                    onBtnClickListener3.LJ(view, composeUserModel);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.LightInteractView$2", "com_ss_android_ugc_aweme_interaction_clonex_compose_LightInteractView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        C2189381Afd c2189381Afd = ((LunaUserPlaylistActivity) aCListenerS82S0100000_46.l0).k;
        String simpleName = null;
        if (c2189381Afd != null && (minibarLogicCenter = c2189381Afd.f) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null) {
            current = abstractC2194381Anh.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        C2189121AfD c2189121AfD = new C2189121AfD(MinibarSceneTag.NORMAL, view);
        MiniBarUtil miniBarUtil = new MiniBarUtil();
        LunaUserPlaylistActivity lunaUserPlaylistActivity = (LunaUserPlaylistActivity) aCListenerS82S0100000_46.l0;
        miniBarUtil.LIZ(lunaUserPlaylistActivity, lunaOriginData, lunaUserPlaylistActivity.c, c2189121AfD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.col1.LunaUserPlaylistActivity$initView$2$3", "com_ss_android_ugc_aweme_miniluna_collection_LunaUserPlaylistActivity$initView$2$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).w2();
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).u2();
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).z2("single");
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        ProfileNaviEditorViewModel profileNaviEditorViewModel = categoryViewHolder.c;
        InterfaceC2187131Ac0 interfaceC2187131Ac0 = categoryViewHolder.g;
        String simpleName = null;
        if (interfaceC2187131Ac0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCategory");
            interfaceC2187131Ac0 = null;
        }
        if (profileNaviEditorViewModel.nl1(interfaceC2187131Ac0.getGroupId()) != null) {
            ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder2 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
            ProfileNaviEditorViewModel profileNaviEditorViewModel2 = categoryViewHolder2.c;
            InterfaceC2187131Ac0 interfaceC2187131Ac02 = categoryViewHolder2.g;
            if (interfaceC2187131Ac02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                interfaceC2187131Ac02 = null;
            }
            C2187081Abv c2187081AbvSl1 = profileNaviEditorViewModel2.sl1(interfaceC2187131Ac02);
            if (c2187081AbvSl1 != null) {
                c2187081AbvSl1.LIZLLL = null;
                InterfaceC2187131Ac0 interfaceC2187131Ac03 = categoryViewHolder2.g;
                if (interfaceC2187131Ac03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac03 = null;
                }
                String groupId = interfaceC2187131Ac03.getGroupId();
                if (groupId == null) {
                    InterfaceC2187131Ac0 interfaceC2187131Ac04 = categoryViewHolder2.g;
                    if (interfaceC2187131Ac04 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                        interfaceC2187131Ac04 = null;
                    }
                    groupId = interfaceC2187131Ac04.getKey();
                }
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                    concurrentHashMap.put(groupId, c2187081AbvSl1);
                }
                InterfaceC2187131Ac0 interfaceC2187131Ac05 = categoryViewHolder2.g;
                if (interfaceC2187131Ac05 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac05 = null;
                }
                categoryViewHolder2.s2(interfaceC2187131Ac05, -1);
            }
        }
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder3 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder3.o.setBackground(categoryViewHolder3.h);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).t2("single");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$5", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        int itemCount;
        int iLLLLZ;
        int i;
        String simpleName;
        FpsRecyclerView fpsRecyclerView;
        C10UV c10uv;
        int childCount;
        OriginMusicListNewStyleFragment originMusicListNewStyleFragment = (OriginMusicListNewStyleFragment) aCListenerS82S0100000_46.l0;
        OriginMusicAdapter originMusicAdapter = originMusicListNewStyleFragment.E;
        if (originMusicAdapter != null) {
            itemCount = originMusicAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        OriginMusicAdapter originMusicAdapter2 = originMusicListNewStyleFragment.E;
        if (originMusicAdapter2 != null) {
            iLLLLZ = originMusicAdapter2.LLLLZ(originMusicListNewStyleFragment.f11373t);
        } else {
            iLLLLZ = -1;
        }
        int i2 = itemCount - iLLLLZ;
        if (originMusicListNewStyleFragment.u == -1) {
            FpsRecyclerView fpsRecyclerView2 = originMusicListNewStyleFragment.A;
            if (fpsRecyclerView2 != null && (childCount = fpsRecyclerView2.getChildCount()) != 0) {
                originMusicListNewStyleFragment.u = childCount;
                i = originMusicListNewStyleFragment.u;
            } else {
                i = 8;
            }
        } else {
            i = originMusicListNewStyleFragment.u;
        }
        if (i2 < i && (c10uv = originMusicListNewStyleFragment.G) != null) {
            c10uv.LJJIIJZLJL(false);
        }
        if (originMusicListNewStyleFragment.LLILLIZIL() && (fpsRecyclerView = originMusicListNewStyleFragment.A) != null) {
            ((C2181321AIl) originMusicListNewStyleFragment.f11371O.getValue()).LIZIZ(fpsRecyclerView, iLLLLZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.OriginMusicListNewStyleFragment$setupMusicPanelView$1$1", "com_ss_android_ugc_aweme_music_OriginMusicListNewStyleFragment$setupMusicPanelView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        C2181751AKc c2181751AKc;
        VEVideoCutterViewModel vEVideoCutterViewModel = ((C1AM1) aCListenerS82S0100000_46.l0).g;
        String simpleName = null;
        if (vEVideoCutterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
            vEVideoCutterViewModel = null;
        }
        VECutVideoPresenter vECutVideoPresenter = ((C1AM1) aCListenerS82S0100000_46.l0).b;
        if (vECutVideoPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            vECutVideoPresenter = null;
        }
        if (vECutVideoPresenter.LJII()) {
            c2181751AKc = new C2181751AKc(2, true);
        } else {
            c2181751AKc = new C2181751AKc(1, true);
        }
        vEVideoCutterViewModel.Yk1(c2181751AKc);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sce.CutVideoPreviewScene$onActivityCreated$2", "com_ss_android_ugc_aweme_shortvideo_cut_scene_CutVideoPreviewScene$onActivityCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        TimeEditLayoutV2 timeEditLayoutV2 = (TimeEditLayoutV2) aCListenerS82S0100000_46.l0;
        String simpleName = null;
        if (timeEditLayoutV2.p) {
            timeEditLayoutV2.LJ();
        } else {
            timeEditLayoutV2.p = true;
            timeEditLayoutV2.LJI();
            timeEditLayoutV2.a.onVideoPlay();
            StyleImageView styleImageView = timeEditLayoutV2.k;
            if (styleImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditPlayBtn");
                styleImageView = null;
            }
            FragmentActivity fragmentActivity = timeEditLayoutV2.c;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            styleImageView.setImageDrawable(fragmentActivity.getResources().getDrawable(R.drawable.__res_0x7f085c9a));
            Handler handler = timeEditLayoutV2.getHandler();
            if (handler != null) {
                handler.post(timeEditLayoutV2.f13952t);
            }
            VideoEditView videoEditView = timeEditLayoutV2.n;
            if (videoEditView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                videoEditView = null;
            }
            videoEditView.LJIL(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.TimeEditLayoutV2$initViews$3", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_TimeEditLayoutV2$initViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) throws Resources.NotFoundException {
        String simpleName;
        InterfaceC2186531Ab2 interfaceC2186531Ab2;
        ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).BV();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) view;
        imageView.clearColorFilter();
        Object tag = imageView.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        ProfileNaviEditorViewModel editorViewModel = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).getEditorViewModel();
        FragmentActivity fragmentActivityRequireActivity = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        List<InterfaceC2186531Ab2> highTabList = editorViewModel.Yk1(fragmentActivityRequireActivity).getHighTabList();
        if (highTabList != null && (interfaceC2186531Ab2 = highTabList.get(iIntValue)) != null) {
            ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0;
            profileNaviEditorFragment.getEditorViewModel().Pl1(interfaceC2186531Ab2.getKey());
            profileNaviEditorFragment.onHighTabEvent(interfaceC2186531Ab2.getKey(), "click");
            ((ViewPager) profileNaviEditorFragment._$_findCachedViewById(R.id.rze)).setCurrentItem(interfaceC2186531Ab2.LIZIZ());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ed.ProfileNaviEditorFragment$setRightTabListener$1", "com_bytedance_ies_ui_for_d_view_editor_ProfileNaviEditorFragment$setRightTabListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        OrderSideBarCellComponent orderSideBarCellComponent = (OrderSideBarCellComponent) aCListenerS82S0100000_46.l0;
        OrderSideBarCellViewModel orderSideBarCellViewModel = orderSideBarCellComponent.q;
        String simpleName = null;
        if (orderSideBarCellViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderSideBarCellViewModel");
            orderSideBarCellViewModel = null;
        }
        ((C0O4A) JediView.DefaultImpls.withState(orderSideBarCellComponent, orderSideBarCellViewModel, AFLambdaS386S0000000_28.get$arr$(28))).LJI();
        C829490WZc c829490WZc = ((OrderSideBarCellComponent) aCListenerS82S0100000_46.l0).r;
        if ((c829490WZc != null && !c829490WZc.LIZIZ()) || AccountProxyService.userService().isLogin()) {
            OrderSideBarCellComponent orderSideBarCellComponent2 = (OrderSideBarCellComponent) aCListenerS82S0100000_46.l0;
            OrderSideBarCellViewModel orderSideBarCellViewModel2 = orderSideBarCellComponent2.q;
            if (orderSideBarCellViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orderSideBarCellViewModel");
                orderSideBarCellViewModel2 = null;
            }
            JediView.DefaultImpls.withState(orderSideBarCellComponent2, orderSideBarCellViewModel2, new ALambdaS111S0110000_46(orderSideBarCellComponent2, false, 1));
        } else {
            ECALogService.INSTANCE.logINFO("OrderSideBarCellComponent", "not login, showLogin");
            Context context = ((OrderSideBarCellComponent) aCListenerS82S0100000_46.l0).a.LIZ.getContext();
            final OrderSideBarCellComponent orderSideBarCellComponent3 = (OrderSideBarCellComponent) aCListenerS82S0100000_46.l0;
            AccountProxyService.showLogin(context, "home_side_bar", "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.1AZo
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    ECALogService.INSTANCE.logINFO("OrderSideBarCellComponent", "login ResultOK");
                    OrderSideBarCellComponent orderSideBarCellComponent4 = orderSideBarCellComponent3;
                    OrderSideBarCellViewModel orderSideBarCellViewModel3 = orderSideBarCellComponent4.q;
                    if (orderSideBarCellViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("orderSideBarCellViewModel");
                        orderSideBarCellViewModel3 = null;
                    }
                    JediView.DefaultImpls.withState(orderSideBarCellComponent4, orderSideBarCellViewModel3, new ALambdaS111S0110000_46(orderSideBarCellComponent4, true, 1));
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    ECALogService.INSTANCE.logINFO("OrderSideBarCellComponent", "login ResultCancelled");
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.si.ce.OrderSideBarCellComponent$onViewCreated$2", "com_ss_android_ugc_aweme_commerce_sdk_sidebar_cell_OrderSideBarCellComponent$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).u2();
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder.f7813t.setVisibility(8);
        categoryViewHolder.y.setVisibility(8);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).w2();
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder2 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder2.q.setBackground(categoryViewHolder2.i);
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder3 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder3.s.setTextColor(categoryViewHolder3.k);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).f7813t.setVisibility(0);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).z2("gradient");
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).t2("gradient");
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).s.setText("渐变");
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).r.setVisibility(0);
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder4 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        ProfileNaviEditorViewModel profileNaviEditorViewModel = categoryViewHolder4.c;
        InterfaceC2187131Ac0 interfaceC2187131Ac0 = categoryViewHolder4.g;
        String simpleName = null;
        if (interfaceC2187131Ac0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCategory");
            interfaceC2187131Ac0 = null;
        }
        if (profileNaviEditorViewModel.nl1(interfaceC2187131Ac0.getGroupId()) != null) {
            ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder5 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
            C14OX c14ox = (C14OX) ((LinkedHashMap) categoryViewHolder5.d).get(categoryViewHolder5.f);
            if (c14ox != null) {
                int i = c14ox.LIZ;
                String str = c14ox.LIZJ.get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                Integer num = c14ox.LIZIZ.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                categoryViewHolder5.C2(num.intValue(), str);
                InterfaceC2187131Ac0 interfaceC2187131Ac02 = categoryViewHolder5.g;
                if (interfaceC2187131Ac02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac02 = null;
                }
                categoryViewHolder5.s2(interfaceC2187131Ac02, -1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$2", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        Long lValueOf;
        String str;
        String str2;
        String str3;
        String strInvoke;
        String str4;
        Integer numValueOf;
        Function1<? super Aweme, String> function1;
        MDMusic music;
        PlayListsViewModel playListsViewModelV = ((SearchPlayMusicInfoPresenter) aCListenerS82S0100000_46.l0).V();
        String simpleName = null;
        if (playListsViewModelV != null) {
            Context context = ((SearchPlayMusicInfoPresenter) aCListenerS82S0100000_46.l0).getQContext().context();
            Intrinsics.checkNotNullParameter(context, "context");
            playListsViewModelV.k = true;
            MobParam mobParam = new MobParam();
            mobParam.buildPageName("music_songlist");
            mobParam.buildEnterFrom("general_search");
            mobParam.buildEnterMethod("music_songlist");
            mobParam.buildQueueName("music_songlist");
            PageParam pageParam = new PageParam();
            pageParam.buildPageTitle("音乐");
            pageParam.buildEnableShoot(MusicListContext.LIZJ().LIZ());
            pageParam.buildEnablePreload(false);
            pageParam.buildReleaseWhenExit(false);
            DspParam.CREATOR.getClass();
            C2193291Alw c2193291Alw = new C2193291Alw();
            c2193291Alw.LIZ(mobParam);
            c2193291Alw.LIZIZ(pageParam);
            DspParam dspParam = new DspParam(c2193291Alw);
            SearchJumpDetailTools searchJumpDetailTools = SearchJumpDetailTools.LIZ;
            String nameSpace = playListsViewModelV.Zk1().getNameSpace();
            searchJumpDetailTools.getClass();
            SearchJumpDetailTools.LJIIIIZZ(context, nameSpace, playListsViewModelV, playListsViewModelV, dspParam);
            MDMediaStruct value = playListsViewModelV.c.getValue();
            if (value != null && (music = value.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(playListsViewModelV.j);
            ItemMobParam itemMobParam = playListsViewModelV.j;
            if (itemMobParam != null) {
                str = itemMobParam.LJIILLIIL;
            } else {
                str = null;
            }
            searchResultClickMobEvent.LJJLIIIJL(str);
            ItemMobParam itemMobParam2 = playListsViewModelV.j;
            if (itemMobParam2 != null) {
                str2 = itemMobParam2.LJIILJJIL;
            } else {
                str2 = null;
            }
            searchResultClickMobEvent.LJJLIIIJ(str2);
            ItemMobParam itemMobParam3 = playListsViewModelV.j;
            if (itemMobParam3 != null) {
                str3 = itemMobParam3.LJIIL;
            } else {
                str3 = null;
            }
            searchResultClickMobEvent.LJJLL(str3);
            ItemMobParam itemMobParam4 = playListsViewModelV.j;
            if (itemMobParam4 != null && (function1 = itemMobParam4.LJIL) != null) {
                strInvoke = function1.invoke(null);
            } else {
                strInvoke = null;
            }
            searchResultClickMobEvent.LJLI(strInvoke);
            ItemMobParam itemMobParam5 = playListsViewModelV.j;
            if (itemMobParam5 != null) {
                str4 = itemMobParam5.LJFF;
            } else {
                str4 = null;
            }
            searchResultClickMobEvent.LJJZ(str4);
            searchResultClickMobEvent.LJLLILLLL(String.valueOf(lValueOf));
            searchResultClickMobEvent.LJLLJ("music_player");
            ItemMobParam itemMobParam6 = playListsViewModelV.j;
            if (itemMobParam6 != null) {
                numValueOf = Integer.valueOf(itemMobParam6.LJIIZILJ);
            } else {
                numValueOf = null;
            }
            searchResultClickMobEvent.LJJLIIJ(numValueOf);
            searchResultClickMobEvent.LJJIJIIJI("general_search");
            searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
            searchResultClickMobEvent.LJZ("music_songlist");
            searchResultClickMobEvent.LJJI("button_type", "click_musicplayer");
            searchResultClickMobEvent.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.q.pre.SearchPlayMusicInfoPresenter$onBind$1", "com_ss_android_ugc_aweme_discover_mixfeed_quick_presenter_SearchPlayMusicInfoPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String str;
        TextView messageView;
        aCListenerS82S0100000_46.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            PublishPlayListActivity publishPlayListActivity = (PublishPlayListActivity) aCListenerS82S0100000_46.l0;
            publishPlayListActivity.getClass();
            C2190371AhE c2190371AhE = (C2190371AhE) SettingsManager.getInstance().getValueSafely("publisher_playlist_anchor_config", C2190371AhE.class, C2190381AhF.LIZIZ);
            if (c2190371AhE == null) {
                c2190371AhE = C2190381AhF.LIZ;
            }
            String strLIZLLL = c2190371AhE.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "歌单视频扶持政策：\n- 音乐类视频添加优质歌单后，将获得平台流量扶持。\n- 歌单也可能被汽水音乐推荐，在汽水获得的粉丝也将同步到抖音。\n\n优质歌单标准：\n- 视频内容、歌单名、歌曲皆与歌单主题相关。";
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(publishPlayListActivity);
            duxAlertDialogBuilder.title(R.string.__res_0x7f1171b8);
            duxAlertDialogBuilder.LJI(strLIZLLL);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1171b7, new ALambdaS982S0100000_46(publishPlayListActivity, 63));
            duxAlertDialogBuilder.cancelable(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            publishPlayListActivity.f9578t = duxAlertDialogBuild;
            if (duxAlertDialogBuild != null && (messageView = duxAlertDialogBuild.getMessageView()) != null) {
                messageView.setGravity(8388611);
                messageView.setMovementMethod(ScrollingMovementMethod.getInstance());
                messageView.setMaxHeight(C1098904Bk.LIZIZ(252));
            }
            DuxAlertDialog duxAlertDialog = publishPlayListActivity.f9578t;
            if (duxAlertDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
            }
            int iL4 = publishPlayListActivity.l4();
            String str2 = publishPlayListActivity.A;
            if (str2 == null) {
                str2 = "";
            }
            PublishPlaylistAnchorInfo publishPlaylistAnchorInfoV1 = publishPlayListActivity.v1(null, null);
            if (publishPlayListActivity.B > 1) {
                str = "choose_playlist";
            } else {
                str = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("num_of_playlist", iL4);
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("click_page", str);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfoV1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_anchor_details_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistAnchorPopShowEvent", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;Ljava/lang/String;)V", "0");
            GuideUseLunaUtils.LIZ.LJJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.PublishPlayListActivity$onCreate$4", "com_ss_android_ugc_aweme_dsp_anchor_PublishPlayListActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).u2();
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder.f7813t.setVisibility(8);
        categoryViewHolder.y.setVisibility(8);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).v2();
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder2 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder2.u.setBackground(categoryViewHolder2.i);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).y.setVisibility(0);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).z2("select");
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder3 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        categoryViewHolder3.w.setTextColor(categoryViewHolder3.k);
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).t2("select");
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).w.setText("挑染");
        ((ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0).v.setVisibility(0);
        ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder4 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
        ProfileNaviEditorViewModel profileNaviEditorViewModel = categoryViewHolder4.c;
        InterfaceC2187131Ac0 interfaceC2187131Ac0 = categoryViewHolder4.g;
        String simpleName = null;
        if (interfaceC2187131Ac0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCategory");
            interfaceC2187131Ac0 = null;
        }
        if (profileNaviEditorViewModel.nl1(interfaceC2187131Ac0.getGroupId()) != null) {
            ProfileNaviEditorCategoryListAdapter.CategoryViewHolder categoryViewHolder5 = (ProfileNaviEditorCategoryListAdapter.CategoryViewHolder) aCListenerS82S0100000_46.l0;
            C14OX c14ox = (C14OX) ((LinkedHashMap) categoryViewHolder5.d).get(categoryViewHolder5.f);
            if (c14ox != null) {
                int i = c14ox.LIZ;
                String str = c14ox.LIZJ.get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                Integer num = c14ox.LIZIZ.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                categoryViewHolder5.C2(num.intValue(), str);
                InterfaceC2187131Ac0 interfaceC2187131Ac02 = categoryViewHolder5.g;
                if (interfaceC2187131Ac02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCategory");
                    interfaceC2187131Ac02 = null;
                }
                categoryViewHolder5.s2(interfaceC2187131Ac02, -1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$3", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviEditorCategoryListAdapter$CategoryViewHolder$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        int redPacketType;
        RedPacketInfo redPacketInfoLJJZZI;
        C2185271AXq c2185271AXq;
        String strLIZJ;
        aCListenerS82S0100000_46.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            final RedPacketDetailHeaderViewHolder redPacketDetailHeaderViewHolder = (RedPacketDetailHeaderViewHolder) aCListenerS82S0100000_46.l0;
            if (redPacketDetailHeaderViewHolder.w) {
                ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(redPacketDetailHeaderViewHolder, 591);
                C1AY4 c1ay4 = redPacketDetailHeaderViewHolder.u;
                if (c1ay4 != null && (c2185271AXq = c1ay4.LIZIZ) != null && (strLIZJ = c2185271AXq.LIZJ()) != null) {
                    RedPacketReceiveActivity redPacketReceiveActivityP2 = redPacketDetailHeaderViewHolder.p2();
                    if ((redPacketReceiveActivityP2 instanceof FragmentActivity) && redPacketReceiveActivityP2 != null) {
                        C1AYB.LIZ(redPacketReceiveActivityP2).Yk1(strLIZJ, new ALambdaS930S0100000_46(aLambdaS877S0100000_46, (Function0<Unit>) 438), new ALambdaS886S0100000_2(aLambdaS877S0100000_46, (Function0<Unit>) 225));
                        redPacketDetailHeaderViewHolder.w = false;
                        redPacketDetailHeaderViewHolder.q2().setSpeed(1.5f);
                        redPacketDetailHeaderViewHolder.q2().playAnimation();
                        TimonTransmit.android_view_View_postDelayed(redPacketDetailHeaderViewHolder.q2(), new Runnable() { // from class: X.1AXj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                redPacketDetailHeaderViewHolder.q2().setBackgroundResource(0);
                            }
                        }, 100L);
                        redPacketDetailHeaderViewHolder.q2().addAnimatorUpdateListener(new AUListenerS228S0100000_46(redPacketDetailHeaderViewHolder, 17));
                    }
                }
            }
            String strKl1 = ((RedPacketDetailHeaderViewHolder) aCListenerS82S0100000_46.l0).t2().kl1();
            RedPacketDetailResponse value = ((RedPacketDetailHeaderViewHolder) aCListenerS82S0100000_46.l0).t2().ql1().getValue();
            if (value != null && (redPacketInfoLJJZZI = value.LJJZZI()) != null) {
                redPacketType = redPacketInfoLJJZZI.getRedPacketType();
            } else {
                redPacketType = -1;
            }
            C1AYN.LJIJ(redPacketType, strKl1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.RedPacketDetailHeaderViewHolder$2", "com_ss_android_ugc_aweme_fund_redpacket_vh_RedPacketDetailHeaderViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$30(Y.ACListenerS82S0100000_46 r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS82S0100000_46.LIZ$30(Y.ACListenerS82S0100000_46, android.view.View):void");
    }

    public static void LIZ$31(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        int redPacketType;
        RedPacketInfo redPacketInfoLJJZZI;
        C2185271AXq c2185271AXq;
        String strLIZJ;
        aCListenerS82S0100000_46.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            final RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder = (RedPacketSpringDetailHeaderViewHolder) aCListenerS82S0100000_46.l0;
            if (redPacketSpringDetailHeaderViewHolder.A) {
                ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(redPacketSpringDetailHeaderViewHolder, 634);
                C1AY4 c1ay4 = redPacketSpringDetailHeaderViewHolder.y;
                if (c1ay4 != null && (c2185271AXq = c1ay4.LIZIZ) != null && (strLIZJ = c2185271AXq.LIZJ()) != null) {
                    RedPacketReceiveActivity redPacketReceiveActivityW2 = redPacketSpringDetailHeaderViewHolder.w2();
                    if ((redPacketReceiveActivityW2 instanceof FragmentActivity) && redPacketReceiveActivityW2 != null) {
                        C1AYB.LIZ(redPacketReceiveActivityW2).Yk1(strLIZJ, new ALambdaS930S0100000_46(aLambdaS877S0100000_46, (Function0<Unit>) 442), new ALambdaS886S0100000_2(aLambdaS877S0100000_46, (Function0<Unit>) 226));
                        redPacketSpringDetailHeaderViewHolder.A = false;
                        redPacketSpringDetailHeaderViewHolder.z2().setSpeed(1.5f);
                        redPacketSpringDetailHeaderViewHolder.z2().playAnimation();
                        TimonTransmit.android_view_View_postDelayed(redPacketSpringDetailHeaderViewHolder.z2(), new Runnable() { // from class: X.1AXe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                redPacketSpringDetailHeaderViewHolder.z2().setBackgroundResource(0);
                            }
                        }, 100L);
                        redPacketSpringDetailHeaderViewHolder.z2().addAnimatorUpdateListener(new AUListenerS228S0100000_46(redPacketSpringDetailHeaderViewHolder, 18));
                    }
                }
            }
            String strKl1 = ((RedPacketSpringDetailHeaderViewHolder) aCListenerS82S0100000_46.l0).G2().kl1();
            RedPacketDetailResponse value = ((RedPacketSpringDetailHeaderViewHolder) aCListenerS82S0100000_46.l0).G2().ql1().getValue();
            if (value != null && (redPacketInfoLJJZZI = value.LJJZZI()) != null) {
                redPacketType = redPacketInfoLJJZZI.getRedPacketType();
            } else {
                redPacketType = -1;
            }
            C1AYN.LJIJ(redPacketType, strKl1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailHeaderViewHolder$2", "com_ss_android_ugc_aweme_fund_redpacket_vh_RedPacketSpringDetailHeaderViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$34(Y.ACListenerS82S0100000_46 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS82S0100000_46.LIZ$34(Y.ACListenerS82S0100000_46, android.view.View):void");
    }

    public static void LIZ$35(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        final CropImageView cropImageView = ((EditPreviewStickerSceneV2) aCListenerS82S0100000_46.l0).p;
        String simpleName = null;
        if (cropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
            cropImageView = null;
        }
        if (cropImageView.r == null) {
            ImageView imageView = cropImageView.k;
            CropOverlayView cropOverlayView = cropImageView.f10914m;
            Intrinsics.checkNotNull(cropOverlayView);
            cropImageView.r = new AnimationAnimationListenerC2183441AQp(imageView, cropOverlayView);
        }
        AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp = cropImageView.r;
        Intrinsics.checkNotNull(animationAnimationListenerC2183441AQp);
        animationAnimationListenerC2183441AQp.setDuration(320L);
        AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp2 = cropImageView.r;
        Intrinsics.checkNotNull(animationAnimationListenerC2183441AQp2);
        float[] fArr = cropImageView.p;
        Matrix matrix = cropImageView.n;
        CropOverlayView cropOverlayView2 = cropImageView.f10914m;
        Intrinsics.checkNotNull(cropOverlayView2);
        animationAnimationListenerC2183441AQp2.LIZIZ(fArr, matrix, cropOverlayView2.getCropWindowRect());
        cropImageView.f10914m.LIZIZ(false);
        cropImageView.invalidate();
        if (cropImageView.d) {
            cropImageView.LJIIIZ(cropImageView.getWidth(), cropImageView.getHeight(), false, false);
            cropImageView.z = Math.min(cropImageView.l.getWidth() / (cropImageView.f10914m.getCropWindowRect().width() / cropImageView.z), cropImageView.l.getHeight() / (cropImageView.f10914m.getCropWindowRect().height() / cropImageView.z));
        }
        cropImageView.d = false;
        cropImageView.v = !cropImageView.v;
        cropImageView.LJIIIZ(cropImageView.getWidth(), cropImageView.getHeight(), false, false);
        AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp3 = cropImageView.r;
        Intrinsics.checkNotNull(animationAnimationListenerC2183441AQp3);
        float[] fArr2 = cropImageView.p;
        Matrix matrix2 = cropImageView.n;
        CropOverlayView cropOverlayView3 = cropImageView.f10914m;
        Intrinsics.checkNotNull(cropOverlayView3);
        animationAnimationListenerC2183441AQp3.LIZ(fArr2, matrix2, cropOverlayView3.getCropWindowRect());
        cropImageView.k.startAnimation(cropImageView.r);
        TimonTransmit.android_view_View_postDelayed(cropImageView, new Runnable() { // from class: X.1AQY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                cropImageView.f10914m.LIZIZ(true);
            }
        }, 320L);
        cropImageView.LJIJI();
        InterfaceC2183321AQd interfaceC2183321AQd = cropImageView.e;
        if (interfaceC2183321AQd != null) {
            interfaceC2183321AQd.LIZLLL(true);
        }
        InterfaceC2183321AQd interfaceC2183321AQd2 = cropImageView.e;
        if (interfaceC2183321AQd2 != null) {
            interfaceC2183321AQd2.LIZIZ();
        }
        EditPreviewStickerSceneV2 editPreviewStickerSceneV2 = (EditPreviewStickerSceneV2) aCListenerS82S0100000_46.l0;
        CustomStickerMobHelper.LIZJ(editPreviewStickerSceneV2.f, editPreviewStickerSceneV2.c, "flip");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.sce.EditPreviewStickerSceneV2$initView$5", "com_ss_android_ugc_aweme_infoSticker_customsticker_scene_EditPreviewStickerSceneV2$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        CheckableImageButton checkableImageButton = ((C1AM2) aCListenerS82S0100000_46.l0).f;
        String simpleName = null;
        if (checkableImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpeed");
            checkableImageButton = null;
        }
        boolean zIsChecked = checkableImageButton.isChecked();
        CheckableImageButton checkableImageButton2 = ((C1AM2) aCListenerS82S0100000_46.l0).f;
        if (checkableImageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpeed");
            checkableImageButton2 = null;
        }
        checkableImageButton2.toggle();
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel = ((C1AM2) aCListenerS82S0100000_46.l0).h;
        if (cutVideoBottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel = null;
        }
        boolean z = !zIsChecked;
        cutVideoBottomBarViewModel.getClass();
        cutVideoBottomBarViewModel.setState(new ALambdaS49S0010000_46(z, 10));
        CutVideoViewModel cutVideoViewModel = ((C1AM2) aCListenerS82S0100000_46.l0).i;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            CutVideoListViewModel cutVideoListViewModel = ((C1AM2) aCListenerS82S0100000_46.l0).k;
            if (cutVideoListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                cutVideoListViewModel = null;
            }
            cutVideoListViewModel.getClass();
            cutVideoListViewModel.setState(new ALambdaS49S0010000_46(z, 24));
        } else if (!zIsChecked) {
            CutVideoSpeedViewModel cutVideoSpeedViewModel = ((C1AM2) aCListenerS82S0100000_46.l0).l;
            if (cutVideoSpeedViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                cutVideoSpeedViewModel = null;
            }
            RecordingSpeed recordingSpeedLIZIZ = C2182331AMi.LIZIZ(((C1AM2) aCListenerS82S0100000_46.l0).LLJJIJIIJIL().LLIFFJFJJ().getCurrentSpeed());
            Intrinsics.checkNotNullExpressionValue(recordingSpeedLIZIZ, "fromValue(...)");
            cutVideoSpeedViewModel.cl1(recordingSpeedLIZIZ);
            CutVideoSpeedViewModel cutVideoSpeedViewModel2 = ((C1AM2) aCListenerS82S0100000_46.l0).l;
            if (cutVideoSpeedViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                cutVideoSpeedViewModel2 = null;
            }
            cutVideoSpeedViewModel2.dl1(true);
        } else {
            CutVideoSpeedViewModel cutVideoSpeedViewModel3 = ((C1AM2) aCListenerS82S0100000_46.l0).l;
            if (cutVideoSpeedViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                cutVideoSpeedViewModel3 = null;
            }
            cutVideoSpeedViewModel3.dl1(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sce.CutVideoBottomBarScene$initListener$2", "com_ss_android_ugc_aweme_shortvideo_cut_scene_CutVideoBottomBarScene$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        String simpleName;
        int i;
        ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).LLJJIJIIJIL().LJIIJJI();
        Matrix matrixLIZJ = C2182991AOw.LIZJ();
        InfiniPinchImageView infiniPinchImageViewLLJJIJIIJIL = ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).LLJJIJIIJIL();
        if (matrixLIZJ == null) {
            infiniPinchImageViewLLJJIJIIJIL.getClass();
            new Matrix(infiniPinchImageViewLLJJIJIIJIL.i);
        } else {
            matrixLIZJ.set(infiniPinchImageViewLLJJIJIIJIL.i);
        }
        RectF rectF = new RectF();
        ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).LLJJIJIIJIL().LJIIIIZZ(rectF);
        if (((ImageAdjustmentView) ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).e.getValue()).getCurrentCenterCutRect() != null) {
            float f = r3.left - rectF.left;
            float f2 = r3.top - rectF.top;
            ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).getUiActions().LIZLLL.invoke(matrixLIZJ, new Pair<>(Float.valueOf(LIZIZ$45(f / rectF.width())), Float.valueOf(LIZIZ$45(f2 / rectF.height()))), new Pair<>(Float.valueOf(LIZIZ$45((r3.width() + f) / rectF.width())), Float.valueOf(LIZIZ$45((r3.height() + f2) / rectF.height()))), Integer.valueOf(((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).h.c));
            VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
            InfiniImageAdjustScene infiniImageAdjustScene = (InfiniImageAdjustScene) aCListenerS82S0100000_46.l0;
            int i2 = infiniImageAdjustScene.i;
            int i3 = infiniImageAdjustScene.h.c;
            int i4 = 0;
            if (i2 != i3) {
                i = 1;
            } else {
                i = 0;
            }
            String strLJIIIIZZ = ImageAdjustMobClick.LJIIIIZZ(infiniImageAdjustScene.f.LIZ.get(i3), i3);
            float f3 = C2182981AOv.LIZ(matrixLIZJ)[0];
            InfiniImageAdjustScene infiniImageAdjustScene2 = (InfiniImageAdjustScene) aCListenerS82S0100000_46.l0;
            if (infiniImageAdjustScene2.g == f3) {
                i4 = 1;
            }
            ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).getUiActions().LJII.invoke(Integer.valueOf(i), strLJIIIIZZ, ImageAdjustMobClick.LJIIIIZZ(infiniImageAdjustScene2.f.LIZ.get(infiniImageAdjustScene2.i), ((InfiniImageAdjustScene) aCListenerS82S0100000_46.l0).i), Integer.valueOf(i4 ^ 1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima102.InfiniImageAdjustScene$initView$4", "com_ss_android_ugc_aweme_tools_infini_imageadjust_InfiniImageAdjustScene$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        ArrayList<ProfileNaviFeatureDataModel> arrayListLIZLLL;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        Long uid;
        ProfileNaviEditorViewModel editorViewModel = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).getEditorViewModel();
        int width = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b).getWidth();
        int height = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0)._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b).getHeight();
        editorViewModel.getClass();
        editorViewModel.d = new C20300714Os(width, height);
        String simpleName = null;
        if (!NetworkUtils.isNetworkAvailable(((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).requireContext())) {
            C685560Qo3.LIZ();
            ProfileNaviViewModel naviViewModel = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity).getSelfUserConfig();
            if (selfUserConfig != null) {
                uid = selfUserConfig.getUid();
            } else {
                uid = null;
            }
            EventHelper.LJ(null, "network error ", uid, 1);
        } else {
            ProfileNaviEditorViewModel editorViewModel2 = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).getEditorViewModel();
            FragmentActivity fragmentActivityRequireActivity2 = ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            Boolean landingFriendPageFlag = editorViewModel2.Yk1(fragmentActivityRequireActivity2).getLandingFriendPageFlag();
            if (landingFriendPageFlag != null) {
                ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0;
                boolean zBooleanValue = landingFriendPageFlag.booleanValue();
                ProfileNaviPublishViewModel profileNaviPublishViewModelXV = profileNaviEditorFragment.xV();
                FragmentActivity fragmentActivityRequireActivity3 = profileNaviEditorFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                profileNaviPublishViewModelXV.Yk1(fragmentActivityRequireActivity3).setLandingFriendPageFlag(Boolean.valueOf(zBooleanValue));
            }
            TextView textView = (TextView) ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0)._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061615));
                textView.setEnabled(false);
            }
            C2186281Aad.LIZ("点击完成");
            ((ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0).p = Long.valueOf(SystemClock.elapsedRealtime());
            if (C2186741AbN.LIZJ != null) {
                ProfileNaviEditorFragment profileNaviEditorFragment2 = (ProfileNaviEditorFragment) aCListenerS82S0100000_46.l0;
                ProfileNaviEditorViewModel editorViewModel3 = profileNaviEditorFragment2.getEditorViewModel();
                FragmentActivity fragmentActivityRequireActivity4 = profileNaviEditorFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
                int enterFrom = editorViewModel3.Yk1(fragmentActivityRequireActivity4).getEnterFrom();
                profileNaviEditorFragment2.vV();
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) != null) {
                    String name = interfaceC2186311AagLIZJ.LIZ().getName();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("action_type", "select");
                    linkedHashMap.put("emotion_id", name);
                    EventHelper.LJIIJ("color_emotion_select", linkedHashMap);
                }
                ProfileNaviViewModel naviViewModel2 = profileNaviEditorFragment2.getNaviViewModel();
                FragmentActivity fragmentActivityRequireActivity5 = profileNaviEditorFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity5, "requireActivity(...)");
                ProfileNaviState profileNaviStateYk1 = naviViewModel2.Yk1(fragmentActivityRequireActivity5);
                C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
                if (c2187041Abr2 != null && (arrayListLIZLLL = c2187041Abr2.LIZLLL(profileNaviEditorFragment2.getEditorViewModel().k)) != null) {
                    profileNaviEditorFragment2.xV().jl1(arrayListLIZLLL);
                    ProfileNaviEditorViewModel editorViewModel4 = profileNaviEditorFragment2.getEditorViewModel();
                    boolean zIsFirstCreate = profileNaviStateYk1.isFirstCreate();
                    ProfileNaviUserConfigureModel selfUserConfig2 = profileNaviStateYk1.getSelfUserConfig();
                    Boolean autoSwitchAvatar = profileNaviStateYk1.getAutoSwitchAvatar();
                    BaseJediViewModel baseJediViewModel = (BaseJediViewModel) profileNaviEditorFragment2.x.getValue();
                    FragmentActivity fragmentActivityRequireActivity6 = profileNaviEditorFragment2.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity6, "requireActivity(...)");
                    editorViewModel4.jm1(zIsFirstCreate, selfUserConfig2, autoSwitchAvatar, arrayListLIZLLL, (ProfileNaviOnboardingState) baseJediViewModel.Yk1(fragmentActivityRequireActivity6), new ALambdaS52S0301000_46(profileNaviStateYk1, (ProfileNaviState) profileNaviEditorFragment2, (ProfileNaviEditorFragment) arrayListLIZLLL, (ArrayList<ProfileNaviFeatureDataModel>) enterFrom, 0));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ed.ProfileNaviEditorFragment$initView$4", "com_bytedance_ies_ui_for_d_view_editor_ProfileNaviEditorFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        Object obj;
        String simpleName;
        ((ProfileNaviPublishFragment) aCListenerS82S0100000_46.l0).xV(false);
        ((ProfileNaviPublishFragment) aCListenerS82S0100000_46.l0).showLoadingDialog();
        ProfileNaviPublishFragment profileNaviPublishFragment = (ProfileNaviPublishFragment) aCListenerS82S0100000_46.l0;
        profileNaviPublishFragment.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BaseJediViewModel baseJediViewModel = (BaseJediViewModel) profileNaviPublishFragment.u.getValue();
        FragmentActivity fragmentActivityRequireActivity = profileNaviPublishFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ProfileNaviOnboardingState profileNaviOnboardingState = (ProfileNaviOnboardingState) baseJediViewModel.Yk1(fragmentActivityRequireActivity);
        if (profileNaviOnboardingState.getSelectedPosition() != -1) {
            linkedHashMap.put("initial_avatar_index", String.valueOf(profileNaviOnboardingState.getSelectedPosition() + 1));
            C2187001Abn starterAvatarSelected = profileNaviOnboardingState.getStarterAvatarSelected();
            if (starterAvatarSelected != null) {
                linkedHashMap.put("initial_avatar_id", starterAvatarSelected.LIZ);
            }
        }
        ProfileNaviEditorViewModel editorViewModel = profileNaviPublishFragment.getEditorViewModel();
        FragmentActivity fragmentActivityRequireActivity2 = profileNaviPublishFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel.Yk1(fragmentActivityRequireActivity2);
        ProfileNaviViewModel naviViewModel = profileNaviPublishFragment.getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity3 = profileNaviPublishFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        if (naviViewModel.Yk1(fragmentActivityRequireActivity3).isFirstCreate()) {
            linkedHashMap.put("change_avatar", GeckoXAdapter.INVALID_BUCKET_ID);
            linkedHashMap.put("change_emotion", GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            String str = "0";
            if (!profileNaviEditorStateYk1.getHasEdited()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("change_avatar", obj);
            if (profileNaviEditorStateYk1.getHasEditedEmotion()) {
                str = ProfileManager.VERSION;
            }
            linkedHashMap.put("change_emotion", str);
        }
        EventHelper.LJIIJ("enter_avatar_post_result_page", linkedHashMap);
        ((ProfileNaviPublishFragment) aCListenerS82S0100000_46.l0).AV();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.pu.ProfileNaviPublishFragment$setViewClickListener$3", "com_bytedance_ies_ui_for_d_view_publish_ProfileNaviPublishFragment$setViewClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS82S0100000_46 aCListenerS82S0100000_46, View view) {
        IExternalAudioLogService iExternalAudioLogService;
        MusicServiceController musicServiceController = ((MusicPlayHelper) aCListenerS82S0100000_46.l0).g;
        String str = musicServiceController.LIZ;
        String simpleName = null;
        if (str != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicServiceController.LJ();
            if (interfaceC2194661Ao9LJ != null) {
                interfaceC2194661Ao9LJ.resume(null);
            }
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) aCListenerS82S0100000_46.l0;
            Context context = view.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            MobParam mobParam = new MobParam();
            mobParam.buildEnterFrom(((MusicPlayHelper) aCListenerS82S0100000_46.l0).gl1().LIZIZ);
            mobParam.buildPreviousPage(((MusicPlayHelper) aCListenerS82S0100000_46.l0).gl1().LIZIZ);
            HashMap<String, String> map = new HashMap<>();
            MusicPlayHelper musicPlayHelper2 = (MusicPlayHelper) aCListenerS82S0100000_46.l0;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("search_id", musicPlayHelper2.gl1().LIZLLL);
                Result.m1866constructorimpl(jSONObject.put("search_result_id", musicPlayHelper2.gl1().LJ));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.MusicPlayHelper$bindMinibar$1$1", "com_ss_android_ugc_aweme_discover_helper_MusicPlayHelper$bindMinibar$1$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            map.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            mobParam.buildExtra(map);
            musicPlayHelper.nl1(fragmentActivity, str, mobParam, false);
            MusicServiceController musicServiceController2 = ((MusicPlayHelper) aCListenerS82S0100000_46.l0).g;
            if (musicServiceController2 != null && musicServiceController2.LIZIZ.LIZ) {
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                String str2 = musicServiceController2.LIZ;
                serviceCenter.getClass();
                InterfaceC2199861AwX interfaceC2199861AwXLIZLLL = ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str2);
                if ((interfaceC2199861AwXLIZLLL instanceof IExternalAudioLogService) && (iExternalAudioLogService = (IExternalAudioLogService) interfaceC2199861AwXLIZLLL) != null) {
                    iExternalAudioLogService.onPageChangeToMiniLuna();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS82S0100000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.MusicPlayHelper$bindMinibar$1$1", "com_ss_android_ugc_aweme_discover_helper_MusicPlayHelper$bindMinibar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$42(Y.ACListenerS82S0100000_46 r15, final android.view.View r16) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS82S0100000_46.LIZ$42(Y.ACListenerS82S0100000_46, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0223 A[EDGE_INSN: B:164:0x0223->B:83:0x0223 BREAK  A[LOOP:2: B:78:0x020c->B:165:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$32(Y.ACListenerS82S0100000_46 r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS82S0100000_46.LIZ$32(Y.ACListenerS82S0100000_46, android.view.View):void");
    }
}
