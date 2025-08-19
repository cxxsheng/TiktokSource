package Y;

import X.AbstractC21647719h2;
import X.AbstractC2274651Dts;
import X.AbstractC687310Qqs;
import X.AbstractC694140R4n;
import X.AbstractC707570RiS;
import X.C08VT;
import X.C0R03;
import X.C0R0T;
import X.C0R1H;
import X.C0R2L;
import X.C0R50;
import X.C0R53;
import X.C0R56;
import X.C0R58;
import X.C0R5P;
import X.C0R6A;
import X.C0R6B;
import X.C0R6C;
import X.C0R8K;
import X.C0RCT;
import X.C0RG9;
import X.C0RGA;
import X.C0RGB;
import X.C0RGC;
import X.C0RGR;
import X.C0RHL;
import X.C0RJV;
import X.C0RJW;
import X.C0RJX;
import X.C0ROC;
import X.C0RQX;
import X.C0RV0;
import X.C0RZH;
import X.C0UAC;
import X.C1339120kqJ;
import X.C1382280lxv;
import X.C1G59;
import X.C2268221DjV;
import X.C2301131EvU;
import X.C2301181EvZ;
import X.C2301191Eva;
import X.C2317371Fga;
import X.C410370FwG;
import X.C505360Jl5;
import X.C532860KoL;
import X.C677630QbG;
import X.C682680QjP;
import X.C684890Qmy;
import X.C685260QnZ;
import X.C685320Qnf;
import X.C685330Qng;
import X.C686210Qp6;
import X.C686240Qp9;
import X.C687430Qr4;
import X.C687470Qr8;
import X.C687530QrE;
import X.C690850Qwa;
import X.C691980QyP;
import X.C692010QyS;
import X.C692160Qyh;
import X.C692300Qyv;
import X.C692450QzA;
import X.C692460QzB;
import X.C692560QzL;
import X.C694110R4k;
import X.C694190R4s;
import X.C694510R5y;
import X.C694900R7l;
import X.C699860RQn;
import X.C700060RRh;
import X.C700320RSh;
import X.C700330RSi;
import X.C701330RWe;
import X.C701690RXo;
import X.C703670RcA;
import X.C703680RcB;
import X.C704590Rde;
import X.C706180RgD;
import X.C706190RgE;
import X.C706200RgF;
import X.C707170Rho;
import X.C707180Rhp;
import X.C707430RiE;
import X.C739390Ssg;
import X.C743850Szs;
import X.InterfaceC419010GOi;
import X.InterfaceC532870KoM;
import X.InterfaceC683340QkT;
import X.InterfaceC684770Qmm;
import X.InterfaceC685340Qnh;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688470Qsk;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC688810QtI;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC690840QwZ;
import X.InterfaceC690900Qwf;
import X.InterfaceC691220QxB;
import X.InterfaceC692490QzE;
import X.InterfaceC692690QzY;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import X.InterfaceC699930RQu;
import X.InterfaceC700170RRs;
import X.InterfaceC706950RhS;
import X.RunnableC699170RNw;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionComponentV2;
import com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionSceneV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.services.StickerTagChangeData;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import com.ss.android.ugc.aweme.livenoticesticker.main.EditLiveNoticeStickerComponent;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolRecordFixRecordButtonColor;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import com.ss.android.ugc.aweme.setting.EnableRecordAIGCEffectPauseMusic;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGestureOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeTabLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.FollowingShootMobUtils;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordTrendsShootDragScene;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlMob;
import com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagScene;
import com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionScene;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordStickerMusicChangeHandler;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordActivityDelegateComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizRecordComponent;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.sticker.StickerMusicFetcherImpl;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import com.ss.android.ugc.aweme.sticker.presenter.handler.MicStickerAudioController;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideEffectComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.utils.ToolsStickerLocalCache;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeScene;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressScene;
import com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideUIComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.xemoji.record.ui.XmojiFaceMainScene;
import com.ss.android.ugc.aweme.xemoji.record.ui.XmojiRecordView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.recorder.aigc.AIGCSyncEffectRecordState;
import com.ss.android.ugc.gamora.recorder.aigc.RecordAIGCSyncEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyAIGCEffectState;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyAIGCSyncEffectState;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryRecordChooseMusicScene;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumLogicUtils;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarHandsFreeSlotItem;
import com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene;
import com.ss.android.ugc.gamora.recorder.panelrecord.RecordOnStickerPanelComponent;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DyLiteParams;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS592S0200000_16;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class AObjectS350S0200000_16 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        ((C690850Qwa) aObjectS350S0200000_16.l0).g.LJI(Boolean.valueOf(!((InterfaceC690840QwZ) aObjectS350S0200000_16.l1).LJZI()));
    }

    public static final void onChanged$12(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        EditLiveNoticeStickerComponent editLiveNoticeStickerComponent = (EditLiveNoticeStickerComponent) aObjectS350S0200000_16.l0;
        if (((InterfaceC689590QuY) aObjectS350S0200000_16.l1).p70() && !((InterfaceC689590QuY) aObjectS350S0200000_16.l1).S91()) {
            z = true;
        } else {
            z = false;
        }
        editLiveNoticeStickerComponent.Lf(z);
    }

    public static final void onChanged$2(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        ((C690850Qwa) aObjectS350S0200000_16.l0).g.LJI(Boolean.valueOf(!((InterfaceC690900Qwf) aObjectS350S0200000_16.l1).LJZI()));
    }

    public static final void onChanged$3(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((C690850Qwa) aObjectS350S0200000_16.l0).g.LJI(Boolean.valueOf(!((InterfaceC690900Qwf) aObjectS350S0200000_16.l1).LJZI()));
        }
    }

    public static final void onChanged$31(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LIZ(((InterfaceC688630Qt0) aObjectS350S0200000_16.l1).getCurrentSticker());
        }
    }

    public static final void onChanged$34(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        C687530QrE c687530QrE = (C687530QrE) obj;
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) aObjectS350S0200000_16.l0;
        if (!((InterfaceC687510QrC) aObjectS350S0200000_16.l1).V91(null) && c687530QrE.LIZIZ != CameraShootMode.SHOOT_MODE_PHOTO) {
            z = false;
        } else {
            z = true;
        }
        interfaceC688630Qt0.A21(z);
    }

    public static final void onChanged$43(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((InterfaceC688630Qt0) aObjectS350S0200000_16.l0).Z()) {
            ((RecordZoomComponent) aObjectS350S0200000_16.l1).E0(((InterfaceC688630Qt0) aObjectS350S0200000_16.l0).Ph1());
        }
    }

    public static final void onChanged$13(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        EditLiveNoticeStickerComponent editLiveNoticeStickerComponent = (EditLiveNoticeStickerComponent) aObjectS350S0200000_16.l0;
        if (((InterfaceC687510QrC) aObjectS350S0200000_16.l1).lD0() && !((InterfaceC687510QrC) aObjectS350S0200000_16.l1).Ul() && !((InterfaceC687510QrC) aObjectS350S0200000_16.l1).ex0()) {
            z = true;
        } else {
            z = false;
        }
        editLiveNoticeStickerComponent.Lf(z);
    }

    public static final void onChanged$19(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C686210Qp6 c686210Qp6 = (C686210Qp6) obj;
        if (!((InterfaceC689590QuY) aObjectS350S0200000_16.l0).ck() || (!c686210Qp6.LIZJ && !C686240Qp9.LIZIZ(((ThemeTabLogicComponent) aObjectS350S0200000_16.l1).getShortVideoContext()))) {
            ((ThemeTabLogicComponent) aObjectS350S0200000_16.l1).getClass();
        }
    }

    public static final void onChanged$20(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C687530QrE c687530QrE = (C687530QrE) obj;
        if (!((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(null) || (!c687530QrE.LIZ() && !C686240Qp9.LIZIZ(((ThemeTabLogicComponent) aObjectS350S0200000_16.l1).getShortVideoContext()))) {
            ((ThemeTabLogicComponent) aObjectS350S0200000_16.l1).getClass();
        }
    }

    public static final void onChanged$21(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        MutableLiveData mutableLiveDataLJJLIIIJJIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecording StopPrePlayState:");
        sb.append(zBooleanValue);
        C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFlowMachine", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((RecordService) aObjectS350S0200000_16.l0).LIZIZ((RecordService.RecordConfig) aObjectS350S0200000_16.l1);
            IMediaController iMediaController = ((RecordService) aObjectS350S0200000_16.l0).LIZJ;
            if (iMediaController != null && (mutableLiveDataLJJLIIIJJIZ = iMediaController.LJJLIIIJJIZ()) != null) {
                mutableLiveDataLJJLIIIJJIZ.removeObserver(aObjectS350S0200000_16);
            }
        }
    }

    public static final void onChanged$25(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((RecordControlCoreComponent) aObjectS350S0200000_16.l0).P0().oS0().LIZ(aObjectS350S0200000_16);
            ((C694190R4s) ((RecordControlCoreComponent) aObjectS350S0200000_16.l0).f12515X.getValue()).LIZ(((C694110R4k) ((AbstractC694140R4n) aObjectS350S0200000_16.l1)).LIZ);
        }
    }

    public static final void onChanged$26(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecording StopPrePlayState:");
        sb.append(zBooleanValue);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((RecordControlCoreComponent) aObjectS350S0200000_16.l0).Z0((C0R56) aObjectS350S0200000_16.l1);
            ((RecordControlCoreComponent) aObjectS350S0200000_16.l0).s0().getMediaController().LJJLIIIJJIZ().removeObserver(aObjectS350S0200000_16);
        }
    }

    public static final void onChanged$28(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Integer num = (Integer) obj;
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObjectS350S0200000_16.l0;
        Intrinsics.checkNotNull(num);
        if (Intrinsics.areEqual(abstractC21647719h2.getPagerNameByIndex(num.intValue()), "page_record")) {
            PhotoShootModeComponent photoShootModeComponent = (PhotoShootModeComponent) aObjectS350S0200000_16.l1;
            photoShootModeComponent.q = photoShootModeComponent.F0();
        }
    }

    public static final void onChanged$30(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C0RGB c0rgb = (C0RGB) obj;
        if (c0rgb instanceof C0RG9) {
            Effect effect = ((C0RG9) c0rgb).LIZ;
            RecordStickerMusicChangeHandler recordStickerMusicChangeHandler = (RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0;
            FaceStickerBean faceStickerBeanLIZ = C0RV0.LIZ(effect);
            Intrinsics.checkNotNullExpressionValue(faceStickerBeanLIZ, "covert(...)");
            recordStickerMusicChangeHandler.LIZIZ(faceStickerBeanLIZ, ((InterfaceC688630Qt0) aObjectS350S0200000_16.l1).Zm0());
        }
    }

    public static final void onChanged$36(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C703670RcA c703670RcA = (C703670RcA) aObjectS350S0200000_16.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS350S0200000_16.l1;
        Integer num = (Integer) obj;
        c703670RcA.getClass();
        InterfaceC688470Qsk interfaceC688470Qsk = C2317371Fga.LJIIZILJ;
        boolean z = true;
        if (num.intValue() != 1) {
            z = false;
        }
        interfaceC688470Qsk.LIZJ(z);
        shortVideoContext.e5 = c703670RcA.v2.getCameraController().LLLII();
        shortVideoContext.P2 = num.intValue();
    }

    public static final void onChanged$37(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C703680RcB c703680RcB = (C703680RcB) aObjectS350S0200000_16.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS350S0200000_16.l1;
        Integer num = (Integer) obj;
        c703680RcB.getClass();
        InterfaceC688470Qsk interfaceC688470Qsk = C2317371Fga.LJIIZILJ;
        boolean z = true;
        if (num.intValue() != 1) {
            z = false;
        }
        interfaceC688470Qsk.LIZJ(z);
        shortVideoContext.e5 = c703680RcB.v2.getCameraController().LLLII();
        shortVideoContext.P2 = num.intValue();
    }

    public static final void onChanged$42(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        SlipBottomStatus slipBottomStatus = (SlipBottomStatus) obj;
        if (slipBottomStatus != null) {
            int i = C684890Qmy.LIZ[slipBottomStatus.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((RecordZoomComponent) aObjectS350S0200000_16.l0).E0(((InterfaceC688630Qt0) aObjectS350S0200000_16.l1).Ph1());
                    return;
                }
                return;
            }
            ((RecordZoomComponent) aObjectS350S0200000_16.l0).E0(false);
        }
    }

    public static final void onChanged$45(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((RecordStickerLogicComponent) aObjectS350S0200000_16.l0).F1((C0R8K) aObjectS350S0200000_16.l1);
            ((RecordStickerLogicComponent) aObjectS350S0200000_16.l0).q1().cY0().removeObserver(aObjectS350S0200000_16);
        }
    }

    public static final void onChanged$46(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aObjectS350S0200000_16.l0;
            RunnableC699170RNw runnableC699170RNw = recordStickerLogicComponent.Q4;
            if (runnableC699170RNw != null) {
                QmiHandler.removeCallbacks2(recordStickerLogicComponent.C(), runnableC699170RNw);
            }
            ((RecordStickerLogicComponent) aObjectS350S0200000_16.l0).T0().xb0().LIZ(aObjectS350S0200000_16);
            ((Function0) aObjectS350S0200000_16.l1).invoke();
        }
    }

    public static final void onChanged$48(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = ((InterfaceC697230RGk) aObjectS350S0200000_16.l0).findStickerHandler(AFLambdaS371S0000000_16.get$arr$(371));
        if (!(interfaceC700170RRsFindStickerHandler instanceof C532860KoL)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        C532860KoL c532860KoL = (C532860KoL) interfaceC700170RRsFindStickerHandler;
        if (c532860KoL != null) {
            final ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16((AwemeStickerPanelUiComponent) aObjectS350S0200000_16.l1, 839);
            InterfaceC532870KoM interfaceC532870KoM = new InterfaceC532870KoM(aLambdaS900S0100000_16) { // from class: X.0QtZ
                public final Function1<C688970QtY, C688970QtY> LIZ;
                public Effect LIZIZ;
                public C688970QtY LIZJ;

                @Override // X.InterfaceC532870KoM
                public final List<String> LIZ() {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"forbid_speed_bar", "audio_graph"});
                }

                @Override // X.InterfaceC532870KoM
                public final void LIZIZ() {
                    C688970QtY c688970QtY;
                    if (this.LIZIZ != null && (c688970QtY = this.LIZJ) != null) {
                        this.LIZ.invoke(c688970QtY);
                    }
                    this.LIZIZ = null;
                    this.LIZJ = null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(aLambdaS900S0100000_16, "setRecordSpeedState");
                    this.LIZ = aLambdaS900S0100000_16;
                }

                @Override // X.InterfaceC532870KoM
                public final void LIZJ(C700330RSi session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    C688970QtY c688970QtYInvoke = this.LIZ.invoke(new C688970QtY(false, null, 3));
                    if (this.LIZIZ == null) {
                        this.LIZJ = c688970QtYInvoke;
                    }
                    this.LIZIZ = session.LIZ;
                }
            };
            if (!((ArrayList) c532860KoL.b).contains(interfaceC532870KoM)) {
                ((ArrayList) c532860KoL.b).add(interfaceC532870KoM);
            }
        }
    }

    public static final void onChanged$49(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        ((AwemeStickerPanelUiComponent) aObjectS350S0200000_16.l0).H = FamiliarRecordPageUtil.LJIILIIL((CharSequence) ((C686210Qp6) obj).LJI);
        if (C0RQX.LJJJI(C700060RRh.LIZLLL((InterfaceC697230RGk) aObjectS350S0200000_16.l1))) {
            AwemeStickerPanelUiComponent awemeStickerPanelUiComponent = (AwemeStickerPanelUiComponent) aObjectS350S0200000_16.l0;
            if (awemeStickerPanelUiComponent.H) {
                MicStickerAudioController micStickerAudioController = awemeStickerPanelUiComponent.E;
                if (micStickerAudioController != null) {
                    micStickerAudioController.LIZLLL(C0R6C.LIZ);
                    return;
                }
                return;
            }
            MicStickerAudioController micStickerAudioController2 = awemeStickerPanelUiComponent.E;
            if (micStickerAudioController2 == null) {
                return;
            }
            micStickerAudioController2.LIZIZ(C0R6A.LIZ);
        }
    }

    public static final void onChanged$5(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        C685330Qng c685330Qng = (C685330Qng) ((C685260QnZ) aObjectS350S0200000_16.l0).LIZLLL.getValue();
        if (!Intrinsics.areEqual(Boolean.valueOf(c685330Qng.e), bool)) {
            Intrinsics.checkNotNull(bool);
            c685330Qng.e = bool.booleanValue();
            ((InterfaceC685340Qnh) ((ObjectContainer) aObjectS350S0200000_16.l1).LJII(null, InterfaceC685340Qnh.class)).ue(c685330Qng);
        }
    }

    public static final void onChanged$50(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        MicStickerAudioController micStickerAudioController;
        if (((Boolean) obj).booleanValue() && C0RQX.LJJJI(C700060RRh.LIZLLL((InterfaceC697230RGk) aObjectS350S0200000_16.l0)) && (micStickerAudioController = ((AwemeStickerPanelUiComponent) aObjectS350S0200000_16.l1).E) != null) {
            micStickerAudioController.LIZLLL(C0R6B.LIZ);
        }
    }

    public static final void onChanged$59(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) aObjectS350S0200000_16.l0;
        if (interfaceC689590QuY != null && interfaceC689590QuY.ck()) {
            return;
        }
        InterfaceC691220QxB interfaceC691220QxB = ((BeautyConfig) aObjectS350S0200000_16.l1).o;
        if (interfaceC691220QxB != null) {
            interfaceC691220QxB.LIZJ(4);
        }
        ((BeautyConfig) aObjectS350S0200000_16.l1).LJJJJJL(false);
        ((BeautyConfig) aObjectS350S0200000_16.l1).getClass();
    }

    public static final void onChanged$62(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        TextView textView;
        Integer num = (Integer) obj;
        XmojiRecordView xmojiRecordView = (XmojiRecordView) aObjectS350S0200000_16.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        xmojiRecordView.getClass();
        boolean z = true;
        if (iIntValue != 1 && iIntValue != 2) {
            z = false;
        }
        xmojiRecordView.g = z;
        xmojiRecordView.invalidate();
        ((XmojiFaceMainScene) aObjectS350S0200000_16.l1).i = num.intValue();
        if (num.intValue() != 0 && (textView = ((XmojiFaceMainScene) aObjectS350S0200000_16.l1).g) != null) {
            textView.setText((CharSequence) null);
        }
    }

    public static final void onChanged$68(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C694510R5y c694510R5yU7;
        if (((Boolean) obj).booleanValue()) {
            StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent = (StoryBaseRecordBottomTabComponent) aObjectS350S0200000_16.l0;
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) storyBaseRecordBottomTabComponent.findReadyComponent(storyBaseRecordBottomTabComponent, InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 == null || (c694510R5yU7 = interfaceC688630Qt0.U7()) == null || !Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE)) {
                C1382280lxv.LJ((AbstractC2274651Dts) aObjectS350S0200000_16.l1, "RecordBottomTabScene");
                return;
            }
        }
        C1382280lxv.LIZIZ((AbstractC2274651Dts) aObjectS350S0200000_16.l1, "RecordBottomTabScene");
    }

    public static final void onChanged$72(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        InterfaceC692890Qzs interfaceC692890Qzs;
        C692300Qyv c692300QyvIsRecording;
        if (obj == AIGCSyncEffectRecordState.START_GENERATING && (interfaceC692890Qzs = (InterfaceC692890Qzs) aObjectS350S0200000_16.l0) != null && (c692300QyvIsRecording = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE)) {
            RecordDockBarHandsFreeSlotItem recordDockBarHandsFreeSlotItem = (RecordDockBarHandsFreeSlotItem) aObjectS350S0200000_16.l1;
            InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) recordDockBarHandsFreeSlotItem.f.getValue(recordDockBarHandsFreeSlotItem, RecordDockBarHandsFreeSlotItem.j[1]);
            if (interfaceC684770Qmm != null) {
                interfaceC684770Qmm.WT0();
            }
        }
    }

    public static final void onChanged$73(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        InterfaceC692890Qzs interfaceC692890Qzs;
        C692300Qyv c692300QyvIsRecording;
        if (obj == UnifyAIGCEffectState.AIGC_START && (interfaceC692890Qzs = (InterfaceC692890Qzs) aObjectS350S0200000_16.l0) != null && (c692300QyvIsRecording = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE)) {
            RecordDockBarHandsFreeSlotItem recordDockBarHandsFreeSlotItem = (RecordDockBarHandsFreeSlotItem) aObjectS350S0200000_16.l1;
            InterfaceC684770Qmm interfaceC684770Qmm = (InterfaceC684770Qmm) recordDockBarHandsFreeSlotItem.f.getValue(recordDockBarHandsFreeSlotItem, RecordDockBarHandsFreeSlotItem.j[1]);
            if (interfaceC684770Qmm != null) {
                interfaceC684770Qmm.WT0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        List<String> list;
        SavePhotoStickerInfo savePhotoStickerInfoJc0;
        C0R50 c0r50 = (C0R50) obj;
        Effect effect = (Effect) ((StickerCoreLogicComponent) aObjectS350S0200000_16.l0).B().stickerChanges().LJIJJ().getValue();
        if (c0r50 != null) {
            c0r50.LIZIZ = effect;
            RecordStickerCoreInfo recordStickerCoreInfoU0 = null;
            if (C0RQX.LJIIL(effect)) {
                list = ((StickerCoreLogicComponent) aObjectS350S0200000_16.l0).H;
            } else {
                list = null;
            }
            List<String> list2 = ((StickerCoreLogicComponent) aObjectS350S0200000_16.l0).H;
            if (C0RQX.LJJIJ(effect)) {
                savePhotoStickerInfoJc0 = ((StickerCoreLogicComponent) aObjectS350S0200000_16.l0).d.jc0();
            } else {
                savePhotoStickerInfoJc0 = null;
            }
            StickerCoreLogicComponent stickerCoreLogicComponent = (StickerCoreLogicComponent) aObjectS350S0200000_16.l0;
            if (stickerCoreLogicComponent.g.LJIIL) {
                recordStickerCoreInfoU0 = stickerCoreLogicComponent.U0();
            }
            c0r50.LJ = new C0R53(list, list2, savePhotoStickerInfoJc0, recordStickerCoreInfoU0);
        }
        if (effect != null && C0RQX.LJJJJ(effect)) {
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).hn(false);
        }
    }

    public static final void onChanged$10(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pinStickers:effectId:");
        sb.append(((Effect) aObjectS350S0200000_16.l0).getEffectId());
        c743850Szs.LJIILLIIL("RecordFlashMob", "requestBindEffect", StringBuilderCache.release(sb));
        InterfaceC688630Qt0 interfaceC688630Qt0LLLIIL = ((RecordFlashMobStickerScene) aObjectS350S0200000_16.l1).LLLIIL();
        if (interfaceC688630Qt0LLLIIL != null) {
            C700060RRh.LJFF(interfaceC688630Qt0LLLIIL, CollectionsKt__CollectionsJVMKt.listOf((Effect) aObjectS350S0200000_16.l0), true, true, null, 0, null, null, false, null, null, 16376);
        }
        InterfaceC688630Qt0 interfaceC688630Qt0LLLIIL2 = ((RecordFlashMobStickerScene) aObjectS350S0200000_16.l1).LLLIIL();
        if (interfaceC688630Qt0LLLIIL2 != null) {
            interfaceC688630Qt0LLLIIL2.G9(true);
        }
    }

    public static final void onChanged$15(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ != null) {
                if (bool.booleanValue()) {
                    AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aObjectS350S0200000_16.l1;
                    AbstractC687310Qqs abstractC687310Qqs = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                    Intrinsics.checkNotNull(abstractC687310Qqs);
                    abstractC2274651Dts.show(abstractC687310Qqs);
                    AbstractC687310Qqs abstractC687310Qqs2 = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                    if (abstractC687310Qqs2 != null) {
                        abstractC687310Qqs2.show();
                        return;
                    }
                    return;
                }
                AbstractC687310Qqs abstractC687310Qqs3 = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                if (abstractC687310Qqs3 != null) {
                    abstractC687310Qqs3.hide();
                }
                AbstractC2274651Dts abstractC2274651Dts2 = (AbstractC2274651Dts) aObjectS350S0200000_16.l1;
                AbstractC687310Qqs abstractC687310Qqs4 = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                Intrinsics.checkNotNull(abstractC687310Qqs4);
                abstractC2274651Dts2.hide(abstractC687310Qqs4);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$17(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        DyLiteParams dyLiteParams;
        if (!((Boolean) obj).booleanValue()) {
            C0R8K c0r8k = (C0R8K) ((InterfaceC688630Qt0) aObjectS350S0200000_16.l0).uh().LIZLLL();
            if ((c0r8k instanceof C700330RSi) && (dyLiteParams = ((C0R2L) aObjectS350S0200000_16.l1).getShortVideoContext().x6) != null && Intrinsics.areEqual(dyLiteParams.isThemeRecord(), Boolean.TRUE)) {
                C0R2L c0r2l = (C0R2L) aObjectS350S0200000_16.l1;
                ((InterfaceC690730QwO) c0r2l.i.getValue(c0r2l, C0R2L.r[2])).Uf(((C700330RSi) c0r8k).LIZ.getHint());
            }
        }
    }

    public static final void onChanged$27(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        ScanTagScene scanTagScene = (ScanTagScene) aObjectS350S0200000_16.l0;
        float fDip2Px = UIUtils.dip2Px(((View) aObjectS350S0200000_16.l1).getContext(), 12.0f);
        float width = ((View) aObjectS350S0200000_16.l1).getWidth() - UIUtils.dip2Px(((View) aObjectS350S0200000_16.l1).getContext(), 24.0f);
        int height = ((View) aObjectS350S0200000_16.l1).getHeight();
        Intrinsics.checkNotNull((Integer) obj);
        scanTagScene.i = new RectF(fDip2Px, 0.0f, width, (height - r8.intValue()) - UIUtils.dip2Px(((View) aObjectS350S0200000_16.l1).getContext(), 52.0f));
    }

    public static final void onChanged$29(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Effect effect = (Effect) obj;
        if (!C699860RQn.LJIJJ(effect)) {
            if (effect != null && !C0RQX.LJJIIJZLJL(effect) && !C699860RQn.LJIIJJI(effect) && !effect.isBusiness() && C0RQX.LJJIIZ(effect)) {
                return;
            }
            C0RGA c0rga = (C0RGA) ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LJII.getValue();
            if (c0rga != null && c0rga.LIZ(effect)) {
                return;
            }
            RecordStickerMusicChangeHandler recordStickerMusicChangeHandler = (RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0;
            MapModeKtxKt.runOnUiThread(recordStickerMusicChangeHandler, 0L, new ALambdaS290S0300000_16(recordStickerMusicChangeHandler, effect, (InterfaceC688630Qt0) aObjectS350S0200000_16.l1, 26));
        }
    }

    public static final void onChanged$33(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        String string = ((C686210Qp6) obj).LJI.toString();
        if (!Intrinsics.areEqual(string, ((MainRecordActivityDelegateComponent) aObjectS350S0200000_16.l0).getContext().getString(R.string.__res_0x7f117428)) && !Intrinsics.areEqual(string, ((MainRecordActivityDelegateComponent) aObjectS350S0200000_16.l0).getContext().getString(R.string.__res_0x7f11742a)) && !Intrinsics.areEqual(string, ((MainRecordActivityDelegateComponent) aObjectS350S0200000_16.l0).getContext().getString(R.string.__res_0x7f117429)) && !Intrinsics.areEqual(string, ((MainRecordActivityDelegateComponent) aObjectS350S0200000_16.l0).getContext().getString(R.string.__res_0x7f117445))) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) aObjectS350S0200000_16.l1;
        if (interfaceC688630Qt0 != null) {
            interfaceC688630Qt0.A21(z);
        }
    }

    public static final void onChanged$35(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Object obj2;
        String str;
        C686210Qp6 c686210Qp6 = (C686210Qp6) obj;
        RecordPermissionComponent recordPermissionComponent = (RecordPermissionComponent) aObjectS350S0200000_16.l0;
        RecordPermissionScene recordPermissionScene = recordPermissionComponent.p;
        if (recordPermissionScene != null) {
            AbstractC2274651Dts abstractC2274651Dts = recordPermissionComponent.b;
            Intrinsics.checkNotNull(recordPermissionScene);
            if (abstractC2274651Dts.isShowing(recordPermissionScene) && ((InterfaceC689590QuY) aObjectS350S0200000_16.l1).uQ()) {
                if (c686210Qp6 != null) {
                    obj2 = c686210Qp6.LJI;
                } else {
                    obj2 = null;
                }
                if (Intrinsics.areEqual(obj2, C739390Ssg.LIZJ(R.string.__res_0x7f117428))) {
                    str = "video_15";
                } else if (Intrinsics.areEqual(obj2, C739390Ssg.LIZJ(R.string.__res_0x7f11742a))) {
                    str = "video_60";
                } else if (Intrinsics.areEqual(obj2, C739390Ssg.LIZJ(R.string.__res_0x7f117429))) {
                    str = "video_180";
                } else {
                    str = "";
                }
                Lazy lazy = CreativePermissionMob.LIZ;
                RecordPermissionComponent recordPermissionComponent2 = (RecordPermissionComponent) aObjectS350S0200000_16.l0;
                CreativePermissionMob.LIZJ(recordPermissionComponent2.e, recordPermissionComponent2.getShortVideoContext().getEditReportModel().getEnterFrom(), null, str);
            }
        }
    }

    public static final void onChanged$38(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        TimeSpeedModelExtension timeSpeedModelExtensionLJIIJ;
        String str;
        ToolsLogBusiness.XBIZ xbiz = ToolsLogBusiness.XBIZ.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPhotoTakenEvent  ");
        sb.append(((InterfaceC692890Qzs) aObjectS350S0200000_16.l0).rY().LIZLLL());
        C1G59.LJIILIIL(xbiz, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPhotoTakenEvent ");
        sb2.append(GsonUtil.toJson(obj));
        C1G59.LJIILIIL(xbiz, StringBuilderCache.release(sb2));
        ShortVideoContext shortVideoContext = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).getShortVideoContext();
        if (shortVideoContext != null && (timeSpeedModelExtensionLJIIJ = shortVideoContext.LJIIJ()) != null && (str = timeSpeedModelExtensionLJIIJ.recordMp4Path) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onPhotoTakenEvent path=");
            sb3.append(str);
            C1G59.LJIILIIL(xbiz, StringBuilderCache.release(sb3));
        }
    }

    public static final void onChanged$39(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        TimeSpeedModelExtension timeSpeedModelExtensionLJIIJ;
        String str;
        String str2;
        boolean zAreEqual = Intrinsics.areEqual(((InterfaceC692890Qzs) aObjectS350S0200000_16.l0).rY().LIZLLL(), Boolean.TRUE);
        ArrayList arrayList = new ArrayList();
        ShortVideoContext shortVideoContext = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).getShortVideoContext();
        if (shortVideoContext != null && (timeSpeedModelExtensionLJIIJ = shortVideoContext.LJIIJ()) != null && (str = timeSpeedModelExtensionLJIIJ.recordMp4Path) != null) {
            CreationXBizRecordComponent creationXBizRecordComponent = (CreationXBizRecordComponent) aObjectS350S0200000_16.l1;
            arrayList.add(str);
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
            ShortVideoContext shortVideoContext2 = creationXBizRecordComponent.getShortVideoContext();
            if (shortVideoContext2 == null || (str2 = shortVideoContext2.F) == null) {
                str2 = "error";
            }
            XBizEvent.FileEvent.ShootFileEvent.FileType fileType = XBizEvent.FileEvent.ShootFileEvent.FileType.VIDEO;
            String strS0 = creationXBizRecordComponent.s0();
            String strT0 = creationXBizRecordComponent.t0();
            Boolean boolX0 = creationXBizRecordComponent.x0();
            if (boolX0 != null) {
                boolX0.booleanValue();
            }
            XBizEvent.FileEvent.ShootFileEvent shootFileEvent = new XBizEvent.FileEvent.ShootFileEvent(str2, arrayList, fileType, strS0, strT0);
            shootFileEvent.LJI = zAreEqual;
            creationXBizServiceImpl.LIZIZ(shootFileEvent);
        }
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS541S0200000_16((CreationXBizRecordComponent) aObjectS350S0200000_16.l1, (CreationXBizRecordComponent) arrayList, (ArrayList<String>) 81));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS350S0200000_16 r4, java.lang.Object r5) {
        /*
            java.lang.Integer r5 = (java.lang.Integer) r5
            java.lang.Object r0 = r4.l0
            X.0QnZ r0 = (X.C685260QnZ) r0
            kotlin.Lazy r0 = r0.LJIIL
            java.lang.Object r3 = r0.getValue()
            X.0Qng r3 = (X.C685330Qng) r3
            if (r5 == 0) goto L42
            int r0 = r5.intValue()
            if (r0 != 0) goto L2c
            r0 = 2131243664(0x7f083290, float:1.8103754E38)
            r3.c = r0
        L1b:
            java.lang.Object r2 = r4.l1
            com.bytedance.objectcontainer.ObjectContainer r2 = (com.bytedance.objectcontainer.ObjectContainer) r2
            java.lang.Class<X.0Qnh> r1 = X.InterfaceC685340Qnh.class
            r0 = 0
            java.lang.Object r0 = r2.LJII(r0, r1)
            X.0Qnh r0 = (X.InterfaceC685340Qnh) r0
            r0.ue(r3)
            return
        L2c:
            int r1 = r5.intValue()
            r0 = 5
            if (r1 != r0) goto L37
            r0 = 0
            r3.e = r0
            goto L1b
        L37:
            int r1 = r5.intValue()
            r0 = 6
            if (r1 != r0) goto L42
            r0 = 1
            r3.e = r0
            goto L1b
        L42:
            r0 = 2131243667(0x7f083293, float:1.810376E38)
            r3.c = r0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.onChanged$4(Y.AObjectS350S0200000_16, java.lang.Object):void");
    }

    public static final void onChanged$41(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        String str;
        String str2;
        TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) obj;
        if (timeSpeedModelExtension != null && (str = timeSpeedModelExtension.recordMp4Path) != null) {
            CreationXBizRecordComponent creationXBizRecordComponent = (CreationXBizRecordComponent) aObjectS350S0200000_16.l1;
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
            ShortVideoContext shortVideoContext = creationXBizRecordComponent.getShortVideoContext();
            if (shortVideoContext == null || (str2 = shortVideoContext.F) == null) {
                str2 = "error";
            }
            XBizEvent.FileEvent.ShootFileEvent shootFileEvent = new XBizEvent.FileEvent.ShootFileEvent(str2, CollectionsKt__CollectionsKt.arrayListOf(str), XBizEvent.FileEvent.ShootFileEvent.FileType.VIDEO, null, null);
            shootFileEvent.LJII = true;
            creationXBizServiceImpl.LIZIZ(shootFileEvent);
        }
        ToolsLogBusiness.XBIZ xbiz = ToolsLogBusiness.XBIZ.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreationXBizRecordComponent deleteLastSegmentEvent  ");
        sb.append(((InterfaceC692890Qzs) aObjectS350S0200000_16.l0).rY().LIZLLL());
        sb.append(" / ");
        sb.append(GsonUtil.toJson(timeSpeedModelExtension));
        C1G59.LJIILIIL(xbiz, StringBuilderCache.release(sb));
    }

    public static final void onChanged$44(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Ratio ratioM40;
        float fT0;
        if (((RecordZoomComponent) aObjectS350S0200000_16.l0).A0() || ((RecordZoomComponent) aObjectS350S0200000_16.l0).B0()) {
            C692300Qyv<Ratio> c692300Qyv = ((RecordZoomComponent) aObjectS350S0200000_16.l0).p;
            RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) aObjectS350S0200000_16.l1;
            if (recordRatioApiComponent != null) {
                ratioM40 = recordRatioApiComponent.M40();
            } else {
                ratioM40 = null;
            }
            c692300Qyv.LJFF(ratioM40);
            if (!((RecordZoomComponent) aObjectS350S0200000_16.l0).s0().l0().getCameraController().LLLIIL()) {
                if (((RecordZoomComponent) aObjectS350S0200000_16.l0).s0().isCameraFacingFront()) {
                    fT0 = 1.0f;
                } else {
                    fT0 = ((RecordZoomComponent) aObjectS350S0200000_16.l0).t0();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ratio zoom :");
                sb.append(fT0);
                Log.d("RecordZoomComponent", StringBuilderCache.release(sb));
                ((RecordZoomComponent) aObjectS350S0200000_16.l0).F0(fT0);
            }
        }
    }

    public static final void onChanged$55(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        int i;
        Pair pair = (Pair) obj;
        RecordHandsFreeScene recordHandsFreeScene = (RecordHandsFreeScene) aObjectS350S0200000_16.l0;
        int i2 = recordHandsFreeScene.d;
        int i3 = 0;
        if (((Boolean) pair.getFirst()).booleanValue()) {
            i = recordHandsFreeScene.c;
        } else {
            i = 0;
        }
        int i4 = i2 + i;
        if (((Boolean) pair.getSecond()).booleanValue()) {
            i3 = recordHandsFreeScene.e;
        }
        int i5 = i4 + i3;
        ViewGroup.LayoutParams layoutParams = ((View) aObjectS350S0200000_16.l1).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        View view = (View) aObjectS350S0200000_16.l1;
        layoutParams2.bottomMargin = i5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    public static final void onChanged$58(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).getShortVideoContext().b.y != 1) {
            if (((Boolean) ToolRecordFixRecordButtonColor.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).he0().getValue(), Boolean.TRUE)) {
                return;
            }
            if (((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).getShortVideoContext().LJJIJIIJIL()) {
                ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).Ie().LIZIZ(false);
            } else {
                ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).Ie().LIZIZ(true);
            }
        }
    }

    public static final void onChanged$6(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        C685330Qng c685330Qng = (C685330Qng) ((C685260QnZ) aObjectS350S0200000_16.l0).LIZLLL.getValue();
        if (!Intrinsics.areEqual(Boolean.valueOf(c685330Qng.e), bool) || !Intrinsics.areEqual(Boolean.valueOf(c685330Qng.n), bool)) {
            Intrinsics.checkNotNull(bool);
            c685330Qng.e = bool.booleanValue();
            c685330Qng.n = bool.booleanValue();
            if (bool.booleanValue()) {
                c685330Qng.h = false;
            }
            ((InterfaceC685340Qnh) ((ObjectContainer) aObjectS350S0200000_16.l1).LJII(null, InterfaceC685340Qnh.class)).ue(c685330Qng);
        }
    }

    public static final void onChanged$60(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        String strT8;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) aObjectS350S0200000_16.l0;
        if (interfaceC689590QuY != null && interfaceC689590QuY.ck()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC689590QuY interfaceC689590QuY2 = (InterfaceC689590QuY) aObjectS350S0200000_16.l0;
            if (interfaceC689590QuY2 != null) {
                strT8 = interfaceC689590QuY2.t8();
            } else {
                strT8 = null;
            }
            if (!((LivePhotoConfig) aObjectS350S0200000_16.l1).LJJJJL(strT8)) {
                InterfaceC691220QxB interfaceC691220QxB = ((LivePhotoConfig) aObjectS350S0200000_16.l1).o;
                if (interfaceC691220QxB != null) {
                    interfaceC691220QxB.LIZJ(4);
                }
                ((LivePhotoConfig) aObjectS350S0200000_16.l1).LJJJJJ(false);
                ((LivePhotoConfig) aObjectS350S0200000_16.l1).w = true;
                return;
            }
            return;
        }
        InterfaceC691220QxB interfaceC691220QxB2 = ((LivePhotoConfig) aObjectS350S0200000_16.l1).o;
        if (interfaceC691220QxB2 != null) {
            interfaceC691220QxB2.LIZJ(4);
        }
        ((LivePhotoConfig) aObjectS350S0200000_16.l1).LJJJJJ(false);
        ((LivePhotoConfig) aObjectS350S0200000_16.l1).w = true;
    }

    public static final void onChanged$61(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C707180Rhp c707180Rhp = (C707180Rhp) obj;
        InfiniSlideUIComponent infiniSlideUIComponent = (InfiniSlideUIComponent) aObjectS350S0200000_16.l0;
        C0UAC c0uac = (C0UAC) aObjectS350S0200000_16.l1;
        infiniSlideUIComponent.t0().changeSlipData(c707180Rhp.LIZ.LIZ);
        if (c707180Rhp.LJFF && c707180Rhp.LJI) {
            if (c0uac.sd().LIZIZ.LJFF.invoke().booleanValue()) {
                infiniSlideUIComponent.t0().scrollGeneralEntrance(c707180Rhp.LIZ.LIZ, null, null, 1, false, false, c707180Rhp.LIZIZ, false);
                return;
            } else {
                infiniSlideUIComponent.t0().scrollGeneralEntrance(c707180Rhp.LIZ.LIZ, null, null, -1, true, false, c707180Rhp.LIZIZ, false);
                return;
            }
        }
        if (c707180Rhp.LIZLLL) {
            return;
        }
        EditSlideScene editSlideSceneT0 = infiniSlideUIComponent.t0();
        C707430RiE<SlipEffect> c707430RiE = c707180Rhp.LIZ;
        editSlideSceneT0.scrollGeneralEntrance(c707430RiE.LIZ, c707430RiE.LIZIZ, null, -1, false, c707180Rhp.LIZJ, c707180Rhp.LIZIZ, c707180Rhp.LJ);
    }

    public static final void onChanged$65(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearRecordData, isRecording onChanged: ");
        sb.append(obj);
        sb.append(", state: ");
        sb.append(((RecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).C.LIZLLL());
        C1G59.LJIILJJIL(aIGCSyncEffect, "RecordAIGCSyncStickerComponent", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(obj, Boolean.TRUE) && ((RecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).C.LIZLLL() == AIGCSyncEffectRecordState.CANCEL) {
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).on0(new C0R50("delete last fragment"));
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).uO(true, false);
            ((RecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).p.LJI(AIGCSyncEffectRecordState.DEFAULT);
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).isRecording().LIZ(aObjectS350S0200000_16);
            ((RecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).getShortVideoContext().LJJLIL(false);
        }
    }

    public static final void onChanged$66(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (!Intrinsics.areEqual(obj, Boolean.TRUE) && ((UnifyRecordAIGCEffectComponent) aObjectS350S0200000_16.l0).z.LIZLLL() == UnifyAIGCEffectState.AIGC_CANCEL) {
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).on0(new C0R50("delete last fragment"));
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).uO(true, false);
            ((UnifyRecordAIGCEffectComponent) aObjectS350S0200000_16.l0).f13964m.LJI(UnifyAIGCEffectState.DEFAULT);
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).isRecording().LIZ(aObjectS350S0200000_16);
        }
    }

    public static final void onChanged$67(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        String uiTag;
        C687530QrE c687530QrE = (C687530QrE) obj;
        KProperty<Object>[] kPropertyArr = C687470Qr8.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottomTabIndexChangeEvent: [fromTag, tag, type] | [");
        CameraShootMode cameraShootMode = c687530QrE.LIZ;
        if (cameraShootMode != null) {
            uiTag = cameraShootMode.getUiTag();
        } else {
            uiTag = null;
        }
        sb.append(uiTag);
        sb.append(", ");
        sb.append(c687530QrE.LIZIZ.getUiTag());
        sb.append(']');
        StringBuilderCache.release(sb);
        CameraShootMode cameraShootMode2 = c687530QrE.LIZ;
        if (cameraShootMode2 != null) {
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) aObjectS350S0200000_16.l0;
            C687470Qr8 c687470Qr8 = (C687470Qr8) aObjectS350S0200000_16.l1;
            if (interfaceC687510QrC.Oc0(cameraShootMode2) || interfaceC687510QrC.V91(cameraShootMode2) || interfaceC687510QrC.DH0(cameraShootMode2)) {
                c687470Qr8.f = cameraShootMode2.getUiTag();
            }
        }
    }

    public static final void onChanged$74(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Intent intent = (Intent) ((Triple) obj).getThird();
        if (intent != null && intent.getBooleanExtra("EXTRA_QUICK_SHOOT_RECOVER_RECORD_TIME", false)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            C1G59.LIZJ(c1339120kqJ, "ZAG-D RecordHandsFreeComponent-recovery record time");
            ((ShortVideoContext) aObjectS350S0200000_16.l0).LJJLJ(15000L);
            C1G59.LJIILIIL(c1339120kqJ, "isTimeChangedByHandsFree：maxDuration=15000");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) aObjectS350S0200000_16.l1;
            if (interfaceC692890Qzs != null) {
                interfaceC692890Qzs.uv0(new C692560QzL(((ShortVideoContext) aObjectS350S0200000_16.l0).b.b));
            }
        }
        ((ShortVideoContext) aObjectS350S0200000_16.l0).LJIJJ().setTimeChangedByHandsFree(Boolean.FALSE);
    }

    public static final void onChanged$75(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C692300Qyv<Boolean> c692300QyvAj0;
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && (c692300QyvAj0 = ((C0RGR) aObjectS350S0200000_16.l0).Aj0()) != null && Intrinsics.areEqual(c692300QyvAj0.getValue(), Boolean.TRUE)) {
            ((RecordMusicPanelScene) aObjectS350S0200000_16.l1).b.hide();
        } else {
            if (!((RecordMusicPanelScene) aObjectS350S0200000_16.l1).f14015t || !Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            ((RecordMusicPanelScene) aObjectS350S0200000_16.l1).LLJLLL();
            ((RecordMusicPanelScene) aObjectS350S0200000_16.l1).LLJJIJIIJIL();
        }
    }

    public static final void onChanged$76(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C0RGC stickerSearchView;
        MutableLiveData mutableLiveDataLIZLLL;
        Observable<StickerViewState> observableLJLIL;
        Disposable disposableSubscribe;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C0ROC c0rocA = ((C0RHL) aObjectS350S0200000_16.l0).A();
            if (c0rocA != null && (observableLJLIL = c0rocA.LJLIL()) != null && (disposableSubscribe = observableLJLIL.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16((RecordOnStickerPanelComponent) aObjectS350S0200000_16.l1, 1303), 79))) != null) {
                ((RecordOnStickerPanelComponent) aObjectS350S0200000_16.l1).i.add(disposableSubscribe);
            }
            C0ROC c0rocA2 = ((C0RHL) aObjectS350S0200000_16.l0).A();
            if (c0rocA2 != null && (stickerSearchView = c0rocA2.getStickerSearchView()) != null && (mutableLiveDataLIZLLL = stickerSearchView.LIZLLL()) != null) {
                RecordOnStickerPanelComponent recordOnStickerPanelComponent = (RecordOnStickerPanelComponent) aObjectS350S0200000_16.l1;
                mutableLiveDataLIZLLL.observe(recordOnStickerPanelComponent, new C505360Jl5(new ALambdaS896S0100000_12(recordOnStickerPanelComponent, 1130)));
            }
            ((C0RHL) aObjectS350S0200000_16.l0).Kf().LIZ(aObjectS350S0200000_16);
        }
    }

    public static final void onChanged$77(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).LLL()) {
            if (obj == SlipBottomStatus.GONE) {
                ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).LLLII();
                boolean zLLLIIIIL = ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).LLLIIIIL();
                AllInOneRecordControlProgressScene allInOneRecordControlProgressScene = (AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0;
                float f = allInOneRecordControlProgressScene.L;
                if (f >= 0.0f) {
                    if (zLLLIIIIL) {
                        StyleTextView styleTextView = allInOneRecordControlProgressScene.r;
                        if (styleTextView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            AllInOneRecordControlProgressScene allInOneRecordControlProgressScene2 = (AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0;
                            sb.append(allInOneRecordControlProgressScene2.LLJJIJIL((int) allInOneRecordControlProgressScene2.L));
                            sb.append(" / ");
                            sb.append(((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).K);
                            styleTextView.setText(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    StyleTextView styleTextView2 = allInOneRecordControlProgressScene.r;
                    if (styleTextView2 == null) {
                        return;
                    }
                    styleTextView2.setText(allInOneRecordControlProgressScene.LLJLLIL(f));
                    return;
                }
                return;
            }
            if (!((InterfaceC688630Qt0) aObjectS350S0200000_16.l1).Ph1()) {
                return;
            }
            ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).LLLFF();
        }
    }

    public static final void onChanged$78(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).getShortVideoContext().b.y != 1) {
            if (((Boolean) ToolRecordFixRecordButtonColor.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).he0().getValue(), Boolean.TRUE)) {
                return;
            }
            if (((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).getShortVideoContext().LJJIJIIJIL()) {
                ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).Ie().LIZIZ(false);
            } else {
                ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).Ie().LIZIZ(true);
            }
        }
    }

    public static final void onChanged$8(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ != null) {
                if (bool.booleanValue()) {
                    AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aObjectS350S0200000_16.l1;
                    AbstractC687310Qqs abstractC687310Qqs = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                    Intrinsics.checkNotNull(abstractC687310Qqs);
                    abstractC2274651Dts.show(abstractC687310Qqs);
                    AbstractC687310Qqs abstractC687310Qqs2 = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                    if (abstractC687310Qqs2 != null) {
                        abstractC687310Qqs2.show();
                        return;
                    }
                    return;
                }
                AbstractC687310Qqs abstractC687310Qqs3 = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                if (abstractC687310Qqs3 != null) {
                    abstractC687310Qqs3.hide();
                }
                AbstractC2274651Dts abstractC2274651Dts2 = (AbstractC2274651Dts) aObjectS350S0200000_16.l1;
                AbstractC687310Qqs abstractC687310Qqs4 = ((C687430Qr4) aObjectS350S0200000_16.l0).LIZIZ;
                Intrinsics.checkNotNull(abstractC687310Qqs4);
                abstractC2274651Dts2.hide(abstractC687310Qqs4);
            }
        }
    }

    public static final void onChanged$9(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Object obj2;
        String str;
        C686210Qp6 c686210Qp6 = (C686210Qp6) obj;
        ECRecordPermissionComponentV2 eCRecordPermissionComponentV2 = (ECRecordPermissionComponentV2) aObjectS350S0200000_16.l0;
        ECRecordPermissionSceneV2 eCRecordPermissionSceneV2 = eCRecordPermissionComponentV2.p;
        if (eCRecordPermissionSceneV2 != null) {
            AbstractC2274651Dts abstractC2274651Dts = eCRecordPermissionComponentV2.b;
            Intrinsics.checkNotNull(eCRecordPermissionSceneV2);
            if (abstractC2274651Dts.isShowing(eCRecordPermissionSceneV2) && ((InterfaceC689590QuY) aObjectS350S0200000_16.l1).uQ()) {
                if (c686210Qp6 != null) {
                    obj2 = c686210Qp6.LJI;
                } else {
                    obj2 = null;
                }
                if (Intrinsics.areEqual(obj2, C739390Ssg.LIZJ(R.string.__res_0x7f117428))) {
                    str = "video_15";
                } else if (Intrinsics.areEqual(obj2, C739390Ssg.LIZJ(R.string.__res_0x7f11742a))) {
                    str = "video_60";
                } else if (Intrinsics.areEqual(obj2, C739390Ssg.LIZJ(R.string.__res_0x7f117429))) {
                    str = "video_180";
                } else {
                    str = "";
                }
                Lazy lazy = CreativePermissionMob.LIZ;
                ECRecordPermissionComponentV2 eCRecordPermissionComponentV22 = (ECRecordPermissionComponentV2) aObjectS350S0200000_16.l0;
                CreativePermissionMob.LIZJ(eCRecordPermissionComponentV22.e, eCRecordPermissionComponentV22.getShortVideoContext().getEditReportModel().getEnterFrom(), null, str);
            }
        }
    }

    public static final void onChanged$22(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        String label;
        InterfaceC683340QkT interfaceC683340QkT;
        C687530QrE c687530QrE = (C687530QrE) obj;
        if (((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(c687530QrE.LIZ) && !((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(c687530QrE.LIZIZ) && (interfaceC683340QkT = ((RecordFollowingShootComponent) aObjectS350S0200000_16.l1).u0().f12484m) != null) {
            interfaceC683340QkT.hide();
        }
        RecordFollowingShootComponent recordFollowingShootComponent = (RecordFollowingShootComponent) aObjectS350S0200000_16.l1;
        if (!recordFollowingShootComponent.G && c687530QrE.LIZ != null && Intrinsics.areEqual(recordFollowingShootComponent.f.LIZLLL(), Boolean.TRUE)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shootModeSwitchState -> from: ");
            CameraShootMode cameraShootMode = c687530QrE.LIZ;
            if (cameraShootMode == null || (label = cameraShootMode.getLabel()) == null) {
                label = "";
            }
            sb.append(label);
            sb.append(", to: ");
            sb.append(c687530QrE.LIZIZ.getLabel());
            ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
            ((RecordFollowingShootComponent) aObjectS350S0200000_16.l1).z = true;
            if (((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(c687530QrE.LIZ) && !((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(c687530QrE.LIZIZ)) {
                RecordFollowingShootComponent recordFollowingShootComponent2 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l1;
                if (!recordFollowingShootComponent2.q) {
                    recordFollowingShootComponent2.NL0();
                }
                ((RecordFollowingShootComponent) aObjectS350S0200000_16.l1).rH0();
                ((RecordFollowingShootComponent) aObjectS350S0200000_16.l1).u0().LLJJIJIL(-1, false, false);
                return;
            }
            if (((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(c687530QrE.LIZ) || !((InterfaceC687510QrC) aObjectS350S0200000_16.l0).Oc0(c687530QrE.LIZIZ)) {
                return;
            }
            RecordTrendsShootDragScene.LLJLIL(((RecordFollowingShootComponent) aObjectS350S0200000_16.l1).u0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$23(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        RecordFollowingShootComponent recordFollowingShootComponent = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
        if (!recordFollowingShootComponent.G) {
            if (recordFollowingShootComponent.r == 1) {
                recordFollowingShootComponent.u0().LLJJIJIL(-1, true, false);
            }
            InterfaceC683340QkT interfaceC683340QkT = ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).u0().f12484m;
            if (interfaceC683340QkT != null) {
                interfaceC683340QkT.hide();
            }
            RecordFollowingShootComponent recordFollowingShootComponent2 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
            if (recordFollowingShootComponent2.r == 3) {
                recordFollowingShootComponent2.t0(true);
            }
            Long lValueOf = null;
            if (Intrinsics.areEqual(((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).f.LIZLLL(), Boolean.TRUE)) {
                DemonstrationContent demonstrationContent = ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).f12481J;
                if (demonstrationContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
                    demonstrationContent = null;
                }
                Long totalDuration = demonstrationContent.getTotalDuration();
                if (totalDuration != null) {
                    RecordFollowingShootComponent recordFollowingShootComponent3 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
                    RecordFollowingShootComponent.I0(recordFollowingShootComponent3.getShortVideoContext(), totalDuration.longValue(), (InterfaceC692890Qzs) aObjectS350S0200000_16.l1);
                }
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preStartRecordEvent-> ready to stopPrePlay, curRecordDuration: ");
            C692560QzL c692560QzL = (C692560QzL) ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).ac0().LJ;
            if (c692560QzL != null) {
                lValueOf = Long.valueOf(c692560QzL.LIZ);
            }
            sb.append(lValueOf);
            ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
            ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).rH0();
        }
    }

    public static final void onChanged$24(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).z0()) {
            RecordFollowingShootComponent recordFollowingShootComponent = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
            recordFollowingShootComponent.getClass();
            recordFollowingShootComponent.whenReady(recordFollowingShootComponent, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(205));
            recordFollowingShootComponent.whenReady(recordFollowingShootComponent, EditStickerAdaptApi.class, AFLambdaS371S0000000_16.get$arr$(206));
            DemonstrationContent demonstrationContent = null;
            if (bool.booleanValue()) {
                DemonstrationContent demonstrationContent2 = ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).f12481J;
                if (demonstrationContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
                    demonstrationContent2 = null;
                }
                Long totalDuration = demonstrationContent2.getTotalDuration();
                if (totalDuration != null) {
                    RecordFollowingShootComponent recordFollowingShootComponent2 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
                    RecordFollowingShootComponent.I0(recordFollowingShootComponent2.getShortVideoContext(), totalDuration.longValue(), (InterfaceC692890Qzs) aObjectS350S0200000_16.l1);
                }
                FollowingShootMobUtils.LIZ("show_small_window", null, ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).getShortVideoContext());
            } else {
                if (((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).getShortVideoContext().i7 > 0) {
                    RecordFollowingShootComponent recordFollowingShootComponent3 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
                    recordFollowingShootComponent3.w = Long.valueOf(recordFollowingShootComponent3.getShortVideoContext().i7);
                }
                RecordFollowingShootComponent recordFollowingShootComponent4 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
                Long l = recordFollowingShootComponent4.w;
                if (l != null) {
                    RecordFollowingShootComponent.I0(recordFollowingShootComponent4.getShortVideoContext(), l.longValue(), (InterfaceC692890Qzs) aObjectS350S0200000_16.l1);
                }
                FollowingShootMobUtils.LIZ("close_small_window", null, ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).getShortVideoContext());
                RecordFollowingShootComponent recordFollowingShootComponent5 = (RecordFollowingShootComponent) aObjectS350S0200000_16.l0;
                if (!recordFollowingShootComponent5.q) {
                    recordFollowingShootComponent5.NL0();
                }
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("followingShotShowingEvent-> isShowing: ");
            sb.append(bool);
            sb.append(", originRecordDuration: ");
            sb.append(((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).w);
            sb.append(", followingDuration: ");
            DemonstrationContent demonstrationContent3 = ((RecordFollowingShootComponent) aObjectS350S0200000_16.l0).f12481J;
            if (demonstrationContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
            } else {
                demonstrationContent = demonstrationContent3;
            }
            sb.append(demonstrationContent.getTotalDuration());
            ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$32(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        String uiTag;
        CameraShootMode cameraShootModeD2;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraMusic music;
        Effect effect = (Effect) obj;
        RecordStickerMusicChangeHandler recordStickerMusicChangeHandler = (RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0;
        FaceStickerBean faceStickerBeanLIZ = C0RV0.LIZ(effect);
        Intrinsics.checkNotNullExpressionValue(faceStickerBeanLIZ, "covert(...)");
        recordStickerMusicChangeHandler.LIZIZ(faceStickerBeanLIZ, ((InterfaceC688630Qt0) aObjectS350S0200000_16.l1).Zm0());
        RecordStickerMusicChangeHandler recordStickerMusicChangeHandler2 = (RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0;
        Intrinsics.checkNotNull(effect);
        ShortVideoContext shortVideoContext = ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LIZIZ;
        recordStickerMusicChangeHandler2.getClass();
        if (C699860RQn.LJIJJ(effect) || C699860RQn.LJIL(effect) || !Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "single_song")) {
            Creation creation = shortVideoContext.U6;
            if ((creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (music = feature.getMusic()) == null || !Intrinsics.areEqual(music.getDisableStartPreplay(), Boolean.TRUE)) && !shortVideoContext.LJLLLL() && !shortVideoContext.b.k && shortVideoContext.LJI().size() <= 0) {
                InterfaceC689590QuY interfaceC689590QuY = ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LJ;
                if (interfaceC689590QuY == null || (uiTag = interfaceC689590QuY.P1()) == null) {
                    InterfaceC687510QrC interfaceC687510QrC = ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LJFF;
                    if (interfaceC687510QrC != null && (cameraShootModeD2 = interfaceC687510QrC.d2()) != null) {
                        uiTag = cameraShootModeD2.getUiTag();
                    } else {
                        uiTag = null;
                    }
                }
                FragmentActivity fragmentActivity = ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LIZ;
                if ((fragmentActivity instanceof C0RZH) && ((AbsActivityAdaptationActivity) fragmentActivity).b && !Intrinsics.areEqual(uiTag, C739390Ssg.LIZJ(R.string.__res_0x7f110e56))) {
                    RecordStickerMusicChangeHandler recordStickerMusicChangeHandler3 = (RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0;
                    recordStickerMusicChangeHandler3.LIZLLL.cJ();
                    if (C701690RXo.LJ().LIZ != null) {
                        recordStickerMusicChangeHandler3.LIZLLL.T5(false);
                        return;
                    }
                    return;
                }
                InterfaceC688550Qss interfaceC688550Qss = ((RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0).LIZJ;
                if (interfaceC688550Qss == null || !interfaceC688550Qss.MC0()) {
                    return;
                }
                RecordStickerMusicChangeHandler recordStickerMusicChangeHandler4 = (RecordStickerMusicChangeHandler) aObjectS350S0200000_16.l0;
                recordStickerMusicChangeHandler4.LIZLLL.cJ();
                if (C701690RXo.LJ().LIZ == null) {
                    return;
                }
                recordStickerMusicChangeHandler4.LIZLLL.T5(false);
            }
        }
    }

    public static final void onChanged$40(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        String str;
        XBizEvent.FileEvent.ShootFileEvent.FileType fileType;
        ShortVideoContext shortVideoContext;
        LivePhotoModel livePhotoModelLJIIJJI;
        String videoPath;
        C0RJX c0rjx = (C0RJX) obj;
        boolean zAreEqual = Intrinsics.areEqual(((InterfaceC692890Qzs) aObjectS350S0200000_16.l0).rY().LIZLLL(), Boolean.TRUE);
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c0rjx.LIZ);
        boolean z = c0rjx instanceof C0RJV;
        if (z && (shortVideoContext = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).getShortVideoContext()) != null && (livePhotoModelLJIIJJI = shortVideoContext.LJIIJJI()) != null && (videoPath = livePhotoModelLJIIJJI.getVideoPath()) != null) {
            arrayListArrayListOf.add(videoPath);
        }
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
        ShortVideoContext shortVideoContext2 = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).getShortVideoContext();
        if (shortVideoContext2 == null || (str = shortVideoContext2.F) == null) {
            str = "error";
        }
        if (c0rjx instanceof C0RJW) {
            fileType = XBizEvent.FileEvent.ShootFileEvent.FileType.PHOTO;
        } else if (z) {
            fileType = XBizEvent.FileEvent.ShootFileEvent.FileType.LIVE_PHOTO;
        } else {
            fileType = XBizEvent.FileEvent.ShootFileEvent.FileType.UNKNOWN;
        }
        String strS0 = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).s0();
        String strT0 = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).t0();
        Boolean boolX0 = ((CreationXBizRecordComponent) aObjectS350S0200000_16.l1).x0();
        if (boolX0 != null) {
            boolX0.booleanValue();
        }
        XBizEvent.FileEvent.ShootFileEvent shootFileEvent = new XBizEvent.FileEvent.ShootFileEvent(str, arrayListArrayListOf, fileType, strS0, strT0);
        shootFileEvent.LJI = zAreEqual;
        creationXBizServiceImpl.LIZIZ(shootFileEvent);
        C2268221DjV.LIZ().LJIJ();
        creationXBizServiceImpl.LIZJ(new ALambdaS290S0300000_16((CreationXBizRecordComponent) aObjectS350S0200000_16.l1, (CreationXBizRecordComponent) c0rjx, (C0RJX) arrayListArrayListOf, (ArrayList<String>) 27));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$51(Y.AObjectS350S0200000_16 r5, java.lang.Object r6) {
        /*
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.sticker.slideslip.StickerViewIndependentOfSlideSlipComponent r1 = (com.ss.android.ugc.aweme.sticker.slideslip.StickerViewIndependentOfSlideSlipComponent) r1
            java.lang.Object r0 = r5.l1
            X.0RHL r0 = (X.C0RHL) r0
            X.0ROC r0 = r0.A()
            r3 = 0
            if (r0 == 0) goto L13
            android.view.View r3 = r0.zo()
        L13:
            X.0QVo r6 = r1.d
            if (r6 == 0) goto Lc0
            if (r3 == 0) goto Lc0
            android.app.Activity r0 = r6.getActivity()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L7f
            android.view.View r1 = com.bytedance.dux.tools.DuxContextExtensionKt.tryGetTopDecorView(r0)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L7f
            r0 = 2131397831(0x7f0a8cc7, float:1.8416442E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Throwable -> L6c
            X.0R00 r2 = (X.C0R00) r2     // Catch: java.lang.Throwable -> L6c
            if (r2 != 0) goto L3d
            if (r1 == 0) goto L7f
            r0 = 2131392542(0x7f0a781e, float:1.8405715E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Throwable -> L6c
            X.0R00 r2 = (X.C0R00) r2     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L7f
        L3d:
            r0 = 2
            int[] r4 = new int[r0]     // Catch: java.lang.Throwable -> L6c
            r0 = 0
            r4[r0] = r0     // Catch: java.lang.Throwable -> L6c
            r1 = 1
            r4[r1] = r0     // Catch: java.lang.Throwable -> L6c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(r2, r4)     // Catch: java.lang.Throwable -> L6c
            android.widget.FrameLayout r0 = r6.b     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L7f
            int r2 = r0.getHeight()     // Catch: java.lang.Throwable -> L6c
            r0 = r4[r1]     // Catch: java.lang.Throwable -> L6c
            int r2 = r2 - r0
            android.widget.FrameLayout r0 = r6.b     // Catch: java.lang.Throwable -> L6c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L6c
            android.content.Context r1 = r0.getContext()     // Catch: java.lang.Throwable -> L6c
            r0 = 1106247680(0x41f00000, float:30.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)     // Catch: java.lang.Throwable -> L6c
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L6c
            int r2 = r2 - r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L6c
            if (r4 == 0) goto L7f
            goto L79
        L6c:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.st.sli3.sti33"
            java.lang.String r2 = "acusv"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            goto L7f
        L79:
            int r0 = r4.intValue()
            if (r0 > 0) goto L93
        L7f:
            android.widget.FrameLayout r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.content.Context r1 = r0.getContext()
            r0 = 1129316352(0x43500000, float:208.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L93:
            android.widget.FrameLayout r0 = r6.b
            if (r0 == 0) goto L9a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L9a:
            android.view.ViewParent r1 = r3.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto La9
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto La9
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r1)
        La9:
            android.widget.FrameLayout r2 = r6.b
            if (r2 == 0) goto Lc0
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -2
            r1.<init>(r0, r0)
            r0 = 80
            r1.gravity = r0
            int r0 = r4.intValue()
            r1.bottomMargin = r0
            r2.addView(r3, r1)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.onChanged$51(Y.AObjectS350S0200000_16, java.lang.Object):void");
    }

    public static final void onChanged$52(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        C2301181EvZ c2301181EvZ;
        Function0<Boolean> function0;
        C2301131EvU c2301131EvU;
        Function0<Boolean> function02;
        C707180Rhp c707180Rhp = (C707180Rhp) obj;
        RecordSlideEffectComponent recordSlideEffectComponent = (RecordSlideEffectComponent) aObjectS350S0200000_16.l0;
        InterfaceC706950RhS interfaceC706950RhS = (InterfaceC706950RhS) aObjectS350S0200000_16.l1;
        recordSlideEffectComponent.I0().changeSlipData(c707180Rhp.LIZ.LIZ);
        if (c707180Rhp.LJFF && c707180Rhp.LJI) {
            C2301191Eva c2301191EvaSd = interfaceC706950RhS.sd();
            if (c2301191EvaSd != null && (c2301131EvU = c2301191EvaSd.LIZIZ) != null && (function02 = c2301131EvU.LJFF) != null && function02.invoke().booleanValue()) {
                recordSlideEffectComponent.I0().scrollGeneralEntrance(c707180Rhp.LIZ.LIZ, null, null, 1, false, false, c707180Rhp.LIZIZ, false);
                return;
            }
            C2301191Eva c2301191EvaSd2 = interfaceC706950RhS.sd();
            if (c2301191EvaSd2 != null && (c2301181EvZ = c2301191EvaSd2.LIZJ) != null && (function0 = c2301181EvZ.LJFF) != null && function0.invoke().booleanValue()) {
                recordSlideEffectComponent.I0().scrollGeneralEntrance(c707180Rhp.LIZ.LIZ, null, null, 0, false, false, c707180Rhp.LIZIZ, false);
                return;
            } else {
                recordSlideEffectComponent.I0().scrollGeneralEntrance(c707180Rhp.LIZ.LIZ, null, null, -1, true, false, c707180Rhp.LIZIZ, false);
                return;
            }
        }
        if (c707180Rhp.LIZLLL) {
            return;
        }
        C707170Rho c707170RhoI0 = recordSlideEffectComponent.I0();
        C707430RiE<SlipEffect> c707430RiE = c707180Rhp.LIZ;
        c707170RhoI0.scrollGeneralEntrance(c707430RiE.LIZ, c707430RiE.LIZIZ, null, -1, false, c707180Rhp.LIZJ, c707180Rhp.LIZIZ, c707180Rhp.LJ);
    }

    public static final void onChanged$56(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        int i;
        int i2;
        Effect effect;
        C0R50 c0r50 = (C0R50) obj;
        if (((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).Ie().LJII() && c0r50.LIZ == 6) {
            return;
        }
        if ((c0r50.LIZJ && (effect = c0r50.LIZIZ) != null && C699860RQn.LJIIJJI(effect)) || (i = c0r50.LIZ) == 10 || i == 9 || !((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).Ie().LJII() || (i2 = c0r50.LIZ) == 5 || i2 == 1) {
            return;
        }
        ProgressSegmentView progressSegmentViewLLLFF = ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).LLLFF();
        if (progressSegmentViewLLLFF != null) {
            progressSegmentViewLLLFF.setVisibility(8);
        }
        ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).LLLLIL();
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            C682680QjP.LIZIZ(((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).Ie());
        } else {
            ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).Ie().setVisibility(8);
        }
        if (!c0r50.LJII) {
            return;
        }
        ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).f91(new C0R5P("stop_record"));
    }

    public static final void onChanged$57(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).LLLLIILLL()) {
            if (obj == SlipBottomStatus.GONE) {
                ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).LLLLJ();
                boolean zLLLLLIL = ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).LLLLLIL();
                QuickShootControlProgressScene quickShootControlProgressScene = (QuickShootControlProgressScene) aObjectS350S0200000_16.l0;
                StyleTextView styleTextView = null;
                if (quickShootControlProgressScene.y1 >= 0.0f) {
                    if (zLLLLLIL) {
                        StyleTextView styleTextView2 = quickShootControlProgressScene.f12875X;
                        if (styleTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
                        } else {
                            styleTextView = styleTextView2;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        QuickShootControlProgressScene quickShootControlProgressScene2 = (QuickShootControlProgressScene) aObjectS350S0200000_16.l0;
                        sb.append(quickShootControlProgressScene2.LLLJIL((int) quickShootControlProgressScene2.y1));
                        sb.append(" / ");
                        sb.append(((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).x1);
                        styleTextView.setText(StringBuilderCache.release(sb));
                        return;
                    }
                    StyleTextView styleTextView3 = quickShootControlProgressScene.f12875X;
                    if (styleTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
                    } else {
                        styleTextView = styleTextView3;
                    }
                    QuickShootControlProgressScene quickShootControlProgressScene3 = (QuickShootControlProgressScene) aObjectS350S0200000_16.l0;
                    styleTextView.setText(quickShootControlProgressScene3.LLLLIILL(quickShootControlProgressScene3.y1));
                    return;
                }
                return;
            }
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) aObjectS350S0200000_16.l1;
            if (interfaceC688630Qt0 == null || !interfaceC688630Qt0.Ph1()) {
                return;
            }
            ((QuickShootControlProgressScene) aObjectS350S0200000_16.l0).LLLLIL();
        }
    }

    public static final void onChanged$63(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).vU0()) {
            ShortVideoContext shortVideoContext = ((UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).getShortVideoContext();
            UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent = (UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0;
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) aObjectS350S0200000_16.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start record, lastMaxRecordDuration: ");
            sb.append(unifyRecordAIGCSyncEffectComponent.C);
            sb.append(", expandRecordDuration: ");
            sb.append(unifyRecordAIGCSyncEffectComponent.B);
            sb.append("， maxDuration ： ");
            sb.append(shortVideoContext.b.b);
            unifyRecordAIGCSyncEffectComponent.N0(StringBuilderCache.release(sb));
            long j = unifyRecordAIGCSyncEffectComponent.C;
            if (j <= 0) {
                j = shortVideoContext.b.b;
            }
            long j2 = j + unifyRecordAIGCSyncEffectComponent.B;
            shortVideoContext.LJJLJ(j2);
            InterfaceC692690QzY interfaceC692690QzY = (InterfaceC692690QzY) unifyRecordAIGCSyncEffectComponent.f13968m.getValue(unifyRecordAIGCSyncEffectComponent, UnifyRecordAIGCSyncEffectComponent.U[7]);
            if (interfaceC692690QzY != null && interfaceC692690QzY.By() > 0) {
                interfaceC692890Qzs.hv(0L);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start record, maxDuration: ");
            sb2.append(j2);
            unifyRecordAIGCSyncEffectComponent.N0(StringBuilderCache.release(sb2));
        }
    }

    public static final void onChanged$64(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        InterfaceC685810QoS interfaceC685810QoS;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        if (!Intrinsics.areEqual(obj, Boolean.TRUE) && ((UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).E.LIZLLL() == UnifyAIGCSyncEffectState.AIGC_CANCEL) {
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).on0(new C0R50("delete last fragment"));
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).uO(true, false);
            ((UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).D.LJI(UnifyAIGCSyncEffectState.DEFAULT);
            if (EnableRecordAIGCEffectPauseMusic.INSTANCE.getEnable()) {
                UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent = (UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0;
                if (unifyRecordAIGCSyncEffectComponent.x && (interfaceC685810QoS = (InterfaceC685810QoS) unifyRecordAIGCSyncEffectComponent.findReadyComponent(unifyRecordAIGCSyncEffectComponent, InterfaceC685810QoS.class)) != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null) {
                    UnifyRecordAIGCSyncEffectComponent unifyRecordAIGCSyncEffectComponent2 = (UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0;
                    unifyRecordAIGCSyncEffectComponent2.N0("stopRecord success, set bgmPlayVolume 1f, startPreplay");
                    VEVolumeParam vEVolumeParam = new VEVolumeParam();
                    vEVolumeParam.b = 1.0f;
                    vEVolumeParam.a = -1;
                    unifyRecordAIGCSyncEffectComponent2.getCameraApiComponent().l0().getMediaController().LJIIJ(vEVolumeParam);
                    interfaceC688810QtIIH0.T5(false);
                }
            }
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).isRecording().LIZ(aObjectS350S0200000_16);
            ((UnifyRecordAIGCSyncEffectComponent) aObjectS350S0200000_16.l0).getShortVideoContext().LJJLIL(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$69(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        C0R58 c0r58 = (C0R58) obj;
        if (c0r58 != null) {
            if (c0r58.LIZIZ == 0 && c0r58.LIZ.isEmpty() && !((StoryBaseRecordChooseMusicComponent) aObjectS350S0200000_16.l0).getShortVideoContext().b.k) {
                z = true;
            } else {
                z = false;
            }
            if (!((Boolean) ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).he0().getValue()).booleanValue()) {
                if (!Intrinsics.areEqual(Boolean.valueOf(z), ((StoryBaseRecordChooseMusicComponent) aObjectS350S0200000_16.l0).z)) {
                    ((StoryBaseRecordChooseMusicComponent) aObjectS350S0200000_16.l0).z = Boolean.valueOf(z);
                } else {
                    return;
                }
            }
            StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent = (StoryBaseRecordChooseMusicComponent) aObjectS350S0200000_16.l0;
            if (storyBaseRecordChooseMusicComponent.getShortVideoContext().LJLLLL()) {
                storyBaseRecordChooseMusicComponent.G50(Boolean.FALSE, null, null, storyBaseRecordChooseMusicComponent.A);
                return;
            }
            storyBaseRecordChooseMusicComponent.e.LJIIIZ.LJFF(Boolean.valueOf(z));
            storyBaseRecordChooseMusicComponent.e.LJFF.LJFF(Boolean.valueOf(z));
            if (z) {
                if (C701690RXo.LJ().LIZ != null) {
                    return;
                }
                storyBaseRecordChooseMusicComponent.s0(null);
            } else {
                if (C701690RXo.LJ().LIZ == null || !storyBaseRecordChooseMusicComponent.getShortVideoContext().LJJJ()) {
                    return;
                }
                storyBaseRecordChooseMusicComponent.s0(C701690RXo.LJ().LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$71(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        Integer value;
        C694510R5y c694510R5yU7;
        C0R58 c0r58 = (C0R58) obj;
        if (c0r58 != null) {
            FaceStickerBean currentSticker = null;
            Object objLJII = ((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            Object objLJII2 = ((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII2).B41(InterfaceC689590QuY.class);
            if (c0r58.LIZ.isEmpty() && c0r58.LIZIZ == 0) {
                if (!((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).LIZIZ().b.k && c0r58.LIZJ) {
                    if (interfaceC688630Qt0 != null) {
                        currentSticker = interfaceC688630Qt0.getCurrentSticker();
                    }
                    if (!C699860RQn.LJIIJ(currentSticker) && !((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).LIZIZ().LJLLLL() && ((Boolean) ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).he0().getValue()).booleanValue()) {
                        if ((interfaceC688630Qt0 == null || (c694510R5yU7 = interfaceC688630Qt0.U7()) == null || !Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE)) && !C701330RWe.LJJJ(((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).LIZIZ())) {
                            RecordAlbumLogicUtils recordAlbumLogicUtils = (RecordAlbumLogicUtils) aObjectS350S0200000_16.l0;
                            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) recordAlbumLogicUtils.f.getValue(recordAlbumLogicUtils, RecordAlbumLogicUtils.h[2]);
                            if (interfaceC687510QrC != null && interfaceC687510QrC.ex0()) {
                                return;
                            }
                            ((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).LIZJ(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (!((Boolean) ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).he0().getValue()).booleanValue() && (value = ((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).c.getValue()) != null && value.intValue() == 4) {
                return;
            }
            ((RecordAlbumLogicUtils) aObjectS350S0200000_16.l0).LIZJ(4);
        }
    }

    public static final void onChanged$79(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        int i;
        int i2;
        Effect effect;
        C0R50 c0r50 = (C0R50) obj;
        if (((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).Ie().LJII() && c0r50.LIZ == 6) {
            return;
        }
        if ((c0r50.LIZJ && (effect = c0r50.LIZIZ) != null && C699860RQn.LJIIJJI(effect)) || (i = c0r50.LIZ) == 10 || i == 9 || !((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).Ie().LJII() || (i2 = c0r50.LIZ) == 5 || i2 == 1) {
            return;
        }
        ProgressSegmentView progressSegmentView = ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).d;
        if (progressSegmentView != null) {
            progressSegmentView.setVisibility(8);
        }
        ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).LLLFF();
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            C682680QjP.LIZIZ(((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).Ie());
        } else {
            ((AllInOneRecordControlProgressScene) aObjectS350S0200000_16.l0).Ie().setVisibility(8);
        }
        if (!c0r50.LJII) {
            return;
        }
        ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).f91(new C0R5P("stop_record"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0174 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$11(Y.AObjectS350S0200000_16 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.onChanged$11(Y.AObjectS350S0200000_16, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$14(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        LivePhotoState livePhotoState = (LivePhotoState) obj;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto status: ");
        sb.append(livePhotoState.name());
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        int i = C691980QyP.LIZ[livePhotoState.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            AwemeLivePhotoComponent awemeLivePhotoComponent = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                            Function1<? super String, Unit> function1 = awemeLivePhotoComponent.v1;
                            if (function1 != null) {
                                function1.invoke(awemeLivePhotoComponent.l);
                            }
                            RecordControlMob.LJI(((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).getActivity(), (ObjectContainer) aObjectS350S0200000_16.l1, new C0R0T(i2, ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).l, 20));
                            C692010QyS c692010QyS = ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).e;
                            T value = c692010QyS.LIZJ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            c692010QyS.LIZ(new C692160Qyh((LivePhotoState) value));
                            return;
                        }
                        return;
                    }
                    ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).getShortVideoContext().LJIIJJI().setOpen(false);
                    ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).A.LJI(Unit.INSTANCE);
                    AwemeLivePhotoComponent awemeLivePhotoComponent2 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                    awemeLivePhotoComponent2.U.setValue(Long.valueOf(awemeLivePhotoComponent2.R));
                    return;
                }
                AwemeLivePhotoComponent awemeLivePhotoComponent3 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                awemeLivePhotoComponent3.getClass();
                if (RecordRatioUtils.LIZIZ(awemeLivePhotoComponent3.getShortVideoContext()) && awemeLivePhotoComponent3.Z0() != null) {
                    RecordRatioApiComponent recordRatioApiComponentZ0 = awemeLivePhotoComponent3.Z0();
                    if (recordRatioApiComponentZ0 != null) {
                        float fAu = recordRatioApiComponentZ0.Au();
                        int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
                        if (iArrLJIIJJI != null && iArrLJIIJJI.length >= 2) {
                            awemeLivePhotoComponent3.F.setVideoWidth(iArrLJIIJJI[0]);
                            awemeLivePhotoComponent3.F.setVideoHeight((int) (iArrLJIIJJI[0] / fAu));
                        }
                    }
                } else {
                    int[] iArrLJIIJJI2 = C704590Rde.LJIIJJI();
                    if (iArrLJIIJJI2 != null && iArrLJIIJJI2.length >= 2) {
                        awemeLivePhotoComponent3.F.setVideoWidth(iArrLJIIJJI2[0]);
                        awemeLivePhotoComponent3.F.setVideoHeight(iArrLJIIJJI2[1]);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("livephoto status: video path ");
                sb2.append(((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).F.getVideoPath());
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb2));
                return;
            }
            if (RecordLivePhotoShootButtonStyleB.LIZ() && !Intrinsics.areEqual(((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).G.LIZLLL(), Boolean.TRUE)) {
                if (C701330RWe.LJJLI(((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).getShortVideoContext())) {
                    AwemeLivePhotoComponent awemeLivePhotoComponent4 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                    InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) awemeLivePhotoComponent4.findReadyComponent(awemeLivePhotoComponent4, InterfaceC690730QwO.class);
                    if (interfaceC690730QwO != null) {
                        interfaceC690730QwO.R7(1000, true);
                    }
                } else {
                    AwemeLivePhotoComponent awemeLivePhotoComponent5 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                    InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) awemeLivePhotoComponent5.findReadyComponent(awemeLivePhotoComponent5, InterfaceC687510QrC.class);
                    if (interfaceC687510QrC != null && interfaceC687510QrC.pY()) {
                        AwemeLivePhotoComponent awemeLivePhotoComponent6 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                        InterfaceC690730QwO interfaceC690730QwO2 = (InterfaceC690730QwO) awemeLivePhotoComponent6.findReadyComponent(awemeLivePhotoComponent6, InterfaceC690730QwO.class);
                        if (interfaceC690730QwO2 != null) {
                            interfaceC690730QwO2.R7(1, true);
                        }
                    } else {
                        AwemeLivePhotoComponent awemeLivePhotoComponent7 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
                        InterfaceC690730QwO interfaceC690730QwO3 = (InterfaceC690730QwO) awemeLivePhotoComponent7.findReadyComponent(awemeLivePhotoComponent7, InterfaceC690730QwO.class);
                        if (interfaceC690730QwO3 != null) {
                            interfaceC690730QwO3.jf();
                        }
                    }
                }
            }
            AwemeLivePhotoComponent awemeLivePhotoComponent8 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
            if (!awemeLivePhotoComponent8.L) {
                awemeLivePhotoComponent8.I.getClass();
                C694900R7l.LIZLLL(false);
            }
            ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).A.LJI(Unit.INSTANCE);
            return;
        }
        if (RecordLivePhotoShootButtonStyleB.LIZ()) {
            AwemeLivePhotoComponent awemeLivePhotoComponent9 = (AwemeLivePhotoComponent) aObjectS350S0200000_16.l0;
            InterfaceC690730QwO interfaceC690730QwO4 = (InterfaceC690730QwO) awemeLivePhotoComponent9.findReadyComponent(awemeLivePhotoComponent9, InterfaceC690730QwO.class);
            if (interfaceC690730QwO4 != null) {
                interfaceC690730QwO4.R7(5, true);
            }
        }
        ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).F.setVideoPath("");
        ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).I.getClass();
        C694900R7l.LIZLLL(true);
        ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).getShortVideoContext().LJIIJJI().setOpen(true);
        ((AwemeLivePhotoComponent) aObjectS350S0200000_16.l0).A.LJI(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$18(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        List<String> music;
        String effect_id;
        C0ROC c0rocA;
        MutableLiveData mutableLiveDataGT;
        StickerTagChangeData stickerTagChangeData;
        DyLiteParams dyLiteParams;
        C0R8K c0r8k = (C0R8K) obj;
        if (c0r8k instanceof C700330RSi) {
            if (((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).getThemeMode() && (c0rocA = ((InterfaceC688630Qt0) aObjectS350S0200000_16.l1).A()) != null && (mutableLiveDataGT = c0rocA.gT()) != null && (stickerTagChangeData = (StickerTagChangeData) mutableLiveDataGT.getValue()) != null && (dyLiteParams = ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).getShortVideoContext().x6) != null) {
                dyLiteParams.setThemeName(stickerTagChangeData.getTabName());
            }
            C700330RSi c700330RSi = (C700330RSi) c0r8k;
            if (c700330RSi.LIZJ != RequestSource.RECOVER) {
                DyLiteParams dyLiteParams2 = ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).getShortVideoContext().x6;
                if (dyLiteParams2 != null && Intrinsics.areEqual(dyLiteParams2.isThemeRecord(), Boolean.FALSE)) {
                    return;
                }
                Effect effect = ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).w;
                List<String> music2 = null;
                if (effect != null) {
                    music = effect.getMusic();
                } else {
                    music = null;
                }
                if (music != null && !music.isEmpty()) {
                    String effect_id2 = c700330RSi.LIZ.getEffect_id();
                    Effect effect2 = ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).w;
                    if (effect2 != null) {
                        effect_id = effect2.getEffect_id();
                    } else {
                        effect_id = null;
                    }
                    if (Intrinsics.areEqual(effect_id2, effect_id)) {
                        Effect effect3 = c700330RSi.LIZ;
                        Effect effect4 = ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).w;
                        if (effect4 != null) {
                            music2 = effect4.getMusic();
                        }
                        effect3.setMusic(music2);
                    }
                }
                List<String> music3 = c700330RSi.LIZ.getMusic();
                if (music3 != null && !music3.isEmpty()) {
                    StickerMusicFetcherImpl stickerMusicFetcherImpl = StickerMusicFetcherImpl.LIZ;
                    List<String> music4 = c700330RSi.LIZ.getMusic();
                    Intrinsics.checkNotNull(music4);
                    stickerMusicFetcherImpl.LIZIZ(music4.get(0), AFLambdaS314S0000000_16.get$arr$(505), AFLambdaS365S0000000_12.get$arr$(689), new ALambdaS592S0200000_16(c0r8k, (ThemeTabLogicComponent) aObjectS350S0200000_16.l0, 4), true);
                    return;
                }
                ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).A0(true, false, null, null);
                return;
            }
            return;
        }
        if (c0r8k instanceof C700320RSh) {
            if (!((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).getThemeMode()) {
                return;
            }
            ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).A0(true, false, null, null);
            ((ThemeTabLogicComponent) aObjectS350S0200000_16.l0).D0();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$47(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        boolean z;
        AbstractC707570RiS c706200RgF;
        C0R8K c0r8k = (C0R8K) obj;
        AwemeStickerPanelUiComponent awemeStickerPanelUiComponent = (AwemeStickerPanelUiComponent) aObjectS350S0200000_16.l0;
        Intrinsics.checkNotNull(c0r8k);
        C0R03 c0r03 = (C0R03) aObjectS350S0200000_16.l1;
        awemeStickerPanelUiComponent.getClass();
        boolean z2 = true;
        if (c0r8k instanceof C700330RSi) {
            Effect effect = ((C700330RSi) c0r8k).LIZ;
            Keva keva = ToolsStickerLocalCache.LIZ;
            if (effect != null) {
                String effectId = effect.getEffectId();
                if (!C0RQX.LJI(effect) && ((TextUtils.isEmpty(effect.getSdkExtra()) || !C699860RQn.LJIILL(effect.getSdkExtra(), "im_social_effect")) && ((TextUtils.isEmpty(effect.getLabels()) || !C699860RQn.LJIIZILJ(effect.getLabels(), "5251")) && ((TextUtils.isEmpty(effect.getLabels()) || !C699860RQn.LJIIZILJ(effect.getLabels(), "5252")) && (TextUtils.isEmpty(effect.getLabels()) || !C699860RQn.LJIIZILJ(effect.getLabels(), "5253")))))) {
                    ToolsStickerLocalCache.LIZ(effectId, "user_use_sticker_list_", ToolsStickerLocalCache.LIZIZ());
                }
            }
            if (!C0RQX.LJJIZ(effect) && !C0RQX.LJIIL(effect) && !C699860RQn.LJIIJJI(effect)) {
                z = true;
            } else {
                z = false;
            }
            awemeStickerPanelUiComponent.B = z;
            if (C0RQX.LJIIL(effect) || C0RQX.LJJIJIL(effect, "transfer_touch") || (effect != null && ((!C410370FwG.LIZ(effect.getTypes()) && effect.getTypes().contains("FaceReplace3D")) || (!C410370FwG.LIZ(effect.getTypes()) && effect.getTypes().contains("TouchGes"))))) {
                z2 = false;
            }
            awemeStickerPanelUiComponent.u.Fn0(z2);
            if (C0RQX.LJIIL(effect)) {
                c0r03.AJ(AwemeStickerPanelUiComponent.F0(awemeStickerPanelUiComponent.l0().getEffectController(), awemeStickerPanelUiComponent.u.lg(), effect));
                return;
            }
            List<String> tags = effect.getTags();
            if (tags == null) {
                tags = new ArrayList<>();
            }
            if (tags.contains("transfer_touch")) {
                IEffectController effectController = awemeStickerPanelUiComponent.l0().getEffectController();
                FragmentActivity fragmentActivity = awemeStickerPanelUiComponent.f12789t;
                if (StickerGestureOptimizeConfig.LIZ() && !C706180RgD.LIZ(effect)) {
                    c706200RgF = new C706190RgE(fragmentActivity, effectController, C706180RgD.LJI(effect));
                } else {
                    c706200RgF = new C706200RgF(fragmentActivity, awemeStickerPanelUiComponent.l0().getEffectController());
                }
                c0r03.AJ(c706200RgF);
                return;
            }
            if (effect.getTypes().contains("FaceReplace3D")) {
                if (effect.getTags() == null) {
                    return;
                }
                c0r03.AJ(new C0RCT());
                return;
            }
            awemeStickerPanelUiComponent.N0(c0r03, effect);
            return;
        }
        if (c0r8k instanceof C700320RSh) {
            awemeStickerPanelUiComponent.B = true;
            awemeStickerPanelUiComponent.u.Fn0(true);
            awemeStickerPanelUiComponent.N0(c0r03, null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$53(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        if (((C692450QzA) aObjectS350S0200000_16.l0).x9()) {
            ((C692450QzA) aObjectS350S0200000_16.l0).I0(32776);
            C692450QzA c692450QzA = (C692450QzA) aObjectS350S0200000_16.l0;
            long jZ0 = c692450QzA.z0(((ArrayList) c692450QzA.u).size() - 1);
            c692450QzA.A0().uv0(new C692560QzL(jZ0));
            c692450QzA.getShortVideoContext().LJJLJ(jZ0);
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiSegmentPropComponent#tryResetMaxRecordDuration：maxDuration=");
            sb.append(jZ0);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((C692450QzA) aObjectS350S0200000_16.l0).getShortVideoContext().b.d, ((C692450QzA) aObjectS350S0200000_16.l0).getShortVideoContext().b.e);
            C692450QzA c692450QzA2 = (C692450QzA) aObjectS350S0200000_16.l0;
            ((C0R1H) c692450QzA2.i.getValue(c692450QzA2, C692450QzA.x[4])).l0().getMediaController().shotScreen(iCoerceAtMost, iCoerceAtMost, false, true, false, new ALambdaS953S0100000_16((C692450QzA) aObjectS350S0200000_16.l0, 66));
            ((C692450QzA) aObjectS350S0200000_16.l0).s0(8);
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) aObjectS350S0200000_16.l1;
            C692450QzA c692450QzA3 = (C692450QzA) aObjectS350S0200000_16.l0;
            interfaceC692890Qzs.hv(c692450QzA3.z0(c692450QzA3.D0()));
            ((InterfaceC692890Qzs) aObjectS350S0200000_16.l1).LLZLI(false);
            C692460QzB c692460QzB = ((C692450QzA) aObjectS350S0200000_16.l0).q;
            if (c692460QzB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiSegmentPropScene");
                c692460QzB = null;
            }
            int iD0 = ((C692450QzA) aObjectS350S0200000_16.l0).D0();
            c692460QzB.b.LJFF(0);
            AnimatorSet animatorSet = c692460QzB.e;
            if (animatorSet != null && animatorSet.isRunning()) {
                AnimatorSet animatorSet2 = c692460QzB.e;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                c692460QzB.LLJJIJIL(iD0, false);
            }
            List<InterfaceC692490QzE> listLLJJIJIIJIL = c692460QzB.LLJJIJIIJIL();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS201S0100000_16(listLLJJIJIIJIL, 31));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$7(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        int i;
        InterfaceC687550QrG interfaceC687550QrG = C685320Qnf.LIZIZ;
        FragmentActivity fragmentActivity = null;
        if (interfaceC687550QrG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
            interfaceC687550QrG = null;
        }
        if (interfaceC687550QrG.Rc()) {
            InterfaceC687550QrG interfaceC687550QrG2 = C685320Qnf.LIZIZ;
            if (interfaceC687550QrG2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraApiComponent");
                interfaceC687550QrG2 = null;
            }
            interfaceC687550QrG2.Xi1(5);
        }
        C685260QnZ c685260QnZ = (C685260QnZ) aObjectS350S0200000_16.l0;
        Object objLJII = ((ObjectContainer) aObjectS350S0200000_16.l1).LJII(null, InterfaceC685340Qnh.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        InterfaceC685340Qnh interfaceC685340Qnh = (InterfaceC685340Qnh) objLJII;
        int iBh = interfaceC685340Qnh.bh();
        int size = interfaceC685340Qnh.getItems().size();
        FragmentActivity fragmentActivity2 = C685320Qnf.LIZLLL;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            fragmentActivity = fragmentActivity2;
        }
        boolean zLIZ = C677630QbG.LIZ(Math.min(size, iBh), fragmentActivity);
        if (C685320Qnf.LJ != zLIZ) {
            C685320Qnf.LJ = zLIZ;
            for (C685330Qng c685330Qng : CollectionsKt__CollectionsKt.listOf((Object[]) new C685330Qng[]{c685260QnZ.LIZLLL.getValue(), c685260QnZ.LJ.getValue(), c685260QnZ.LJFF.getValue(), c685260QnZ.LJI.getValue(), c685260QnZ.LJII.getValue(), c685260QnZ.LJIIIIZZ.getValue(), c685260QnZ.LJIIIZ.getValue(), c685260QnZ.LJIIJ.getValue(), c685260QnZ.LJIIJJI.getValue(), c685260QnZ.LJIIL.getValue(), c685260QnZ.LJIILIIL.getValue(), c685260QnZ.LJIILJJIL.getValue(), c685260QnZ.LJIILL.getValue(), c685260QnZ.LJIILLIIL.getValue()})) {
                c685330Qng.q = zLIZ;
                if (zLIZ) {
                    i = c685330Qng.r;
                } else {
                    i = -1;
                }
                c685330Qng.j = i;
                interfaceC685340Qnh.ue(c685330Qng);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [android.view.View] */
    public static final void onChanged$70(AObjectS350S0200000_16 aObjectS350S0200000_16, Object obj) {
        AVMusic aVMusic = (AVMusic) obj;
        StoryRecordChooseMusicScene storyRecordChooseMusicScene = (StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0;
        storyRecordChooseMusicScene.v = aVMusic;
        storyRecordChooseMusicScene.getShortVideoContext().z5 = "none";
        ImageView imageView = null;
        if (((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLJLLIL()) {
            ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).b.LJII.LJFF(3200);
            ?? r0 = ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).j;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingMusicView");
            } else {
                imageView = r0;
            }
            imageView.setVisibility(0);
            return;
        }
        View view = ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingMusicView");
            view = null;
        }
        view.setVisibility(4);
        ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).b.LJII.LJFF(Integer.MIN_VALUE);
        ImageView imageView2 = ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).i;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
            imageView2 = null;
        }
        imageView2.setVisibility(((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLJLIL().getVisibility());
        String str = "";
        if (aVMusic == null) {
            ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLJLIL().setText(R.string.__res_0x7f11138e);
            ImageView imageView3 = ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).i;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView3 = null;
            }
            StoryRecordChooseMusicScene storyRecordChooseMusicScene2 = (StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0;
            storyRecordChooseMusicScene2.getClass();
            Resources resources = storyRecordChooseMusicScene2.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            Drawable drawableMutate = resources.getDrawable(R.drawable.__res_0x7f08326a).mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            imageView3.setImageDrawable(drawableMutate);
            C701690RXo.LJ().LJIIIIZZ = null;
            Handler handler = (Handler) ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).s.getValue();
            final StoryRecordChooseMusicScene storyRecordChooseMusicScene3 = (StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0;
            handler.post(new Runnable() { // from class: X.0QwC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    storyRecordChooseMusicScene3.LLJLIL().clearFocus();
                }
            });
            ICommerceMaterialService iCommerceMaterialService = (ICommerceMaterialService) aObjectS350S0200000_16.l1;
            if (iCommerceMaterialService != null) {
                iCommerceMaterialService.onMaterialChangedByUser(CommerceMaterialType.MUSIC, "");
            }
            ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLLII();
            return;
        }
        if (!Intrinsics.areEqual(aVMusic.mid, C701690RXo.LJ().LJIIIIZZ)) {
            C701690RXo.LJ().LJIIIIZZ = null;
        }
        ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLJLIL().setText(((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLJJL(aVMusic));
        ImageView imageView4 = ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).i;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
        } else {
            imageView = imageView4;
        }
        StoryRecordChooseMusicScene storyRecordChooseMusicScene4 = (StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0;
        storyRecordChooseMusicScene4.getClass();
        Resources resources2 = storyRecordChooseMusicScene4.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        Drawable drawableMutate2 = resources2.getDrawable(R.drawable.__res_0x7f08326a).mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
        imageView.setImageDrawable(drawableMutate2);
        ICommerceMaterialService iCommerceMaterialService2 = (ICommerceMaterialService) aObjectS350S0200000_16.l1;
        if (iCommerceMaterialService2 != null) {
            CommerceMaterialType commerceMaterialType = CommerceMaterialType.MUSIC;
            String musicId = aVMusic.getMusicId();
            if (musicId != null) {
                str = musicId;
            }
            iCommerceMaterialService2.onMaterialChangedByUser(commerceMaterialType, str);
        }
        ((StoryRecordChooseMusicScene) aObjectS350S0200000_16.l0).LLLII();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0RSm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$16(Y.AObjectS350S0200000_16 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.onChanged$16(Y.AObjectS350S0200000_16, java.lang.Object):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ec, code lost:
    
        r4 = (X.C692450QzA) r14.l0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00f4, code lost:
    
        if (r4.D0() < 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0107, code lost:
    
        if (kotlin.ranges.RangesKt___RangesKt.coerceAtLeast(r4.D0() - 1, 0) >= ((java.util.ArrayList) r4.u).size()) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0109, code lost:
    
        r2 = (int) ((X.C692500QzF) ((java.util.ArrayList) r4.u).get(kotlin.ranges.RangesKt___RangesKt.coerceAtLeast(r4.D0() - 1, 0))).LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x011f, code lost:
    
        com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII("prop_record_complete", new kotlin.jvm.internal.ALambdaS120S0101000_16(r4, r2, 10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x012d, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Type inference failed for: r1v19, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$54(Y.AObjectS350S0200000_16 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.onChanged$54(Y.AObjectS350S0200000_16, java.lang.Object):void");
    }

    public AObjectS350S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS350S0200000_16(com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent r2, X.InterfaceC688630Qt0 r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 42 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.<init>(com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent, X.0Qt0, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS350S0200000_16(com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent r2, X.InterfaceC697230RGk r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 48: goto Le;
                case 49: goto L5;
                case 50: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS350S0200000_16.<init>(com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent, X.0RGk, int):void");
    }
}
