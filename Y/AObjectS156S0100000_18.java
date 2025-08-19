package Y;

import X.C01B7;
import X.C04DD;
import X.C0SPM;
import X.C0TEZ;
import X.C0TH7;
import X.C0TKI;
import X.C0TQA;
import X.C0U2H;
import X.C0U6E;
import X.C0U7V;
import X.C0UCB;
import X.C0UCM;
import X.C1097490eYa;
import X.C1098190eZi;
import X.C1373420ljd;
import X.C1FEZ;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2306271F9a;
import X.C2325508x8;
import X.C2402051Its;
import X.C425570Gfg;
import X.C429210GlY;
import X.C619602Nb;
import X.C676810QZw;
import X.C680150QfK;
import X.C694510R5y;
import X.C701980RYr;
import X.C731600Sg7;
import X.C747570TEa;
import X.C747830TFa;
import X.C757000Tfz;
import X.C757030Tg2;
import X.C757250TgO;
import X.C757320TgV;
import X.C760580Tll;
import X.C763050Tpk;
import X.C768640Tyl;
import X.C768750Tyw;
import X.InterfaceC741680SwN;
import X.InterfaceC768240Ty7;
import X.InterfaceC768280TyB;
import X.InterfaceC770570U4m;
import X.InterfaceC771440U7v;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.onekey.ErrorCode;
import cn.everphoto.onekey.ErrorState;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.port.in.imagetemplate.ImageTemplateRecommendData;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteEditUseTemplate;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.IPermissionAction;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishConflictAnchorSetting;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishImShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz.CreationXBizPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DouPlusSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.model.GenericEffectPanelRecommendEvent;
import com.ss.android.ugc.aweme.sticker.slideslip.model.ImageTemplateRecommendEvent;
import com.ss.android.ugc.aweme.sticker.slideslip.model.ImageTemplateRecommendMobConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.NoteTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.TemplateAutoApplyComponent$followPixTemplate$1$1;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniEraseConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniLivePhotoConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniQuickSaveConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniShareMsgConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniSmartBeautyConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.guide.IMShareMsgGuideManger;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.UploadLoadingActivity;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.utils.MomentMobHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.canvas.EditPhotoCanvasScene;
import com.ss.android.ugc.gamora.editor.cutsame.scene.CutSameRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.NoteConfig;
import com.ss.ugc.aweme.creation.PicTemplateType;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS46S0210000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public class AObjectS156S0100000_18 implements Observer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onChanged$11(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((Function1) aObjectS156S0100000_18.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$13(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((Function1) aObjectS156S0100000_18.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$7(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((Function1) aObjectS156S0100000_18.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$8(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((Function1) aObjectS156S0100000_18.l0).invoke(obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws UnsupportedBranchException {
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
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
        }
    }

    public static final void onChanged$25(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniEraseConfig) aObjectS156S0100000_18.l0).LJJJJL();
    }

    public static final void onChanged$28(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniEraseConfig) aObjectS156S0100000_18.l0).LJJJJL();
    }

    public static final void onChanged$39(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJJJJZ();
    }

    public static final void onChanged$41(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0).LJJJJLL();
    }

    public static final void onChanged$44(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0).LJJJJLL();
    }

    public static final void onChanged$46(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0).LJJJJLL();
    }

    public AObjectS156S0100000_18(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void onChanged$15(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniNoteThumbnailComponent) aObjectS156S0100000_18.l0).setState(AFLambdaS375S0000000_18.get$arr$(276));
    }

    public static final void onChanged$52(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        UnifyEditorCropPanelComponent unifyEditorCropPanelComponent = (UnifyEditorCropPanelComponent) aObjectS156S0100000_18.l0;
        unifyEditorCropPanelComponent.setState(new ALambdaS902S0100000_18(unifyEditorCropPanelComponent, 837));
    }

    public static final void onChanged$53(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        UnifyEditorCropPanelComponent unifyEditorCropPanelComponent = (UnifyEditorCropPanelComponent) aObjectS156S0100000_18.l0;
        unifyEditorCropPanelComponent.setState(new ALambdaS902S0100000_18(unifyEditorCropPanelComponent, 843));
    }

    public static final void onChanged$65(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        final SurfaceView surfaceView = (SurfaceView) obj;
        final EditPhotoCanvasScene editPhotoCanvasScene = (EditPhotoCanvasScene) aObjectS156S0100000_18.l0;
        TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0Tpi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final VESize vESizeLJJJJLL;
                CanvasFilterParam clipTransform;
                Float fValueOf;
                float fFloatValue;
                float fFloatValue2;
                CanvasExtra extra;
                CanvasExtra extra2;
                String customLayout;
                CanvasExtra extra3;
                CanvasExtra extra4;
                VEVideoEditor vEVideoEditorSA = editPhotoCanvasScene.LLJJIJIIJIL().sA();
                if (vEVideoEditorSA != null && (vESizeLJJJJLL = vEVideoEditorSA.LJJ().LJJJJLL(surfaceView.getWidth(), surfaceView.getHeight())) != null) {
                    CanvasVideoData canvasVideoData = editPhotoCanvasScene.LLJJIJIL().canvasVideoData;
                    int canvasNewStyleCurrentIndex = 0;
                    Float fValueOf2 = null;
                    if (canvasVideoData != null) {
                        clipTransform = canvasVideoData.getClipTransform(0);
                        if (clipTransform != null) {
                            EditPhotoCanvasScene editPhotoCanvasScene2 = editPhotoCanvasScene;
                            if (!TextUtils.isEmpty(clipTransform.getAnimJsonParam())) {
                                String animJsonParam = clipTransform.getAnimJsonParam();
                                Intrinsics.checkNotNull(animJsonParam);
                                CanvasVideoData canvasVideoData2 = editPhotoCanvasScene2.LLJJIJIL().canvasVideoData;
                                if (canvasVideoData2 != null && (extra4 = canvasVideoData2.getExtra()) != null) {
                                    canvasNewStyleCurrentIndex = extra4.getCanvasNewStyleCurrentIndex();
                                }
                                CanvasVideoData canvasVideoData3 = editPhotoCanvasScene2.LLJJIJIL().canvasVideoData;
                                if (canvasVideoData3 != null && (extra3 = canvasVideoData3.getExtra()) != null) {
                                    customLayout = extra3.getCustomLayout();
                                } else {
                                    customLayout = null;
                                }
                                clipTransform.setAnimJsonParam(C406630FqE.LIZ(canvasNewStyleCurrentIndex, animJsonParam, customLayout));
                            }
                        }
                    } else {
                        clipTransform = null;
                    }
                    EditPhotoCanvasScene editPhotoCanvasScene3 = editPhotoCanvasScene;
                    editPhotoCanvasScene3.n = editPhotoCanvasScene3.k.LIZIZ(vESizeLJJJJLL, clipTransform);
                    editPhotoCanvasScene.LLJJJIL();
                    final EditPhotoCanvasScene editPhotoCanvasScene4 = editPhotoCanvasScene;
                    C763050Tpk c763050Tpk = editPhotoCanvasScene4.l;
                    if (c763050Tpk != null) {
                        c763050Tpk.g = vESizeLJJJJLL;
                    }
                    SurfaceView surfaceView2 = surfaceView;
                    Intrinsics.checkNotNull(surfaceView2);
                    InterfaceC739630St4 interfaceC739630St4 = (InterfaceC739630St4) editPhotoCanvasScene4.h.getValue(editPhotoCanvasScene4, EditPhotoCanvasScene.q[3]);
                    if (interfaceC739630St4 != null) {
                        interfaceC739630St4.I0(editPhotoCanvasScene4.k.LJFF);
                        interfaceC739630St4.J0(new InterfaceC727550SZa() { // from class: X.0Tph
                            @Override // X.InterfaceC727550SZa
                            public final boolean isDraft() {
                                return editPhotoCanvasScene4.LLJJIJIL().fromDraft();
                            }

                            @Override // X.InterfaceC727550SZa
                            public final String LIZ() {
                                return C2268221DjV.LIZ().LJJIJL().LIZIZ(editPhotoCanvasScene4.LLJJIJIL().getEditContextModel().getCreationId(), DraftResourceType.STICKER);
                            }

                            @Override // X.InterfaceC727550SZa
                            public final Pair<Float, Float> LIZIZ() {
                                VESize vESize = vESizeLJJJJLL;
                                return new Pair<>(Float.valueOf(vESize.width), Float.valueOf(vESize.height));
                            }

                            @Override // X.InterfaceC727550SZa
                            public final C0S1H getEditor() {
                                VEVideoEditor vEVideoEditorSA2 = editPhotoCanvasScene4.LLJJIJIIJIL().sA();
                                Intrinsics.checkNotNull(vEVideoEditorSA2);
                                return vEVideoEditorSA2.LJJ();
                            }
                        });
                        interfaceC739630St4.setup();
                        CanvasVideoData canvasVideoData4 = editPhotoCanvasScene4.LLJJIJIL().canvasVideoData;
                        if (canvasVideoData4 != null && (extra2 = canvasVideoData4.getExtra()) != null) {
                            fValueOf = Float.valueOf(extra2.getWidth());
                        } else {
                            fValueOf = null;
                        }
                        CanvasVideoData canvasVideoData5 = editPhotoCanvasScene4.LLJJIJIL().canvasVideoData;
                        if (canvasVideoData5 != null && (extra = canvasVideoData5.getExtra()) != null) {
                            fValueOf2 = Float.valueOf(extra.getHeight());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getCanvasInitSize canvasVideoData(");
                        sb.append(fValueOf);
                        sb.append(' ');
                        sb.append(fValueOf2);
                        sb.append("), veSize=");
                        sb.append(vESizeLJJJJLL);
                        String msg = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (fValueOf != null) {
                            fFloatValue = fValueOf.floatValue();
                        } else {
                            fFloatValue = vESizeLJJJJLL.width;
                        }
                        Float fValueOf3 = Float.valueOf(fFloatValue);
                        if (fValueOf2 != null) {
                            fFloatValue2 = fValueOf2.floatValue();
                        } else {
                            fFloatValue2 = vESizeLJJJJLL.height;
                        }
                        editPhotoCanvasScene4.k.LJI(new Pair<>(fValueOf3, Float.valueOf(fFloatValue2)));
                        C763050Tpk c763050Tpk2 = editPhotoCanvasScene4.l;
                        if (c763050Tpk2 != null) {
                            c763050Tpk2.h = surfaceView2.getTop();
                        }
                    }
                }
            }
        });
    }

    public AObjectS156S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        CommonItemView commonItemView = (CommonItemView) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        commonItemView.setChecked(bool.booleanValue());
    }

    public static final void onChanged$1(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        View view = ((BasePublishSettingItem) aObjectS156S0100000_18.l0).LJIIIZ;
        if (view != null) {
            if (bool.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$16(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C429210GlY c429210GlY = (C429210GlY) obj;
        if (c429210GlY.LIZIZ) {
            InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = (InfiniNoteThumbnailComponent) aObjectS156S0100000_18.l0;
            InterfaceC741680SwN interfaceC741680SwN = c429210GlY.LIZ;
            infiniNoteThumbnailComponent.getClass();
            infiniNoteThumbnailComponent.setState(new ALambdaS902S0100000_18(interfaceC741680SwN, 781));
        }
    }

    public static final void onChanged$17(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniNoteThumbnailComponent) aObjectS156S0100000_18.l0).setState(new ALambdaS902S0100000_18((C0SPM) obj, 774));
    }

    public static final void onChanged$19(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C429210GlY c429210GlY = (C429210GlY) obj;
        if (c429210GlY.LIZIZ) {
            InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) aObjectS156S0100000_18.l0;
            InterfaceC741680SwN interfaceC741680SwN = c429210GlY.LIZ;
            infiniThumbsComponent.getClass();
            infiniThumbsComponent.setState(new ALambdaS902S0100000_18(interfaceC741680SwN, 790));
        }
    }

    public static final void onChanged$20(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniThumbsComponent) aObjectS156S0100000_18.l0).setState(new ALambdaS902S0100000_18((C0SPM) obj, 782));
    }

    public static final void onChanged$21(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C429210GlY c429210GlY = (C429210GlY) obj;
        if (!StudioCreateCameraSpecificationsRecord.LIZ()) {
            ((InfiniLivePhotoConfig) aObjectS156S0100000_18.l0).LJJJJIZL(c429210GlY.LIZ);
        }
    }

    public static final void onChanged$22(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Integer num = (Integer) obj;
        C04DD c04dd = ((InfiniShareMsgConfig) aObjectS156S0100000_18.l0).A;
        Intrinsics.checkNotNull(num);
        c04dd.LIZIZ = num.intValue();
        c04dd.invalidateSelf();
    }

    public static final void onChanged$23(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        if (!((InfiniShareMsgConfig) aObjectS156S0100000_18.l0).LJJJJI()) {
            InfiniShareMsgConfig infiniShareMsgConfig = (InfiniShareMsgConfig) aObjectS156S0100000_18.l0;
            if (infiniShareMsgConfig.x) {
                C425570Gfg c425570Gfg = IMShareMsgGuideManger.LIZJ;
                if (c425570Gfg != null) {
                    c425570Gfg.LIZIZ();
                }
                infiniShareMsgConfig.x = false;
            }
        }
    }

    public static final void onChanged$24(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniQuickSaveConfig) aObjectS156S0100000_18.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$26(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniEraseConfig) aObjectS156S0100000_18.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$27(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Integer num = (Integer) obj;
        C04DD c04dd = ((InfiniQuickSaveConfig) aObjectS156S0100000_18.l0).B;
        Intrinsics.checkNotNull(num);
        c04dd.LIZIZ = num.intValue();
        c04dd.invalidateSelf();
    }

    public static final void onChanged$29(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        InfiniQuickSaveConfig infiniQuickSaveConfig = (InfiniQuickSaveConfig) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        infiniQuickSaveConfig.q = bool.booleanValue();
        ((InfiniQuickSaveConfig) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$30(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        InfiniEraseConfig infiniEraseConfig = (InfiniEraseConfig) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        infiniEraseConfig.w = bool.booleanValue();
        ((InfiniEraseConfig) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$31(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            InfiniEraseConfig infiniEraseConfig = (InfiniEraseConfig) aObjectS156S0100000_18.l0;
            infiniEraseConfig.x = true;
            infiniEraseConfig.LJJJJJ();
        }
    }

    public static final void onChanged$32(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((C768640Tyl) aObjectS156S0100000_18.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$33(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        C768640Tyl c768640Tyl = (C768640Tyl) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        c768640Tyl.r = bool.booleanValue();
        ((C768640Tyl) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$34(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        if (!Intrinsics.areEqual(((Pair) obj).getFirst(), C1373420ljd.LIZ)) {
            ((C0UCB) aObjectS156S0100000_18.l0).LJJJJI();
        }
    }

    public static final void onChanged$35(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((C0UCB) aObjectS156S0100000_18.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$36(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        C0UCB c0ucb = (C0UCB) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        c0ucb.u = bool.booleanValue();
        ((C0UCB) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$37(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((C0U2H) aObjectS156S0100000_18.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$38(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0UCB c0ucb = (C0UCB) aObjectS156S0100000_18.l0;
            c0ucb.v = true;
            c0ucb.LJJJJI();
        }
    }

    public static final void onChanged$40(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        C0U2H c0u2h = (C0U2H) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        c0u2h.o = bool.booleanValue();
        ((C0U2H) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$48(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        InfiniSmartBeautyConfig infiniSmartBeautyConfig = (InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        infiniSmartBeautyConfig.f13569t = bool.booleanValue();
        ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$49(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Integer num = (Integer) obj;
        InfiniAIEnhanceConfig infiniAIEnhanceConfig = (InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(num);
        infiniAIEnhanceConfig.LIZJ(num.intValue(), true);
    }

    public static final void onChanged$5(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        CreationReviewerExtKt.LJLIL(((InfiniCutSameComponent) aObjectS156S0100000_18.l0).getCreationData()).put("mv_request_id", obj);
    }

    public static final void onChanged$50(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        C768750Tyw c768750Tyw = (C768750Tyw) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        c768750Tyw.o = bool.booleanValue();
        ((C768750Tyw) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$51(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Boolean bool = (Boolean) obj;
        InfiniAIEnhanceConfig infiniAIEnhanceConfig = (InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(bool);
        infiniAIEnhanceConfig.y = bool.booleanValue();
        ((InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0).LJIILLIIL(true);
    }

    public static final void onChanged$60(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C1G59.LJIILJJIL(C757250TgO.LIZIZ, "UploadLoading_TAG", "templateSourceReadyObserve templateSourceReady:true");
        UploadLoadingActivity uploadLoadingActivity = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
        uploadLoadingActivity.y = true;
        uploadLoadingActivity.F4();
    }

    public static final void onChanged$61(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C1G59.LJIILJJIL(C757250TgO.LIZIZ, "UploadLoading_TAG", "templateDownloadResultObserve templateDownloadReady:true");
        UploadLoadingActivity uploadLoadingActivity = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
        uploadLoadingActivity.x = true;
        uploadLoadingActivity.F4();
    }

    public static final void onChanged$66(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Map<String, String> smartVideoExtra = ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJJ().getSmartVideoExtra();
        Intrinsics.checkNotNullExpressionValue(smartVideoExtra, "getSmartVideoExtra(...)");
        smartVideoExtra.put("mv_request_id", obj);
    }

    public static final void onChanged$43(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Integer num = (Integer) obj;
        InfiniAiEnhanceData aiEnhanceData = ((InfiniAIEnhanceConfig) aObjectS156S0100000_18.l0).LJJJJJL().r5().getData().getAiEnhanceData();
        Intrinsics.checkNotNull(num);
        aiEnhanceData.setStatus(num.intValue());
    }

    public static final void onChanged$47(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        boolean z;
        List list = (List) obj;
        if (list != null && list.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = ((C768750Tyw) aObjectS156S0100000_18.l0).v;
        if (bool == null || !Intrinsics.areEqual(bool, Boolean.valueOf(z))) {
            ((C768750Tyw) aObjectS156S0100000_18.l0).LJIILLIIL(true);
            ((C768750Tyw) aObjectS156S0100000_18.l0).v = Boolean.valueOf(z);
        }
    }

    public static final void onChanged$55(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        int size;
        List list = (List) obj;
        C757250TgO c757250TgO = C757250TgO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommendTemplateListObserve templateList.size:");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        C1G59.LJIILJJIL(c757250TgO, "UploadLoading_TAG", StringBuilderCache.release(sb));
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).M4(0, "");
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).k.clear();
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).k.addAll(list);
    }

    public static final void onChanged$56(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        long templateId;
        MergedTemplateItem mergedTemplateItem;
        EpTemplate epTemplate = (EpTemplate) obj;
        C757250TgO c757250TgO = C757250TgO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectedTemplateObserve templateId:");
        if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null) {
            templateId = mergedTemplateItem.getTemplateId();
        } else {
            templateId = 0;
        }
        sb.append(templateId);
        C1G59.LJIILJJIL(c757250TgO, "UploadLoading_TAG", StringBuilderCache.release(sb));
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).n = epTemplate;
    }

    public static final void onChanged$59(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        int size;
        ArrayList<MediaItem> arrayList = (ArrayList) obj;
        C757250TgO c757250TgO = C757250TgO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compressReadyObserve mediaItemList.size:");
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        sb.append(size);
        C1G59.LJIILJJIL(c757250TgO, "UploadLoading_TAG", StringBuilderCache.release(sb));
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).H4(0, "");
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).s = arrayList;
    }

    public static final void onChanged$63(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C731600Sg7 c731600Sg7 = (C731600Sg7) obj;
        EditPhotoCanvasScene editPhotoCanvasScene = (EditPhotoCanvasScene) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(c731600Sg7);
        editPhotoCanvasScene.LLJJJ(c731600Sg7);
        if (c731600Sg7.LIZ) {
            EditPhotoCanvasScene editPhotoCanvasScene2 = (EditPhotoCanvasScene) aObjectS156S0100000_18.l0;
            editPhotoCanvasScene2.getClass();
            CreativeMonitorExperiment.LJII("click_with_title", new ALambdaS902S0100000_18(editPhotoCanvasScene2, 945));
        }
    }

    public static final void onChanged$18(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        ((InfiniThumbsComponent) aObjectS156S0100000_18.l0).D0().Ne();
        if (QuickSwitchEditMultiMaterial.LIZ() && !((InfiniThumbsComponent) aObjectS156S0100000_18.l0).getCreationData().getEditContextModel().getCloseThumbnailByUser() && ((InfiniThumbsComponent) aObjectS156S0100000_18.l0).B0().Ph().LIZLLL() == InfiniWindowsPreviewApi.PackFrom.BACK_FROM_PUBLISH) {
            ((InfiniThumbsComponent) aObjectS156S0100000_18.l0).mZ("pack_list_change", false, true);
        }
    }

    public static final void onChanged$2(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) throws UnsupportedBranchException {
        PublishData publishDataS0 = ((CreationXBizPublishComponent) aObjectS156S0100000_18.l0).s0();
        if (!(publishDataS0 instanceof EditModelPublishData)) {
            if (publishDataS0 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataS0).getCreationData();
                if (obj == null) {
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(creationData, ReportExperiment.MASK_REPORT));
                    return;
                } else {
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(creationData, 241));
                    return;
                }
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishDataS0).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static final void onChanged$3(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        if (anchorTransData != null) {
            int businessType = anchorTransData.getBusinessType();
            DouPlusSettingItem douPlusSettingItem = (DouPlusSettingItem) aObjectS156S0100000_18.l0;
            String strLJJIJIIJI = douPlusSettingItem.LJJIJIIJI();
            if ((strLJJIJIIJI == null || strLJJIJIIJI.length() == 0) && ArraysKt___ArraysKt.contains((int[]) DouPlusPublishConflictAnchorSetting.LIZIZ.getValue(), businessType)) {
                BasePublishButtonSettingItem.LJJIIJ(douPlusSettingItem, new C0TEZ(new C747570TEa(R.string.__res_0x7f110f97), null, 6), null, false, 11);
                DuxImageView duxImageView = douPlusSettingItem.LJIILLIIL;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                    return;
                }
                return;
            }
            DuxImageView duxImageView2 = douPlusSettingItem.LJIILLIIL;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
            }
            BasePublishButtonSettingItem.LJJIIJ(douPlusSettingItem, null, null, true, 11);
            return;
        }
        DouPlusSettingItem douPlusSettingItem2 = (DouPlusSettingItem) aObjectS156S0100000_18.l0;
        DuxImageView duxImageView3 = douPlusSettingItem2.LJIILLIIL;
        if (duxImageView3 != null) {
            duxImageView3.setVisibility(0);
        }
        BasePublishButtonSettingItem.LJJIIJ(douPlusSettingItem2, null, null, true, 11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$42(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Integer num;
        InterfaceC768280TyB interfaceC768280TyBLJJJJL;
        InterfaceC768240Ty7 interfaceC768240Ty7LJJJJJ;
        Boolean bool = (Boolean) obj;
        Integer num2 = (Integer) ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).b.getValue();
        if (((num2 == null || num2.intValue() != 2) && ((num = (Integer) ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).b.getValue()) == null || num.intValue() != 3)) || (((interfaceC768280TyBLJJJJL = ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJJJJL()) != null && interfaceC768280TyBLJJJJL.Lh0()) || (interfaceC768240Ty7LJJJJJ = ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJJJJJ()) == null || !interfaceC768240Ty7LJJJJJ.Zv())) {
            ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LIZJ(!bool.booleanValue() ? 1 : 0, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$45(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Integer num;
        InterfaceC768280TyB interfaceC768280TyBLJJJJL;
        InterfaceC768240Ty7 interfaceC768240Ty7LJJJJJ;
        Integer num2 = (Integer) obj;
        Integer num3 = (Integer) ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).b.getValue();
        boolean z = true;
        if (((num3 == null || num3.intValue() != 2) && ((num = (Integer) ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).b.getValue()) == null || num.intValue() != 3)) || (((interfaceC768280TyBLJJJJL = ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJJJJL()) != null && interfaceC768280TyBLJJJJL.Lh0()) || (interfaceC768240Ty7LJJJJJ = ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJJJJJ()) == null || !interfaceC768240Ty7LJJJJJ.Zv())) {
            Integer num4 = (Integer) ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).b.getValue();
            if (num4 != null && num4.intValue() == 0) {
                return;
            }
            if (num2 == null || num2.intValue() != 2) {
                z = false;
            }
            ((InfiniSmartBeautyConfig) aObjectS156S0100000_18.l0).LJJJJ(z, false);
        }
    }

    public static final void onChanged$57(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        int size;
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair = (Pair) obj;
        C757250TgO c757250TgO = C757250TgO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("templateDownloadPreResultObserve mediaItemList.size:");
        int size2 = 0;
        if (pair != null && (arrayList2 = (ArrayList) pair.getFirst()) != null) {
            size = arrayList2.size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append(", textItemList.size:");
        if (pair != null && (arrayList = (ArrayList) pair.getSecond()) != null) {
            size2 = arrayList.size();
        }
        sb.append(size2);
        C1G59.LJIILJJIL(c757250TgO, "UploadLoading_TAG", StringBuilderCache.release(sb));
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).s = (ArrayList) pair.getFirst();
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).f13616t = (ArrayList) pair.getSecond();
    }

    public static final void onChanged$58(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Triple triple = (Triple) obj;
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).u = (String) triple.getFirst();
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).v = ((Number) triple.getSecond()).intValue();
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).w = ((Number) triple.getThird()).intValue();
        C757250TgO c757250TgO = C757250TgO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("templateSizeObserve templateAspectRatio:");
        sb.append(((UploadLoadingActivity) aObjectS156S0100000_18.l0).u);
        sb.append(", templateWidth:");
        sb.append(((UploadLoadingActivity) aObjectS156S0100000_18.l0).v);
        sb.append(", templateHeight:");
        sb.append(((UploadLoadingActivity) aObjectS156S0100000_18.l0).w);
        C1G59.LJIILJJIL(c757250TgO, "UploadLoading_TAG", StringBuilderCache.release(sb));
    }

    public static final void onChanged$62(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        String str;
        String str2 = (String) obj;
        UploadLoadingActivity uploadLoadingActivity = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
        Intrinsics.checkNotNull(str2);
        uploadLoadingActivity.B = str2;
        UploadLoadingActivity uploadLoadingActivity2 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
        uploadLoadingActivity2.getClass();
        ShortVideoContext shortVideoContext = uploadLoadingActivity2.o;
        String shootWay = null;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            }
        } else {
            str = null;
        }
        MomentMobHelper.LJ(str, uploadLoadingActivity2.E.getFirst().intValue(), uploadLoadingActivity2.E.getSecond().intValue(), shootWay, uploadLoadingActivity2.B, uploadLoadingActivity2.D);
    }

    public static final void onChanged$64(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        if (((Boolean) ((Triple) obj).getFirst()).booleanValue() && !((EditPhotoCanvasScene) aObjectS156S0100000_18.l0).LLJJIJIL().disableCanvasGesture()) {
            C763050Tpk c763050Tpk = ((EditPhotoCanvasScene) aObjectS156S0100000_18.l0).l;
            if (c763050Tpk != null) {
                c763050Tpk.d = true;
                return;
            }
            return;
        }
        C763050Tpk c763050Tpk2 = ((EditPhotoCanvasScene) aObjectS156S0100000_18.l0).l;
        if (c763050Tpk2 == null || c763050Tpk2.i) {
            return;
        }
        c763050Tpk2.d = false;
        c763050Tpk2.i = false;
        c763050Tpk2.f.clear();
        c763050Tpk2.n = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void onChanged$10(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        List<CKGenericTemplateModel> template_list;
        boolean z;
        DataInfos default_data;
        List<CKGenericTemplateModel> template_list2;
        DataInfos default_data2;
        Pair pair = (Pair) obj;
        final TemplateRequestModel templateRequestModel = (TemplateRequestModel) pair.getFirst();
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) pair.getSecond();
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) liveDataWrapper.LIZ;
        if (genericTemplatePanelData != null && (default_data2 = genericTemplatePanelData.getDefault_data()) != null) {
            template_list = default_data2.getTemplate_list();
        } else {
            template_list = null;
        }
        final boolean z2 = true;
        final int size = 0;
        size = 0;
        size = 0;
        if (template_list != null && !template_list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && liveDataWrapper.LIZIZ == LiveDataWrapper.STATUS.SUCCESS) {
            InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aObjectS156S0100000_18.l0;
            GenericTemplatePanelData genericTemplatePanelData2 = (GenericTemplatePanelData) liveDataWrapper.LIZ;
            if (genericTemplatePanelData2 != null && (default_data = genericTemplatePanelData2.getDefault_data()) != null && (template_list2 = default_data.getTemplate_list()) != null) {
                size = template_list2.size();
            }
            GenericTemplatePanelData genericTemplatePanelData3 = (GenericTemplatePanelData) liveDataWrapper.LIZ;
            CreativeMonitorExperiment.LJII("tools_edit_generic_template_fetch_list_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$genericPixelImageTemplateRequestPerfMobGenObserver$mobGenericFetcherPerf$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("total_duration", System.currentTimeMillis() - templateRequestModel.getStartFetchTime());
                    creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "pixel_image_template");
                    creativeMobEvent.appendParam("is_default", Boolean.TRUE);
                    creativeMobEvent.appendParam("success", z2 ? 1 : 0);
                    creativeMobEvent.appendParam("count", size);
                    return Unit.INSTANCE;
                }
            });
            CreativeMonitorExperiment.LJII("edit_slide_slip_receive_generic_templates", new ALambdaS46S0210000_18(true, infiniSlideSlipBottomStickerComponent, genericTemplatePanelData3, 5));
            C694510R5y<Boolean> c694510R5y = ((InfiniSlideSlipBottomStickerComponent) aObjectS156S0100000_18.l0).f13304Y;
            if (c694510R5y != null) {
                c694510R5y.LJFF(Boolean.TRUE);
                return;
            }
            return;
        }
        if (liveDataWrapper.LIZIZ != LiveDataWrapper.STATUS.ERROR) {
            return;
        }
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = (InfiniSlideSlipBottomStickerComponent) aObjectS156S0100000_18.l0;
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_fetch_list_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$genericPixelImageTemplateRequestPerfMobGenObserver$mobGenericFetcherPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("total_duration", System.currentTimeMillis() - templateRequestModel.getStartFetchTime());
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "pixel_image_template");
                creativeMobEvent.appendParam("is_default", Boolean.TRUE);
                creativeMobEvent.appendParam("success", size ? 1 : 0);
                creativeMobEvent.appendParam("count", size);
                return Unit.INSTANCE;
            }
        });
        CreativeMonitorExperiment.LJII("edit_slide_slip_receive_generic_templates", new ALambdaS46S0210000_18(false, infiniSlideSlipBottomStickerComponent2, (GenericTemplatePanelData) null, 5));
        C694510R5y<Boolean> c694510R5y2 = ((InfiniSlideSlipBottomStickerComponent) aObjectS156S0100000_18.l0).f13304Y;
        if (c694510R5y2 == null) {
            return;
        }
        c694510R5y2.LJFF(Boolean.FALSE);
    }

    public static final void onChanged$4(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        final C0TH7 c0th7 = (C0TH7) aObjectS156S0100000_18.l0;
        Pair pair = (Pair) obj;
        c0th7.getClass();
        final PermissionWrapper permissionWrapper = (PermissionWrapper) pair.getFirst();
        if (permissionWrapper != null) {
            final int permission = permissionWrapper.getPermission();
            if (c0th7.u2.getUpdateAnchor().getValue() != null) {
                c0th7.u2.setIPermissionAction(new IPermissionAction() { // from class: X.0TAd
                    @Override // com.ss.android.ugc.aweme.services.publish.IPermissionAction
                    public final void confirm() {
                        if (permission == 1) {
                            c0th7.u2.getUpdateAnchor().setValue(null);
                        }
                        c0th7.n.LJ(permission, permissionWrapper, 0);
                    }

                    @Override // com.ss.android.ugc.aweme.services.publish.IPermissionAction
                    public final void cancel() {
                        C0TH7 c0th72 = c0th7;
                        c0th72.f2283m.setValue(new Pair<>(new PermissionWrapper(c0th72.n.LIZ(), permissionWrapper.getExcludeUserList(), c0th7.n.LIZJ.getAllowRecommend(), permissionWrapper.getPartSeeUserList()), new C1FTD(AwemePermissionModifierTag.OLD_VIDEO_EC_PERMISSION_CANCEL, C0TDB.LJIILIIL(c0th7.F).LIZ, null)));
                    }
                });
                if (c0th7.u2.getShowPermissionAction() != null && !c0th7.u2.getShowPermissionAction().invoke(Integer.valueOf(permission)).booleanValue()) {
                    c0th7.n.LJ(permission, permissionWrapper, 0);
                }
            } else {
                c0th7.n.LJ(permission, permissionWrapper, permissionWrapper.getAllowRecommend());
            }
            PublishImShareSettingItem publishImShareSettingItem = c0th7.k;
            if (publishImShareSettingItem != null) {
                publishImShareSettingItem.LIZIZ(permission, permissionWrapper.getExcludeUserList());
            }
            c0th7.u2.getPermissionChanged().setValue(Integer.valueOf(permission));
            C747830TFa.LIZ(permissionWrapper.getPermission());
            c0th7.F.getEditPermissionModel().update(permissionWrapper, (C1FTD) pair.getSecond());
            if (permission == 1) {
                DuxPopupNotice duxPopupNotice = c0th7.Q;
                if (duxPopupNotice != null && duxPopupNotice.isShowing()) {
                    PublishCheck.LJFF(1);
                    c0th7.Q.hide();
                }
            } else {
                c0th7.f2280O.postDelayed(new ARunnableS354S0100000_18(c0th7, 4), 200L);
            }
            c0th7.kW();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1F9a] */
    public static final void onChanged$9(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        C2306271F9a c2306271F9a;
        LiveData liveDataLJIIIIZZ;
        ImageTemplateRecommendData imageTemplateRecommendData = (ImageTemplateRecommendData) obj;
        final String result = imageTemplateRecommendData.getResult();
        SlideSlipStickerSourceManager slideSlipStickerSourceManagerP1 = ((InfiniSlideSlipBottomStickerComponent) aObjectS156S0100000_18.l0).p1();
        boolean success = imageTemplateRecommendData.getSuccess();
        final SlideSlipStickerSourceManager slideSlipStickerSourceManagerP12 = ((InfiniSlideSlipBottomStickerComponent) aObjectS156S0100000_18.l0).p1();
        final Long startTime = imageTemplateRecommendData.getStartTime();
        final Pair<Boolean, Integer> pairInvoke = slideSlipStickerSourceManagerP12.LIZJ.LJJLJLI.invoke();
        String str = null;
        boolean z = false;
        if (!pairInvoke.getFirst().booleanValue()) {
            c2306271F9a = null;
        } else {
            C2306271F9a c2306271F9a2 = slideSlipStickerSourceManagerP12.LJJLIIJ;
            if (c2306271F9a2 != null) {
                Intrinsics.checkNotNull(c2306271F9a2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
                c2306271F9a = c2306271F9a2;
            } else {
                ?? r2 = new Observer() { // from class: X.1F9a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        List<Effect> effects;
                        boolean z2;
                        long jCurrentTimeMillis;
                        String effectId;
                        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj2;
                        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
                        boolean z3 = true;
                        if (status == LiveDataWrapper.STATUS.SUCCESS) {
                            C707190Rhq.LIZ("imageTemplateRecommend, fetch recommend effect result success");
                            CategoryEffectModel categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ;
                            if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null && !effects.isEmpty()) {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                BaseStickerSourceManager baseStickerSourceManager = slideSlipStickerSourceManagerP12;
                                Pair<Boolean, Integer> pair = pairInvoke;
                                int iLJIIL = baseStickerSourceManager.LJIIL();
                                ArrayList arrayList = new ArrayList();
                                for (T t2 : effects) {
                                    Effect effect = (Effect) t2;
                                    if (!baseStickerSourceManager.LJIIJ(effect) && !baseStickerSourceManager.LJIIZILJ(effect) && !baseStickerSourceManager.LJIJ(effect) && !baseStickerSourceManager.LJIJI(effect)) {
                                        arrayList.add(t2);
                                    }
                                    if (arrayList.size() >= iLJIIL) {
                                        break;
                                    }
                                }
                                ((ArrayList) baseStickerSourceManager.LJJIJIL).clear();
                                List<SlipEffect.SlipHotEffect> list = baseStickerSourceManager.LJJIJIL;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(new SlipEffect.SlipHotEffect((Effect) it.next(), baseStickerSourceManager.LIZJ.LJJI.invoke().getSecond()));
                                }
                                ((ArrayList) list).addAll(arrayList2);
                                List<SlipEffect.SlipHotEffect> list2 = baseStickerSourceManager.LJJIJIL;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                Iterator it2 = ((ArrayList) list2).iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(((SlipEffect.SlipHotEffect) it2.next()).LIZ.getEffectId());
                                }
                                linkedHashSet.addAll(arrayList3);
                                if (((ArrayList) baseStickerSourceManager.LJJIJIL).size() < pair.getSecond().intValue()) {
                                    List<SlipEffect.SlipHotEffect> list3 = baseStickerSourceManager.LJJIJIIJI;
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                    Iterator it3 = ((ArrayList) list3).iterator();
                                    while (it3.hasNext()) {
                                        arrayList4.add(SlipEffect.SlipHotEffect.LIZ((SlipEffect.SlipHotEffect) it3.next()));
                                    }
                                    List<SlipEffect.SlipHotEffect> listPlus = baseStickerSourceManager.LJJIJIL;
                                    if (!arrayList4.isEmpty()) {
                                        ArrayList arrayList5 = new ArrayList();
                                        Iterator it4 = arrayList4.iterator();
                                        while (it4.hasNext()) {
                                            Object next = it4.next();
                                            Effect effect2 = ((SlipEffect.SlipHotEffect) next).LIZ;
                                            if (effect2 != null) {
                                                effectId = effect2.getEffectId();
                                            } else {
                                                effectId = null;
                                            }
                                            if (!(listPlus instanceof Collection) || !((ArrayList) listPlus).isEmpty()) {
                                                Iterator it5 = ((ArrayList) listPlus).iterator();
                                                while (it5.hasNext()) {
                                                    if (TextUtils.equals(((SlipEffect.SlipHotEffect) it5.next()).LIZ.getEffectId(), effectId)) {
                                                        break;
                                                    }
                                                }
                                            }
                                            arrayList5.add(next);
                                        }
                                        listPlus = CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList5);
                                    }
                                    ((ArrayList) baseStickerSourceManager.LJJIJIL).clear();
                                    ((ArrayList) baseStickerSourceManager.LJJIJIL).addAll(listPlus);
                                }
                                ((ArrayList) baseStickerSourceManager.LJJIJIIJI).clear();
                                ((ArrayList) baseStickerSourceManager.LJJIJIIJI).addAll(baseStickerSourceManager.LJJIJIL);
                                C707190Rhq.LIZ("recommend result received before panel opened, hotEffects = imageTemplateRecommendEffects");
                                boolean z4 = !((ArrayList) slideSlipStickerSourceManagerP12.LJJIJIIJI).isEmpty();
                                boolean z5 = !((ArrayList) slideSlipStickerSourceManagerP12.LJJIJIL).isEmpty();
                                boolean zLIZLLL = slideSlipStickerSourceManagerP12.LIZLLL();
                                boolean zLIZ = slideSlipStickerSourceManagerP12.LIZ();
                                boolean zLIZIZ = slideSlipStickerSourceManagerP12.LIZIZ();
                                BaseStickerSourceManager baseStickerSourceManager2 = slideSlipStickerSourceManagerP12;
                                if (!baseStickerSourceManager2.LJJJJZI && !baseStickerSourceManager2.LJJJLL) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if ((!z4 && !z5) || !zLIZLLL || !zLIZ || !zLIZIZ || !z2) {
                                    z3 = false;
                                }
                                C707190Rhq.LIZ("imageTemplateRecommend, it's time to refresh image recommend effect, canRefresh? : " + z3 + ", because: hotIsNotEmpty:" + z4 + ", imageTemplateRecommendEffectIsNotEmpty:" + z5 + ", singleLeftValid: " + zLIZLLL + ", favoriteValid: " + zLIZ + ", recentValid: " + zLIZIZ + ", refreshLogicValid: " + z2);
                                if (z3) {
                                    C707190Rhq.LIZ("imageTemplateRecommend, fetch stickers success, ready to refresh, and then set needRefresh to false");
                                    BaseStickerSourceManager baseStickerSourceManager3 = slideSlipStickerSourceManagerP12;
                                    BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 55);
                                    slideSlipStickerSourceManagerP12.setNeedRefresh(false);
                                } else if (z4 && slideSlipStickerSourceManagerP12.LJJJJZI) {
                                    C707190Rhq.LIZ("imageTemplateRecommend, fetch stickers success, but canRefresh = false");
                                    BaseStickerSourceManager baseStickerSourceManager4 = slideSlipStickerSourceManagerP12;
                                    BaseStickerSourceManager.LJIL(baseStickerSourceManager4, false, false, false, baseStickerSourceManager4.LJJJJZ, false, 54);
                                    slideSlipStickerSourceManagerP12.setNeedRefresh(false);
                                }
                                long jCurrentTimeMillis2 = 0;
                                if (slideSlipStickerSourceManagerP12.LJJJJLL != 0) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - slideSlipStickerSourceManagerP12.LJJJJLL;
                                } else {
                                    jCurrentTimeMillis = 0;
                                }
                                if (startTime != null) {
                                    jCurrentTimeMillis2 = System.currentTimeMillis() - startTime.longValue();
                                }
                                C694510R5y<ImageTemplateRecommendEvent> showImageTemplateRecommendEvent = slideSlipStickerSourceManagerP12.getShowImageTemplateRecommendEvent();
                                String str2 = result;
                                List<SlipEffect.SlipHotEffect> list4 = slideSlipStickerSourceManagerP12.LJJIJIL;
                                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                Iterator it6 = ((ArrayList) list4).iterator();
                                while (it6.hasNext()) {
                                    arrayList6.add(((SlipEffect.SlipHotEffect) it6.next()).LIZ);
                                }
                                showImageTemplateRecommendEvent.LJI(new ImageTemplateRecommendEvent(true, str2, arrayList6, linkedHashSet, new ImageTemplateRecommendMobConfig(true, result, Integer.valueOf(linkedHashSet.size()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2), null, null, 96)));
                                return;
                            }
                            slideSlipStickerSourceManagerP12.getShowImageTemplateRecommendEvent().LJI(new ImageTemplateRecommendEvent(!((ArrayList) slideSlipStickerSourceManagerP12.LJJIJIIJI).isEmpty(), "bj_recommend", new ImageTemplateRecommendMobConfig(false, null, null, null, null, -10004, "fetch recommend effect success, but the list is empty", 30), 12));
                            return;
                        }
                        if (status == LiveDataWrapper.STATUS.ERROR) {
                            C694510R5y<ImageTemplateRecommendEvent> showImageTemplateRecommendEvent2 = slideSlipStickerSourceManagerP12.getShowImageTemplateRecommendEvent();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetch image recommend data error: error msg:");
                            sb.append(liveDataWrapper.LIZLLL.getMessage());
                            showImageTemplateRecommendEvent2.LJI(new ImageTemplateRecommendEvent(false, "bj_recommend", new ImageTemplateRecommendMobConfig(false, null, null, null, null, -10005, StringBuilderCache.release(sb), 30), 12));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("imageTemplateRecommend, fetch image recommend data error, error response: ");
                            sb2.append(liveDataWrapper.LIZ);
                            sb2.append(", error msg:");
                            sb2.append(liveDataWrapper.LIZLLL.getMessage());
                            C707190Rhq.LIZ(StringBuilderCache.release(sb2));
                            if (!((ArrayList) slideSlipStickerSourceManagerP12.LJJIJIIJI).isEmpty()) {
                                BaseStickerSourceManager baseStickerSourceManager5 = slideSlipStickerSourceManagerP12;
                                if (baseStickerSourceManager5.LJJJJZI) {
                                    BaseStickerSourceManager.LJIL(baseStickerSourceManager5, false, false, false, baseStickerSourceManager5.LJJJJZ, false, 54);
                                    slideSlipStickerSourceManagerP12.setNeedRefresh(false);
                                }
                            }
                        }
                    }
                };
                slideSlipStickerSourceManagerP12.LJJLIIJ = r2;
                c2306271F9a = r2;
            }
        }
        slideSlipStickerSourceManagerP1.getClass();
        boolean z2 = true;
        if (success && result != null && result.length() != 0 && !Intrinsics.areEqual(result, "bj_recommend")) {
            slideSlipStickerSourceManagerP1.LJJJJLL = System.currentTimeMillis();
            if (c2306271F9a != null && (liveDataLJIIIIZZ = BaseStickerSourceManager.LJIIIIZZ(slideSlipStickerSourceManagerP1, result, null, 14)) != null) {
                liveDataLJIIIIZZ.removeObserver(c2306271F9a);
                liveDataLJIIIIZZ.observe(slideSlipStickerSourceManagerP1.LIZ, c2306271F9a);
                return;
            }
            return;
        }
        slideSlipStickerSourceManagerP1.LJLJI.LJI(new ImageTemplateRecommendEvent(z2, str, z ? 1 : 0, 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$12(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        List<Effect> effects;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            CategoryEffectModel categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ;
            if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null) {
                InfiniSlideEffectComponent infiniSlideEffectComponent = (InfiniSlideEffectComponent) aObjectS156S0100000_18.l0;
                Pair<String, String> pairInvoke = infiniSlideEffectComponent.sd().LIZ.LJIIIIZZ.invoke();
                pairInvoke.getFirst();
                String second = pairInvoke.getSecond();
                if (infiniSlideEffectComponent.G3) {
                    ToolsLogUtil.i(C1098190eZi.LIZIZ, "fetch hot stickers success, ready to refresh");
                    ((ArrayList) infiniSlideEffectComponent.u2).clear();
                    List<SlipEffect.SlipHotEffect> list = infiniSlideEffectComponent.u2;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                    Iterator<T> it = effects.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new SlipEffect.SlipHotEffect((Effect) it.next(), second));
                    }
                    ((ArrayList) list).addAll(arrayList);
                    System.currentTimeMillis();
                }
            }
            boolean z = true;
            boolean z2 = !((ArrayList) ((InfiniSlideEffectComponent) aObjectS156S0100000_18.l0).u2).isEmpty();
            InfiniSlideEffectComponent infiniSlideEffectComponent2 = (InfiniSlideEffectComponent) aObjectS156S0100000_18.l0;
            boolean z3 = infiniSlideEffectComponent2.G3;
            List<SlipEffect.SlipHotEffect> list2 = infiniSlideEffectComponent2.wB0().LJ;
            InfiniSlideEffectComponent infiniSlideEffectComponent3 = (InfiniSlideEffectComponent) aObjectS156S0100000_18.l0;
            ArrayList arrayList2 = (ArrayList) list2;
            arrayList2.clear();
            arrayList2.addAll(infiniSlideEffectComponent3.u2);
            if (!z2 || !z3) {
                z = false;
            }
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("it's time to refresh hot stickers, canRefresh? : ");
            sb.append(z);
            sb.append(", because: hotIsNotEmpty:");
            sb.append(z2);
            sb.append(", ");
            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
            if (z) {
                InfiniSlideEffectComponent infiniSlideEffectComponent4 = (InfiniSlideEffectComponent) aObjectS156S0100000_18.l0;
                BaseSlideLogicComponent.D0(infiniSlideEffectComponent4, false, false, infiniSlideEffectComponent4.wB0().LIZIZ, false, 59);
                ((InfiniSlideEffectComponent) aObjectS156S0100000_18.l0).c1(false);
                return;
            }
            return;
        }
        if (status == LiveDataWrapper.STATUS.ERROR) {
            ((InfiniSlideEffectComponent) aObjectS156S0100000_18.l0).K.LJI(new GenericEffectPanelRecommendEvent(6));
            ((InfiniSlideEffectComponent) aObjectS156S0100000_18.l0).t0().LJIIL(-1001, System.currentTimeMillis(), "stage_fetch_list_error", liveDataWrapper.LIZLLL.getMessage());
            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch hot stickers error, error response: ");
            sb2.append(liveDataWrapper.LIZ);
            sb2.append(", error msg:");
            sb2.append(liveDataWrapper.LIZLLL.getMessage());
            ToolsLogUtil.i(c1098190eZi2, StringBuilderCache.release(sb2));
            ((InfiniSlideEffectComponent) aObjectS156S0100000_18.l0).l.LJI(CommonUiState.ERROR);
            ((InfiniSlideEffectComponent) aObjectS156S0100000_18.l0).c1(false);
        }
    }

    public static final void onChanged$14(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        PicTemplateType templateType;
        PixelPlasticModel pixelPlasticModel;
        String sdkModel;
        DataConfig dataConfig;
        NoteConfig noteConfig;
        PixelPlasticModel pixelPlasticModel2;
        CKGenericTemplateModel cKGenericTemplateModelLJIILLIIL;
        EditInsertPropParam editInsertPropParam;
        final C0U6E c0u6e = (C0U6E) aObjectS156S0100000_18.l0;
        c0u6e.getClass();
        Effect effect = null;
        if (CreateImageAlbumNoteEditUseTemplate.LIZ() && (editInsertPropParam = c0u6e.getCreationData().getRecordPropModel().getEditInsertPropParam()) != null && editInsertPropParam.getAutoApply()) {
            C2268221DjV.LIZ().LJJZZI().getEffectPlatform().downloadEffect(editInsertPropParam.getPropId(), new IFetchEffectListener() { // from class: X.0U6C
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    if (effect3 != null && NoteTemplateExtKt.isNoteTemplate(effect3)) {
                        C0U6E c0u6e2 = c0u6e;
                        InterfaceC771440U7v interfaceC771440U7v = (InterfaceC771440U7v) c0u6e2.d.getValue(c0u6e2, C0U6E.i[2]);
                        InterfaceC741680SwN interfaceC741680SwN = c0u6e.f;
                        InterfaceC741680SwN interfaceC741680SwN2 = null;
                        if (interfaceC741680SwN == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("workingPack");
                            interfaceC741680SwN = null;
                        }
                        interfaceC771440U7v.OU0(interfaceC741680SwN, effect3);
                        InterfaceC741680SwN interfaceC741680SwN3 = c0u6e.f;
                        if (interfaceC741680SwN3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("workingPack");
                        } else {
                            interfaceC741680SwN2 = interfaceC741680SwN3;
                        }
                        InfiniEditEffectData editPageEffectData = interfaceC741680SwN2.getData().getEditPageEffectData();
                        if (editPageEffectData != null) {
                            editPageEffectData.setMStickerID(effect3.getEffect_id());
                        }
                    }
                }
            });
        }
        C0U6E c0u6e2 = (C0U6E) aObjectS156S0100000_18.l0;
        PixelPlasticModel pixelPlasticModel3 = c0u6e2.getCreationData().getPixelPlasticModel();
        if (pixelPlasticModel3 != null && (cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel3)) != null && CreationReviewerExtKt.LLLZ(c0u6e2.getCreationData())) {
            if (Intrinsics.areEqual(c0u6e2.getCreationData().getEditReportModel().getShootWay(), "pixel_plastic_detail_page")) {
                c0u6e2.ik().mj(C2402051Its.LIZIZ);
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(c0u6e2), null, null, new TemplateAutoApplyComponent$followPixTemplate$1$1(c0u6e2, cKGenericTemplateModelLJIILLIIL, null), 3, null);
        }
        CreationData creationData = ((C0U6E) aObjectS156S0100000_18.l0).getCreationData();
        if (CreationReviewerExtKt.LLLZ(creationData) && creationData != null && (pixelPlasticModel2 = creationData.getPixelPlasticModel()) != null && pixelPlasticModel2.getSdkModel() != null) {
            return;
        }
        C0U6E c0u6e3 = (C0U6E) aObjectS156S0100000_18.l0;
        Creation creation = c0u6e3.getCreationData().getCreation();
        if (creation != null && (dataConfig = creation.getDataConfig()) != null && (noteConfig = dataConfig.getNoteConfig()) != null) {
            templateType = noteConfig.getTemplateType();
        } else {
            templateType = null;
        }
        if (templateType != PicTemplateType.PicTemplateTypeTypePicPixel || (pixelPlasticModel = c0u6e3.getCreationData().getPixelPlasticModel()) == null || (sdkModel = pixelPlasticModel.getSdkModel()) == null) {
            return;
        }
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) GsonUtil.fromJson(sdkModel, CKGenericTemplateModel.class);
        InterfaceC771440U7v interfaceC771440U7v = (InterfaceC771440U7v) c0u6e3.d.getValue(c0u6e3, C0U6E.i[2]);
        InterfaceC741680SwN interfaceC741680SwN = c0u6e3.f;
        if (interfaceC741680SwN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workingPack");
            interfaceC741680SwN = null;
        }
        GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
        InterfaceC741680SwN interfaceC741680SwN2 = c0u6e3.f;
        if (interfaceC741680SwN2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workingPack");
            interfaceC741680SwN2 = null;
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(interfaceC741680SwN2);
        if (slideGenericTemplateModelLJIIL != null) {
            effect = slideGenericTemplateModelLJIIL.getEffect();
        }
        interfaceC771440U7v.ee1(interfaceC741680SwN, genericTemplate, effect, new C0U7V() { // from class: X.0U6D
            @Override // X.C0U7V
            public final void LIZ(InterfaceC741680SwN interfaceC741680SwN3) {
            }

            @Override // X.C0U7V
            public final void onFail(Integer num, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        });
    }

    public static final void onChanged$54(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        Triple triple = (Triple) obj;
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).C = true;
        C757250TgO c757250TgO = C757250TgO.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorStateObserve errorState:");
        sb.append(((ErrorState) triple.getFirst()).name());
        sb.append(", errorCode:");
        sb.append(((Number) triple.getSecond()).intValue());
        sb.append(", errorMsg:");
        sb.append((String) triple.getThird());
        C1G59.LJII(c757250TgO, "UploadLoading_TAG", StringBuilderCache.release(sb));
        ((UploadLoadingActivity) aObjectS156S0100000_18.l0).v4(((Number) triple.getSecond()).intValue(), System.currentTimeMillis() - ((UploadLoadingActivity) aObjectS156S0100000_18.l0).A, ((ErrorState) triple.getFirst()).name(), (String) triple.getThird());
        ErrorState errorState = (ErrorState) triple.getFirst();
        int iIntValue = ((Number) triple.getSecond()).intValue();
        String str = (String) triple.getThird();
        UploadLoadingActivity uploadLoadingActivity = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
        UploadLoadingActivity.L4(uploadLoadingActivity, 0.0f, errorState, iIntValue, str, uploadLoadingActivity.B, 1, 1);
        switch (C757320TgV.LIZ[((ErrorState) triple.getFirst()).ordinal()]) {
            case 1:
                UploadLoadingActivity uploadLoadingActivity2 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
                int iIntValue2 = ((Number) triple.getSecond()).intValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(triple.getFirst());
                sb2.append(' ');
                sb2.append((String) triple.getThird());
                uploadLoadingActivity2.M4(iIntValue2, StringBuilderCache.release(sb2));
                ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(1);
                break;
            case 2:
                UploadLoadingActivity uploadLoadingActivity3 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
                int value = ErrorCode.RECOMMEND_TEMPLATE_ERROR.getValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(triple.getFirst());
                sb3.append(' ');
                sb3.append((String) triple.getThird());
                uploadLoadingActivity3.M4(value, StringBuilderCache.release(sb3));
                if (((Number) triple.getSecond()).intValue() == ErrorCode.OTHER_ERROR.getValue()) {
                    ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(0);
                    break;
                } else {
                    ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(3);
                    break;
                }
            case 3:
                UploadLoadingActivity uploadLoadingActivity4 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
                int iIntValue3 = ((Number) triple.getSecond()).intValue();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(triple.getFirst());
                sb4.append(' ');
                sb4.append((String) triple.getThird());
                uploadLoadingActivity4.M4(iIntValue3, StringBuilderCache.release(sb4));
                ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(3);
                break;
            case 4:
                UploadLoadingActivity uploadLoadingActivity5 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
                int iIntValue4 = ((Number) triple.getSecond()).intValue();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(triple.getFirst());
                sb5.append(' ');
                sb5.append((String) triple.getThird());
                uploadLoadingActivity5.M4(iIntValue4, StringBuilderCache.release(sb5));
                ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(3);
                break;
            case 5:
                UploadLoadingActivity uploadLoadingActivity6 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
                int iIntValue5 = ((Number) triple.getSecond()).intValue();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(triple.getFirst());
                sb6.append(' ');
                sb6.append((String) triple.getThird());
                UploadLoadingActivity.J4(uploadLoadingActivity6, 0.0f, iIntValue5, StringBuilderCache.release(sb6), 1);
                ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(0);
                break;
            case 6:
                UploadLoadingActivity uploadLoadingActivity7 = (UploadLoadingActivity) aObjectS156S0100000_18.l0;
                int iIntValue6 = ((Number) triple.getSecond()).intValue();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(triple.getFirst());
                sb7.append(' ');
                sb7.append((String) triple.getThird());
                uploadLoadingActivity7.H4(iIntValue6, StringBuilderCache.release(sb7));
                ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(2);
                break;
            default:
                ((UploadLoadingActivity) aObjectS156S0100000_18.l0).N4(3);
                break;
        }
    }

    public static final void onChanged$6(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        int i;
        int i2;
        Long lValueOf;
        String templateName;
        SmartVideoModel smartVideoModel;
        int i3;
        Long lValueOf2;
        Long lValueOf3;
        String lokiId;
        CutsameDataItem cutsameDataItem;
        Music music;
        String str;
        long j;
        int i4;
        MergedTemplateItem mergedTemplateItem;
        C757000Tfz c757000Tfz = (C757000Tfz) obj;
        int i5 = 0;
        TemplateResponseItem cutSameInfo = null;
        if (c757000Tfz.LIZ) {
            CreationData creationData = ((InfiniCutSameComponent) aObjectS156S0100000_18.l0).getCreationData();
            InfiniCutSameComponent infiniCutSameComponent = (InfiniCutSameComponent) aObjectS156S0100000_18.l0;
            SmartVideoModel smartVideoModelLJLILLLLZI = CreationReviewerExtKt.LJLILLLLZI(creationData);
            smartVideoModelLJLILLLLZI.setSvSelectedTemplate(null);
            smartVideoModelLJLILLLLZI.setSvSelectedTemplateMediaItemList(new ArrayList());
            smartVideoModelLJLILLLLZI.setSvSelectedTemplateTextItemList(null);
            smartVideoModelLJLILLLLZI.setSmartVideoType(-1);
            MvThemeCreationData mvThemeCreationData = creationData.getMvThemeCreationData();
            if (mvThemeCreationData != null) {
                mvThemeCreationData.commit();
            }
            creationData.setCutSameEditData(null);
            creationData.setCutSameResolutionFlag(0);
            InfiniPassThroughData passThroughData = creationData.getPassThroughData();
            infiniCutSameComponent.getClass();
            passThroughData.setUploadMiscInfoStruct(null);
            creationData.getEditImportModel().setVideoCount(0);
            creationData.getEditImportModel().setPhotoCount(0);
        } else {
            CreationData creationData2 = ((InfiniCutSameComponent) aObjectS156S0100000_18.l0).getCreationData();
            InfiniCutSameComponent infiniCutSameComponent2 = (InfiniCutSameComponent) aObjectS156S0100000_18.l0;
            CutResultData cutResultDataLIZ = CutResultData.LIZ(CutResultData.LIZ(CutResultData.LIZ(new CutResultData("", "0"), c757000Tfz.LIZJ, null, null, 27), null, c757000Tfz.LIZLLL, null, 23), null, null, new ArrayList(infiniCutSameComponent2.u0().al1()), 15);
            InterfaceC770570U4m interfaceC770570U4mLJLJJL = C2268221DjV.LIZ().LJLJJL();
            EpTemplate epTemplate = c757000Tfz.LIZIZ;
            if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null) {
                cutSameInfo = mergedTemplateItem.getCutSameInfo();
            }
            AVUploadMiscInfoStruct uploadMiscInfoStruct = infiniCutSameComponent2.getCreationData().getPassThroughData().getUploadMiscInfoStruct();
            if (uploadMiscInfoStruct != null) {
                i = uploadMiscInfoStruct.mvType;
            } else {
                int iLJLJI = CreationReviewerExtKt.LJLJI(infiniCutSameComponent2.getCreationData());
                if (iLJLJI != 2) {
                    if (iLJLJI != 3) {
                        i = 1;
                    } else {
                        i = 3;
                    }
                } else {
                    i = 2;
                }
            }
            NewMvItem newMvItemLIZLLL = interfaceC770570U4mLJLJJL.LIZLLL(cutSameInfo, i);
            ArrayList<MediaItem> arrayList = cutResultDataLIZ.e;
            Pair<Integer, Integer> pairLJIIIZ = C2268221DjV.LIZ().LJLJJL().LJIIIZ(c757000Tfz.LJ, c757000Tfz.LJFF, c757000Tfz.LJI);
            if (!C619602Nb.LIZ(arrayList)) {
                ArrayList arrayList2 = new ArrayList();
                long j2 = 0;
                if (arrayList != null) {
                    Iterator<MediaItem> it = arrayList.iterator();
                    i3 = 0;
                    i5 = 0;
                    while (it.hasNext()) {
                        MediaItem next = it.next();
                        if (next.c && next.q.length() > 0) {
                            if (next.g == 0 && next.h.length() <= 0) {
                                str = next.l;
                            } else {
                                str = next.q;
                            }
                            EditVideoSegment editVideoSegment = new EditVideoSegment(str, null, new VideoFileInfo(pairLJIIIZ.getFirst().intValue(), pairLJIIIZ.getSecond().intValue(), next.k, 0, 0, -1, -1, -1, 0, false, 0, 0));
                            long j3 = next.f13791m;
                            editVideoSegment.setVideoCutInfo(new VideoCutInfo(j3, j3 + next.k, 1.0f, 0));
                            arrayList2.add(editVideoSegment);
                            if (TextUtils.equals(next.p, UGCMonitor.TYPE_PHOTO)) {
                                i5++;
                                j = next.k;
                            } else if (TextUtils.equals(next.p, UGCMonitor.TYPE_VIDEO)) {
                                i3++;
                                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(next.q);
                                if (videoFileInfo != null) {
                                    i4 = videoFileInfo.duration;
                                } else {
                                    i4 = 0;
                                }
                                j = i4;
                            }
                            j2 += j;
                        }
                    }
                } else {
                    j2 = 0;
                    i3 = 0;
                }
                creationData2.getEditImportModel().setVideoCount(i3);
                creationData2.getEditImportModel().setPhotoCount(i5);
                String str2 = cutResultDataLIZ.a;
                String str3 = cutResultDataLIZ.b;
                List<String> list = cutResultDataLIZ.c;
                List<String> list2 = cutResultDataLIZ.d;
                if (newMvItemLIZLLL != null) {
                    lValueOf2 = Long.valueOf(newMvItemLIZLLL.getId());
                } else {
                    lValueOf2 = null;
                }
                String strValueOf = String.valueOf(lValueOf2);
                if (newMvItemLIZLLL != null && (cutsameDataItem = newMvItemLIZLLL.getCutsameDataItem()) != null && (music = cutsameDataItem.getMusic()) != null) {
                    lValueOf3 = Long.valueOf(music.getId());
                } else {
                    lValueOf3 = null;
                }
                String strValueOf2 = String.valueOf(lValueOf3);
                CutSameEditData cutSameEditData = creationData2.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData);
                boolean zIsMusicBeatTemplate = cutSameEditData.isMusicBeatTemplate();
                CutSameEditData cutSameEditData2 = creationData2.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData2);
                String musicBeatTemplateSyncType = cutSameEditData2.getMusicBeatTemplateSyncType();
                CutSameEditData cutSameEditData3 = creationData2.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData3);
                long musicBeatTemplateSyncDuration = cutSameEditData3.getMusicBeatTemplateSyncDuration();
                CutSameEditData cutSameEditData4 = creationData2.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData4);
                int musicBeatTemplateMaterialCnt = cutSameEditData4.getMusicBeatTemplateMaterialCnt();
                CutSameEditData cutSameEditData5 = creationData2.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData5);
                int musicBeatTemplateMaterialUse = cutSameEditData5.getMusicBeatTemplateMaterialUse();
                CutSameEditData cutSameEditData6 = creationData2.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData6);
                boolean zIsDynamicSlot = cutSameEditData6.isDynamicSlot();
                if (newMvItemLIZLLL != null) {
                    lokiId = newMvItemLIZLLL.getLokiId();
                } else {
                    lokiId = null;
                }
                CutSameEditData cutSameEditData7 = new CutSameEditData(str2, str3, list, list2, strValueOf, strValueOf2, null, false, null, null, zIsMusicBeatTemplate, musicBeatTemplateSyncType, musicBeatTemplateSyncDuration, musicBeatTemplateMaterialCnt, musicBeatTemplateMaterialUse, j2, zIsDynamicSlot, lokiId);
                creationData2.setCutSameEditData(cutSameEditData7.copy(cutSameEditData7.conactFilePath, cutSameEditData7.conactWorksapceId, cutSameEditData7.originTextList, cutSameEditData7.lastTextList, cutSameEditData7.cutSameMvId, cutSameEditData7.musicId, arrayList2, cutSameEditData7.isH5From, cutSameEditData7.openSdkShareId, cutSameEditData7.openClientKey, cutSameEditData7.isMusicBeatTemplate, cutSameEditData7.musicBeatTemplateSyncType, cutSameEditData7.musicBeatTemplateSyncDuration, cutSameEditData7.musicBeatTemplateMaterialCnt, cutSameEditData7.musicBeatTemplateMaterialUse, cutSameEditData7.musicBeatTemplateDurationUse, cutSameEditData7.isDynamicSlot, cutSameEditData7.cutSameLokiId));
            }
            if (C01B7.LIZ().LIZLLL() == 1) {
                if (C757030Tg2.LIZ()) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            creationData2.setCutSameResolutionFlag(i2);
            InfiniPassThroughData passThroughData2 = creationData2.getPassThroughData();
            AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
            CutSameEditData cutSameEditData8 = creationData2.getCutSameEditData();
            if (cutSameEditData8 == null || !cutSameEditData8.isMusicBeatTemplate()) {
                if (newMvItemLIZLLL != null) {
                    lValueOf = Long.valueOf(newMvItemLIZLLL.getId());
                } else {
                    lValueOf = null;
                }
                aVUploadMiscInfoStruct.mvThemeId = String.valueOf(lValueOf);
                if (newMvItemLIZLLL != null) {
                    templateName = newMvItemLIZLLL.getTemplateName();
                } else {
                    templateName = null;
                }
                aVUploadMiscInfoStruct.mvName = templateName;
                if (newMvItemLIZLLL != null) {
                    aVUploadMiscInfoStruct.mvType = newMvItemLIZLLL.getType();
                }
            }
            passThroughData2.setUploadMiscInfoStruct(aVUploadMiscInfoStruct);
            MvThemeCreationData mvThemeCreationData2 = creationData2.getMvThemeCreationData();
            if (mvThemeCreationData2 != null && (smartVideoModel = mvThemeCreationData2.smartVideoModel()) != null) {
                if (smartVideoModel.getSmartVideoType() == -1) {
                    smartVideoModel.setSmartVideoType(2);
                }
                smartVideoModel.setSvSelectedTemplate(GsonProtectorUtils.toJson(GsonUtil.getGson(), c757000Tfz.LIZIZ));
                smartVideoModel.setSvSelectedTemplateMediaItemList(C1097490eYa.LIZIZ(infiniCutSameComponent2.u0().al1()));
                smartVideoModel.setSvSelectedTemplateTextItemList(GsonUtil.toJson(infiniCutSameComponent2.u0().bl1()));
            }
            MvThemeCreationData mvThemeCreationData3 = creationData2.getMvThemeCreationData();
            if (mvThemeCreationData3 != null) {
                mvThemeCreationData3.commit();
            }
            InfiniCutSameComponent infiniCutSameComponent3 = (InfiniCutSameComponent) aObjectS156S0100000_18.l0;
            C680150QfK c680150QfK = infiniCutSameComponent3.e;
            KProperty<?>[] kPropertyArr = InfiniCutSameComponent.D;
            ((C0UCM) c680150QfK.getValue(infiniCutSameComponent3, kPropertyArr[2])).cl(OptimizeEditToolbarLocalPosition.VOICE, false);
            InfiniCutSameComponent infiniCutSameComponent4 = (InfiniCutSameComponent) aObjectS156S0100000_18.l0;
            ((C0UCM) infiniCutSameComponent4.e.getValue(infiniCutSameComponent4, kPropertyArr[2])).cl(OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED, false);
            InfiniCutSameComponent infiniCutSameComponent5 = (InfiniCutSameComponent) aObjectS156S0100000_18.l0;
            ((C0UCM) infiniCutSameComponent5.e.getValue(infiniCutSameComponent5, kPropertyArr[2])).cl(OptimizeEditToolbarLocalPosition.SUBTITLE, false);
        }
        InfiniCutSameComponent infiniCutSameComponent6 = (InfiniCutSameComponent) aObjectS156S0100000_18.l0;
        infiniCutSameComponent6.B.LJI(infiniCutSameComponent6.getCreationData().getCutSameEditData());
        C0TKI.LIZJ(((InfiniCutSameComponent) aObjectS156S0100000_18.l0).getCreationData(), AnchorStage.ON_EDIT, "mixMvTheme", null);
    }

    public static final void onChanged$67(AObjectS156S0100000_18 aObjectS156S0100000_18, Object obj) {
        int i;
        int i2;
        Long lValueOf;
        int i3;
        int i4;
        Long lValueOf2;
        Long lValueOf3;
        String lokiId;
        CutsameDataItem cutsameDataItem;
        Music music;
        String str;
        int i5;
        long j;
        MergedTemplateItem mergedTemplateItem;
        Workspace workspace;
        int i6;
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct;
        int i7;
        C757000Tfz c757000Tfz = (C757000Tfz) obj;
        int i8 = 0;
        TemplateResponseItem cutSameInfo = null;
        EditPreviewInfo editPreviewInfo = null;
        cutSameInfo = null;
        if (c757000Tfz.LIZ) {
            VideoPublishEditModel videoPublishEditModelLLJJJ = ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJJ();
            CutSameRootScene cutSameRootScene = (CutSameRootScene) aObjectS156S0100000_18.l0;
            SmartVideoModel smartVideoModel = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
            smartVideoModel.setSvSelectedTemplate(null);
            smartVideoModel.setSvSelectedTemplateMediaItemList(new ArrayList());
            smartVideoModel.setSvSelectedTemplateTextItemList(null);
            smartVideoModel.setSmartVideoType(-1);
            videoPublishEditModelLLJJJ.setSmartVideoModel(smartVideoModel);
            videoPublishEditModelLLJJJ.setCutSameEditData(null);
            videoPublishEditModelLLJJJ.setCutSameResolutionFlag(0);
            C0TQA c0tqa = cutSameRootScene.r;
            if (c0tqa != null) {
                workspace = c0tqa.LIZ;
            } else {
                workspace = null;
            }
            videoPublishEditModelLLJJJ.mWorkspace = workspace;
            if (c0tqa != null) {
                i6 = c0tqa.LIZIZ;
            } else {
                i6 = 0;
            }
            videoPublishEditModelLLJJJ.setVideoEditorType(i6);
            C0TQA c0tqa2 = cutSameRootScene.r;
            if (c0tqa2 != null) {
                aVUploadMiscInfoStruct = c0tqa2.LIZJ;
            } else {
                aVUploadMiscInfoStruct = null;
            }
            videoPublishEditModelLLJJJ.uploadMiscInfoStruct = aVUploadMiscInfoStruct;
            if (c0tqa2 != null) {
                editPreviewInfo = c0tqa2.LIZLLL;
            }
            videoPublishEditModelLLJJJ.setPreviewInfo(editPreviewInfo);
            EditImportModel editImportModel = videoPublishEditModelLLJJJ.getEditImportModel();
            C0TQA c0tqa3 = cutSameRootScene.r;
            if (c0tqa3 != null) {
                i7 = c0tqa3.LJ;
            } else {
                i7 = 0;
            }
            editImportModel.setVideoCount(i7);
            EditImportModel editImportModel2 = videoPublishEditModelLLJJJ.getEditImportModel();
            C0TQA c0tqa4 = cutSameRootScene.r;
            if (c0tqa4 != null) {
                i8 = c0tqa4.LJFF;
            }
            editImportModel2.setPhotoCount(i8);
            ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJIJIL().hl1(6, true);
            ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJIJIL().hl1(20, true);
            ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJIJIL().hl1(11, true);
            ((EditEffectViewModel) ((CutSameRootScene) aObjectS156S0100000_18.l0).i.getValue()).Yk1(true);
        } else {
            ((EditEffectViewModel) ((CutSameRootScene) aObjectS156S0100000_18.l0).i.getValue()).Yk1(false);
            VideoPublishEditModel videoPublishEditModelLLJJJ2 = ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJJ();
            CutSameRootScene cutSameRootScene2 = (CutSameRootScene) aObjectS156S0100000_18.l0;
            CutResultData cutResultDataLIZ = CutResultData.LIZ(CutResultData.LIZ(CutResultData.LIZ(new CutResultData("", "0"), c757000Tfz.LIZJ, null, null, 27), null, c757000Tfz.LIZLLL, null, 23), null, null, new ArrayList(cutSameRootScene2.LLJJJIL().al1()), 15);
            videoPublishEditModelLLJJJ2.mWorkspace = C1FEZ.LIZ();
            InterfaceC770570U4m interfaceC770570U4mLJLJJL = C2268221DjV.LIZ().LJLJJL();
            EpTemplate epTemplate = c757000Tfz.LIZIZ;
            if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null) {
                cutSameInfo = mergedTemplateItem.getCutSameInfo();
            }
            AVUploadMiscInfoStruct aVUploadMiscInfoStruct2 = cutSameRootScene2.LLJJJ().uploadMiscInfoStruct;
            if (aVUploadMiscInfoStruct2 != null) {
                i = aVUploadMiscInfoStruct2.mvType;
            } else {
                int smartVideoType = cutSameRootScene2.LLJJJ().getSmartVideoType();
                if (smartVideoType != 2) {
                    if (smartVideoType != 3) {
                        i = 1;
                    } else {
                        i = 3;
                    }
                } else {
                    i = 2;
                }
            }
            NewMvItem newMvItemLIZLLL = interfaceC770570U4mLJLJJL.LIZLLL(cutSameInfo, i);
            ArrayList<MediaItem> arrayList = cutResultDataLIZ.e;
            Pair<Integer, Integer> pairLJIIIZ = C2268221DjV.LIZ().LJLJJL().LJIIIZ(c757000Tfz.LJ, c757000Tfz.LJFF, c757000Tfz.LJI);
            if (!C676810QZw.LIZ(arrayList)) {
                ArrayList arrayList2 = new ArrayList();
                long j2 = 0;
                if (arrayList != null) {
                    Iterator<MediaItem> it = arrayList.iterator();
                    i3 = 0;
                    i4 = 0;
                    while (it.hasNext()) {
                        MediaItem next = it.next();
                        if (next.c && next.q.length() > 0) {
                            if (next.g == 0 && next.h.length() <= 0) {
                                str = next.l;
                            } else {
                                str = next.q;
                            }
                            EditVideoSegment editVideoSegment = new EditVideoSegment(str, null, new VideoFileInfo(pairLJIIIZ.getFirst().intValue(), pairLJIIIZ.getSecond().intValue(), next.k, 0, 0, -1, -1, -1, 0, false, 0, 0));
                            long j3 = next.f13791m;
                            editVideoSegment.setVideoCutInfo(new VideoCutInfo(j3, j3 + next.k, 1.0f, 0));
                            arrayList2.add(editVideoSegment);
                            if (TextUtils.equals(next.p, UGCMonitor.TYPE_PHOTO)) {
                                i4++;
                                j = next.k;
                            } else if (TextUtils.equals(next.p, UGCMonitor.TYPE_VIDEO)) {
                                i3++;
                                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(next.q);
                                if (videoFileInfo != null) {
                                    i5 = videoFileInfo.duration;
                                } else {
                                    i5 = 0;
                                }
                                j = i5;
                            }
                            j2 += j;
                        }
                        i8 = 0;
                    }
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                videoPublishEditModelLLJJJ2.getEditImportModel().setVideoCount(i3);
                videoPublishEditModelLLJJJ2.getEditImportModel().setPhotoCount(i4);
                videoPublishEditModelLLJJJ2.setPreviewInfo(new C701980RYr(i8, i8, 15).LIZ(arrayList2));
                String str2 = cutResultDataLIZ.a;
                String str3 = cutResultDataLIZ.b;
                List<String> list = cutResultDataLIZ.c;
                List<String> list2 = cutResultDataLIZ.d;
                if (newMvItemLIZLLL != null) {
                    lValueOf2 = Long.valueOf(newMvItemLIZLLL.getId());
                } else {
                    lValueOf2 = null;
                }
                String strValueOf = String.valueOf(lValueOf2);
                if (newMvItemLIZLLL != null && (cutsameDataItem = newMvItemLIZLLL.getCutsameDataItem()) != null && (music = cutsameDataItem.getMusic()) != null) {
                    lValueOf3 = Long.valueOf(music.getId());
                } else {
                    lValueOf3 = null;
                }
                String strValueOf2 = String.valueOf(lValueOf3);
                boolean zIsMusicBeatTemplate = videoPublishEditModelLLJJJ2.getCutSameEditData().isMusicBeatTemplate();
                String musicBeatTemplateSyncType = videoPublishEditModelLLJJJ2.getCutSameEditData().getMusicBeatTemplateSyncType();
                long musicBeatTemplateSyncDuration = videoPublishEditModelLLJJJ2.getCutSameEditData().getMusicBeatTemplateSyncDuration();
                int musicBeatTemplateMaterialCnt = videoPublishEditModelLLJJJ2.getCutSameEditData().getMusicBeatTemplateMaterialCnt();
                int musicBeatTemplateMaterialUse = videoPublishEditModelLLJJJ2.getCutSameEditData().getMusicBeatTemplateMaterialUse();
                boolean zIsDynamicSlot = videoPublishEditModelLLJJJ2.getCutSameEditData().isDynamicSlot();
                if (newMvItemLIZLLL != null) {
                    lokiId = newMvItemLIZLLL.getLokiId();
                } else {
                    lokiId = null;
                }
                CutSameEditData cutSameEditData = new CutSameEditData(str2, str3, list, list2, strValueOf, strValueOf2, null, false, null, null, zIsMusicBeatTemplate, musicBeatTemplateSyncType, musicBeatTemplateSyncDuration, musicBeatTemplateMaterialCnt, musicBeatTemplateMaterialUse, j2, zIsDynamicSlot, lokiId);
                videoPublishEditModelLLJJJ2.setCutSameEditData(cutSameEditData.copy(cutSameEditData.conactFilePath, cutSameEditData.conactWorksapceId, cutSameEditData.originTextList, cutSameEditData.lastTextList, cutSameEditData.cutSameMvId, cutSameEditData.musicId, arrayList2, cutSameEditData.isH5From, cutSameEditData.openSdkShareId, cutSameEditData.openClientKey, cutSameEditData.isMusicBeatTemplate, cutSameEditData.musicBeatTemplateSyncType, cutSameEditData.musicBeatTemplateSyncDuration, cutSameEditData.musicBeatTemplateMaterialCnt, cutSameEditData.musicBeatTemplateMaterialUse, cutSameEditData.musicBeatTemplateDurationUse, cutSameEditData.isDynamicSlot, cutSameEditData.cutSameLokiId));
            }
            if (C01B7.LIZ().LIZLLL() == 1) {
                if (C757030Tg2.LIZ()) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            videoPublishEditModelLLJJJ2.setCutSameResolutionFlag(i2);
            AVUploadMiscInfoStruct aVUploadMiscInfoStruct3 = new AVUploadMiscInfoStruct();
            if (!videoPublishEditModelLLJJJ2.getCutSameEditData().isMusicBeatTemplate()) {
                if (newMvItemLIZLLL != null) {
                    lValueOf = Long.valueOf(newMvItemLIZLLL.getId());
                } else {
                    lValueOf = null;
                }
                aVUploadMiscInfoStruct3.mvThemeId = String.valueOf(lValueOf);
                if (newMvItemLIZLLL != null) {
                    aVUploadMiscInfoStruct3.mvType = newMvItemLIZLLL.getType();
                }
            }
            videoPublishEditModelLLJJJ2.uploadMiscInfoStruct = aVUploadMiscInfoStruct3;
            videoPublishEditModelLLJJJ2.setVideoEditorType(13);
            SmartVideoModelSessionReference smartVideoModel2 = videoPublishEditModelLLJJJ2.getSmartVideoModel();
            if (smartVideoModel2.getSmartVideoType() == -1) {
                smartVideoModel2.setSmartVideoType(2);
            }
            smartVideoModel2.setSvSelectedTemplate(GsonProtectorUtils.toJson(C2325508x8.LIZIZ(), c757000Tfz.LIZIZ));
            smartVideoModel2.setSvSelectedTemplateMediaItemList(C1097490eYa.LIZIZ(cutSameRootScene2.LLJJJIL().al1()));
            smartVideoModel2.setSvSelectedTemplateTextItemList(C2325508x8.LIZJ(cutSameRootScene2.LLJJJIL().bl1()));
            videoPublishEditModelLLJJJ2.setSmartVideoModel(smartVideoModel2.dataSnapshot());
            ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJIJIL().hl1(6, false);
            ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJIJIL().hl1(20, false);
            ((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJIJIL().hl1(11, false);
        }
        C0TKI.LIZIZ(((CutSameRootScene) aObjectS156S0100000_18.l0).LLJJJ(), AnchorStage.ON_EDIT, "mixMvTheme", null);
    }
}
