package Y;

import X.C0GIJ;
import X.C0GIK;
import X.C0GL1;
import X.C0GL3;
import X.C0GLE;
import X.C0GMS;
import X.C0GMT;
import X.C0GPA;
import X.C0GPB;
import X.C0GQX;
import X.C0GRR;
import X.C0GRS;
import X.C0GRV;
import X.C0GUA;
import X.C0GV3;
import X.C0GV4;
import X.C0QQP;
import X.C0XF7;
import X.C0XNL;
import X.C1373810lkG;
import X.C19781212Kx;
import X.C1DRD;
import X.C2268221DjV;
import X.C417810GJs;
import X.C418540GMn;
import X.C419900GRt;
import X.C421100GWj;
import X.C421110GWk;
import X.C421590GYg;
import X.C425730Gfw;
import X.C425790Gg2;
import X.C425840Gg7;
import X.C426080GgV;
import X.C426110GgY;
import X.C426470Gh8;
import X.C430560Gnj;
import X.C567970M9g;
import X.C676260QXt;
import X.C677850Qbc;
import X.C827060WPt;
import X.InterfaceC419010GOi;
import X.InterfaceC419370GPs;
import X.InterfaceC426510GhC;
import X.InterfaceC672920QKx;
import X.InterfaceC719760S5b;
import X.InterfaceC741680SwN;
import X.InterfaceC764920Tsl;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.interest.action.AlbumCellVH;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumInfo;
import com.bytedance.ies.uikit.layout.WrapLineFlowLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.mob.ImageThumbsMobHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.port.internal.draft.ReshootHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcRefImage;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordVideoResult;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationMultiLoraChooseActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.SelectActionType;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSaveImgActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSaveImgActivity$selectDefaultPortraitModel$1;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageResult;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreatorUtil;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointMultiMusicView;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene$onViewCreated$1$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum.ImagesPublishEnterAlbumAction;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy;
import com.ss.android.ugc.aweme.tools.draft.service.DraftToRecordNavigator;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.DraftHeaderViewHolder;
import com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene;
import com.ss.android.ugc.aweme.tools.infini.comment.CommentLivePhotoLabelScene;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.view.AICreationBottomPanel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsScene;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.jumpalbum.ImagesEditingEnterAlbumAction;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.ss.ugc.aweme.creative.MusicModel;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public class ACListenerS22S0200000_9 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$0(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$0(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$1(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$10(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$10(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$11(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$11(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$12(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$12(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$13(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$13(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$14(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$14(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$15(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$15(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$16(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$16(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$17(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$17(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$18(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$18(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$19(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$19(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$2(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$2(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$20(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$20(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$21(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$21(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$22(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$22(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$23(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$23(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$24(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$24(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$25(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$25(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$26(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$26(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$27(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$27(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$28(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$28(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$29(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$29(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$3(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$3(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$30(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$30(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$31(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$31(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$32(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$32(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$33(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$33(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$34(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$34(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$35(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$35(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$36(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$36(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$37(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$37(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$38(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$38(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$4(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$4(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$5(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$5(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$6(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$6(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$7(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$7(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$8(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$8(aCListenerS22S0200000_9, view);
        }
    }

    public static final void onClick$9(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS22S0200000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0200000_9.class.getName());
            LIZ$9(aCListenerS22S0200000_9, view);
        }
    }

    public static void LIZ$19(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        ((StickPointMultiMusicView) aCListenerS22S0200000_9.l0).LIZLLL(0);
        StyleTabLayout styleTabLayout = (StyleTabLayout) aCListenerS22S0200000_9.l1;
        styleTabLayout.selectTab(styleTabLayout.getTabAt(0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.v.StickPointMultiMusicView$initTabLayout$1$1$1", "com_ss_android_ugc_aweme_shortvideo_cut_stickingpoint_view_StickPointMultiMusicView$initTabLayout$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        ((StickPointMultiMusicView) aCListenerS22S0200000_9.l0).LIZLLL(1);
        StyleTabLayout styleTabLayout = (StyleTabLayout) aCListenerS22S0200000_9.l1;
        styleTabLayout.selectTab(styleTabLayout.getTabAt(1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.v.StickPointMultiMusicView$initTabLayout$1$2$1", "com_ss_android_ugc_aweme_shortvideo_cut_stickingpoint_view_StickPointMultiMusicView$initTabLayout$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$23(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        BaseListCellComponentProxy baseListCellComponentProxy = (BaseListCellComponentProxy) aCListenerS22S0200000_9.l0;
        C827060WPt c827060WPt = (C827060WPt) aCListenerS22S0200000_9.l1;
        baseListCellComponentProxy.LJIL(c827060WPt.LJ, (C0XF7) c827060WPt.LJFF);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.BaseListCellComponentProxy$defaultOnOtherDiffViewCreated$1", "com_ss_android_ugc_aweme_sidebar_component_BaseListCellComponentProxy$defaultOnOtherDiffViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$24(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        BaseListCellComponentProxy baseListCellComponentProxy = (BaseListCellComponentProxy) aCListenerS22S0200000_9.l0;
        C827060WPt c827060WPt = (C827060WPt) aCListenerS22S0200000_9.l1;
        baseListCellComponentProxy.LJIL(c827060WPt.LJ, (C0XF7) c827060WPt.LJFF);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.BaseListCellComponentProxy$onViewCreated$1$1", "com_ss_android_ugc_aweme_sidebar_component_BaseListCellComponentProxy$onViewCreated$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        ((AtomicBoolean) aCListenerS22S0200000_9.l0).set(true);
        Iterator it = ((ArrayList) aCListenerS22S0200000_9.l1).iterator();
        while (it.hasNext()) {
            ((InterfaceC426510GhC) ((C426470Gh8) it.next()).LIZ).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.rep.ta.RestoreDraftTask$generateNewContext$1$1$1", "com_ss_android_ugc_aweme_tools_draft_repository_task_RestoreDraftTask$generateNewContext$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        AlbumCellVH albumCellVH;
        AlbumInfo albumInfo;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0) && (albumInfo = (albumCellVH = (AlbumCellVH) aCListenerS22S0200000_9.l1).g) != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(albumCellVH.b, "//interest/photo_album");
            smartRouteBuildRoute.withParam("album_id", albumInfo.getAlbumId());
            smartRouteBuildRoute.withParam("activity_id", albumInfo.getActivityId());
            smartRouteBuildRoute.withParam("activity_name", albumInfo.getAlbumName());
            smartRouteBuildRoute.withParam("enter_method", "group_album");
            smartRouteBuildRoute.withParam("previous_page", albumCellVH.a.get("previous_page"));
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.int27.act1.AlbumCellVH$special$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_interest_action_AlbumCellVH$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        CountDownTimer countDownTimer;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            if (AIGCRetryConfig.LIZ()) {
                ((UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1).getUiActions().LIZ.invoke(new C417810GJs(((UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJII, ((UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ, 4));
            } else {
                UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = (UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1;
                unifyAIGCEditLoadingScene.s = false;
                unifyAIGCEditLoadingScene.getUiActions().LIZ.invoke(new C417810GJs(((UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJII, null, 6));
                DuxTextView duxTextView = ((UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1).l;
                if (duxTextView != null && duxTextView.getVisibility() == 8 && (countDownTimer = ((UnifyAIGCEditLoadingScene) aCListenerS22S0200000_9.l1).r) != null) {
                    countDownTimer.start();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$initView$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_aigc_loading_UnifyAIGCEditLoadingScene$initView$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS22S0200000_9.l0, 500L)) {
            AIGCMobUtils.LJJLIIIIJ(((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ.LIZIZ, ((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ.LJI);
            ((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiActions().LIZIZ.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.cus2.AICreationLoraCustomPanelScene$initView$$inlined$setDebounceClickListener$7", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_custom_AICreationLoraCustomPanelScene$initView$$inlined$setDebounceClickListener$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity = (LoraMultiPortraitSaveImgActivity) aCListenerS22S0200000_9.l1;
            String str = loraMultiPortraitSaveImgActivity.n;
            if (str == null) {
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitSaveImgActivity", "select default model id is null");
            } else {
                Intrinsics.checkNotNull(str);
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraMultiPortraitSaveImgActivity$selectDefaultPortraitModel$1(str, System.currentTimeMillis(), loraMultiPortraitSaveImgActivity, null), 3, null);
                if (((LoraMultiPortraitSaveImgActivity) aCListenerS22S0200000_9.l1).r) {
                    AIGCMobUtils.LJJJ("ai_record", "change_role");
                }
                C0GIK c0gik = C0GIK.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select default model, model id is ");
                sb.append(((LoraMultiPortraitSaveImgActivity) aCListenerS22S0200000_9.l1).n);
                ToolsLogUtil.i(c0gik, "LoraMultiPortraitSaveImgActivity", StringBuilderCache.release(sb));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSaveImgActivity$initClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSaveImgActivity$initClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity = (LoraMultiPortraitSaveImgActivity) aCListenerS22S0200000_9.l1;
            String str = loraMultiPortraitSaveImgActivity.n;
            if (str == null) {
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitSaveImgActivity", "delete model id is null");
            } else {
                Intrinsics.checkNotNull(str);
                if (!NetworkStateManager.getInstance().LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                } else {
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZIZ = loraMultiPortraitSaveImgActivity.getString(R.string.__res_0x7f110408);
                    c1drd.LIZ.LIZ = loraMultiPortraitSaveImgActivity.getString(R.string.__res_0x7f11043e, Integer.valueOf(loraMultiPortraitSaveImgActivity.s));
                    c1drd.LIZ(loraMultiPortraitSaveImgActivity.getString(R.string.__res_0x7f110402), new ACListenerS202S0000000_9(1));
                    c1drd.LIZIZ(loraMultiPortraitSaveImgActivity.getString(R.string.__res_0x7f110403), new ACListenerS68S1100000_9(loraMultiPortraitSaveImgActivity, str, 0));
                    c1drd.LIZ.LJFF = 2;
                    CreativeStyleDialogFactory.LIZ(loraMultiPortraitSaveImgActivity, 1433, c1drd).show();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSaveImgActivity$initClickListener$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSaveImgActivity$initClickListener$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$14(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            C0GV4 c0gv4 = ((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LIZIZ;
            if (c0gv4 instanceof C0GV3) {
                ((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).getUiActions().LJI.invoke(c0gv4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelScene$initView$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelScene$initView$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        C421100GWj c421100GWj;
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType;
        C421110GWk keyword;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            ArrayList arrayList = new ArrayList();
            WrapLineFlowLayout wrapLineFlowLayout = ((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).d;
            if (wrapLineFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                wrapLineFlowLayout = null;
            }
            int childCount = wrapLineFlowLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                WrapLineFlowLayout wrapLineFlowLayout2 = ((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).d;
                if (wrapLineFlowLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                    wrapLineFlowLayout2 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(wrapLineFlowLayout2, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C421100GWj) && (c421100GWj = (C421100GWj) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && c421100GWj.a) {
                    C421110GWk keyword2 = c421100GWj.getKeyword();
                    if (keyword2 != null) {
                        aICreationArtStyleKeywordType = keyword2.LIZ;
                    } else {
                        aICreationArtStyleKeywordType = null;
                    }
                    if (aICreationArtStyleKeywordType == AICreationArtStyleKeywordType.CUSTOMIZED && (keyword = c421100GWj.getKeyword()) != null) {
                        arrayList.add(keyword);
                    }
                }
            }
            ((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).getUiActions().LJIIIIZZ.invoke(arrayList);
            AIGCMobUtils.LJJIZ(((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJFF.LIZIZ, ((AICreationCreatePanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJFF.LIZJ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelScene$initView$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelScene$initView$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$16(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            C0GV4 c0gv4 = ((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LIZIZ.getState().LIZIZ;
            if (c0gv4 instanceof C0GV3) {
                ((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LIZJ.LJI.invoke(c0gv4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelCreateEffectHolder$initView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelCreateEffectHolder$initView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        C421100GWj c421100GWj;
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType;
        C421110GWk keyword;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            ArrayList arrayList = new ArrayList();
            WrapLineFlowLayout wrapLineFlowLayout = ((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LJI;
            if (wrapLineFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                wrapLineFlowLayout = null;
            }
            int childCount = wrapLineFlowLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                WrapLineFlowLayout wrapLineFlowLayout2 = ((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LJI;
                if (wrapLineFlowLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsLayout");
                    wrapLineFlowLayout2 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(wrapLineFlowLayout2, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C421100GWj) && (c421100GWj = (C421100GWj) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && c421100GWj.a) {
                    C421110GWk keyword2 = c421100GWj.getKeyword();
                    if (keyword2 != null) {
                        aICreationArtStyleKeywordType = keyword2.LIZ;
                    } else {
                        aICreationArtStyleKeywordType = null;
                    }
                    if (aICreationArtStyleKeywordType == AICreationArtStyleKeywordType.CUSTOMIZED && (keyword = c421100GWj.getKeyword()) != null) {
                        arrayList.add(keyword);
                    }
                }
            }
            ((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LIZJ.LJIIIIZZ.invoke(arrayList);
            AIGCMobUtils.LJJIZ(((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LIZIZ.getState().LJFF.LIZIZ, ((AICreationCreatePanelCreateEffectHolder) aCListenerS22S0200000_9.l1).LIZIZ.getState().LJFF.LIZJ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelCreateEffectHolder$initView$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelCreateEffectHolder$initView$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        CoCreateMobParam mobParams;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            List<CoCreatorModel> listCl1 = ((CoCreatorEditActivity) aCListenerS22S0200000_9.l1).Y3().cl1();
            ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParamZ3 = ((CoCreatorEditActivity) aCListenerS22S0200000_9.l1).Z3();
            if (iCoCreatorEditActivityLauncher$PageParamZ3 != null && (mobParams = iCoCreatorEditActivityLauncher$PageParamZ3.getMobParams()) != null) {
                CoCreateMob.LJIIJ(mobParams, listCl1);
            }
            if (!((CoCreatorEditActivity) aCListenerS22S0200000_9.l1).W3()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save cocreator = ");
                sb.append(CoCreatorUtil.LIZJ(listCl1));
                CoCreatorUtil.LIZLLL(StringBuilderCache.release(sb));
                ICoCreatorEditActivityLauncher$PageResult iCoCreatorEditActivityLauncher$PageResult = new ICoCreatorEditActivityLauncher$PageResult(listCl1);
                Intent intent = new Intent();
                C430560Gnj c430560Gnj = CoCreatorEditActivity.o;
                c430560Gnj.getClass();
                c430560Gnj.LIZ.getClass();
                intent.putExtra("param_content", iCoCreatorEditActivityLauncher$PageResult);
                ((CoCreatorEditActivity) aCListenerS22S0200000_9.l1).setResult(-1, intent);
                ((CoCreatorEditActivity) aCListenerS22S0200000_9.l1).finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.cre20.CoCreatorEditActivity$onCreate$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorEditActivity$onCreate$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        C0QQP c0qqp = (C0QQP) aCListenerS22S0200000_9.l0;
        c0qqp.getClass();
        final Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(c0qqp, 95));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            final C0QQP c0qqp2 = (C0QQP) aCListenerS22S0200000_9.l0;
            final Context context = (Context) aCListenerS22S0200000_9.l1;
            c0qqp2.getClass();
            orNull.asyncService("poiWithCameraAlbumEntry", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$generateFlowCallback$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    IComposerService iComposerServiceComposerService = service.uiService().composerService();
                    final C0QQP c0qqp3 = c0qqp2;
                    iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1
                        @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                        public final String getCallbackTag() {
                            return "poiWithCameraAlbumEntryCallback";
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                        public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                            List arrayList;
                            List<MyMediaModel> listLJIIL;
                            Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                            Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                            Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                            if (Intrinsics.areEqual(actionTag, "RecordPhotoVideoFlowConfig")) {
                                if ((iFlowResult instanceof RecordPhotoResult) || (iFlowResult instanceof RecordVideoResult)) {
                                    InterfaceC672920QKx interfaceC672920QKxInvoke = c0qqp3.LIZLLL.invoke();
                                    if (interfaceC672920QKxInvoke == null || (listLJIIL = interfaceC672920QKxInvoke.LJIIL()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJIIL)) == null) {
                                        arrayList = new ArrayList();
                                    }
                                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(c0qqp3.LIZ), Dispatchers.getMain(), null, new POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1(c0qqp3, arrayList, iFlowResult, null), 2, null);
                                }
                            }
                        }
                    });
                    if (context instanceof Activity) {
                        service.uiService().recordService().setAllowCameraReopen(true);
                        C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat((Activity) context);
                        IComposerService iComposerServiceComposerService2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                        Activity activity = (Activity) context;
                        CameraComposer camera = creation.getCamera();
                        Intrinsics.checkNotNull(camera);
                        IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService2, activity, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), null, creation.getFeatureConfig(), creation.getFlowConfig(), null, CreationDslKt.callback(new ALambdaS896S0100000_12(service, 128)), 288, null);
                    }
                }
            });
        }
        C0QQP c0qqp3 = (C0QQP) aCListenerS22S0200000_9.l0;
        c0qqp3.getClass();
        CreativeMonitorExperiment.LJII("life_album_page_shoot_click", new ALambdaS893S0100000_9(c0qqp3, 96));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.com.POIWithCameraFlowControlUIAlbum$getAlbumFirstItemView$1", "com_ss_android_ugc_aweme_album_flow_common_POIWithCameraFlowControlUIAlbum$getAlbumFirstItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            ((FeatureTabScene) aCListenerS22S0200000_9.l1).LLJJIJIL().LJJIFFI();
            LifecycleOwnerKt.getLifecycleScope((FeatureTabScene) aCListenerS22S0200000_9.l1).launchWhenResumed(new FeatureTabScene$onViewCreated$1$1((FeatureTabScene) aCListenerS22S0200000_9.l1, null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.FeatureTabScene$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_FeatureTabScene$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        ArrayList arrayList;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            FragmentActivity fragmentActivityRequireActivity = ((ImagesPublishFragment) aCListenerS22S0200000_9.l1).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (!Intrinsics.areEqual("open_platform_share", ((ImagesPublishFragment) aCListenerS22S0200000_9.l1).BV().getEditReportModel().getEnterFrom())) {
                List<ImageEditBean> imageAlbumItems = ((ImagesPublishFragment) aCListenerS22S0200000_9.l1).BV().getImageAlbumData().getImageAlbumItems();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                Iterator<T> it = imageAlbumItems.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
                }
                arrayList = C567970M9g.LIZ(arrayList2);
            } else {
                arrayList = new ArrayList();
            }
            new ImagesPublishEnterAlbumAction(fragmentActivityRequireActivity, arrayList, ((ImagesPublishFragment) aCListenerS22S0200000_9.l1).BV(), new Pair(2, 100)).LIZ();
            ImageThumbsMobHelper.LIZLLL(((ImagesPublishFragment) aCListenerS22S0200000_9.l1).BV(), -1, "video_post_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ImagesPublishFragment$enableThumbnailDeleteItem$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishFragment$enableThumbnailDeleteItem$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        DraftHeaderViewHolder draftHeaderViewHolder;
        View view2;
        aCListenerS22S0200000_9.getClass();
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_has_closed_header_view");
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        ((View) aCListenerS22S0200000_9.l0).setVisibility(8);
        C425840Gg7 c425840Gg7 = ((DraftBoxFragment) aCListenerS22S0200000_9.l1).A;
        if (c425840Gg7 != null && (draftHeaderViewHolder = c425840Gg7.y) != null && (view2 = draftHeaderViewHolder.itemView) != null) {
            LayoutParamExtensionsKt.LIZLLL(view2, 0);
        }
        Lazy lazy = DraftMobUtils.LIZ;
        String enterFrom = ((DraftBoxFragment) aCListenerS22S0200000_9.l1).getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        DraftMobUtils.LIZJ(enterFrom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.DraftBoxFragment$initView$10$3", "com_ss_android_ugc_aweme_tools_draftui_draftbox_DraftBoxFragment$initView$10$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0) && !((Boolean) ((AiEnhancePanelScene) aCListenerS22S0200000_9.l1).getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene$onViewCreated$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373810lkG) obj).LIZ);
            }
        }).getValue()).booleanValue()) {
            ((AiEnhancePanelScene) aCListenerS22S0200000_9.l1).getUiActions().LJ.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.pa.AiEnhancePanelScene$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_tools_infini_aienhance_panel_AiEnhancePanelScene$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS22S0200000_9 r8, android.view.View r9) {
        /*
            java.lang.Object r0 = r8.l0
            android.view.View r0 = (android.view.View) r0
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r0)
            r4 = 0
            if (r0 != 0) goto L60
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment r0 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment) r0
            android.content.Context r6 = r0.getContext()
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment r0 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment) r0
            androidx.fragment.app.FragmentActivity r5 = r0.getActivity()
            if (r6 == 0) goto L5b
            if (r5 == 0) goto L60
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r7 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment r0 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment) r0
            com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel r0 = r0.BV()
            boolean r3 = r0.w
            java.lang.Object r1 = r8.l1
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment r1 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment) r1
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r1.s
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.getRetainWindowSchema()
        L37:
            java.lang.String r2 = r1.RV(r0)
            java.lang.String r1 = ""
            if (r2 != 0) goto L40
            r2 = r1
        L40:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment r0 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment) r0
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r0.s
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.getCid()
            if (r0 == 0) goto L4f
            r1 = r0
        L4f:
            r7.getClass()
            boolean r0 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LIZLLL(r3, r2, r6, r1, r5)
            if (r0 == 0) goto L5d
            goto L60
        L59:
            r0 = r4
            goto L37
        L5b:
            if (r5 == 0) goto L60
        L5d:
            r5.finish()
        L60:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lac
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto Lb8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lac
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto Lb8
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lac
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lac
            r2.<init>()     // Catch: java.lang.Exception -> Lac
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lac
            r2.append(r0)     // Catch: java.lang.Exception -> Lac
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lac
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Lac
            r2.append(r0)     // Catch: java.lang.Exception -> Lac
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lac
            if (r9 == 0) goto L99
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Lac
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lac
        L99:
            r2.append(r4)     // Catch: java.lang.Exception -> Lac
            r2.append(r1)     // Catch: java.lang.Exception -> Lac
            r2.append(r3)     // Catch: java.lang.Exception -> Lac
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lac
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lac
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lac
            return
        Lac:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.cha2.ui.ChallengeDetailFragment$onViewCreated$2$onChanged$$inlined$setDebounceClickListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_challenge_ui_ChallengeDetailFragment$onViewCreated$2$onChanged$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0200000_9.LIZ$3(Y.ACListenerS22S0200000_9, android.view.View):void");
    }

    public static void LIZ$30(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        String simpleName = null;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            Object objLJII = ((CommentLivePhotoLabelScene) aCListenerS22S0200000_9.l1).b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) ((InterfaceC419010GOi) objLJII).B41(InfiniWindowsPreviewApi.class);
            if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null) {
                Object objLJII2 = ((CommentLivePhotoLabelScene) aCListenerS22S0200000_9.l1).b.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC764920Tsl interfaceC764920Tsl = (InterfaceC764920Tsl) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC764920Tsl.class);
                if (interfaceC764920Tsl != null) {
                    interfaceC764920Tsl.M5(interfaceC741680SwNR5);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.com4.CommentLivePhotoLabelScene$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_tools_infini_comment_CommentLivePhotoLabelScene$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        Context context = (Context) aCListenerS22S0200000_9.l0;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((Context) aCListenerS22S0200000_9.l0).getString(R.string.__res_0x7f118ab4, Float.valueOf(((C0GUA) aCListenerS22S0200000_9.l1).getSlotDuration() / 1000.0f));
        c677850Qbc.LIZ.LIZJ = new C676260QXt(0, 0.0d, 7);
        CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.flo.TemplateFollowupFlowControlUIEditorView$2", "com_ss_android_ugc_aweme_tools_infini_flow_TemplateFollowupFlowControlUIEditorView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            AICreationScene aICreationScene = (AICreationScene) aCListenerS22S0200000_9.l1;
            aICreationScene.a.LLLLIILL(Integer.valueOf(((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().X4), aICreationScene.getShortVideoContext().getEditReportModel().getShootWay(), ((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().getEditReportModel().getEnterFrom(), ((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().getEditReportModel().getShootEnterFrom(), ((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().getEditReportModel().getActivityExtraJson(), ((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().getEditReportModel().getActivityMobJson(), ((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().getEditReportModel().getActivityFeedJson(), Integer.valueOf(((AICreationScene) aCListenerS22S0200000_9.l1).getShortVideoContext().x2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AICreationScene$initAddAiView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AICreationScene$initAddAiView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        aCListenerS22S0200000_9.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) aCListenerS22S0200000_9.l0;
            if (aiPortraitModelStruct != null && aiPortraitModelStruct.getModeIdImpl() != null) {
                InterfaceC419370GPs interfaceC419370GPs = ((C419900GRt) aCListenerS22S0200000_9.l1).c;
                String modeIdImpl = ((AiPortraitModelStruct) aCListenerS22S0200000_9.l0).getModeIdImpl();
                Intrinsics.checkNotNull(modeIdImpl);
                interfaceC419370GPs.LJ(modeIdImpl);
            } else {
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitManagerUIAdapter", "delete model id is null");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIAdapter$PortraitLoadingViewHolder$bind$3", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitManagerUIAdapter$PortraitLoadingViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        aCListenerS22S0200000_9.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) aCListenerS22S0200000_9.l0;
            if (aiPortraitModelStruct != null && aiPortraitModelStruct.getModeIdImpl() != null) {
                InterfaceC419370GPs interfaceC419370GPs = ((C419900GRt) aCListenerS22S0200000_9.l1).c;
                String modeIdImpl = ((AiPortraitModelStruct) aCListenerS22S0200000_9.l0).getModeIdImpl();
                Intrinsics.checkNotNull(modeIdImpl);
                interfaceC419370GPs.LJ(modeIdImpl);
            } else {
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitManagerUIAdapter", "delete model id is null");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIAdapter$PortraitViewHolder$bind$6", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitManagerUIAdapter$PortraitViewHolder$bind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            if (((Number) ((LoraPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene$showDeletedView$4$remainingTimes$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C0GPA) obj).LIZIZ);
                }
            }).getValue()).intValue() > 0) {
                ((LoraPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getUiActions().LIZJ.invoke(Boolean.FALSE);
            } else {
                Activity activity = ((LoraPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getActivity();
                if (activity != null) {
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = "今日次数已用完，明天再来试试吧";
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.por.LoraPortraitManagerUIScene$showDeletedView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_portrait_LoraPortraitManagerUIScene$showDeletedView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            Activity activityRequireActivity = ((InspireScene) aCListenerS22S0200000_9.l1).requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            new C0GMS(C0GMT.LIZ(activityRequireActivity, ((InspireScene) aCListenerS22S0200000_9.l1).getShortVideoContext(), null, null, null, null, ((InspireScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJFF, null, null, null, 3836)).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.ins1.InspireScene$initAigcUgcFusionView$lambda$19$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_inspire_InspireScene$initAigcUgcFusionView$lambda$19$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        AICreationBottomPanel aICreationBottomPanel = ((AIGCUgcFusionToolsUIScene) aCListenerS22S0200000_9.l0).T1;
        String simpleName = null;
        if (aICreationBottomPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreementConfirmPanel");
            aICreationBottomPanel = null;
        }
        aICreationBottomPanel.dismiss();
        Keva keva = C0GQX.LIZ;
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva2 = C0GQX.LIZ;
        if (keva2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fusion_tools_bottom_panel");
            sb.append(currentUserID);
            keva2.storeBoolean(StringBuilderCache.release(sb), true);
        }
        ((Function0) aCListenerS22S0200000_9.l1).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0200000_9.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsUIScene$initConfirmPanel$1$2$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_fusion_AIGCUgcFusionToolsUIScene$initConfirmPanel$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS22S0200000_9.l0, 500L)) {
            AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = (AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1;
            if (aICreationLoraCustomPanelScene.M) {
                if (!AICreationLoraUgcRefImage.LIZ()) {
                    AIGCMobUtils.LJJLIIIJ(((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ.LIZIZ, ((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ.LJI);
                    AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene2 = (AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1;
                    DmtEditText dmtEditText = aICreationLoraCustomPanelScene2.j;
                    if (dmtEditText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                        dmtEditText = null;
                    }
                    dmtEditText.requestFocus();
                    InputMethodManager inputMethodManager = aICreationLoraCustomPanelScene2.F;
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(dmtEditText, 1);
                    }
                }
            } else {
                DmtEditText dmtEditText2 = aICreationLoraCustomPanelScene.j;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                    dmtEditText2 = null;
                }
                dmtEditText2.clearFocus();
                InputMethodManager inputMethodManager2 = aICreationLoraCustomPanelScene.F;
                if (inputMethodManager2 != null) {
                    inputMethodManager2.hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(aICreationLoraCustomPanelScene.requireActivity().getWindow()).getWindowToken(), 0);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.cus2.AICreationLoraCustomPanelScene$initView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_custom_AICreationLoraCustomPanelScene$initView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS22S0200000_9.l0, 500L)) {
            AIGCMobUtils.LJJLIIIIJ(((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ.LIZIZ, ((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiStates().getState().LJIIIIZZ.LJI);
            ((AICreationLoraCustomPanelScene) aCListenerS22S0200000_9.l1).getUiActions().LIZIZ.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.cus2.AICreationLoraCustomPanelScene$initView$$inlined$setDebounceClickListener$6", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_custom_AICreationLoraCustomPanelScene$initView$$inlined$setDebounceClickListener$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String str;
        String effectListString;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        EditPageSlideEffectMobModel editEffectModel;
        Music singleSongMusic;
        Music singleSongMergedMusic;
        boolean z;
        Object obj;
        String str2;
        AwemeDraftModel awemeDraftModelLJJIJ;
        MusicModel music;
        AwemeDraftModel awemeDraftModelLJJIJ2;
        MusicModel music2;
        AwemeDraft awemeDraft = (AwemeDraft) ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).a;
        String simpleName = null;
        if (awemeDraft != null && awemeDraft.LLJJIJIL() && !awemeDraft.LLJJIII()) {
            str = "draft_again";
        } else {
            str = null;
        }
        Pair<AVMusic, Integer> pairJ2 = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).j2();
        AVMusic first = pairJ2.getFirst();
        int iIntValue = pairJ2.getSecond().intValue();
        AwemeDraftPreviewHolder awemeDraftPreviewHolder = (AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0;
        AwemeDraft awemeDraft2 = (AwemeDraft) awemeDraftPreviewHolder.a;
        if (awemeDraft2 != null) {
            effectListString = awemeDraft2.LLFFF();
        } else {
            effectListString = null;
        }
        if ((effectListString == null || !awemeDraftPreviewHolder.l2(effectListString)) && ((orNull = IExternalService.Companion.getOrNull()) == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || (editEffectModel = iAICreationQueueServiceAiCreationQueueService.getEditEffectModel((AwemeDraft) awemeDraftPreviewHolder.a)) == null || !editEffectModel.isAICreationProp() || (effectListString = editEffectModel.getEffectListString()) == null)) {
            effectListString = "";
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        AwemeDraft awemeDraft3 = (AwemeDraft) ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).a;
        if (awemeDraft3 != null && (awemeDraftModelLJJIJ2 = awemeDraft3.LJJIJ()) != null && (music2 = awemeDraftModelLJJIJ2.getMusic()) != null) {
            singleSongMusic = music2.getSingleSongMusic();
        } else {
            singleSongMusic = null;
        }
        AwemeDraft awemeDraft4 = (AwemeDraft) ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).a;
        if (awemeDraft4 != null && (awemeDraftModelLJJIJ = awemeDraft4.LJJIJ()) != null && (music = awemeDraftModelLJJIJ.getMusic()) != null) {
            singleSongMergedMusic = music.getSingleSongMergedMusic();
        } else {
            singleSongMergedMusic = null;
        }
        DraftToRecordNavigator draftToRecordNavigator = new DraftToRecordNavigator(first, numValueOf, effectListString, new Pair(singleSongMusic, singleSongMergedMusic), str, 32);
        Context context = ((View) aCListenerS22S0200000_9.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair[] pairArr = new Pair[4];
        if (effectListString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = C425790Gg2.LIZ(obj, "draft_has_prop");
        if (first != null) {
            str3 = ProfileManager.VERSION;
        }
        pairArr[1] = C425790Gg2.LIZ(str3, "draft_has_music");
        if (C19781212Kx.LIZIZ) {
            str2 = "click_save_draft";
        } else {
            str2 = "personal_homepage";
        }
        pairArr[2] = C425790Gg2.LIZ(str2, "from_draft_box");
        pairArr[3] = C425790Gg2.LIZ("draft", "enter_from");
        draftToRecordNavigator.LIZ(context, MapsKt__MapsKt.mapOf(pairArr));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ada.vie.AwemeDraftPreviewHolder$reShootLLClickListener$1", "com_ss_android_ugc_aweme_tools_draftui_draftbox_adapter_viewholder_AwemeDraftPreviewHolder$reShootLLClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    public static void LIZ$32(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        ?? EmptyList;
        Pair pair;
        ImageEditingRootScene imageEditingRootScene;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            Scene parentScene = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).getParentScene();
            if ((parentScene instanceof ImageEditingRootScene) && (imageEditingRootScene = (ImageEditingRootScene) parentScene) != null) {
                imageEditingRootScene.LLLL(null, false);
            }
            InterfaceC719760S5b interfaceC719760S5bLLJJJ = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJ();
            if (interfaceC719760S5bLLJJJ != null) {
                interfaceC719760S5bLLJJJ.pause(true);
            }
            if (!Intrinsics.areEqual("open_platform_share", ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJIL().getEditReportModel().getEnterFrom())) {
                List<ImageEditBean> imageAlbumItems = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJIL().getImageAlbumData().getImageAlbumItems();
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                Iterator it = imageAlbumItems.iterator();
                while (it.hasNext()) {
                    EmptyList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginPath());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Activity activityRequireActivity = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            ArrayList arrayListLIZ = C567970M9g.LIZ(EmptyList);
            VideoPublishEditModel videoPublishEditModelLLJJJIL = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJIL();
            if (((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJIL().fromDraft() && ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJIL().getImageAlbumData().getImageAlbumItems().size() == 1) {
                pair = new Pair(1, 100);
            } else {
                pair = new Pair(2, 100);
            }
            new ImagesEditingEnterAlbumAction(activityRequireActivity, arrayListLIZ, videoPublishEditModelLLJJJIL, pair).LIZ();
            VideoPublishEditModel videoPublishEditModelLLJJJIL2 = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).LLJJJIL();
            ImageEditingThumbnailContainer imageEditingThumbnailContainer = ((ImageEditingThumbsScene) aCListenerS22S0200000_9.l1).i;
            if (imageEditingThumbnailContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
                imageEditingThumbnailContainer = null;
            }
            ImageThumbsMobHelper.LIZLLL(videoPublishEditModelLLJJJIL2, imageEditingThumbnailContainer.getCurItemPosition(), "video_edit_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ima78.mai.ImageEditingThumbsScene$initListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_editor_image_imagesthumb_main_ImageEditingThumbsScene$initListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            int iIntValue = ((Number) ((LoraMultiPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$showEmptyView$2$remainingTimes$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C0GPB) obj).LIZJ);
                }
            }).getValue()).intValue();
            String str = (String) ((LoraMultiPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$showEmptyView$2$enterFrom$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0GPB) obj).LJ;
                }
            }).getValue();
            if (str == null) {
                str = "";
            }
            AIGCMobUtils.LJJJ(str, "create");
            if (iIntValue > 0) {
                ((LoraMultiPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getUiActions().LIZJ.invoke(Boolean.FALSE);
            } else {
                Activity activity = ((LoraMultiPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getActivity();
                if (activity != null) {
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((LoraMultiPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getString(R.string.__res_0x7f110418));
                    sb.append((char) 65292);
                    sb.append(((LoraMultiPortraitManagerUIScene) aCListenerS22S0200000_9.l1).getString(R.string.__res_0x7f110415));
                    c677850Qbc.LIZ.LIZ = StringBuilderCache.release(sb);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIScene$showEmptyView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitManagerUIScene$showEmptyView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        String aiEntrance;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            C0GRR c0grr = ((AICreationMultiLoraChooseActivity) aCListenerS22S0200000_9.l1).b;
            if (c0grr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0grr = null;
            }
            c0grr.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<C0GRV> it = c0grr.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0GRV next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0GRV c0grv = next;
                if (c0grv.LIZ) {
                    String str = c0grv.LIZIZ;
                    AiPortraitModelStruct aiPortraitModelStruct = c0grv.LIZJ;
                    arrayList.add(new C0GRV(true, str, aiPortraitModelStruct.copy(aiPortraitModelStruct.modelId, aiPortraitModelStruct.cover, aiPortraitModelStruct.taskStatus, aiPortraitModelStruct.createTime, aiPortraitModelStruct.waitingMinutes, aiPortraitModelStruct.originalImages, aiPortraitModelStruct.enableReset, aiPortraitModelStruct.enableDelete, aiPortraitModelStruct.taskId, aiPortraitModelStruct.downloadAddr, aiPortraitModelStruct.waitingTimeTip, aiPortraitModelStruct.modelUserType, aiPortraitModelStruct.isDefault, aiPortraitModelStruct.userId, aiPortraitModelStruct.retryDetail, aiPortraitModelStruct.retryInfo, aiPortraitModelStruct.codeInfo, aiPortraitModelStruct.enableRetry), c0grv.LIZLLL));
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS63S0000000_9(6));
            }
            if (!c0grr.b.isEmpty()) {
                ArrayList<C0GRV> arrayList2 = c0grr.b;
                arrayList2.addAll(arrayList2.size() - 1, arrayList);
            }
            c0grr.cl1(SelectActionType.ADD, null);
            c0grr.e.setValue(new C0GRS());
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                C0GRV c0grv2 = (C0GRV) next2;
                if (c0grv2.LIZJ.getModeIdImpl() != null) {
                    String modeIdImpl = c0grv2.LIZJ.getModeIdImpl();
                    Intrinsics.checkNotNull(modeIdImpl);
                    arrayList3.add(modeIdImpl);
                }
            }
            AICreationModel aICreationModel = c0grr.g;
            if (aICreationModel != null) {
                aiEntrance = aICreationModel.getAiEntrance();
            } else {
                aiEntrance = null;
            }
            AIGCMobUtils.LJIIZILJ(aiEntrance, c0grr.n, arrayList3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.AICreationMultiLoraChooseActivity$init$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationMultiLoraChooseActivity$init$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        LoraUgcPrompt loraUgcPromptLJJIIZI;
        Effect effect;
        String effectList;
        Effect effect2;
        String presetMusic;
        String aiEntrance;
        AIGCMobData aigcMobData;
        Effect effect3;
        AIGCUGCLORAData ugcLoraData;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS22S0200000_9.l0)) {
            C0GRR c0grr = ((AICreationMultiLoraChooseActivity) aCListenerS22S0200000_9.l1).b;
            if (c0grr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0grr = null;
            }
            AICreationMultiLoraChooseActivity context = (AICreationMultiLoraChooseActivity) aCListenerS22S0200000_9.l1;
            AFLambdaS362S0000000_9 callback = AFLambdaS362S0000000_9.get$arr$(230);
            c0grr.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ArrayList arrayList = new ArrayList();
            Iterator<C0GRV> it = c0grr.b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0GRV next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0GRV c0grv = next;
                if (c0grv.LIZJ.getModeIdImpl() != null) {
                    String modeIdImpl = c0grv.LIZJ.getModeIdImpl();
                    Intrinsics.checkNotNull(modeIdImpl);
                    arrayList.add(modeIdImpl);
                }
            }
            if (!arrayList.isEmpty() && arrayList.size() >= c0grr.k && arrayList.size() <= c0grr.l) {
                Keva keva = C0GIJ.LIZ;
                if (!arrayList.isEmpty()) {
                    C0GIJ.LIZ.storeString("joined_model_list", GsonUtil.toJson(arrayList));
                }
                if (c0grr.g != null) {
                    ShortVideoContext shortVideoContext = c0grr.h;
                    AICreationModel aICreationModel = c0grr.g;
                    if (aICreationModel == null || (ugcLoraData = aICreationModel.getUgcLoraData()) == null || (loraUgcPromptLJJIIZI = ugcLoraData.getUgcPrompts()) == null) {
                        AICreationModel aICreationModel2 = c0grr.g;
                        if (aICreationModel2 != null && (effect = aICreationModel2.getEffect()) != null) {
                            loraUgcPromptLJJIIZI = C418540GMn.LJJIIZI(effect);
                        } else {
                            loraUgcPromptLJJIIZI = null;
                        }
                    }
                    AICreationModel aICreationModel3 = c0grr.g;
                    if (aICreationModel3 == null || (effect3 = aICreationModel3.getEffect()) == null || (effectList = effect3.getEffectId()) == null) {
                        AICreationModel aICreationModel4 = c0grr.g;
                        if (aICreationModel4 != null) {
                            effectList = aICreationModel4.getEffectList();
                        } else {
                            effectList = null;
                        }
                    }
                    AICreationModel aICreationModel5 = c0grr.g;
                    if (aICreationModel5 != null) {
                        effect2 = aICreationModel5.getEffect();
                    } else {
                        effect2 = null;
                    }
                    AICreationModel aICreationModel6 = c0grr.g;
                    if (aICreationModel6 != null) {
                        presetMusic = aICreationModel6.getPresetMusic();
                    } else {
                        presetMusic = null;
                    }
                    String str = c0grr.o;
                    AICreationModel aICreationModel7 = c0grr.g;
                    if (aICreationModel7 != null) {
                        aiEntrance = aICreationModel7.getAiEntrance();
                    } else {
                        aiEntrance = null;
                    }
                    AiPortraitModelListResponse aiPortraitModelListResponse = c0grr.i;
                    String str2 = c0grr.n;
                    AICreationModel aICreationModel8 = c0grr.g;
                    if (aICreationModel8 != null) {
                        aigcMobData = aICreationModel8.getAigcMobData();
                    } else {
                        aigcMobData = null;
                    }
                    new C0GL1(C0GL3.LIZ(context, shortVideoContext, false, false, loraUgcPromptLJJIIZI, effectList, effect2, str, null, str2, aiEntrance, presetMusic, null, aiPortraitModelListResponse, arrayList, aigcMobData, null, 401948), new C0GLE(null, callback, 1)).LIZ();
                }
            } else {
                StringBuilder sb = new StringBuilder(context.getString(R.string.__res_0x7f115ea2));
                sb.append(c0grr.k);
                if (c0grr.l > c0grr.k) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(c0grr.l);
                }
                sb.append(context.getString(R.string.__res_0x7f115ea1));
                CreativeStyleToastFactory.LIZLLL(context, sb.toString(), CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0200000_9.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.AICreationMultiLoraChooseActivity$init$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationMultiLoraChooseActivity$init$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS22S0200000_9 aCListenerS22S0200000_9, View view) {
        InfiniPackData infiniPackData;
        String aigcGenerateResourceType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        AIGCUGCLORAData ugcLoraData;
        String effectId;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationTaskInfo aICreationTaskInfoByDraftId;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = ((AwemeDraft) ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).a).LJJLIIIIJ();
        String simpleName = null;
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null) {
            infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData);
        } else {
            infiniPackData = null;
        }
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("draft_again");
        builder.creationId(UUID.randomUUID().toString());
        builder.translationType(3);
        builder.shootEnterFrom("draft");
        builder.publishNoLanding(Boolean.FALSE);
        if (StringExtKt.isNotNullOrEmpty(((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZ)) {
            if (((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZLLL && infiniPackData != null && InfiniPackDataReviewerExtKt.LJJJIL(infiniPackData) && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel2.getUgcLoraData()) != null && Intrinsics.areEqual(ugcLoraData.getFromCustomKeywords(), Boolean.TRUE)) {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (aICreationTaskInfoByDraftId = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfoByDraftId(((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).a.LIZIZ())) != null) {
                    effectId = aICreationTaskInfoByDraftId.getEffectId();
                } else {
                    effectId = null;
                }
                if (StringExtKt.isNotNullOrEmpty(effectId)) {
                    ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZ = effectId;
                }
            }
            String str = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZJ;
            if (str != null) {
                builder.autoUseMusic(str);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C425730Gfw c425730Gfw = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y;
            if (c425730Gfw.LIZLLL) {
                builder.aiCreationStickerInfo(new AICreationStickerInfo(true, c425730Gfw.LIZ, null, -1, null, -1, -1, null, false, null, null, null));
            } else {
                builder.autoUseSticker(c425730Gfw.LIZ);
                simpleName = null;
                builder.recordPresetResource(new RecordPresetResource(((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZ, null, null, null, null, null, null, null, null, null, null, null));
            }
            String str2 = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZ;
            Intrinsics.checkNotNull(str2);
            linkedHashMap.put("prop_id", str2);
            RecordConfig recordConfigBuild = builder.build();
            recordConfigBuild.setPassThroughMobParams(linkedHashMap);
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
            } else {
                aigcGenerateResourceType = simpleName;
            }
            recordConfigBuild.setAigcGenerateResourceType(aigcGenerateResourceType);
            Activity activityLIZ = C421590GYg.LIZ(((View) aCListenerS22S0200000_9.l1).getContext());
            if (activityLIZ != null) {
                String str3 = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZ;
                Intrinsics.checkNotNull(str3);
                ReshootHelper.LIZJ(activityLIZ, recordConfigBuild, str3);
            }
        } else if (StringExtKt.isNotNullOrEmpty(((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZIZ)) {
            Activity activityLIZ2 = C421590GYg.LIZ(((View) aCListenerS22S0200000_9.l1).getContext());
            if (activityLIZ2 != null) {
                String str4 = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZIZ;
                Intrinsics.checkNotNull(str4);
                ReshootHelper.LIZ(activityLIZ2, "draft_again", str4, null, null, null);
            }
        } else if (StringExtKt.isNotNullOrEmpty(((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZJ)) {
            String str5 = ((AwemeDraftPreviewHolder) aCListenerS22S0200000_9.l0).y.LIZJ;
            if (str5 != null) {
                builder.autoUseMusic(str5);
            }
            RecordConfig recordConfigBuild2 = builder.build();
            Activity activityLIZ3 = C421590GYg.LIZ(((View) aCListenerS22S0200000_9.l1).getContext());
            if (activityLIZ3 != null) {
                ReshootHelper.LIZLLL(activityLIZ3, recordConfigBuild2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0200000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ada.vie.AwemeDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1", "com_ss_android_ugc_aweme_tools_draftui_draftbox_adapter_viewholder_AwemeDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x041f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$13(Y.ACListenerS22S0200000_9 r27, android.view.View r28) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0200000_9.LIZ$13(Y.ACListenerS22S0200000_9, android.view.View):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0283, code lost:
    
        r1 = com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType.CUSTOMIZED;
        ((com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene) r23.l1).getClass();
        r2.add(new X.C421110GWk(r1, com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene.LLLFF(r12)));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS22S0200000_9 r23, android.view.View r24) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0200000_9.LIZ$8(Y.ACListenerS22S0200000_9, android.view.View):void");
    }

    public ACListenerS22S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
