package Y;

import X.AbstractC1373430lje;
import X.C08VT;
import X.C0GHQ;
import X.C0GJW;
import X.C0GKO;
import X.C0GKS;
import X.C0GKT;
import X.C0GKU;
import X.C0GKW;
import X.C0GKX;
import X.C0GKZ;
import X.C0GOG;
import X.C0R50;
import X.C0UCH;
import X.C1339120kqJ;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1394830mIA;
import X.C1748690vUu;
import X.C1776250wDM;
import X.C1826230xVy;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416440GEl;
import X.C416920GGh;
import X.C417390GIc;
import X.C417570GIu;
import X.C417920GKd;
import X.C418330GLs;
import X.C418350GLu;
import X.C418540GMn;
import X.C418760GNj;
import X.C418830GNq;
import X.C422590Gas;
import X.C422780GbB;
import X.C424380Gdl;
import X.C425040Gep;
import X.C428420GkH;
import X.C428530GkS;
import X.C428560GkV;
import X.C430290GnI;
import X.C431260Gor;
import X.C433450GsO;
import X.C500380Jd3;
import X.C677850Qbc;
import X.C680150QfK;
import X.C694510R5y;
import X.C699860RQn;
import X.C706770RhA;
import X.C712040Rpf;
import X.C731310Sfe;
import X.C736770SoS;
import X.C768780Tyz;
import X.C817760Vvn;
import X.C970540bFp;
import X.InterfaceC418100GKv;
import X.InterfaceC431250Goq;
import X.InterfaceC688630Qt0;
import X.InterfaceC688860QtN;
import X.InterfaceC690900Qwf;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aigc.AIGCErrorType;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionPromptBubbleDowngrade;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.exper.AigcFailedUIShowOpt;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity$onCompileVideoDone$1;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspirePreloadCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AigcLoraEnableAiProcess;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent;
import com.ss.android.ugc.aweme.setting.EnableRecordAIGCEffectRemoveBeauty;
import com.ss.android.ugc.aweme.setting.MobAigcFileDeleteExp;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateCacheGcc;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateUpdatePackInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ToolAigcTemplateSupportAsync;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.SeekPrefMonitor;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AiTemplateLoadingMarginConfig;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniCustomBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerComponent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAISlidesLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.MultiModeAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.SynRequestStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent$applyEffectChallenge$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.root.InfiniAigcEditRootComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent$startUploadUGCFile$1;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$onCreate$4$1$1;
import com.ss.android.ugc.aweme.tools.infini.more.IninfiMoreSettingComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent;
import com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent$compactSlidesShow$1;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnableSearch;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelHotCategoryId;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAICreationProfileModelDowngradeExp;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent$loadPortraitModel$1;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent$preloadCategoryAndFirstList$1;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import com.ss.android.ugc.gamora.recorder.toolbar.refactory.ToolbarScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import com.ss.ugc.aweme.creative.AigcTemplateCoverImg;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS16S1201000_9;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS361S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public class AObjectS282S0100000_9 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
        }
    }

    public static final void onChanged$32(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((InfiniAICreationNewComponent) aObjectS282S0100000_9.l0).u0();
    }

    public AObjectS282S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$12(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Effect effect = (Effect) obj;
        InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent = (InfiniAICreationCommonLogicComponent) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(effect);
        infiniAICreationCommonLogicComponent.bn(effect);
    }

    public static final void onChanged$17(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C0GKX c0gkx = (C0GKX) obj;
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(c0gkx);
        unifyAIGCEditMainComponent.V0(c0gkx);
    }

    public static final void onChanged$18(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C0GKX c0gkx = (C0GKX) obj;
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(c0gkx);
        unifyAIGCEditMainComponent.U0(c0gkx);
    }

    public static final void onChanged$20(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).V0(new C0GKZ("changeIndex"));
    }

    public static final void onChanged$21(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C0GKX c0gkx = (C0GKX) obj;
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(c0gkx);
        unifyAIGCEditMainComponent.V0(c0gkx);
    }

    public static final void onChanged$22(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C0GKX c0gkx = (C0GKX) obj;
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(c0gkx);
        unifyAIGCEditMainComponent.U0(c0gkx);
    }

    public static final void onChanged$3(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Integer num = (Integer) obj;
        DuetLayoutScene duetLayoutScene = (DuetLayoutScene) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(num);
        duetLayoutScene.d = num.intValue();
    }

    public static final void onChanged$37(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((InfiniAigcEditRootComponent) aObjectS282S0100000_9.l0).e.LJI(obj);
    }

    public static final void onChanged$38(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((InfiniAigcEditRootComponent) aObjectS282S0100000_9.l0).f.LJI(obj);
    }

    public static final void onChanged$39(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((InfiniAigcEditRootComponent) aObjectS282S0100000_9.l0).e.LJI(obj);
    }

    public static final void onChanged$54(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((AICreationComponent) aObjectS282S0100000_9.l0).setState(AFLambdaS362S0000000_9.get$arr$(600));
    }

    public static final void onChanged$57(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((LoraMultiPortraitManagerUIComponent) aObjectS282S0100000_9.l0).setState(AFLambdaS362S0000000_9.get$arr$(605));
    }

    public static final void onChanged$58(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((LoraPortraitManagerUIComponent) aObjectS282S0100000_9.l0).setState(AFLambdaS362S0000000_9.get$arr$(607));
    }

    public static final void onChanged$14(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (obj != null) {
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "InfiniAILoraPostProcess", "preSelectGenericTemplateEventObserver: applied generic template, remove post process");
            ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).c8(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$25(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).W0(new C418330GLs(UnifyAIGCLoadingSceneDisplay.PROP, AIGCLoadingEnum.AIGC_DOWNLOAD_EFFECT, (String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2044));
    }

    public static final void onChanged$33(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            ThreadExtensionKt.postOnUIThread(500L, new ALambdaS849S0100000_18((InfiniAICreationNewComponent) aObjectS282S0100000_9.l0, 498));
        }
    }

    public static final void onChanged$34(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Log.INSTANCE.d("aigc_unify", "click retry");
        InterfaceC418100GKv interfaceC418100GKv = ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).u;
        if (interfaceC418100GKv != null) {
            interfaceC418100GKv.Fc(null);
        }
    }

    public static final void onChanged$36(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            ((InfiniAigcEditRootComponent) aObjectS282S0100000_9.l0).d.LJFF(bool);
        }
    }

    public static final void onChanged$43(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!((InfiniAICreationComponent) aObjectS282S0100000_9.l0).F0() && !bool.booleanValue()) {
            ((InfiniAICreationComponent) aObjectS282S0100000_9.l0).wh();
        }
    }

    public static final void onChanged$51(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            InfiniPublishMusicPreloadComponent infiniPublishMusicPreloadComponent = (InfiniPublishMusicPreloadComponent) aObjectS282S0100000_9.l0;
            infiniPublishMusicPreloadComponent.o.observe(infiniPublishMusicPreloadComponent, new C422780GbB(new ALambdaS901S0100000_17(infiniPublishMusicPreloadComponent, 527)));
        }
    }

    public static final void onChanged$52(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        LegacyMVCompactComponent legacyMVCompactComponent = (LegacyMVCompactComponent) aObjectS282S0100000_9.l0;
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(legacyMVCompactComponent.getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LegacyMVCompactComponent$compactSlidesShow$1(legacyMVCompactComponent, null), 2, null);
    }

    public static final void onChanged$55(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if ((obj instanceof LoraPortraitChangeEvent.PortraitResetEvent) || (obj instanceof LoraPortraitChangeEvent.PortraitDeleteEvent)) {
            ((AICreationComponent) aObjectS282S0100000_9.l0).setState(AFLambdaS362S0000000_9.get$arr$(601));
        }
    }

    public static final void onChanged$56(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (obj instanceof C417570GIu) {
            AICreationComponent aICreationComponent = (AICreationComponent) aObjectS282S0100000_9.l0;
            aICreationComponent.getClass();
            if (LoraPortraitSupportManage.LIZ()) {
                LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.HotOnSelectTab, new AICreationComponent$loadPortraitModel$1(aICreationComponent));
            }
        }
    }

    public static final void onChanged$1(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            UIUtils.clearAnimation((AVAutoRTLImageView) aObjectS282S0100000_9.l0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            alphaAnimation.setDuration(150L);
            ((AVAutoRTLImageView) aObjectS282S0100000_9.l0).startAnimation(alphaAnimation);
        }
    }

    public static final void onChanged$10(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activityLJ = C2274291DtI.LJ((InfiniMomentStyleBottomBarComponent) aObjectS282S0100000_9.l0);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f114e46);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
    }

    public static final void onChanged$11(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        AbstractC1373430lje abstractC1373430lje;
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getFirst()).booleanValue()) {
            abstractC1373430lje = C1373420ljd.LIZ;
        } else {
            abstractC1373430lje = C1373290ljQ.LIZ;
        }
        C768780Tyz.LIZLLL((UIAreaManagerComponent) aObjectS282S0100000_9.l0).LJFF(abstractC1373430lje, (UIAreaManagerReason) pair.getSecond());
    }

    public static final void onChanged$15(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        InfiniAISlidesLogicComponent infiniAISlidesLogicComponent = (InfiniAISlidesLogicComponent) aObjectS282S0100000_9.l0;
        infiniAISlidesLogicComponent.getClass();
        if (infiniAISlidesLogicComponent.a.LIZLLL(C0UCH.class)) {
            infiniAISlidesLogicComponent.whenReadyOrThrowInternal(infiniAISlidesLogicComponent.a, C0UCH.class, new ALambdaS893S0100000_9(infiniAISlidesLogicComponent, 861));
        }
        ((InfiniAISlidesLogicComponent) aObjectS282S0100000_9.l0).Xj1();
    }

    public static final void onChanged$2(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        AigcMediaEnum aigcMediaEnum = (AigcMediaEnum) obj;
        AIGCMobUtils.LJJIJIIJIL(((AIGCUgcFusionToolsUIComponent) aObjectS282S0100000_9.l0).z0().LIZIZ, ((AIGCUgcFusionToolsUIComponent) aObjectS282S0100000_9.l0).z0().LIZJ, aigcMediaEnum.getValue(), ((AIGCUgcFusionToolsUIComponent) aObjectS282S0100000_9.l0).getState().LIZLLL.getValue());
        ((AIGCUgcFusionToolsUIComponent) aObjectS282S0100000_9.l0).setState(new ALambdaS893S0100000_9(aigcMediaEnum, 351));
    }

    public static final void onChanged$4(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SeekPrefMonitor) aObjectS282S0100000_9.l0).LIZ.Ec().observeForever(new C430290GnI(new ALambdaS893S0100000_9((SeekPrefMonitor) aObjectS282S0100000_9.l0, 764)));
        }
    }

    public static final void onChanged$48(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        AIGCLoadingEnum aIGCLoadingEnum = ((C418330GLs) obj).LIZIZ;
        if (aIGCLoadingEnum == AIGCLoadingEnum.AIGC_GENERATE || aIGCLoadingEnum == AIGCLoadingEnum.AIGC_EXIT) {
            InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aObjectS282S0100000_9.l0;
            if (infiniAILivePhotoComponent.a.LIZLLL(C1394830mIA.class)) {
                infiniAILivePhotoComponent.whenReadyOrThrowInternal(infiniAILivePhotoComponent.a, C1394830mIA.class, new ALambdaS361S0000000_9(20));
            }
        }
    }

    public static final void onChanged$50(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        C736770SoS c736770SoS = (C736770SoS) obj;
        IninfiMoreSettingComponent ininfiMoreSettingComponent = (IninfiMoreSettingComponent) aObjectS282S0100000_9.l0;
        View viewFindViewById = ininfiMoreSettingComponent.a.findViewById(ininfiMoreSettingComponent.c);
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c736770SoS.LIZLLL + C817760Vvn.LIZJ(R.dimen.__res_0x7f0706fc);
    }

    public static final void onChanged$53(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activityLJ = C2274291DtI.LJ((InfiniNoteThumbnailComponent) aObjectS282S0100000_9.l0);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f114e46);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
    }

    public static final void onChanged$62(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        AVAutoRTLImageView aVAutoRTLImageView = ((C433450GsO) aObjectS282S0100000_9.l0).c;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (aVAutoRTLImageView != null) {
            layoutParams = aVAutoRTLImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Activity activity = ((C433450GsO) aObjectS282S0100000_9.l0).getActivity();
            Intrinsics.checkNotNull(activity);
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(activity);
        }
        AVAutoRTLImageView aVAutoRTLImageView2 = ((C433450GsO) aObjectS282S0100000_9.l0).c;
        if (aVAutoRTLImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVAutoRTLImageView2, marginLayoutParams);
        }
    }

    public static final void onChanged$7(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activityLJ = C2274291DtI.LJ((InfiniBottomBarComponent) aObjectS282S0100000_9.l0);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f114e46);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
    }

    public static final void onChanged$8(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activityLJ = C2274291DtI.LJ((InfiniBottomBarGroupComponent) aObjectS282S0100000_9.l0);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f114e46);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
    }

    public static final void onChanged$9(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activityLJ = C2274291DtI.LJ((InfiniCustomBottomBarComponent) aObjectS282S0100000_9.l0);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f114e46);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
    }

    public static final void onChanged$0(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C431260Gor t2 = (C431260Gor) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        ECommerceIMVideoPreviewActivity eCommerceIMVideoPreviewActivity = (ECommerceIMVideoPreviewActivity) aObjectS282S0100000_9.l0;
        String str = t2.LIZ;
        eCommerceIMVideoPreviewActivity.getClass();
        String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("ecommerce-im-image");
        FileUtils.ensureDirExists(new File(strLJ));
        InterfaceC431250Goq interfaceC431250Goq = null;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ECommerceIMVideoPreviewActivity$onCompileVideoDone$1(eCommerceIMVideoPreviewActivity, str, strLJ, null), 2, null);
        InterfaceC431250Goq interfaceC431250Goq2 = ((ECommerceIMVideoPreviewActivity) aObjectS282S0100000_9.l0).o;
        if (interfaceC431250Goq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compileApi");
        } else {
            interfaceC431250Goq = interfaceC431250Goq2;
        }
        interfaceC431250Goq.LLZLLIL().LIZ(aObjectS282S0100000_9);
    }

    public static final void onChanged$19(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        int i;
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive addChallengeEvent: ");
        sb.append(str);
        C417920GKd.LIZ(StringBuilderCache.release(sb));
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(str);
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(515);
        AFLambdaS305S0000000_9 aFLambdaS305S0000000_9 = AFLambdaS305S0000000_9.get$arr$(763);
        unifyAIGCEditMainComponent.getClass();
        if (!AigcRefactorMultiModeEnable.LIZ()) {
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("applyEffectChallenge ");
            sb2.append(str);
            C1G59.LJIILJJIL(aIGCSyncEffect, "main_aigc_unify", StringBuilderCache.release(sb2));
            if (unifyAIGCEditMainComponent.Q0()) {
                i = 5;
            } else {
                i = 3;
            }
            AICreationEffectDownloader.LIZ.LIZJ(str, new ALambdaS16S1201000_9(unifyAIGCEditMainComponent, (UnifyAIGCEditMainComponent) str, (String) i, (int) aFLambdaS362S0000000_9, (Function1<? super Effect, Unit>) 5), new ALambdaS16S1201000_9(unifyAIGCEditMainComponent, (UnifyAIGCEditMainComponent) str, (String) i, (int) aFLambdaS305S0000000_9, (Function0<Unit>) 6));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(unifyAIGCEditMainComponent), null, null, new UnifyAIGCEditMainComponent$applyEffectChallenge$1(unifyAIGCEditMainComponent, str, null), 3, null);
    }

    public static final void onChanged$23(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveOrDropModify: ");
        sb.append(bool);
        sb.append(" showExitDialog: ");
        sb.append(((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).D);
        sb.append(" hasClickedPlus = ");
        sb.append(((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).v);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "effectCache", msg);
        if (!bool.booleanValue()) {
            UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
            if (unifyAIGCEditMainComponent.D) {
                InterfaceC418100GKv interfaceC418100GKv = unifyAIGCEditMainComponent.u;
                if (interfaceC418100GKv != null) {
                    interfaceC418100GKv.wh();
                    return;
                }
                return;
            }
        }
        if (!bool.booleanValue()) {
            return;
        }
        ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).LLJL();
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent2 = (UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0;
        C0GKU c0gku = (C0GKU) unifyAIGCEditMainComponent2.f13289m.getValue(unifyAIGCEditMainComponent2, UnifyAIGCEditMainComponent.G[7]);
        if (c0gku == null) {
            return;
        }
        c0gku.QJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$24(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        Lazy lazy = AigcFailedUIShowOpt.LIZ;
        if (AIGCRetryConfig.LIZ() && ((Number) AigcFailedUIShowOpt.LIZ.getValue()).intValue() == 1 && (aiCreationEditModel = ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).A0().getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.isFailed()) {
            ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).W0(new C418330GLs(UnifyAIGCLoadingSceneDisplay.PROP, AIGCLoadingEnum.AIGC_ERROR, (String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2044));
        } else {
            ((UnifyAIGCEditMainComponent) aObjectS282S0100000_9.l0).W0(new C418330GLs(UnifyAIGCLoadingSceneDisplay.PROP, AIGCLoadingEnum.AIGC_SET_BUSINESS, (String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2044));
        }
    }

    public static final void onChanged$26(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        AICreationEditModel aiCreationEditModel;
        Pair pair = (Pair) obj;
        if (pair != null) {
            InfiniAICreationComponent2 infiniAICreationComponent2 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = infiniAICreationComponent2.c;
            if (editPageSlideEffectMobModel != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                aiCreationEditModel.setSynGeneratedResult(null);
            }
            Effect effect = (Effect) pair.getFirst();
            if (effect != null) {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().updateTaskInfo(new ALambdaS893S0100000_9(infiniAICreationComponent2, 819));
                infiniAICreationComponent2.X0(effect);
                infiniAICreationComponent2.N0(effect, ((Boolean) pair.getSecond()).booleanValue());
                return;
            }
            return;
        }
        InfiniAICreationComponent2 infiniAICreationComponent22 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
        C0GKW c0gkwD0 = infiniAICreationComponent22.D0();
        if (c0gkwD0 == null) {
            return;
        }
        c0gkwD0.lq(infiniAICreationComponent22.E);
    }

    public static final void onChanged$29(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Pair pair = (Pair) obj;
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        String str = (String) pair.getSecond();
        if (str != null) {
            InfiniAICreationComponent2 infiniAICreationComponent2 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
            infiniAICreationComponent2.c.setCustomizedPropId(str);
            InfiniEditEffectData editPageEffectData = infiniAICreationComponent2.A0().getData().getEditPageEffectData();
            if (editPageEffectData != null) {
                editPageEffectData.setMStickerID(str);
            }
            C416440GEl c416440GEl = C416440GEl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchors update customizedId originId = ");
            sb.append(infiniAICreationComponent2.c.getEffectListString());
            sb.append(" customizedPropId=");
            sb.append(str);
            C1G59.LJII(c416440GEl, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        }
        if (zBooleanValue && ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).getCreationData().realFromDraft()) {
            ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).p.LJFF(Boolean.TRUE);
        }
        ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).I50();
    }

    public static final void onChanged$31(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        int i;
        C731310Sfe c731310Sfe = (C731310Sfe) ((Pair) obj).getSecond();
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aObjectS282S0100000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scaleEventObserver ");
        sb.append(c731310Sfe);
        unifyAIGCEditLoadingUIComponent.N0(StringBuilderCache.release(sb));
        if (!c731310Sfe.LIZ && ((Boolean) AiTemplateLoadingMarginConfig.LIZ.getValue()).booleanValue()) {
            if (c731310Sfe.LIZLLL >= 1.0d) {
                i = 0;
            } else {
                i = (int) ((((1 - r5) * c731310Sfe.LJFF) - c731310Sfe.LJIIIIZZ) * 0.35d);
            }
            ((UnifyAIGCEditLoadingUIComponent) aObjectS282S0100000_9.l0).setState(new ALambdaS24S0001000_9(i, 13));
        }
    }

    public static final void onChanged$49(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Boolean bool = (Boolean) obj;
        InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aObjectS282S0100000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveOrDropModify: ");
        sb.append(bool);
        infiniAILivePhotoComponent.I0(StringBuilderCache.release(sb));
        if (!bool.booleanValue() && ((InfiniAILivePhotoComponent) aObjectS282S0100000_9.l0).getCreationData().realFromDraft() && CreationReviewerExtKt.LLLLIL(((InfiniAILivePhotoComponent) aObjectS282S0100000_9.l0).getCreationData())) {
            InfiniAILivePhotoComponent infiniAILivePhotoComponent2 = (InfiniAILivePhotoComponent) aObjectS282S0100000_9.l0;
            if (infiniAILivePhotoComponent2.D) {
                AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(infiniAILivePhotoComponent2.getCreationData());
                if (aigcLivePhotoInfoLJJIIJ != null && aigcLivePhotoInfoLJJIIJ.isSyncToAsync()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniAILivePhotoComponent$onCreate$4$1$1((InfiniAILivePhotoComponent) aObjectS282S0100000_9.l0, null), 3, null);
            }
        }
    }

    public static final void onChanged$64(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C424380Gdl c424380GdlLIZ;
        List<InspireCategory> second = ((InspireScene) aObjectS282S0100000_9.l0).getUiStates().getState().LIZIZ.getSecond();
        if (second != null) {
            for (Object obj2 : second) {
                InspireCategory inspireCategory = (InspireCategory) obj2;
                C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
                if ((c424380GdlLIZ2 != null && inspireCategory.getId() == c424380GdlLIZ2.LIZ()) || ((c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ()) != null && inspireCategory.getId() == c424380GdlLIZ.LIZIZ())) {
                    if (obj2 != null) {
                        ((InspireScene) aObjectS282S0100000_9.l0).LLJJL().Zv0(FetchPortraitScene.InspireTab, null);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void onChanged$65(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        if (obj != null) {
            ViewGroup.LayoutParams layoutParams = ((ToolbarScene) aObjectS282S0100000_9.l0).getView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            ToolbarScene toolbarScene = (ToolbarScene) aObjectS282S0100000_9.l0;
            int i = toolbarScene.h;
            Activity activity = toolbarScene.getActivity();
            Intrinsics.checkNotNull(activity);
            layoutParams2.topMargin = i + C706770RhA.LJIILIIL(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ToolbarScene) aObjectS282S0100000_9.l0).getView(), layoutParams2);
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive topMarginUpdate in RecordToolbarScene,now margin is:");
            sb.append(layoutParams2.topMargin);
            sb.append(",top is:");
            sb.append(((ToolbarScene) aObjectS282S0100000_9.l0).getView().getTop());
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$13(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        String postProcessEffectUuid;
        String effectUUidInNle;
        String sdk_extra;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0;
        String effectUUidInNle2;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        Effect effect = (Effect) obj;
        if (effect != null) {
            if (!GenericTemplateExtKt.isGenericTemplate(effect)) {
                C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "InfiniAILoraPostProcess", "effectApplyEventObserver: applied normal effect, remove post process");
                ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).c8(null);
                return;
            }
            return;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).u0();
        if (editPageSlideEffectMobModelU02 != null && (aiCreationEditModel = editPageSlideEffectMobModelU02.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
            postProcessEffectUuid = ugcLoraData.getPostProcessEffectUuid();
        } else {
            postProcessEffectUuid = null;
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectApplyEventObserver: currentEffectUuid = ");
        sb.append(postProcessEffectUuid);
        sb.append(", editModel.effectUUidInNle = ");
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU03 = ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).u0();
        if (editPageSlideEffectMobModelU03 != null) {
            effectUUidInNle = editPageSlideEffectMobModelU03.getEffectUUidInNle();
        } else {
            effectUUidInNle = null;
        }
        sb.append(effectUUidInNle);
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", StringBuilderCache.release(sb));
        if (postProcessEffectUuid != null && postProcessEffectUuid.length() != 0 && (editPageSlideEffectMobModelU0 = ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).u0()) != null && (effectUUidInNle2 = editPageSlideEffectMobModelU0.getEffectUUidInNle()) != null && effectUUidInNle2.length() != 0) {
            return;
        }
        Effect effect2 = ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).o;
        if (effect2 != null) {
            sdk_extra = effect2.getSdk_extra();
        } else {
            sdk_extra = null;
        }
        if (C699860RQn.LJ(0, sdk_extra, "AIGCVideoDuration") <= 0) {
            return;
        }
        C1G59.LJIILJJIL(aIGCSyncEffect, "InfiniAILoraPostProcess", "effectApplyEventObserver: restore post process");
        ((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).c8(null);
        InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent = (InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0;
        infiniAILoraPostProcessComponent.Uo0(infiniAILoraPostProcessComponent.o);
        InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent2 = (InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0;
        infiniAILoraPostProcessComponent2.Pe0(infiniAILoraPostProcessComponent2.o);
    }

    public static final void onChanged$28(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        String effect_id;
        String strLJIIJ;
        List<AigcMedia> listLJII;
        AigcMedia aigcMedia;
        Map<AIGCResourceMapKey, List<LocalAigcResource>> downloadResourceMap;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        C0GKX c0gkx = (C0GKX) obj;
        String strLJIIIZ = null;
        if (c0gkx instanceof C417390GIc) {
            InterfaceC741680SwN interfaceC741680SwNA0 = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).A0();
            if (interfaceC741680SwNA0 != null && (data = interfaceC741680SwNA0.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setCustomizedKeywordsPassCheck(true);
            }
            LocalAigcProcessResponse localAigcProcessResponse = ((C417390GIc) c0gkx).LIZ;
            if (localAigcProcessResponse != null && (downloadResourceMap = localAigcProcessResponse.getDownloadResourceMap()) != null) {
                listLJII = C0GHQ.LJII(downloadResourceMap);
            } else {
                listLJII = null;
            }
            AICreationEditModel aiCreationEditModel = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).c.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aiCreationEditModel.setSynGeneratedResult(listLJII);
            }
            if (listLJII != null && (aigcMedia = (AigcMedia) CollectionsKt___CollectionsKt.first((List) listLJII)) != null) {
                strLJIIIZ = aigcMedia.getPath();
            }
            AICreationEditModel aiCreationEditModel2 = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).c.getAiCreationEditModel();
            if (aiCreationEditModel2 != null) {
                aiCreationEditModel2.setBottomSlideIconCover(strLJIIIZ);
            }
            ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).H80(strLJIIIZ);
        } else if (c0gkx instanceof C0GKT) {
            InfiniAICreationComponent2 infiniAICreationComponent2 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
            C0GKT c0gkt = (C0GKT) c0gkx;
            String str = c0gkt.LIZ;
            Integer num = c0gkt.LIZIZ;
            AIGCErrorType aIGCErrorType = c0gkt.LIZJ;
            infiniAICreationComponent2.getClass();
            C0GKS c0gks = C0GKS.LIZ;
            C0GKS.LIZ(1, AICreationSlotState.FAILURE, num, str, Boolean.TRUE, aIGCErrorType);
            long jCurrentTimeMillis = System.currentTimeMillis() - 0;
            Effect effect = infiniAICreationComponent2.C;
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            int i = infiniAICreationComponent2.N;
            Effect effect2 = infiniAICreationComponent2.c.getEffect();
            if (effect2 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect2);
            } else {
                strLJIIJ = null;
            }
            Effect effect3 = infiniAICreationComponent2.c.getEffect();
            if (effect3 != null) {
                strLJIIIZ = C418540GMn.LJIIIZ(effect3);
            }
            InfiniAIStickerMobExtKt.LIZJ(1, jCurrentTimeMillis, effect_id, i, 1, strLJIIJ, strLJIIIZ, false);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAIFailed index=");
            sb.append(1);
            C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
            if (infiniAICreationComponent2.x && 1 == infiniAICreationComponent2.E) {
                infiniAICreationComponent2.x = false;
                infiniAICreationComponent2.O0(false);
            } else if (infiniAICreationComponent2.y && 1 == infiniAICreationComponent2.E) {
                infiniAICreationComponent2.y = false;
                infiniAICreationComponent2.O0(false);
            }
        }
        ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).I50();
    }

    public static final void onChanged$30(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        UnifyAIGCEditEffectComponent.AIGCPostProcessResult aIGCPostProcessResult = (UnifyAIGCEditEffectComponent.AIGCPostProcessResult) obj;
        if (((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).getCreationData().realFromDraft()) {
            ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).p.LJFF(Boolean.TRUE);
        }
        if (AigcRefactorMultiModeEnable.LIZ()) {
            InfiniAICreationComponent2 infiniAICreationComponent2 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
            Intrinsics.checkNotNull(aIGCPostProcessResult);
            infiniAICreationComponent2.Z0(aIGCPostProcessResult);
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            String str = null;
            if (UnifyAIGCEffectConfig.LJII(((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).getCreationData()) == AIGCRenderStrategy.CLIENT_RENDER && C1748690vUu.LIZIZ(C0GJW.LIZJ(((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).getCreationData()))) {
                InfiniAICreationComponent2 infiniAICreationComponent22 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
                infiniAICreationComponent22.a1(C0GJW.LIZ(((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).getCreationData()), true, C0GJW.LIZJ(infiniAICreationComponent22.getCreationData()), C0GJW.LIZLLL(((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).getCreationData()));
            } else {
                List<String> firstFramePaths = aIGCPostProcessResult.getFirstFramePaths();
                if (firstFramePaths != null && (!firstFramePaths.isEmpty()) && com.ss.android.ugc.aweme.utils.FileUtils.LIZ((String) CollectionsKt___CollectionsKt.firstOrNull((List) firstFramePaths))) {
                    InfiniAICreationComponent2 infiniAICreationComponent23 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
                    ((MultiModeAIGCEditUpdateHelper) infiniAICreationComponent23.L.getValue()).LJFF((String) CollectionsKt___CollectionsKt.first((List) firstFramePaths), C0GJW.LIZ(infiniAICreationComponent23.getCreationData()), C0GJW.LIZLLL(infiniAICreationComponent23.getCreationData()));
                }
            }
            if (C1748690vUu.LIZIZ(aIGCPostProcessResult.getIconCoverPaths())) {
                InfiniAICreationComponent2 infiniAICreationComponent24 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
                List<String> iconCoverPaths = aIGCPostProcessResult.getIconCoverPaths();
                if (iconCoverPaths != null) {
                    str = (String) CollectionsKt___CollectionsKt.first((List) iconCoverPaths);
                }
                infiniAICreationComponent24.H80(str);
            }
            ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).I50();
            return;
        }
        InfiniAICreationComponent2 infiniAICreationComponent25 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
        Intrinsics.checkNotNull(aIGCPostProcessResult);
        infiniAICreationComponent25.Z0(aIGCPostProcessResult);
        ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).c1(1);
        ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).I50();
    }

    public static final void onChanged$35(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        String strLJJIIJZLJL;
        String effectId;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            InfiniAICreationNewComponent infiniAICreationNewComponent = (InfiniAICreationNewComponent) aObjectS282S0100000_9.l0;
            Effect effect = infiniAICreationNewComponent.D;
            if (effect == null) {
                effect = infiniAICreationNewComponent.B0().getEffect();
            }
            String effectId2 = null;
            if (effect != null) {
                strLJJIIJZLJL = C418540GMn.LJJIIJZLJL(effect);
            } else {
                strLJJIIJZLJL = null;
            }
            if (!Intrinsics.areEqual(strLJJIIJZLJL, UGCMonitor.TYPE_VIDEO)) {
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                Effect effect2 = ((InfiniAICreationNewComponent) aObjectS282S0100000_9.l0).B0().getEffect();
                if (effect2 != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
                if (UnifyAIGCEffectConfig.LJIJJLI(effectId)) {
                    InfiniAICreationNewComponent infiniAICreationNewComponent2 = (InfiniAICreationNewComponent) aObjectS282S0100000_9.l0;
                    Effect effect3 = infiniAICreationNewComponent2.D;
                    if (effect3 == null) {
                        effect3 = infiniAICreationNewComponent2.B0().getEffect();
                    }
                    if (effect3 != null && C418540GMn.LJJIJL(effect3)) {
                        InfiniAICreationNewComponent infiniAICreationNewComponent3 = (InfiniAICreationNewComponent) aObjectS282S0100000_9.l0;
                        Effect effect4 = infiniAICreationNewComponent3.D;
                        if ((effect4 == null && (effect4 = infiniAICreationNewComponent3.B0().getEffect()) == null) || !C418540GMn.LJJJJIZL(effect4)) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            InfiniAICreationNewComponent infiniAICreationNewComponent4 = (InfiniAICreationNewComponent) aObjectS282S0100000_9.l0;
            if (infiniAICreationNewComponent4.A == SynRequestStatus.SUCCESS) {
                RecordPropModel recordPropModel = infiniAICreationNewComponent4.getCreationData().getRecordPropModel();
                InfiniAICreationNewComponent infiniAICreationNewComponent5 = (InfiniAICreationNewComponent) aObjectS282S0100000_9.l0;
                Effect effect5 = infiniAICreationNewComponent5.D;
                if (effect5 != null || (effect5 = infiniAICreationNewComponent5.B0().getEffect()) != null) {
                    effectId2 = effect5.getEffectId();
                }
                recordPropModel.setPropId(effectId2);
            }
        }
    }

    public static final void onChanged$41(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        List<String> rawMediaList;
        List<String> mutableList;
        Pair pair = (Pair) obj;
        if (pair != null) {
            int iIntValue = ((Number) pair.getSecond()).intValue();
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniAISlidesLogicComponent) aObjectS282S0100000_9.l0).getCreationData().getEditorData().getPackData());
            List<String> list = null;
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null && (rawMediaList = aiCreationEditModel2.getRawMediaList()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawMediaList)) != null) {
                if (iIntValue >= 0 && iIntValue < mutableList.size()) {
                    mutableList.remove(iIntValue);
                }
                list = mutableList;
            }
            Iterator<T> it = ((InfiniAISlidesLogicComponent) aObjectS282S0100000_9.l0).getCreationData().getEditorData().getPackData().iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData2 = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                    aiCreationEditModel.setRawMediaList(list);
                }
            }
        }
    }

    public static final void onChanged$42(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        List<String> rawMediaList;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        Triple triple = (Triple) obj;
        if (triple != null) {
            int iIntValue = ((Number) triple.getFirst()).intValue();
            int iIntValue2 = ((Number) triple.getSecond()).intValue();
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniAISlidesLogicComponent) aObjectS282S0100000_9.l0).getCreationData().getEditorData().getPackData());
            List<String> list = null;
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (rawMediaList = aiCreationEditModel.getRawMediaList()) != null && !rawMediaList.isEmpty()) {
                List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawMediaList);
                if (mutableList != null) {
                    if (iIntValue >= 0 && iIntValue < mutableList.size() && iIntValue2 >= 0 && iIntValue2 < mutableList.size()) {
                        String str = mutableList.get(iIntValue);
                        mutableList.set(iIntValue, mutableList.get(iIntValue2));
                        mutableList.set(iIntValue2, str);
                    }
                    list = mutableList;
                }
                Iterator<T> it = ((InfiniAISlidesLogicComponent) aObjectS282S0100000_9.l0).getCreationData().getEditorData().getPackData().iterator();
                while (it.hasNext()) {
                    InfiniEditEffectData editPageEffectData2 = ((InfiniPackData) it.next()).getEditPageEffectData();
                    if (editPageEffectData2 != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
                        aiCreationEditModel2.setRawMediaList(list);
                    }
                }
            }
        }
    }

    public static final void onChanged$44(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        String effectListString;
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).Q0(iIntValue);
        InfiniAICreationComponent2 infiniAICreationComponent2 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
        AICreationSlotState aICreationSlotState = AICreationSlotState.LOADING;
        infiniAICreationComponent2.c1(iIntValue);
        if (zBooleanValue) {
            infiniAICreationComponent2.I0();
        }
        if (iIntValue == 1) {
            InfiniAICreationComponent2 infiniAICreationComponent22 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
            if (infiniAICreationComponent22.C != null) {
                if (infiniAICreationComponent22.G.get(Integer.valueOf(iIntValue)) == AICreationSlotState.FAILURE && !((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).V0(iIntValue)) {
                    InfiniAICreationComponent2 infiniAICreationComponent23 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
                    C694510R5y<C0GKX> c694510R5y = infiniAICreationComponent23.r;
                    String str = infiniAICreationComponent23.I.get(Integer.valueOf(iIntValue));
                    Integer num = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).H.get(Integer.valueOf(iIntValue));
                    AIGCErrorType aIGCErrorType = C0GKS.LJII.get(Integer.valueOf(iIntValue));
                    if (aIGCErrorType == null) {
                        aIGCErrorType = AIGCErrorType.Other;
                    }
                    c694510R5y.LJI(new C0GKT(str, num, aIGCErrorType, 8));
                    return;
                }
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "apply_effect", null, null);
                C0GKU c0gkuF0 = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).F0();
                if (c0gkuF0 != null) {
                    Effect effect = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).C;
                    Intrinsics.checkNotNull(effect);
                    c0gkuF0.v51(effect, false, true ^ ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).j);
                }
                InfiniAICreationComponent2 infiniAICreationComponent24 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
                Effect effect2 = infiniAICreationComponent24.C;
                Intrinsics.checkNotNull(effect2);
                Effect effect3 = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).c.getEffect();
                Intrinsics.checkNotNull(effect3);
                infiniAICreationComponent24.b1(effect2, effect3);
                C417920GKd.LIZ("onChooseSlideIndex send addChallengeEvent");
                InfiniAICreationComponent2 infiniAICreationComponent25 = (InfiniAICreationComponent2) aObjectS282S0100000_9.l0;
                C694510R5y<String> c694510R5y2 = infiniAICreationComponent25.f13275t;
                Effect effect4 = infiniAICreationComponent25.c.getEffect();
                if (effect4 == null || (effectListString = effect4.getEffectId()) == null) {
                    effectListString = ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).c.getEffectListString();
                }
                c694510R5y2.LJI(effectListString);
                return;
            }
        }
        ((InfiniAICreationComponent2) aObjectS282S0100000_9.l0).ez0(false);
    }

    public static final void onChanged$45(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        String str;
        String strLJJJJZI = CreationReviewerExtKt.LJJJJZI(((InfiniEffectUGCDataComponent) aObjectS282S0100000_9.l0).getCreationData());
        if (!TextUtils.isEmpty(strLJJJJZI)) {
            String strLJJZZIII = CreationReviewerExtKt.LJJZZIII(((InfiniEffectUGCDataComponent) aObjectS282S0100000_9.l0).getCreationData());
            if (!(!StringsKt__StringsKt.isBlank(strLJJZZIII))) {
                str = "";
            } else {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) strLJJZZIII, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null), 0);
            }
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                InfiniEffectUGCDataComponent infiniEffectUGCDataComponent = (InfiniEffectUGCDataComponent) aObjectS282S0100000_9.l0;
                infiniEffectUGCDataComponent.e = true;
                Intrinsics.checkNotNull(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (infiniEffectUGCDataComponent.g.get(str) != null) {
                    infiniEffectUGCDataComponent.g.remove(str);
                }
                ConcurrentHashMap<String, C422590Gas> concurrentHashMap = infiniEffectUGCDataComponent.g;
                C422590Gas c422590Gas = new C422590Gas(0);
                c422590Gas.LJ = jCurrentTimeMillis;
                String value = InfiniEffectUGCDataComponent.EventType.START.getValue();
                Intrinsics.checkNotNullParameter(value, "<set-?>");
                c422590Gas.LIZ = value;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c422590Gas.LIZIZ = str;
                concurrentHashMap.put(str, c422590Gas);
                CreativeMonitorExperiment.LJII("effect_ugc_data_creation", new ALambdaS135S1100000_9(infiniEffectUGCDataComponent, str, 65));
                if (!FileUtils.LIZ(strLJJJJZI)) {
                    C970540bFp c970540bFp = C970540bFp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InfiniEffectUGCDataComponent");
                    sb.append(", ");
                    sb.append("it is not a valid directory");
                    sb.append("! path = ");
                    sb.append(strLJJJJZI);
                    C1G59.LJI(c970540bFp, StringBuilderCache.release(sb));
                    infiniEffectUGCDataComponent.e = false;
                    infiniEffectUGCDataComponent.f.postValue("");
                    infiniEffectUGCDataComponent.s0(-10036, System.currentTimeMillis(), str, "it is not a valid directory");
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) infiniEffectUGCDataComponent.d.getValue(), null, null, new InfiniEffectUGCDataComponent$startUploadUGCFile$1(strLJJJJZI, infiniEffectUGCDataComponent, str, null), 3, null);
                return;
            }
            C970540bFp c970540bFp2 = C970540bFp.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            ((InfiniEffectUGCDataComponent) aObjectS282S0100000_9.l0).getClass();
            sb2.append("InfiniEffectUGCDataComponent");
            sb2.append(" invalid effect id! stop upload UGC file. effectId = ");
            sb2.append(str);
            C1G59.LJI(c970540bFp2, StringBuilderCache.release(sb2));
        }
    }

    public static final void onChanged$46(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        GenericEffectSearchModel genericEffectSearchModel;
        List<GenericEffectPanelModel> data;
        String string;
        List<GenericEffectPanelModel> panelListInfo;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            List<GenericEffectCategoryModel> categoryList = ((C1826230xVy) aObjectS282S0100000_9.l0).A0().getCategoryList();
            if (categoryList != null) {
                C1826230xVy c1826230xVy = (C1826230xVy) aObjectS282S0100000_9.l0;
                for (GenericEffectCategoryModel genericEffectCategoryModel : categoryList) {
                    Long id = genericEffectCategoryModel.getId();
                    long jLIZ = EditGenericEffectPanelHotCategoryId.LIZ();
                    if (id == null || id.longValue() != jLIZ) {
                        Long id2 = genericEffectCategoryModel.getId();
                        if (id2 != null && (string = id2.toString()) != null && (panelListInfo = c1826230xVy.A0().getPanelListInfo(string)) != null && (!panelListInfo.isEmpty())) {
                            c1826230xVy.A0().getNeedUpdatePanelList().put(string, Boolean.TRUE);
                            c1826230xVy.B0().setPanelInfoList(string, panelListInfo);
                        }
                    }
                }
            }
            if (EditGenericEffectPanelEnableSearch.LIZ() && (genericEffectSearchModel = ((C1826230xVy) aObjectS282S0100000_9.l0).w) != null && (data = genericEffectSearchModel.getData()) != null && !data.isEmpty()) {
                ((C1826230xVy) aObjectS282S0100000_9.l0).B0().setSearchResultList(((C1826230xVy) aObjectS282S0100000_9.l0).w);
            }
        }
    }

    public static final void onChanged$47(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        GenericEffectSearchModel genericEffectSearchModel;
        List<GenericEffectPanelModel> data;
        String string;
        List<GenericEffectPanelModel> panelListInfo;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            List<GenericEffectCategoryModel> categoryList = ((C1826230xVy) aObjectS282S0100000_9.l0).A0().getCategoryList();
            if (categoryList != null) {
                C1826230xVy c1826230xVy = (C1826230xVy) aObjectS282S0100000_9.l0;
                for (GenericEffectCategoryModel genericEffectCategoryModel : categoryList) {
                    Long id = genericEffectCategoryModel.getId();
                    long jLIZ = EditGenericEffectPanelHotCategoryId.LIZ();
                    if (id == null || id.longValue() != jLIZ) {
                        Long id2 = genericEffectCategoryModel.getId();
                        if (id2 != null && (string = id2.toString()) != null && (panelListInfo = c1826230xVy.A0().getPanelListInfo(string)) != null && (!panelListInfo.isEmpty())) {
                            c1826230xVy.A0().getNeedUpdatePanelList().put(string, Boolean.TRUE);
                            c1826230xVy.B0().setPanelInfoList(string, panelListInfo);
                        }
                    }
                }
            }
            if (EditGenericEffectPanelEnableSearch.LIZ() && (genericEffectSearchModel = ((C1826230xVy) aObjectS282S0100000_9.l0).w) != null && (data = genericEffectSearchModel.getData()) != null && !data.isEmpty()) {
                ((C1826230xVy) aObjectS282S0100000_9.l0).B0().setSearchResultList(((C1826230xVy) aObjectS282S0100000_9.l0).w);
            }
        }
    }

    public static final void onChanged$59(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        Effect currentEffect;
        C0R50 c0r50 = (C0R50) obj;
        UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent = (UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopRecordInfoCollectingEvent, state: ");
        sb.append(c0r50.LIZ);
        sb.append(", currentRecordState: ");
        sb.append(((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).E.LIZLLL());
        unifyRecordAIGCSyncEffectComponent.N0(StringBuilderCache.release(sb));
        if (((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).vU0() && c0r50.LIZ == 10) {
            ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).O0(false);
            String value = AigcClickType.NEXT.getValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent2 = (UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0;
            long j = jCurrentTimeMillis - unifyRecordAIGCSyncEffectComponent2.M;
            ShortVideoContext shortVideoContext = unifyRecordAIGCSyncEffectComponent2.getShortVideoContext();
            InterfaceC688630Qt0 interfaceC688630Qt0E0 = ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).E0();
            Effect currentEffect2 = null;
            if (interfaceC688630Qt0E0 != null) {
                currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            C0GOG.LIZIZ(value, j, shortVideoContext, currentEffect, null, 48);
            ShortVideoContext shortVideoContext2 = ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).getShortVideoContext();
            InterfaceC688630Qt0 interfaceC688630Qt0E02 = ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).E0();
            if (interfaceC688630Qt0E02 != null) {
                currentEffect2 = interfaceC688630Qt0E02.getCurrentEffect();
            }
            Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
            CreativeMonitorExperiment.LJII("enter_aigc_created_edit_page", new ALambdaS482S0200000_9(shortVideoContext2, currentEffect2, 267));
        }
    }

    public static final void onChanged$6(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        boolean z;
        AigcTemplateCoverImg aigcTemplateCoverImg;
        InfiniEditEffectData editPageEffectData;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        String templateId;
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null && !taskStatus.isImageTemplate()) {
            C428530GkS c428530GkS = (C428530GkS) aObjectS282S0100000_9.l0;
            c428530GkS.getClass();
            Status status = taskStatus.getStatus();
            Intrinsics.checkNotNullParameter(status, "<this>");
            if (status != Status.APPLY_SUCCESS && status != Status.APPLY_FAIL) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[AigcTemplateAsyncCloseForDraftComponent] handleTemplateTask clear ");
                sb.append(taskStatus);
                ToolsUtilKt.LJI(StringBuilderCache.release(sb));
                C680150QfK c680150QfK = c428530GkS.c;
                KProperty<?>[] kPropertyArr = C428530GkS.f;
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(((CreationData) c680150QfK.getValue(c428530GkS, kPropertyArr[1])).getEditorData().getPackData(), 0);
                if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
                    AigcInfoModel aigcInfoModel = editPageEffectData.getAigcInfoModel();
                    if (aigcInfoModel != null && (aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo()) != null && (templateId = aigcAsyncTemplateInfo.getTemplateId()) != null && templateId.length() != 0) {
                        editPageEffectData.getSlideGenericTemplateModel().clear();
                        ToolsUtilKt.LJI("[AigcTemplateAsyncCloseForDraftComponent] handleTemplateTask slideGenericTemplateModel clear");
                    }
                    AigcInfoModel aigcInfoModel2 = editPageEffectData.getAigcInfoModel();
                    if (aigcInfoModel2 != null) {
                        aigcInfoModel2.setAigcAsyncTemplateInfo(null);
                    }
                    ((InterfaceC740260Su5) c428530GkS.b.getValue(c428530GkS, kPropertyArr[0])).eO().LIZ(c428530GkS.e);
                }
            }
            if (taskStatus.getStatus() == Status.REMOVE_SUCCESS || taskStatus.getStatus() == Status.REMOVE_START) {
                BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) c428530GkS.c.getValue(c428530GkS, C428530GkS.f[1]);
                Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
                CoverImgModel coverImgModel = baseShortVideoContext.getPublishModel().getCoverImgModel();
                if (coverImgModel != null && (aigcTemplateCoverImg = coverImgModel.getAigcTemplateCoverImg()) != null) {
                    aigcTemplateCoverImg.setAigcResultImg(null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$60(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        InterfaceC690900Qwf function;
        AigcClickType aigcClickType = AigcClickType.EXIT;
        String value = aigcClickType.getValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent = (UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0;
        long j = jCurrentTimeMillis - unifyRecordAIGCSyncEffectComponent.M;
        ShortVideoContext shortVideoContext = unifyRecordAIGCSyncEffectComponent.getShortVideoContext();
        InterfaceC688630Qt0 interfaceC688630Qt0E0 = ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).E0();
        Effect currentEffect = null;
        if (interfaceC688630Qt0E0 != null) {
            currentEffect = interfaceC688630Qt0E0.getCurrentEffect();
        }
        C0GOG.LIZIZ(value, j, shortVideoContext, currentEffect, ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).z, 32);
        ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).oO("click_cancel", "", false);
        ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).X0();
        ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).O0(true);
        if (EnableRecordAIGCEffectRemoveBeauty.INSTANCE.getEnable()) {
            UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent2 = (UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0;
            InterfaceC688860QtN interfaceC688860QtN = (InterfaceC688860QtN) unifyRecordAIGCSyncEffectComponent2.findReadyComponent(unifyRecordAIGCSyncEffectComponent2, InterfaceC688860QtN.class);
            if (interfaceC688860QtN != null && (function = interfaceC688860QtN.getFunction()) != null) {
                function.applyBeauty();
            }
        }
        ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).U0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_EXIT, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), aigcClickType, (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 1981));
        AIGCBusinessMobParams businessMobParams = ((UnifyRecordAIGCSyncEffectComponent) aObjectS282S0100000_9.l0).f13966J.getBusinessMobParams();
        businessMobParams.setStatus(-2);
        businessMobParams.setExitMethod(aigcClickType);
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
    }

    public static final void onChanged$63(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        InspireLogicComponent inspireLogicComponent = (InspireLogicComponent) aObjectS282S0100000_9.l0;
        inspireLogicComponent.getClass();
        if (((Boolean) RecordInspirePreloadCategory.LIZ.getValue()).booleanValue() && !(!inspireLogicComponent.k.isEmpty()) && !inspireLogicComponent.f && !inspireLogicComponent.h) {
            inspireLogicComponent.f = true;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(inspireLogicComponent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InspireLogicComponent$preloadCategoryAndFirstList$1(inspireLogicComponent, null), 2, null);
        }
        if (!((Boolean) ToolsAICreationProfileModelDowngradeExp.LIZ.getValue()).booleanValue() && (!AigcUgcFusionMainConfig.LIZ() || !((InspireLogicComponent) aObjectS282S0100000_9.l0).g)) {
            ((InspireLogicComponent) aObjectS282S0100000_9.l0).g = true;
            ((InspireLogicComponent) aObjectS282S0100000_9.l0).Zv0(FetchPortraitScene.InspireTab, null);
        }
        if (!((Boolean) AigcUgcFusionPromptBubbleDowngrade.LIZ.getValue()).booleanValue() && AigcUgcFusionMainConfig.LIZ() && !((InspireLogicComponent) aObjectS282S0100000_9.l0).i) {
            ((InspireLogicComponent) aObjectS282S0100000_9.l0).i = true;
            AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
        }
    }

    public static final void onChanged$5(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        boolean z;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        AigcTemplateInfoGCC aigcTemplateInfo;
        InfiniEditEffectData editPageEffectData2;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        AigcTemplateInfoGCC aigcTemplateInfo2;
        InfiniEditEffectData editPageEffectData3;
        SlideGenericTemplateModel slideGenericTemplateModel3;
        MvMobModel mvMobModel;
        AigcTemplateCoverImg aigcTemplateCoverImg;
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null && !taskStatus.isImageTemplate()) {
            AigcTemplateAsyncComponent aigcTemplateAsyncComponent = (AigcTemplateAsyncComponent) aObjectS282S0100000_9.l0;
            aigcTemplateAsyncComponent.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[AigcTemplateAsyncComponent] handleTemplateTask taskStatus:");
            sb.append(taskStatus);
            ToolsUtilKt.LJI(StringBuilderCache.release(sb));
            if (taskStatus.LJII() && (ToolAigcTemplateSupportAsync.LIZ() || taskStatus.LIZIZ() || ToolsUtilKt.LJ(aigcTemplateAsyncComponent.getCreationData()))) {
                z = true;
            } else {
                z = false;
            }
            int i = C428560GkV.LIZ[taskStatus.getStatus().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            CreationData creationData = aigcTemplateAsyncComponent.getCreationData();
                            Intrinsics.checkNotNullParameter(creationData, "<this>");
                            CoverImgModel coverImgModel = creationData.getPublishModel().getCoverImgModel();
                            if (coverImgModel != null && (aigcTemplateCoverImg = coverImgModel.getAigcTemplateCoverImg()) != null) {
                                aigcTemplateCoverImg.setAigcResultImg(null);
                            }
                            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) aigcTemplateAsyncComponent.x0().LIZIZ.getEditorData().getPackData());
                            if (infiniPackData != null && (editPageEffectData3 = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel3 = editPageEffectData3.getSlideGenericTemplateModel()) != null && (mvMobModel = slideGenericTemplateModel3.getMvMobModel()) != null) {
                                mvMobModel.setAigcGeneratedMode(null);
                                mvMobModel.setAigcLoadingType(null);
                            }
                            ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(aigcTemplateAsyncComponent, 334);
                            if (z) {
                                aLambdaS840S0100000_9.invoke();
                            }
                            if (taskStatus.LJII()) {
                                InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) aigcTemplateAsyncComponent.x0().LIZIZ.getEditorData().getPackData());
                                if (infiniPackData2 != null && (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) != null && (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) != null && (aigcTemplateInfo2 = slideGenericTemplateModel2.getAigcTemplateInfo()) != null) {
                                    aigcTemplateInfo2.setAigcCache(null);
                                    aigcTemplateInfo2.setUpdatePackInfoList(null);
                                }
                                ToolsUtilKt.LJI("clearAigcTemplateGcc");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ALambdaS840S0100000_9 aLambdaS840S0100000_92 = new ALambdaS840S0100000_9(aigcTemplateAsyncComponent, 333);
                    if (!z) {
                        return;
                    }
                    aLambdaS840S0100000_92.invoke();
                    return;
                }
                ALambdaS840S0100000_9 aLambdaS840S0100000_93 = new ALambdaS840S0100000_9(aigcTemplateAsyncComponent, 332);
                if (z) {
                    aLambdaS840S0100000_93.invoke();
                }
                if (!taskStatus.LJII()) {
                    return;
                }
                C428420GkH c428420GkHX0 = aigcTemplateAsyncComponent.x0();
                String templateId = taskStatus.getTemplateId();
                if (templateId == null) {
                    templateId = "";
                }
                c428420GkHX0.getClass();
                if (templateId.length() == 0) {
                    return;
                }
                InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) c428420GkHX0.LIZIZ.getEditorData().getPackData());
                if (infiniPackData3 != null && (editPageEffectData = infiniPackData3.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (aigcTemplateInfo = slideGenericTemplateModel.getAigcTemplateInfo()) != null) {
                    List<AigcItem> listLIZIZ = C425040Gep.LIZIZ(templateId);
                    if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                        aigcTemplateInfo.setAigcCache(CollectionsKt__CollectionsJVMKt.listOf(new AigcTemplateCacheGcc(templateId, listLIZIZ)));
                    }
                    CopyOnWriteArrayList<AigcTemplateUpdatePackInfo> copyOnWriteArrayListLIZIZ = c428420GkHX0.LIZJ.LIZIZ();
                    ArrayList arrayList = new ArrayList();
                    Iterator<AigcTemplateUpdatePackInfo> it = copyOnWriteArrayListLIZIZ.iterator();
                    while (it.hasNext()) {
                        AigcTemplateUpdatePackInfo next = it.next();
                        if (Intrinsics.areEqual(next.getTemplateId(), templateId)) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        aigcTemplateInfo.setUpdatePackInfoList(arrayList);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateAigcTemplateGcc: ");
                sb2.append(templateId);
                ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
                return;
            }
            if (!taskStatus.LIZJ() || !z) {
                return;
            }
            aigcTemplateAsyncComponent.AZ(AigcClickType.NEXT);
        }
    }

    public static final void onChanged$61(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        C418330GLs c418330GLs = (C418330GLs) obj;
        AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
        if (aIGCLoadingEnum != null) {
            int i = C418350GLu.LIZ[aIGCLoadingEnum.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C418830GNq c418830GNq = (C418830GNq) aObjectS282S0100000_9.l0;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AIGC_ERROR, showAIGCErrorView, msg: ");
                            sb.append(c418330GLs.LIZJ);
                            c418830GNq.u0(StringBuilderCache.release(sb));
                            C418830GNq c418830GNq2 = (C418830GNq) aObjectS282S0100000_9.l0;
                            String str = c418330GLs.LIZJ;
                            if (str == null) {
                                str = "生成失败，请稍后再试";
                            }
                            UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = c418330GLs.LJFF;
                            c418830GNq2.getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("showAIGCErrorView, msg: ");
                            sb2.append(str);
                            sb2.append(", retryBtnState: ");
                            sb2.append(unifyAIGCEditLoadingRetryState);
                            c418830GNq2.u0(StringBuilderCache.release(sb2));
                            MapModeKtxKt.runOnUiThread(c418830GNq2, 0L, new ALambdaS138S1200000_9(c418830GNq2, unifyAIGCEditLoadingRetryState, str, 22));
                            return;
                        }
                        return;
                    }
                    C418830GNq c418830GNq3 = (C418830GNq) aObjectS282S0100000_9.l0;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("AIGC_EXIT, hideAIGCLoadingView, clickType: ");
                    sb3.append(c418330GLs.LJI);
                    c418830GNq3.u0(StringBuilderCache.release(sb3));
                    ((C418830GNq) aObjectS282S0100000_9.l0).t0(c418330GLs.LJI, null);
                    return;
                }
                ((C418830GNq) aObjectS282S0100000_9.l0).u0("AIGC_GENERATE, hideAIGCLoadingView");
                ((C418830GNq) aObjectS282S0100000_9.l0).t0(AigcClickType.NEXT, c418330GLs.LJIIIIZZ);
                return;
            }
            C418830GNq c418830GNq4 = (C418830GNq) aObjectS282S0100000_9.l0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("AIGC_PROGRESS, msg: ");
            sb4.append(c418330GLs.LIZJ);
            sb4.append(", bgRes: ");
            sb4.append(c418330GLs.LIZLLL);
            sb4.append(", bottomMsg: ");
            sb4.append(c418330GLs.LJ);
            c418830GNq4.u0(StringBuilderCache.release(sb4));
            C418830GNq c418830GNq5 = (C418830GNq) aObjectS282S0100000_9.l0;
            String str2 = c418330GLs.LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = c418330GLs.LIZLLL;
            String str4 = c418330GLs.LJ;
            c418830GNq5.show();
            c418830GNq5.d.LJI(Boolean.TRUE);
            C418760GNj c418760GNj = c418830GNq5.Qq().LIZ;
            if (c418760GNj != null) {
                c418830GNq5.setState(new ALambdaS33S2100000_9(c418760GNj, str3, str4, 29));
            }
            if (str2.length() <= 0) {
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[setDescription] description: ");
            sb5.append((Object) str2);
            c418830GNq5.u0(StringBuilderCache.release(sb5));
            c418830GNq5.postState(new ALambdaS893S0100000_9((CharSequence) str2, 1113));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0321  */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$27(Y.AObjectS282S0100000_9 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS282S0100000_9.onChanged$27(Y.AObjectS282S0100000_9, java.lang.Object):void");
    }

    public static final void onChanged$40(AObjectS282S0100000_9 aObjectS282S0100000_9, Object obj) {
        String str;
        String str2;
        String taskId;
        String effectId;
        Integer numValueOf;
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo;
        Effect effect;
        AICreationEditModel aiCreationEditModel3;
        AICreationQueueInfo aiCreationQueueInfo2;
        String effectId2;
        InterfaceC741680SwN interfaceC741680SwN;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        String effectUUidInNle;
        String str3;
        String taskId2;
        String effectId3;
        Integer numValueOf2;
        Integer numValueOf3;
        AICreationEditModel aiCreationEditModel4;
        AICreationEditModel aiCreationEditModel5;
        AICreationQueueInfo aiCreationQueueInfo3;
        Effect effect2;
        AICreationEditModel aiCreationEditModel6;
        AICreationQueueInfo aiCreationQueueInfo4;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect3;
        if (!((Boolean) obj).booleanValue() && !((InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0).getCreationData().realFromDraft()) {
            InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent = (InfiniAILoraPostProcessComponent) aObjectS282S0100000_9.l0;
            infiniAILoraPostProcessComponent.getClass();
            String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(infiniAILoraPostProcessComponent.getCreationData().getEditContextModel().getCreationId(), DraftResourceType.ROOT);
            ArrayList arrayList = new ArrayList();
            arrayList.add(strLIZIZ);
            NLEAllowListOperationType nLEAllowListOperationType = NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_REMOVE;
            NLEMediaUtil.LIZ(arrayList, nLEAllowListOperationType);
            Integer numValueOf4 = null;
            if (AigcLoraEnableAiProcess.LIZ()) {
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = infiniAILoraPostProcessComponent.u0();
                if (editPageSlideEffectMobModelU0 != null && (effect3 = editPageSlideEffectMobModelU0.getEffect()) != null) {
                    effectId2 = effect3.getEffectId();
                } else {
                    effectId2 = null;
                }
                if (UnifyAIGCEffectConfig.LJIJJLI(effectId2) && (interfaceC741680SwN = (InterfaceC741680SwN) infiniAILoraPostProcessComponent.x.getValue()) != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
                    InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) infiniAILoraPostProcessComponent.x.getValue();
                    if (interfaceC741680SwN2 == null || (data = interfaceC741680SwN2.getData()) == null || (editPageEffectData = data.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effectUUidInNle = editPageSlideEffectMobModel.getEffectUUidInNle()) == null) {
                        effectUUidInNle = "";
                    }
                    C712040Rpf c712040RpfLJ = iNLEEffectEditorRuntimeLJI.LJ(effectUUidInNle);
                    if (c712040RpfLJ != null && (str3 = c712040RpfLJ.LJIIL) != null) {
                        if (com.ss.android.ugc.aweme.utils.FileUtils.LIZ(str3)) {
                            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("clearEffectCache path=");
                            sb.append(str3);
                            C1G59.LJII(c1776250wDM, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb));
                            com.ss.android.ugc.aweme.utils.FileUtils.LJIIIZ(str3);
                            if (MobAigcFileDeleteExp.INSTANCE.getEnable()) {
                                String creationId = infiniAILoraPostProcessComponent.getCreationData().getEditContextModel().getCreationId();
                                if (creationId == null) {
                                    creationId = C500380Jd3.LIZ();
                                }
                                EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = infiniAILoraPostProcessComponent.u0();
                                if (editPageSlideEffectMobModelU02 != null && (aiCreationEditModel6 = editPageSlideEffectMobModelU02.getAiCreationEditModel()) != null && (aiCreationQueueInfo4 = aiCreationEditModel6.getAiCreationQueueInfo()) != null) {
                                    taskId2 = aiCreationQueueInfo4.getTaskId();
                                } else {
                                    taskId2 = null;
                                }
                                EditPageSlideEffectMobModel editPageSlideEffectMobModelU03 = infiniAILoraPostProcessComponent.u0();
                                if (editPageSlideEffectMobModelU03 != null && (effect2 = editPageSlideEffectMobModelU03.getEffect()) != null) {
                                    effectId3 = effect2.getEffectId();
                                } else {
                                    effectId3 = null;
                                }
                                EditPageSlideEffectMobModel editPageSlideEffectMobModelU04 = infiniAILoraPostProcessComponent.u0();
                                if (editPageSlideEffectMobModelU04 != null && (aiCreationEditModel5 = editPageSlideEffectMobModelU04.getAiCreationEditModel()) != null && (aiCreationQueueInfo3 = aiCreationEditModel5.getAiCreationQueueInfo()) != null) {
                                    numValueOf2 = Integer.valueOf(aiCreationQueueInfo3.getStatus());
                                } else {
                                    numValueOf2 = null;
                                }
                                EditPageSlideEffectMobModel editPageSlideEffectMobModelU05 = infiniAILoraPostProcessComponent.u0();
                                if (editPageSlideEffectMobModelU05 != null && (aiCreationEditModel4 = editPageSlideEffectMobModelU05.getAiCreationEditModel()) != null) {
                                    numValueOf3 = Integer.valueOf(aiCreationEditModel4.getAigcType());
                                } else {
                                    numValueOf3 = null;
                                }
                                InfiniAIStickerMobExtKt.LJI(numValueOf2, str3, numValueOf3, creationId, taskId2, effectId3, android.util.Log.getStackTraceString(new Throwable()));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(str3);
                            NLEMediaPublicJniJNI.NLEMediaUtil_operateGlobalAllowedPaths(arrayList2, nLEAllowListOperationType.swigValue());
                        }
                    } else {
                        return;
                    }
                }
            }
            C0GKO c0gko = infiniAILoraPostProcessComponent.q;
            if (c0gko != null) {
                str = c0gko.LIZIZ;
            } else {
                str = null;
            }
            InfiniAILoraPostProcessComponent.t0(str);
            InfiniAILoraPostProcessComponent.t0(infiniAILoraPostProcessComponent.r);
            InfiniAILoraPostProcessComponent.t0(infiniAILoraPostProcessComponent.s);
            if (MobAigcFileDeleteExp.INSTANCE.getEnable()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resultImagePath = ");
                C0GKO c0gko2 = infiniAILoraPostProcessComponent.q;
                if (c0gko2 != null) {
                    str2 = c0gko2.LIZIZ;
                } else {
                    str2 = null;
                }
                sb2.append(str2);
                sb2.append(", currentPostImagePath = ");
                sb2.append(infiniAILoraPostProcessComponent.r);
                sb2.append(", watermarkPath = ");
                sb2.append(infiniAILoraPostProcessComponent.s);
                String strRelease = StringBuilderCache.release(sb2);
                String creationId2 = infiniAILoraPostProcessComponent.getCreationData().getEditContextModel().getCreationId();
                if (creationId2 == null) {
                    creationId2 = C500380Jd3.LIZ();
                }
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU06 = infiniAILoraPostProcessComponent.u0();
                if (editPageSlideEffectMobModelU06 != null && (aiCreationEditModel3 = editPageSlideEffectMobModelU06.getAiCreationEditModel()) != null && (aiCreationQueueInfo2 = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                    taskId = aiCreationQueueInfo2.getTaskId();
                } else {
                    taskId = null;
                }
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU07 = infiniAILoraPostProcessComponent.u0();
                if (editPageSlideEffectMobModelU07 != null && (effect = editPageSlideEffectMobModelU07.getEffect()) != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU08 = infiniAILoraPostProcessComponent.u0();
                if (editPageSlideEffectMobModelU08 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelU08.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                    numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
                } else {
                    numValueOf = null;
                }
                EditPageSlideEffectMobModel editPageSlideEffectMobModelU09 = infiniAILoraPostProcessComponent.u0();
                if (editPageSlideEffectMobModelU09 != null && (aiCreationEditModel = editPageSlideEffectMobModelU09.getAiCreationEditModel()) != null) {
                    numValueOf4 = Integer.valueOf(aiCreationEditModel.getAigcType());
                }
                InfiniAIStickerMobExtKt.LJI(numValueOf, strRelease, numValueOf4, creationId2, taskId, effectId, android.util.Log.getStackTraceString(new Throwable()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011f A[PHI: r15
      0x011f: PHI (r15v8 int) = (r15v5 int), (r15v9 int) binds: [B:53:0x013f, B:45:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d A[PHI: r15
      0x013d: PHI (r15v5 int) = (r15v4 int), (r15v9 int) binds: [B:50:0x013a, B:43:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142 A[PHI: r15
      0x0142: PHI (r15v6 int) = (r15v5 int), (r15v9 int) binds: [B:53:0x013f, B:45:0x011d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0GGh, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay, com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType, java.lang.String, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.bytedance.als.ui.UIScene] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$16(Y.AObjectS282S0100000_9 r35, java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS282S0100000_9.onChanged$16(Y.AObjectS282S0100000_9, java.lang.Object):void");
    }
}
