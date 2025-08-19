package Y;

import X.C05WE;
import X.C0GFS;
import X.C0GOD;
import X.C0GQU;
import X.C0GRP;
import X.C0GSI;
import X.C0GUA;
import X.C0GUB;
import X.C0GY5;
import X.C0R2L;
import X.C0U8H;
import X.C0X5Z;
import X.C0XNL;
import X.C1386110m46;
import X.C1386130m48;
import X.C1688520tvr;
import X.C1698510uBy;
import X.C1920960zyl;
import X.C19781212Kx;
import X.C1DRD;
import X.C1G59;
import X.C204921150i;
import X.C20786516Fo;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2313071FZe;
import X.C2317371Fga;
import X.C3162014j;
import X.C418110GKw;
import X.C420420GTt;
import X.C420720GUx;
import X.C423380Gc9;
import X.C423540GcP;
import X.C425600Gfj;
import X.C425840Gg7;
import X.C425930GgG;
import X.C425940GgH;
import X.C426080GgV;
import X.C426110GgY;
import X.C426270Ggo;
import X.C426610GhM;
import X.C430240GnD;
import X.C430390GnS;
import X.C430450GnY;
import X.C432630Gr4;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680160QfL;
import X.C681380QhJ;
import X.C682030QiM;
import X.C701690RXo;
import X.C717990RzG;
import X.C763670Tqk;
import X.C763710Tqo;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC432780GrJ;
import X.InterfaceC433380GsH;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import X.InterfaceC765180TtB;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter$onPublishClick$2;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.enterprise.servicerating.LoadType;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.model.MLChannelDebugParams;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewRootScene;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.SelelctCityModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.SingleDraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraPanelComponentNew;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSaveImgActivity;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateSearchFragment;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.LivePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AnchorsSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.images.ImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailItemFragment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftToRecordNavigator;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.DraftHeaderViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.ReopenRecordNavigator;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.ReopenRecordNavigatorByDataProvider;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.widgets.DraftReShootBarView;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerGuideComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.OnPreLogic;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.ReturnLogicCommonFunctionKt;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditDefaultBottomTab;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.view.AICreationBottomPanel;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.image.mob.CoverEditMobHelper;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.control.LiveDuetPanelUIComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.refactory.ToolbarMoreScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.live.LiveModel;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes2.dex */
public class ACListenerS46S0100000_9 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
        }
    }

    public ACListenerS46S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$0(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$1(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$10(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$10(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$11(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$11(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$12(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$12(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$13(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$13(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$14(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$14(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$15(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$15(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$16(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$16(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$17(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$17(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$18(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$18(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$19(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$19(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$2(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$2(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$20(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$20(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$21(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$21(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$22(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$22(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$23(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$23(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$24(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$24(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$25(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$25(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$26(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$26(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$27(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$27(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$28(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$28(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$29(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$29(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$3(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$3(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$30(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$30(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$31(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$31(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$32(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$32(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$33(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$33(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$34(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$34(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$35(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$35(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$36(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$36(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$37(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$37(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$38(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$38(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$39(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$39(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$4(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$4(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$40(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$40(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$41(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$41(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$42(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$42(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$43(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$43(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$46(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$44(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$47(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$45(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$48(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$46(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$49(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$47(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$5(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$5(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$50(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$48(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$51(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$49(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$52(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$50(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$53(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$51(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$54(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$52(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$55(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$53(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$56(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$54(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$57(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$55(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$58(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$56(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$59(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$57(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$6(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$6(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$60(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$58(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$61(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$59(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$62(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$60(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$7(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$7(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$8(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$8(aCListenerS46S0100000_9, view);
        }
    }

    public static final void onClick$9(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS46S0100000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS46S0100000_9.class.getName());
            LIZ$9(aCListenerS46S0100000_9, view);
        }
    }

    public static void LIZ$10(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        ((PoiStreetFeedActivity) aCListenerS46S0100000_9.l0).X3().al1(((PoiStreetFeedActivity) aCListenerS46S0100000_9.l0).d, false, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.nea.ui.PoiStreetFeedActivity$initView$errorStatus$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_nearby_ui_PoiStreetFeedActivity$initView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        C682030QiM.LIZIZ((PreviewRootScene) aCListenerS46S0100000_9.l0).LLLIIL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.peview.PreviewRootScene$onViewCreated$1", "com_ss_android_ugc_aweme_openplatform_cardmanagement_peview_PreviewRootScene$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        ((C423380Gc9) aCListenerS46S0100000_9.l0).LIZ(false);
        C423380Gc9 c423380Gc9 = (C423380Gc9) aCListenerS46S0100000_9.l0;
        c423380Gc9.LIZ(false);
        c423380Gc9.LJIIIIZZ.LIZ(c423380Gc9.LJI, c423380Gc9.LJIIIZ, true, null, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelHistoryEffectHolder$initStatusView$errorStatus$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelHistoryEffectHolder$initStatusView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        C0GY5.LIZIZ((com.ss.android.ugc.aweme.album.preview.PreviewRootScene) aCListenerS46S0100000_9.l0).onBackPressed();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.PreviewRootScene$initView$3", "com_ss_android_ugc_aweme_album_preview_PreviewRootScene$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String value;
        CoCreateSearchFragment coCreateSearchFragment = (CoCreateSearchFragment) aCListenerS46S0100000_9.l0;
        C430390GnS c430390GnS = coCreateSearchFragment.f;
        String simpleName = null;
        if (c430390GnS != null) {
            C430450GnY c430450GnY = coCreateSearchFragment.e;
            if (c430450GnY != null) {
                value = c430450GnY.g.getValue();
            } else {
                value = null;
            }
            c430390GnS.search(value);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.sea.CoCreateSearchFragment$initViews$2", "com_ss_android_ugc_aweme_shortvideo_cocreate_search_CoCreateSearchFragment$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        C0R2L c0r2l = (C0R2L) aCListenerS46S0100000_9.l0;
        C0GRP c0grp = (C0GRP) c0r2l.p.getValue(c0r2l, C0R2L.r[6]);
        if (c0grp != null) {
            ToolsLogUtil.d(C418110GKw.LIZIZ, "MvChoosePhotoBottomTabScene back to record invoked");
            c0grp.fr();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.the.ThemeContentChildScene$initView$1$1", "com_ss_android_ugc_aweme_shortvideo_dylite_theme_ThemeContentChildScene$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        Activity activity = ((NaviScene) aCListenerS46S0100000_9.l0).getActivity();
        if (activity != null) {
            SmartRouter.buildRoute(activity, "https://api.amemv.com/magic/eco/runtime/release/665979fba96f6605eae43303?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23f3faff&loading_bg_color=%23f3faff&loading_duration=1000&awe_falcon=sh&_pia_=1&loader_name=forest&appType=douyin&magic_page_no=1&magic_source=mp_default").open();
        }
        ((NaviScene) aCListenerS46S0100000_9.l0).LLL().LJJIJIIJIL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nav.NaviScene$onViewCreated$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_navi_NaviScene$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        Activity activity = ((NaviScene) aCListenerS46S0100000_9.l0).getActivity();
        if (activity != null) {
            SmartRouter.buildRoute(activity, "https://api.amemv.com/magic/eco/runtime/release/665979fba96f6605eae43303?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23f3faff&loading_bg_color=%23f3faff&loading_duration=1000&awe_falcon=sh&_pia_=1&loader_name=forest&appType=douyin&magic_page_no=1&magic_source=mp_default").open();
        }
        ((NaviScene) aCListenerS46S0100000_9.l0).LLL().LJJIJIIJIL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nav.NaviScene$onViewCreated$2", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_navi_NaviScene$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        CreativeStyleToastFactory.LJ(((AnchorsSettingItem) aCListenerS46S0100000_9.l0).LIZIZ.getActivity(), R.string.__res_0x7f116392, CreativeStyleToastFactory.ToastScene.PUBLISH);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.AnchorsSettingItem$initExtension$3", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_AnchorsSettingItem$initExtension$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        CreativeStyleToastFactory.LIZLLL(((AnchorsSettingItem) aCListenerS46S0100000_9.l0).LIZIZ.getActivity(), ((AnchorsSettingItem) aCListenerS46S0100000_9.l0).LIZIZ.getActivity().getString(R.string.__res_0x7f116392), CreativeStyleToastFactory.ToastScene.PUBLISH);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.AnchorsSettingItem$initExtension$4", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_AnchorsSettingItem$initExtension$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        PublishMobHelper.LIZLLL(((PermissionSettingItem) aCListenerS46S0100000_9.l0).LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.PermissionSettingItem$onCreate$5", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_PermissionSettingItem$onCreate$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        PublishMobHelper.LIZJ(((ImagesPublishFragment) aCListenerS46S0100000_9.l0).BV(), "video_post_page");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ImagesPublishFragment$initPermissionSettingItemView$1", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishFragment$initPermissionSettingItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        PublishMobHelper.LIZJ(((LivePublishFragment) aCListenerS46S0100000_9.l0).vV(), "video_post_page");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.LivePublishFragment$init$1", "com_ss_android_ugc_aweme_shortvideo_ui_LivePublishFragment$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        String creationId = ((BaseShortVideoContext) aCListenerS46S0100000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        PublishScheduler.cancelAndRemovePublish(creationId, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.EditAwemeEndUtilsKt$postDraftEditAweme$popupToast$1$1", "com_ss_android_ugc_aweme_shortvideo_ui_update_EditAwemeEndUtilsKt$postDraftEditAweme$popupToast$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        InterfaceC765180TtB interfaceC765180TtB = C2317371Fga.LIZJ;
        C763670Tqk c763670Tqk = (C763670Tqk) aCListenerS46S0100000_9.l0;
        ((C20786516Fo) interfaceC765180TtB).LJIIIIZZ(c763670Tqk.a, c763670Tqk.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C763670Tqk) aCListenerS46S0100000_9.l0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.LiveUploadSuccessPopView$initView$1", "com_ss_android_ugc_aweme_shortvideo_ui_LiveUploadSuccessPopView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        InterfaceC765180TtB interfaceC765180TtB = C2317371Fga.LIZJ;
        C763710Tqo c763710Tqo = (C763710Tqo) aCListenerS46S0100000_9.l0;
        ((C20786516Fo) interfaceC765180TtB).LJIIIIZZ(c763710Tqo.a, c763710Tqo.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C763710Tqo) aCListenerS46S0100000_9.l0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ChangeBanMusicSuccessPopView$initView$1", "com_ss_android_ugc_aweme_shortvideo_ui_ChangeBanMusicSuccessPopView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        BaseListCellComponentProxy baseListCellComponentProxy = (BaseListCellComponentProxy) aCListenerS46S0100000_9.l0;
        baseListCellComponentProxy.LJIL(baseListCellComponentProxy.LJII, baseListCellComponentProxy.LJIIIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.BaseListCellComponentProxy$onViewCreated$2", "com_ss_android_ugc_aweme_sidebar_component_BaseListCellComponentProxy$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        ((ServiceRatingTabFragment) aCListenerS46S0100000_9.l0).zV().Zk1(((ServiceRatingTabFragment) aCListenerS46S0100000_9.l0).c, LoadType.REFRESH);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ser8.ServiceRatingTabFragment$initStatusView$2$1", "com_ss_android_ugc_aweme_enterprise_servicerating_ServiceRatingTabFragment$initStatusView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        Disposable disposable = ((DraftToRecordNavigator) aCListenerS46S0100000_9.l0).LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        C2317371Fga.LJII.LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.se.DraftToRecordNavigator$getLoadingDialog$1$1", "com_ss_android_ugc_aweme_tools_draft_service_DraftToRecordNavigator$getLoadingDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        Disposable disposable = ((ReopenRecordNavigator) aCListenerS46S0100000_9.l0).LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        C2317371Fga.LJII.LIZLLL();
        ((ReopenRecordNavigator) aCListenerS46S0100000_9.l0).LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ut.ReopenRecordNavigator$getLoadingDialog$1$1", "com_ss_android_ugc_aweme_tools_draftui_draftbox_utils_ReopenRecordNavigator$getLoadingDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        Disposable disposable = ((ReopenRecordNavigatorByDataProvider) aCListenerS46S0100000_9.l0).LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C2317371Fga.LJII.LIZLLL();
        ((ReopenRecordNavigatorByDataProvider) aCListenerS46S0100000_9.l0).LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ut.ReopenRecordNavigatorByDataProvider$getLoadingDialog$1$1", "com_ss_android_ugc_aweme_tools_draftui_draftbox_utils_ReopenRecordNavigatorByDataProvider$getLoadingDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        Disposable disposable = ((DraftReShootBarView) aCListenerS46S0100000_9.l0).c;
        if (disposable != null) {
            disposable.dispose();
        }
        C2317371Fga.LJII.LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra49.wid.DraftReShootBarView$getLoadingDialog$1$1", "com_ss_android_ugc_aweme_tools_draftui_draftpreview_widgets_DraftReShootBarView$getLoadingDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        InfiniAIStickerGuideComponent infiniAIStickerGuideComponent = (InfiniAIStickerGuideComponent) aCListenerS46S0100000_9.l0;
        C0GOD c0god = (C0GOD) infiniAIStickerGuideComponent.h.getValue(infiniAIStickerGuideComponent, InfiniAIStickerGuideComponent.j[1]);
        if (c0god != null) {
            Intrinsics.checkNotNull(view);
            c0god.MG0(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.InfiniAIStickerGuideComponent$initView$1", "com_ss_android_ugc_aweme_tools_infini_effect_ai_InfiniAIStickerGuideComponent$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        NoteMobUtils.LJII(((InfiniSlideSlipBottomStickerComponent) aCListenerS46S0100000_9.l0).getCreationData());
        ((InfiniSlideSlipBottomStickerComponent) aCListenerS46S0100000_9.l0).LLLLLLLZIL("click_highlight_entrance", true, false, true, 1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.InfiniSlideSlipBottomStickerComponent$createPointEntranceView$1$1", "com_ss_android_ugc_aweme_tools_infini_effect_slide_InfiniSlideSlipBottomStickerComponent$createPointEntranceView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName = null;
        Object objLJII = ((C0GUA) aCListenerS46S0100000_9.l0).getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0GOD c0god = (C0GOD) ((InterfaceC419010GOi) objLJII).B41(C0GOD.class);
        if (c0god != null) {
            Intrinsics.checkNotNull(view);
            c0god.MG0(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.flo.TemplateFollowupFlowControlUIEditorView$1", "com_ss_android_ugc_aweme_tools_infini_flow_TemplateFollowupFlowControlUIEditorView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        aCListenerS46S0100000_9.getClass();
        VideoPublishEditModel videoPublishEditModel = ((SimpleImageEditRootScene) aCListenerS46S0100000_9.l0).s;
        String simpleName = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        CoverEditMobHelper.LIZIZ(videoPublishEditModel, ((SimpleImageEditRootScene) aCListenerS46S0100000_9.l0).v, false);
        SimpleImageEditRootScene simpleImageEditRootScene = (SimpleImageEditRootScene) aCListenerS46S0100000_9.l0;
        simpleImageEditRootScene.LLJLLL(simpleImageEditRootScene.LLJLIL());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.sim62.SimpleImageEditRootScene$initItemScene$4$1", "com_ss_android_ugc_gamora_editor_image_simple_SimpleImageEditRootScene$initItemScene$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        ((C423540GcP) aCListenerS46S0100000_9.l0).LIZ(false);
        C423540GcP c423540GcP = (C423540GcP) aCListenerS46S0100000_9.l0;
        c423540GcP.LIZ(false);
        c423540GcP.LIZIZ.LIZ(c423540GcP.LIZ, c423540GcP.LJI, true, null, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AIPageItemViewHolder$initStatusView$errorStatus$1", "com_ss_android_ugc_gamora_recorder_aicreation_AIPageItemViewHolder$initStatusView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        ToolbarMoreScene toolbarMoreScene = (ToolbarMoreScene) aCListenerS46S0100000_9.l0;
        if (toolbarMoreScene.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            NavigationScene navigationSceneLIZ = C682030QiM.LIZ(toolbarMoreScene);
            Intrinsics.checkNotNull(navigationSceneLIZ);
            navigationSceneLIZ.onBackPressed();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.to.refactory.ToolbarMoreScene$onActivityCreated$1", "com_ss_android_ugc_gamora_recorder_toolbar_refactory_ToolbarMoreScene$onActivityCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        C681380QhJ c681380QhJ = (C681380QhJ) aCListenerS46S0100000_9.l0;
        ((LiveDuetPanelUIComponent) c681380QhJ.e.getValue(c681380QhJ, C681380QhJ.l[0])).LLIILII(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.doc1.liveduet.LiveDuetDockBarScene$onActivityCreated$1", "com_ss_android_ugc_gamora_recorder_dockbar_liveduet_LiveDuetDockBarScene$onActivityCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        ((SearchAdPopHelper) aCListenerS46S0100000_9.l0).bl1(1.0f, 0.0f);
        String simpleName = null;
        JobKt__JobKt.cancelChildren$default((Job) ((SearchAdPopHelper) aCListenerS46S0100000_9.l0).h, (CancellationException) null, 1, (Object) null);
        ((SearchAdPopHelper) aCListenerS46S0100000_9.l0).al1("otherclick", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.adpop.SearchAdPopHelper$bind$2", "com_ss_android_ugc_aweme_helper_adpop_SearchAdPopHelper$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        ((PoiStreetFeedActivity) aCListenerS46S0100000_9.l0).X3().al1(((PoiStreetFeedActivity) aCListenerS46S0100000_9.l0).d, false, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.nea.ui.PoiStreetFeedActivity$initView$emptyStatus$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_nearby_ui_PoiStreetFeedActivity$initView$emptyStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$44(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String str;
        C426270Ggo c426270Ggo = (C426270Ggo) aCListenerS46S0100000_9.l0;
        AVMusic aVMusicM967clone = ((AwemeDraft) c426270Ggo.a).LJJZ().m967clone();
        aVMusicM967clone.setMusicPriority(99);
        boolean z = true;
        aVMusicM967clone.musicType = 1;
        C701690RXo.LJ().LJI(aVMusicM967clone, false);
        String strLLFFF = ((AwemeDraft) c426270Ggo.a).LLFFF();
        if (strLLFFF == null || strLLFFF.isEmpty()) {
            z = false;
        }
        HashMap map = new HashMap();
        if (z) {
            map.put("draft_has_prop", ProfileManager.VERSION);
        } else {
            map.put("draft_has_prop", "0");
        }
        map.put("draft_has_music", ProfileManager.VERSION);
        if (C19781212Kx.LIZIZ) {
            str = "click_save_draft";
        } else {
            str = "personal_homepage";
        }
        map.put("from_draft_box", str);
        map.put("enter_from", "draft");
        new DraftToRecordNavigator(1, aVMusicM967clone, Integer.valueOf(((AwemeDraft) c426270Ggo.a).LJJZZIII()), strLLFFF, null, null, "single_draft").LIZ(c426270Ggo.f, map);
    }

    public static void LIZ$0(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter = (LightningBottomRecordGuideActionPresenter) aCListenerS46S0100000_9.l0;
        Intrinsics.checkNotNull(view);
        lightningBottomRecordGuideActionPresenter.getClass();
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS482S0200000_9(view, lightningBottomRecordGuideActionPresenter, 3)).onFailure((LightningBottomRecordGuideActionPresenter$onPublishClick$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter$onPublishClick$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IExternalService插件加载失败: ");
                sb.append(it);
                CrashlyticsWrapper.log("LightningBottomRecordGuideActionPresenter: ", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.sto2.pre.LightningBottomRecordGuideActionPresenter$updateUI$onClickListener$3", "com_ss_android_ugc_aweme_aggregation_story_presenter_LightningBottomRecordGuideActionPresenter$updateUI$onClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        AvAlbumMobUtilsKt.LJIL(((MvChoosePhotoScene) aCListenerS46S0100000_9.l0).getAvAlbumModel());
        if (((MvChoosePhotoScene) aCListenerS46S0100000_9.l0).getActivity() != null) {
            Activity activity = ((MvChoosePhotoScene) aCListenerS46S0100000_9.l0).getActivity();
            Intrinsics.checkNotNull(activity);
            CreativePermissionManager.LJJ(activity, "storage");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.MvChoosePhotoScene$initView$12$1", "com_ss_android_ugc_aweme_album_MvChoosePhotoScene$initView$12$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        DraftBoxViewHolder draftBoxViewHolder = (DraftBoxViewHolder) aCListenerS46S0100000_9.l0;
        draftBoxViewHolder.getClass();
        String simpleName = null;
        if (!AccountProxyService.get().userService().isLogin()) {
            Context contextK2 = draftBoxViewHolder.k2();
            Intrinsics.checkNotNull(contextK2, "null cannot be cast to non-null type android.app.Activity");
            AccountProxyService.showLogin(contextK2, "", "click_draft");
        } else {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(draftBoxViewHolder, 285));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.dra4.DraftBoxViewHolder$bind$1", "com_ss_android_ugc_aweme_profile_tab_adapter_draftbox_DraftBoxViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        SingleDraftBoxViewHolder singleDraftBoxViewHolder = (SingleDraftBoxViewHolder) aCListenerS46S0100000_9.l0;
        singleDraftBoxViewHolder.getClass();
        String simpleName = null;
        if (!AccountProxyService.get().userService().isLogin()) {
            Context contextK2 = singleDraftBoxViewHolder.k2();
            Intrinsics.checkNotNull(contextK2, "null cannot be cast to non-null type android.app.Activity");
            AccountProxyService.showLogin(contextK2, "", "click_draft");
        } else {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(singleDraftBoxViewHolder, 289));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.dra4.SingleDraftBoxViewHolder$bind$1", "com_ss_android_ugc_aweme_profile_tab_adapter_draftbox_SingleDraftBoxViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        boolean z;
        C0X5Z c0x5z = (C0X5Z) aCListenerS46S0100000_9.l0;
        InterfaceC433380GsH interfaceC433380GsH = c0x5z.h;
        if (interfaceC433380GsH != null) {
            final boolean z2 = true;
            if (c0x5z.g != 0) {
                z = true;
            } else {
                z = false;
            }
            interfaceC433380GsH.LIZ(c0x5z.f, z);
            ((C0X5Z) aCListenerS46S0100000_9.l0).e.getModel();
            if (((C0X5Z) aCListenerS46S0100000_9.l0).g == 0) {
                z2 = false;
            }
            int i = SelelctCityModel.a;
            Task.call(new Callable() { // from class: X.0G0h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SelelctCityModel.LJIIJJI(z2);
                    return null;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C0X5Z) aCListenerS46S0100000_9.l0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.SelectCityPopWindow$1", "com_ss_android_ugc_aweme_profile_ui_SelectCityPopWindow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName = null;
        if (((AIGCUgcFusionToolsUIScene) aCListenerS46S0100000_9.l0).getUiStates().getState().LIZ == null) {
            AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = (AIGCUgcFusionToolsUIScene) aCListenerS46S0100000_9.l0;
            String string = aIGCUgcFusionToolsUIScene.getString(R.string.__res_0x7f1104d5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aIGCUgcFusionToolsUIScene.LLLILZ(string);
            C0GQU c0gqu = ((AIGCUgcFusionToolsUIScene) aCListenerS46S0100000_9.l0).a;
            AIGCMobUtils.LJJJJI(c0gqu.LIZIZ, c0gqu.LIZJ);
        } else {
            AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene2 = (AIGCUgcFusionToolsUIScene) aCListenerS46S0100000_9.l0;
            if (aIGCUgcFusionToolsUIScene2.g1) {
                AppCompatEditText appCompatEditText = aIGCUgcFusionToolsUIScene2.f12243t;
                if (appCompatEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsEditorFake");
                    appCompatEditText = null;
                }
                appCompatEditText.requestFocus();
            }
            ((AIGCUgcFusionToolsUIScene) aCListenerS46S0100000_9.l0).getUiActions().LJII.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsUIScene$initEditor$5$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_fusion_AIGCUgcFusionToolsUIScene$initEditor$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        AICreationBottomPanel aICreationBottomPanel = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).g;
        String simpleName = null;
        if (aICreationBottomPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementConfirmPanel");
            aICreationBottomPanel = null;
        }
        aICreationBottomPanel.dismiss();
        String str = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).t0().b;
        String strLJIIL = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).t0().g;
        if (strLJIIL == null) {
            strLJIIL = AIGCMobUtils.LJIIL(((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).s0());
        }
        AIGCMobUtils.LJJIII(0, str, strLJIIL, ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).t0().e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.AICreationCreateLoraPanelComponentNew$initConfirmPanel$1$3$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationCreateLoraPanelComponentNew$initConfirmPanel$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        AICreationCreateLoraPanelComponentNew aICreationCreateLoraPanelComponentNew = (AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0;
        aICreationCreateLoraPanelComponentNew.getClass();
        aICreationCreateLoraPanelComponentNew.setState(new ALambdaS20S0010000_9(true, 8));
        AICreationBottomPanel aICreationBottomPanel = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).g;
        String simpleName = null;
        if (aICreationBottomPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementConfirmPanel");
            aICreationBottomPanel = null;
        }
        aICreationBottomPanel.dismiss();
        Function0<Unit> function0 = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).h;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onAgreementConfirmed");
            function0 = null;
        }
        function0.invoke();
        String str = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).t0().b;
        String strLJIIL = ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).t0().g;
        if (strLJIIL == null) {
            strLJIIL = AIGCMobUtils.LJIIL(((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).s0());
        }
        AIGCMobUtils.LJJIII(1, str, strLJIIL, ((AICreationCreateLoraPanelComponentNew) aCListenerS46S0100000_9.l0).t0().e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.AICreationCreateLoraPanelComponentNew$initConfirmPanel$1$3$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationCreateLoraPanelComponentNew$initConfirmPanel$1$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        if (((LoraMultiPortraitSaveImgActivity) aCListenerS46S0100000_9.l0).r) {
            AIGCMobUtils.LJJJ("ai_record", "download");
        }
        ((LoraMultiPortraitSaveImgActivity) aCListenerS46S0100000_9.l0).Y3(true);
        LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity = (LoraMultiPortraitSaveImgActivity) aCListenerS46S0100000_9.l0;
        RemoteImageView remoteImageView = loraMultiPortraitSaveImgActivity.e;
        String simpleName = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitSaveLoading");
            remoteImageView = null;
        }
        loraMultiPortraitSaveImgActivity.showLoadAnim(remoteImageView);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) ((LoraMultiPortraitSaveImgActivity) aCListenerS46S0100000_9.l0).f12251m);
        lightenImageRequestBuilderLoad.callerId("LoraMultiPortraitSaveImgActivity");
        final LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity2 = (LoraMultiPortraitSaveImgActivity) aCListenerS46S0100000_9.l0;
        lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0GRZ
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCanceled() {
                loraMultiPortraitSaveImgActivity2.Y3(false);
                ObjectAnimator objectAnimator = loraMultiPortraitSaveImgActivity2.q;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
                loraMultiPortraitSaveImgActivity2.a4("保存失败", false);
                loraMultiPortraitSaveImgActivity2.Y3(false);
                ObjectAnimator objectAnimator = loraMultiPortraitSaveImgActivity2.q;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
                String absolutePath;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(loraMultiPortraitSaveImgActivity2.n);
                sb.append(".jpg");
                String strRelease = StringBuilderCache.release(sb);
                if (file != null) {
                    absolutePath = file.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                if (FileUtils.LIZJ(C1893040zFj.LJFF(19, absolutePath, strRelease, false, false, null))) {
                    loraMultiPortraitSaveImgActivity2.a4("保存成功", true);
                } else {
                    loraMultiPortraitSaveImgActivity2.a4("保存失败", false);
                }
                loraMultiPortraitSaveImgActivity2.Y3(false);
                ObjectAnimator objectAnimator = loraMultiPortraitSaveImgActivity2.q;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSaveImgActivity$initClickListener$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSaveImgActivity$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        boolean zIsNightMode;
        Intent intent;
        AiPortraitModelListResponse aiPortraitModelListResponse = ((C0GSI) aCListenerS46S0100000_9.l0).getUiStates().getState().LIZIZ;
        if (aiPortraitModelListResponse != null) {
            Activity activity = ((C0GSI) aCListenerS46S0100000_9.l0).getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                zIsNightMode = intent.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
            } else {
                zIsNightMode = TiktokSkinHelper.isNightMode();
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C0GSI) aCListenerS46S0100000_9.l0).getActivity(), "//tools/ai_creation/portrait");
            smartRouteBuildRoute.withParam("force_dark", zIsNightMode);
            smartRouteBuildRoute.withParam("enter_from", ((C0GSI) aCListenerS46S0100000_9.l0).getUiStates().getState().LIZLLL);
            smartRouteBuildRoute.withParam("shoot_way", ((C0GSI) aCListenerS46S0100000_9.l0).getUiStates().getState().LIZLLL);
            smartRouteBuildRoute.withParam("ai_entrance", ((C0GSI) aCListenerS46S0100000_9.l0).getUiStates().getState().LIZJ);
            smartRouteBuildRoute.withParam("aigc_type", ((C0GSI) aCListenerS46S0100000_9.l0).getUiStates().getState().LJ);
            smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
            smartRouteBuildRoute.open(10001);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSwitchPanelScene$onPortraitManagerClick$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSwitchPanelScene$onPortraitManagerClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$23(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        int iIntValue;
        String simpleName;
        DuetLayoutScene duetLayoutScene = (DuetLayoutScene) aCListenerS46S0100000_9.l0;
        Integer num = (Integer) duetLayoutScene.LLJJJIL().O71().getValue();
        int i = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        duetLayoutScene.d = iIntValue;
        DuetLayoutScene duetLayoutScene2 = (DuetLayoutScene) aCListenerS46S0100000_9.l0;
        if (duetLayoutScene2.d != 1) {
            i = 1;
        }
        duetLayoutScene2.d = i;
        duetLayoutScene2.LLJJJIL().Lp(((DuetLayoutScene) aCListenerS46S0100000_9.l0).d);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.due.DuetLayoutScene$initView$4", "com_ss_android_ugc_aweme_shortvideo_duet_DuetLayoutScene$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$27(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        boolean zIsLogin;
        T t2;
        T t3;
        InterfaceC497690JWy accountService;
        ImagesPublishFragment imagesPublishFragment = (ImagesPublishFragment) aCListenerS46S0100000_9.l0;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        String simpleName = null;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(imagesPublishFragment.getActivity(), "video_post_page", (String) null, 12));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            ImagesAdvanceSettingsManager imagesAdvanceSettingsManager = imagesPublishFragment.f12562O;
            if (imagesAdvanceSettingsManager != null) {
                imagesAdvanceSettingsManager.showPanel(0, null);
            }
            t3 = Unit.INSTANCE;
        } else {
            t3 = 0;
        }
        c420420GTt.LIZIZ = t3;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ImagesPublishFragment$init$7", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishFragment$init$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        int iIntValue;
        AiPortraitUserModelStruct modelInfoImpl;
        Integer dailyRemainingCreateTimesImpl;
        String simpleName;
        AIGCPortraitTopBannerView aIGCPortraitTopBannerView = (AIGCPortraitTopBannerView) aCListenerS46S0100000_9.l0;
        aIGCPortraitTopBannerView.getClass();
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZJ(aIGCPortraitTopBannerView.getContext(), "请检查网络链接后重试");
        } else {
            AiPortraitModelListResponse aiPortraitModelListResponse = aIGCPortraitTopBannerView.f8597m;
            if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl = modelInfoImpl.getDailyRemainingCreateTimesImpl()) != null) {
                iIntValue = dailyRemainingCreateTimesImpl.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue >= aIGCPortraitTopBannerView.n.LIZ()) {
                aIGCPortraitTopBannerView.LIZIZ();
            } else if (iIntValue <= 0) {
                Context context = aIGCPortraitTopBannerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "今日体验次数已用完，明天再来试试吧";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
            } else {
                Context context2 = aIGCPortraitTopBannerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1DRD c1drd = new C1DRD();
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LIZIZ = "确定新增 AI 形象吗？";
                c2260271DSc.LIZ = "今天还有 dailyRemainingTimes 次创建机会";
                c1drd.LIZ("再想想", new DialogInterface.OnClickListener() { // from class: X.0GT1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                c1drd.LIZIZ("创建形象", new ACListenerS538S0100000_9(aIGCPortraitTopBannerView, 2));
                c1drd.LIZ.LJFF = 0;
                CreativeStyleDialogFactory.LIZ(context2, 1433, c1drd).show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.AIGCPortraitTopBannerView$observeUiState$1$3$1", "com_ss_android_ugc_aweme_album_widget_AIGCPortraitTopBannerView$observeUiState$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        FragmentActivity activity = ((EditAwemePublishFragment) aCListenerS46S0100000_9.l0).getActivity();
        String simpleName = null;
        if (activity != null) {
            VideoPublishEditModel videoPublishEditModel = ((EditAwemePublishFragment) aCListenerS46S0100000_9.l0).d;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, C717990RzG.LIZ(activity, videoPublishEditModel, null, "video_edit_aweme"), 2);
            activity.overridePendingTransition(R.anim.bottom_in, R.anim.bottom_out);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.EditAwemePublishFragment$initDownloadImageManager$1$2$1", "com_ss_android_ugc_aweme_shortvideo_ui_update_EditAwemePublishFragment$initDownloadImageManager$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        aCListenerS46S0100000_9.getClass();
        VideoPublishEditModel videoPublishEditModel = ((EditAwemePublishFragment) aCListenerS46S0100000_9.l0).d;
        String simpleName = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        VideoPublishEditModel videoPublishEditModel2 = ((EditAwemePublishFragment) aCListenerS46S0100000_9.l0).d;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        PublishMobHelper.LIZJ(videoPublishEditModel, videoPublishEditModel2.getEditReportModel().getEnterFrom());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.EditAwemePublishFragment$initView$2", "com_ss_android_ugc_aweme_shortvideo_ui_update_EditAwemePublishFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        User user = ((MvDetailItemFragment) aCListenerS46S0100000_9.l0).getUser();
        if (user != null) {
            Context contextRequireContext = ((MvDetailItemFragment) aCListenerS46S0100000_9.l0).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
            if (interfaceC432780GrJ != null) {
                interfaceC432780GrJ.LJ(contextRequireContext, user);
            }
            InterfaceC432780GrJ interfaceC432780GrJ2 = C432630Gr4.LIZIZ;
            if (interfaceC432780GrJ2 != null) {
                Pair[] pairArr = new Pair[4];
                pairArr[0] = new Pair("enter_method", "click_head");
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                pairArr[1] = new Pair("to_user_id", uid);
                pairArr[2] = new Pair("relation_tag", String.valueOf(user.getFollowStatus()));
                pairArr[3] = new Pair("enter_from", "mv_card");
                interfaceC432780GrJ2.LJFF("enter_personal_detail", MapsKt__MapsKt.mapOf(pairArr), true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.MvDetailItemFragment$initData$5", "com_ss_android_ugc_aweme_tools_cutsamemv_detail_MvDetailItemFragment$initData$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        User user = ((MvDetailItemFragment) aCListenerS46S0100000_9.l0).getUser();
        if (user != null) {
            Context contextRequireContext = ((MvDetailItemFragment) aCListenerS46S0100000_9.l0).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
            if (interfaceC432780GrJ != null) {
                interfaceC432780GrJ.LJ(contextRequireContext, user);
            }
            InterfaceC432780GrJ interfaceC432780GrJ2 = C432630Gr4.LIZIZ;
            if (interfaceC432780GrJ2 != null) {
                Pair[] pairArr = new Pair[4];
                pairArr[0] = new Pair("enter_method", "click_name");
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                pairArr[1] = new Pair("to_user_id", uid);
                pairArr[2] = new Pair("relation_tag", String.valueOf(user.getFollowStatus()));
                pairArr[3] = new Pair("enter_from", "mv_card");
                interfaceC432780GrJ2.LJFF("enter_personal_detail", MapsKt__MapsKt.mapOf(pairArr), true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.MvDetailItemFragment$initData$6", "com_ss_android_ugc_aweme_tools_cutsamemv_detail_MvDetailItemFragment$initData$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        View view2;
        aCListenerS46S0100000_9.getClass();
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_has_closed_header_view");
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        DraftHeaderViewHolder draftHeaderViewHolder = ((C425840Gg7) aCListenerS46S0100000_9.l0).y;
        if (draftHeaderViewHolder != null && (view2 = draftHeaderViewHolder.itemView) != null) {
            LayoutParamExtensionsKt.LIZLLL(view2, 0);
        }
        Lazy lazy = DraftMobUtils.LIZ;
        DraftMobUtils.LIZJ(((C425840Gg7) aCListenerS46S0100000_9.l0).f1575t);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ada.DraftBoxAdapter$onBindBasicViewHolder$1", "com_ss_android_ugc_aweme_tools_draftui_draftbox_adapter_DraftBoxAdapter$onBindBasicViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$44(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String str;
        aCListenerS46S0100000_9.getClass();
        HashMap map = new HashMap();
        if (C19781212Kx.LIZIZ) {
            str = "click_save_draft";
        } else {
            str = "personal_homepage";
        }
        map.put("from_draft_box", str);
        map.put("enter_from", "draft");
        DraftToRecordNavigator draftToRecordNavigator = new DraftToRecordNavigator(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, "direct_shoot", 62);
        FragmentActivity activity = ((DraftBoxFragment) aCListenerS46S0100000_9.l0).getActivity();
        String simpleName = null;
        if (activity != null && ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().checkIsAlreadyPublished(activity)) {
            if (ActivityStack.isAppBackGround()) {
                C1G59.LJIILIIL(C0GFS.LIZIZ, "app is running background");
            } else {
                draftToRecordNavigator.LIZJ(activity, null, map);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.DraftBoxFragment$showEmptyView$2", "com_ss_android_ugc_aweme_tools_draftui_draftbox_DraftBoxFragment$showEmptyView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String aid;
        String eventType;
        aCListenerS46S0100000_9.getClass();
        String eventType2 = null;
        try {
            try {
                ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
                Aweme aweme = ((FeedAISearchEntrancePresenter) aCListenerS46S0100000_9.l0).e;
                Context context = view.getContext();
                VideoItemParams videoItemParams = ((FeedAISearchEntrancePresenter) aCListenerS46S0100000_9.l0).videoItemParams;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                iSearchService.LJLLI(aweme, context, eventType, null, Boolean.FALSE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.sea.pre.FeedAISearchEntrancePresenter$initClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_search_presenter_FeedAISearchEntrancePresenter$initClickListener$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//search/ai_original_page");
                Aweme aweme2 = ((FeedAISearchEntrancePresenter) aCListenerS46S0100000_9.l0).e;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                smartRouteBuildRoute.withParam("aweme_id", aid);
                VideoItemParams videoItemParams2 = ((FeedAISearchEntrancePresenter) aCListenerS46S0100000_9.l0).videoItemParams;
                if (videoItemParams2 != null) {
                    eventType2 = videoItemParams2.getEventType();
                }
                smartRouteBuildRoute.withParam("enter_from", eventType2);
                smartRouteBuildRoute.withParam("is_from_dual", false);
                smartRouteBuildRoute.open();
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS46S0100000_9.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.con6.sea.pre.FeedAISearchEntrancePresenter$initClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_search_presenter_FeedAISearchEntrancePresenter$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            ((FeedAISearchEntrancePresenter) aCListenerS46S0100000_9.l0).U("ai_publish_view_more_button_click");
            ((FeedAISearchEntrancePresenter) aCListenerS46S0100000_9.l0).T("ai_chat_button_click");
        }
    }

    public static void LIZ$50(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        aCListenerS46S0100000_9.getClass();
        String simpleName = null;
        try {
            final Map<String, Map<String, String>> composerMob = ((C0GUB) aCListenerS46S0100000_9.l0).getCreationData().getPassThroughData().getComposerMob();
            if (composerMob != null) {
                final String str = "chat_redpacket_cover_edit_retry";
                if ((!composerMob.isEmpty()) && composerMob.containsKey("chat_redpacket_cover_edit_retry")) {
                    CreativeMonitorExperiment.LJII("chat_redpacket_cover_edit_retry", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.financial.FinancialMangoFlowControlUIEditorView$uploadRetryEvent$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam(composerMob.get(str));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            ReturnLogicCommonFunctionKt.LIZLLL(((C0GUB) aCListenerS46S0100000_9.l0).getDiContainer(), new OnPreLogic(((C0GUB) aCListenerS46S0100000_9.l0).getDiContainer()), new C420720GUx(((C0GUB) aCListenerS46S0100000_9.l0).getDiContainer()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.fin.FinancialMangoFlowControlUIEditorView$1", "com_ss_android_ugc_aweme_tools_infini_financial_FinancialMangoFlowControlUIEditorView$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fin.FinancialMangoFlowControlUIEditorView$1", "com_ss_android_ugc_aweme_tools_infini_financial_FinancialMangoFlowControlUIEditorView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        aCListenerS46S0100000_9.getClass();
        SlotEditDefaultBottomTab slotEditDefaultBottomTab = (SlotEditDefaultBottomTab) aCListenerS46S0100000_9.l0;
        MemoriesEditMob.LJFF((CreationData) slotEditDefaultBottomTab.g.getValue(slotEditDefaultBottomTab, SlotEditDefaultBottomTab.n[3]), ((SlotEditDefaultBottomTab) aCListenerS46S0100000_9.l0).a);
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11638d, ((SlotEditDefaultBottomTab) aCListenerS46S0100000_9.l0).a);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.slotedit.SlotEditDefaultBottomTab$onViewCreated$2", "com_ss_android_ugc_aweme_tools_infini_slotedit_SlotEditDefaultBottomTab$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        StoryEditBottomBarScene storyEditBottomBarScene = (StoryEditBottomBarScene) aCListenerS46S0100000_9.l0;
        C680160QfL c680160QfL = storyEditBottomBarScene.N;
        KProperty<?>[] kPropertyArr = StoryEditBottomBarScene.v2;
        C0U8H c0u8h = (C0U8H) c680160QfL.getValue(storyEditBottomBarScene, kPropertyArr[7]);
        if (c0u8h != null) {
            if (!c0u8h.LJIILJJIL()) {
                c0u8h.LLLLLLLZIL("click_bottom_left_btn", true, false, true, 1);
            } else {
                c0u8h.LLLLLLLZIL("click_bottom_left_btn", false, false, true, 1);
            }
        } else {
            StoryEditBottomBarScene storyEditBottomBarScene2 = (StoryEditBottomBarScene) aCListenerS46S0100000_9.l0;
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) storyEditBottomBarScene2.M.getValue(storyEditBottomBarScene2, kPropertyArr[6]);
            if (editSlideSlipBottomStickerApi != null) {
                if (!editSlideSlipBottomStickerApi.LJIILJJIL()) {
                    editSlideSlipBottomStickerApi.LLLLLLLZIL("click_bottom_left_btn", true, false, true, 1);
                } else {
                    editSlideSlipBottomStickerApi.LLLLLLLZIL("click_bottom_left_btn", false, false, true, 1);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.StoryEditBottomBarScene$leftEffectListener$1", "com_ss_android_ugc_gamora_editor_toolbar_StoryEditBottomBarScene$leftEffectListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        String simpleName;
        C204921150i c204921150i = (C204921150i) aCListenerS46S0100000_9.l0;
        if (!NoDoubleClickUtils.isDoubleClick(c204921150i.b)) {
            String str = c204921150i.u;
            if (str != null && str.length() != 0) {
                SmartRouter.buildRoute(c204921150i.o, c204921150i.u).open();
            }
            c204921150i.V("activity_video_btn_click");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClick: schema=");
            sb.append(c204921150i.u);
            sb.append(", hasCode=");
            sb.append(c204921150i.hashCode());
            campaignLogger.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.con38.OrderConcertBottomPresenter$initView$1", "com_ss_android_ugc_aweme_campaign_impl_concert_OrderConcertBottomPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        Aweme aweme;
        Aweme aweme2;
        long seriesCurrentEpisode;
        String aid;
        SeriesStructV2 info;
        Long l;
        aCListenerS46S0100000_9.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            PlayletCardStruct playletCardStruct = ((C1698510uBy) aCListenerS46S0100000_9.l0).s;
            long seriesCurrentEpisode2 = 0;
            if (playletCardStruct != null && (info = playletCardStruct.getInfo()) != null && (l = info.watchedEpisode) != null && l.longValue() > 0) {
                C1698510uBy c1698510uBy = (C1698510uBy) aCListenerS46S0100000_9.l0;
                PlayletCardStruct playletCardStruct2 = c1698510uBy.s;
                if (playletCardStruct2 != null) {
                    c1698510uBy.i2(playletCardStruct2, c1698510uBy.h2(playletCardStruct2), "continue_watch");
                }
            } else {
                C1698510uBy c1698510uBy2 = (C1698510uBy) aCListenerS46S0100000_9.l0;
                PlayletCardStruct playletCardStruct3 = c1698510uBy2.s;
                if (playletCardStruct3 != null) {
                    List<Aweme> awemeList = playletCardStruct3.getAwemeList();
                    if (awemeList != null) {
                        aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
                    } else {
                        aweme = null;
                    }
                    List<Aweme> awemeList2 = playletCardStruct3.getAwemeList();
                    if (awemeList2 != null) {
                        aweme2 = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) awemeList2);
                    } else {
                        aweme2 = null;
                    }
                    if (aweme != null) {
                        seriesCurrentEpisode = aweme.getSeriesCurrentEpisode();
                    } else {
                        seriesCurrentEpisode = 0;
                    }
                    if (aweme2 != null) {
                        seriesCurrentEpisode2 = aweme2.getSeriesCurrentEpisode();
                    }
                    if (seriesCurrentEpisode > seriesCurrentEpisode2) {
                        aweme = aweme2;
                    }
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    c1698510uBy2.i2(playletCardStruct3, aid, "new_watch");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.profiletab.vie.PlayletTabCardViewHolder$initListener$1", "com_ss_android_ugc_aweme_playlet_profiletab_viewholder_PlayletTabCardViewHolder$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$45(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        C426610GhM c426610GhM = (C426610GhM) aCListenerS46S0100000_9.l0;
        if (c426610GhM.n) {
            if (C2313071FZe.LIZLLL((AwemeDraft) c426610GhM.a)) {
                Context context = c426610GhM.q;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "努力生成中，完成将通知你";
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                return;
            }
            c426610GhM.j.setChecked(!c426610GhM.a.LJFF());
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - c426610GhM.r < 500) {
            return;
        }
        c426610GhM.r = jCurrentTimeMillis;
        LiveModel liveModelLJJLIIIJLLLLLLLZ = ((AwemeDraft) c426610GhM.a).LJJLIIIJLLLLLLLZ();
        if (liveModelLJJLIIIJLLLLLLLZ != null && EnterInfiniBlockUtil.LIVE_HIGHLIGHT.equals(liveModelLJJLIIIJLLLLLLLZ.getLiveType())) {
            new C425940GgH(new C425930GgG(liveModelLJJLIIIJLLLLLLLZ.getTrackExtras()).LIZ).LIZIZ("draft_video_click").LIZ();
        }
        c426610GhM.p.px(c426610GhM.getAdapterPosition(), (AwemeDraft) c426610GhM.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$21(Y.ACListenerS46S0100000_9 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS46S0100000_9.LIZ$21(Y.ACListenerS46S0100000_9, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$39(Y.ACListenerS46S0100000_9 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS46S0100000_9.LIZ$39(Y.ACListenerS46S0100000_9, android.view.View):void");
    }

    public static void LIZ$52(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) throws Throwable {
        C425600Gfj c425600Gfj = (C425600Gfj) aCListenerS46S0100000_9.l0;
        String simpleName = null;
        if (c425600Gfj.b == null && c425600Gfj.getActivity() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c425600Gfj.getActivity()), R.layout.__res_0x7f0d1fc0, null, false);
            c425600Gfj.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rk1);
            c425600Gfj.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rk0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rky);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (C3162014j.LIZ() != 0 && !C1920960zyl.LIZ(c425600Gfj.getUiStates().getState().LIZ)) {
                TextView textView = c425600Gfj.c;
                if (textView != null) {
                    textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f082693, 0, 0, 0);
                }
                TextView textView2 = c425600Gfj.c;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f110e45);
                }
            }
            TextView textView3 = c425600Gfj.c;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(c425600Gfj, 4274));
            }
            TextView textView4 = c425600Gfj.d;
            if (textView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(c425600Gfj, 4275));
            }
            Activity activity = c425600Gfj.getActivity();
            Intrinsics.checkNotNull(activity);
            C1386130m48 c1386130m48 = new C1386130m48();
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LIZLLL = false;
            c1386110m46.LJIIZILJ = false;
            c1386110m46.LJ = true;
            c1386110m46.LJIJI = true;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            c1386130m48.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C1386110m46 c1386110m462 = c1386130m48.LIZ;
            c1386110m462.LJFF = false;
            c1386110m462.LJJII = true;
            c425600Gfj.b = CreativeStylePopoverFactory.LIZ(activity, 1604, c1386130m48);
        }
        InterfaceC1386040m3z interfaceC1386040m3z = c425600Gfj.b;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.LJII(c425600Gfj.a, 80, false, 0.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -86, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        c425600Gfj.getUiActions().LIZLLL.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mor.InfiniMoreSettingScene$initView$1", "com_ss_android_ugc_aweme_tools_infini_more_InfiniMoreSettingScene$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS46S0100000_9 aCListenerS46S0100000_9, View view) {
        View view2;
        RecyclerView recyclerView;
        int iFindLastVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        List listLIZLLL;
        List<Aweme> listInvoke;
        Fragment fragment = ((C05WE) aCListenerS46S0100000_9.l0).getFragment();
        String simpleName = null;
        if (fragment != null && (view2 = fragment.getView()) != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cyz)) != null) {
            ((C05WE) aCListenerS46S0100000_9.l0).getClass();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int iFindLastVisibleItemPosition2 = 0;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindFirstVisibleItemPositions);
                if (numMaxOrNull != null) {
                    iFindLastVisibleItemPosition = numMaxOrNull.intValue();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull2 = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull2 != null) {
                    iFindLastVisibleItemPosition2 = numMaxOrNull2.intValue();
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
            } else {
                boolean z = layoutManager instanceof LinearLayoutManager;
                if (z && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                if (z && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                }
            }
            Pair pair = new Pair(Integer.valueOf(iFindLastVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition2));
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            Function0<List<Aweme>> getAwemes = ((C05WE) aCListenerS46S0100000_9.l0).getGetAwemes();
            if (getAwemes != null && (listInvoke = getAwemes.invoke()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listInvoke, 10));
                Iterator<T> it = listInvoke.iterator();
                while (it.hasNext()) {
                    String aid = ((Aweme) it.next()).getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    arrayList.add(aid);
                }
                listLIZLLL = C1688520tvr.LIZLLL(iIntValue, iIntValue2 + 1, arrayList);
            } else {
                listLIZLLL = null;
            }
            IMLChannelDebugService mLChannelDebugService = LocalTest.get().getMLChannelDebugService();
            if (mLChannelDebugService != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mLChannelDebugService.openDebugActivity(context, new MLChannelDebugParams(listLIZLLL));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS46S0100000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ui.DebugTagView$1", "com_ss_android_ugc_aweme_ml_video_channel_ui_DebugTagView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS46S0100000_9 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS46S0100000_9.LIZ$8(Y.ACListenerS46S0100000_9, android.view.View):void");
    }
}
