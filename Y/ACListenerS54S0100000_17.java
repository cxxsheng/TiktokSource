package Y;

import X.AbstractC724690SOa;
import X.AbstractC737950SqM;
import X.C0GX3;
import X.C0S0W;
import X.C0S1H;
import X.C0S4G;
import X.C0SE6;
import X.C0SE7;
import X.C0SEB;
import X.C0SFB;
import X.C0SOS;
import X.C0SQD;
import X.C0SU7;
import X.C0SVY;
import X.C0SVZ;
import X.C0SWA;
import X.C0SWB;
import X.C0SWH;
import X.C0SWV;
import X.C0SWY;
import X.C0SX5;
import X.C0SX8;
import X.C0SX9;
import X.C0SXM;
import X.C0SYC;
import X.C0SZM;
import X.C0T21;
import X.C0T29;
import X.C0X73;
import X.C0XNL;
import X.C10ZE;
import X.C1114490f00;
import X.C1129510fOE;
import X.C1130390fPe;
import X.C1133410fUW;
import X.C1133420fUX;
import X.C11A9;
import X.C1298460jmj;
import X.C1314220kC9;
import X.C1359940lNt;
import X.C1367150lZW;
import X.C1383640m07;
import X.C1383650m08;
import X.C1383660m09;
import X.C1383670m0A;
import X.C15LS;
import X.C15LY;
import X.C1608130rqC;
import X.C19408410pj;
import X.C1DRD;
import X.C1FIH;
import X.C2265941Dfp;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C528860Kht;
import X.C696830REw;
import X.C711510Roo;
import X.C711520Rop;
import X.C712030Rpe;
import X.C712410RqG;
import X.C713310Rri;
import X.C715290Ruu;
import X.C715600RvP;
import X.C715830Rvm;
import X.C717400RyJ;
import X.C721230SAs;
import X.C721520SBv;
import X.C722170SEi;
import X.C722600SFz;
import X.C724500SNh;
import X.C724530SNk;
import X.C724740SOf;
import X.C724930SOy;
import X.C726800SWd;
import X.C726880SWl;
import X.C727230SXu;
import X.C732290ShE;
import X.C733310Sis;
import X.C733480Sj9;
import X.C733600SjL;
import X.C741380Svt;
import X.C741450Sw0;
import X.C741470Sw2;
import X.C741530Sw8;
import X.C744000T0h;
import X.C744010T0i;
import X.C744050T0m;
import X.C746350T9i;
import X.C758380TiD;
import X.C908020Zcz;
import X.InterfaceC20546415Lf;
import X.InterfaceC2385491IJs;
import X.InterfaceC709600Rlj;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC719760S5b;
import X.InterfaceC726230STy;
import X.InterfaceC726810SWe;
import X.InterfaceC726980SWv;
import X.InterfaceC727150SXm;
import X.InterfaceC737800Sq7;
import X.InterfaceC741340Svp;
import X.InterfaceC743950T0c;
import X.InterfaceC744940T3x;
import X.InterfaceC769530U0m;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.Editable;
import android.text.Layout;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.EasterEggAnimationDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.images.AsyncTask;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.interaction.barrage.widget.VideoDescBarrageItemView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.permission.BottomBar;
import com.ss.android.ugc.aweme.location.permission.bottombarv2.BottomBarV2Fragment;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenDrawerLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.PublishPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.social.experiment.ProfileMenuContentStrategyExp;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.text.NewRecordTextStickerInputLayout;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.story.shootvideo.brushsticker.view.IMBrushLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.test.TestRootScene;
import com.ss.android.ugc.aweme.textcorrection.ErrorTextDataRes;
import com.ss.android.ugc.aweme.textcorrection.Replacements;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectResult;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionApi;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniStreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.text.view.InfiniTextAutomaticErrorCorrectionView;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui.KtvTuningPanelScene;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StoryChooseMusicScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
import com.ss.android.ugc.tools.view.style.StyleSeekBar;
import com.ss.ugc.android.editor.bottom.event.BackClickEvent;
import com.ss.ugc.android.editor.bottom.event.CanvasModeEvent;
import com.ss.ugc.android.editor.bottom.event.EditModeEvent;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS45S0210000_17;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ACListenerS54S0100000_17 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$9(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ((TextStickerInputLayout) aCListenerS54S0100000_17.l0).getClass();
    }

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
            case 77:
                onClick$77(this, view);
                break;
            case 78:
                onClick$78(this, view);
                break;
            case 79:
                onClick$79(this, view);
                break;
            case 80:
                onClick$80(this, view);
                break;
            case 81:
                onClick$81(this, view);
                break;
            case 82:
                onClick$82(this, view);
                break;
            case 83:
                onClick$83(this, view);
                break;
            case 84:
                onClick$84(this, view);
                break;
            case 85:
                onClick$85(this, view);
                break;
            case 86:
                onClick$86(this, view);
                break;
            case 87:
                onClick$87(this, view);
                break;
            case 88:
                onClick$88(this, view);
                break;
            case 89:
                onClick$89(this, view);
                break;
            case 90:
                onClick$90(this, view);
                break;
        }
    }

    public ACListenerS54S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$48(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aCListenerS54S0100000_17.l0;
        int i = VEVideoPublishPreviewActivity.o;
        vEVideoPublishPreviewActivity.setResult(9);
        vEVideoPublishPreviewActivity.X3();
    }

    public static final void onClick$57(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ((IMEditActivity) aCListenerS54S0100000_17.l0).n.LJIIIIZZ();
    }

    public static final void onClick$0(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$0(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$1(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$1(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$10(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        TextStickerInputLayout textStickerInputLayout = (TextStickerInputLayout) aCListenerS54S0100000_17.l0;
        C0T29 c0t29 = textStickerInputLayout.N;
        if (c0t29 != null) {
            c0t29.update();
        }
        C0T21 c0t21 = textStickerInputLayout.H;
        if (c0t21 != null) {
            c0t21.LJIIL(textStickerInputLayout.getTextWrapList());
        }
    }

    public static final void onClick$11(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C741450Sw0 c741450Sw0 = (C741450Sw0) aCListenerS54S0100000_17.l0;
        int adapterPosition = c741450Sw0.getAdapterPosition();
        if (-1 != adapterPosition) {
            c741450Sw0.f.d.LIZ(5, adapterPosition, (EffectModel) ((ArrayList) c741450Sw0.f.b).get(adapterPosition));
        }
    }

    public static final void onClick$13(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$8(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$14(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$9(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$15(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$10(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$16(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$11(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$17(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$12(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$18(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$13(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$19(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$14(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$2(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$2(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$20(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$15(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$21(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$16(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$22(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$17(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$23(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$18(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$24(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$19(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$25(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$20(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$26(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$21(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$27(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$22(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$28(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$23(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$29(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$24(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$3(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$3(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$30(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$25(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$31(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$26(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$32(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$27(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$33(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$28(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$34(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$29(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$35(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$30(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$36(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$31(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$37(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$32(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$38(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$33(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$39(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        PublishPermissionActivity publishPermissionActivity = (PublishPermissionActivity) aCListenerS54S0100000_17.l0;
        int i = publishPermissionActivity.d;
        Intent intent = new Intent();
        intent.putExtra("extra.PERMISSION", i);
        publishPermissionActivity.setResult(-1, intent);
        publishPermissionActivity.finish();
    }

    public static final void onClick$4(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$4(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$40(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        PublishPermissionActivity publishPermissionActivity = (PublishPermissionActivity) aCListenerS54S0100000_17.l0;
        int i = publishPermissionActivity.d;
        Intent intent = new Intent();
        intent.putExtra("extra.PERMISSION", i);
        publishPermissionActivity.setResult(-1, intent);
        publishPermissionActivity.finish();
    }

    public static final void onClick$41(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$34(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$45(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$35(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$47(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aCListenerS54S0100000_17.l0;
        int i = VEVideoPublishPreviewActivity.o;
        if (vEVideoPublishPreviewActivity.b != null) {
            CreativeMonitorExperiment.LJII("quit_preview_page", new AObjectS59S1100000_16(vEVideoPublishPreviewActivity, "click_video", 3));
        }
        vEVideoPublishPreviewActivity.X3();
    }

    public static final void onClick$5(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$5(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$50(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$36(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$51(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aCListenerS54S0100000_17.l0;
        int i = VEVideoPublishPreviewActivity.o;
        if (vEVideoPublishPreviewActivity.b != null) {
            CreativeMonitorExperiment.LJII("quit_preview_page", new AObjectS59S1100000_16(vEVideoPublishPreviewActivity, "icon", 3));
        }
        vEVideoPublishPreviewActivity.X3();
    }

    public static final void onClick$52(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$37(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$53(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$38(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$54(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$39(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$55(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$40(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$56(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$41(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$58(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$42(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$6(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$6(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$61(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$43(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$62(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$44(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$63(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$45(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$64(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$46(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$65(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$47(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$66(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$48(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$67(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$49(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$68(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$50(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$69(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$51(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$7(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$7(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$70(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$52(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$71(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$53(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$72(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$54(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$73(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$55(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$74(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$56(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$75(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$57(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$76(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$58(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$77(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$59(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$78(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$60(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$79(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$61(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$80(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$62(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$81(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$63(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$82(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$64(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$83(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$65(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$84(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$66(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$85(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$67(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$86(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        IMBrushLayout iMBrushLayout = (IMBrushLayout) aCListenerS54S0100000_17.l0;
        iMBrushLayout.getClass();
        C0SZM.LIZ(null, iMBrushLayout);
        iMBrushLayout.e = true;
        C0SYC c0syc = iMBrushLayout.g;
        if (c0syc != null) {
            c0syc.dismiss();
        }
    }

    public static final void onClick$88(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C727230SXu c727230SXu = (C727230SXu) aCListenerS54S0100000_17.l0;
        C1FIH c1fih = c727230SXu.e;
        if (c1fih != null) {
            c1fih.endTransition(new C696830REw());
        }
        C0GX3 c0gx3 = c727230SXu.o;
        if (c0gx3 != null) {
            c0gx3.LJJIJIIJIL(c727230SXu.p);
        }
    }

    public static final void onClick$89(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C1367150lZW c1367150lZW = (C1367150lZW) aCListenerS54S0100000_17.l0;
        c1367150lZW.LIZ(true);
        c1367150lZW.l = null;
        if (c1367150lZW.j != null && c1367150lZW.i != null) {
            CreativeMonitorExperiment.LJII("select_filter", new AObjectS308S0100000_17(c1367150lZW, 54));
        }
    }

    public static final void onClick$90(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS54S0100000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS54S0100000_17.class.getName());
            LIZ$68(aCListenerS54S0100000_17, view);
        }
    }

    public static final void onClick$42(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String str;
        C0SWH c0swh = (C0SWH) aCListenerS54S0100000_17.l0;
        c0swh.c.LJI();
        c0swh.LJIIIIZZ(false, null, false);
        EditInfoStickerConfigure editInfoStickerConfigure = c0swh.x;
        C0SWV c0swv = c0swh.f2201O;
        if (c0swv instanceof C0SVY) {
            str = ((C0SVY) c0swv).c.stickerId;
        } else if (c0swv instanceof C744010T0i) {
            str = "text_sticker";
        } else {
            str = "";
        }
        MobClickBus.LIZ(new C0SX8(editInfoStickerConfigure, str));
    }

    public static final void onClick$44(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String str;
        C0SWH c0swh = (C0SWH) aCListenerS54S0100000_17.l0;
        c0swh.getClass();
        c0swh.c.LJI();
        c0swh.LJIIIIZZ(false, null, false);
        EditInfoStickerConfigure editInfoStickerConfigure = c0swh.x;
        C0SWV c0swv = c0swh.f2201O;
        if (c0swv instanceof C0SVY) {
            str = ((C0SVY) c0swv).c.stickerId;
        } else if (c0swv instanceof C744010T0i) {
            str = "text_sticker";
        } else {
            str = "";
        }
        MobClickBus.LIZ(new C0SX8(editInfoStickerConfigure, str));
    }

    public static final void onClick$49(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aCListenerS54S0100000_17.l0;
        VideoPublishEditModel videoPublishEditModel = vEVideoPublishPreviewActivity.b;
        if (videoPublishEditModel != null) {
            C758380TiD c758380TiD = C758380TiD.LIZ;
            if (C758380TiD.LIZ(videoPublishEditModel)) {
                c758380TiD.LIZIZ(vEVideoPublishPreviewActivity.b, vEVideoPublishPreviewActivity, 11, "normal_publish");
            } else {
                ChooseCoverActivity.Y3(vEVideoPublishPreviewActivity, vEVideoPublishPreviewActivity.b, "video_post_page", 4);
            }
            PublishMobHelper.LJI(vEVideoPublishPreviewActivity.b, "video_post_page", "click_video_preview_page_button", true, null);
        }
    }

    public static final void onClick$59(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C0SWB c0swb = (C0SWB) aCListenerS54S0100000_17.l0;
        InfoStickerEditView infoStickerEditView = c0swb.b;
        C0SE6 c0se6 = infoStickerEditView.i;
        Iterator it = ((ArrayList) c0se6.LIZ).iterator();
        while (it.hasNext()) {
            C0SEB.LIZ("infosep#resetAlpha", c0se6.LJ, new AObjectS308S0100000_17((C0SVZ) it.next(), 50));
        }
        infoStickerEditView.invalidate();
        c0swb.LJII(false, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$8(Y.ACListenerS54S0100000_17 r4, android.view.View r5) {
        /*
            java.lang.Object r5 = r4.l0
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout r5 = (com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout) r5
            int r0 = r5.k
            r4 = 3
            r3 = 1
            r2 = 2
            if (r0 != r2) goto L36
            r5.k = r3
        Ld:
            r5.LJIIL()
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText r1 = r5.d
            int r0 = r5.k
            r1.setAligin(r0)
            int r0 = r5.k
            if (r0 == r2) goto L33
            if (r0 != r3) goto L2e
            java.lang.String r1 = "left"
        L1f:
            X.0T21 r0 = r5.H
            if (r0 == 0) goto L26
            r0.LJIIJJI(r1)
        L26:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.L
            if (r0 == 0) goto L2d
            r0.invoke()
        L2d:
            return
        L2e:
            if (r0 != r4) goto L33
            java.lang.String r1 = "right"
            goto L1f
        L33:
            java.lang.String r1 = "center"
            goto L1f
        L36:
            if (r0 != r3) goto L3b
            r5.k = r4
            goto Ld
        L3b:
            if (r0 != r4) goto Ld
            r5.k = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0100000_17.onClick$8(Y.ACListenerS54S0100000_17, android.view.View):void");
    }

    public static void LIZ$10(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName = null;
        ((LocationDetailActivity) aCListenerS54S0100000_17.l0).Z3(null);
        C1314220kC9 c1314220kC9 = C1314220kC9.LIZ;
        LocationDetailActivity locationDetailActivity = (LocationDetailActivity) aCListenerS54S0100000_17.l0;
        double d = locationDetailActivity.l;
        double d2 = locationDetailActivity.f10649m;
        String str = locationDetailActivity.o;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = locationDetailActivity.p;
        if (str3 != null) {
            str2 = str3;
        }
        c1314220kC9.getClass();
        C1314220kC9.LIZ(locationDetailActivity, d, d2, str, str2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.loc2.LocationDetailActivity$onCreate$8$1", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationDetailActivity$onCreate$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mActionListener = ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).getMActionListener()) != null) {
            mActionListener.invoke(new C715600RvP("click_item", ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).C, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoDescBarrageItemView$2", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mActionListener = ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).getMActionListener()) != null) {
            mActionListener.invoke(new C715600RvP("click_head", ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).C, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoDescBarrageItemView$3", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener = ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).getMActionListener();
        if (mActionListener != null) {
            mActionListener.invoke(new C715600RvP("click_dislike_icon", ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).C, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoDescBarrageItemView$4", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener = ((C1383650m08) aCListenerS54S0100000_17.l0).getMActionListener();
        if (mActionListener != null) {
            mActionListener.invoke(new C715600RvP("click_head", ((C1383650m08) aCListenerS54S0100000_17.l0).getMCurUser(), 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.BarrageCoinItemView$2", "com_ss_android_ugc_aweme_interaction_barrage_widget_BarrageCoinItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener = ((C1383650m08) aCListenerS54S0100000_17.l0).getMActionListener();
        if (mActionListener != null) {
            mActionListener.invoke(new C715600RvP("click_item", 4, ((C1383650m08) aCListenerS54S0100000_17.l0).w));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.BarrageCoinItemView$3", "com_ss_android_ugc_aweme_interaction_barrage_widget_BarrageCoinItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener = ((C1383660m09) aCListenerS54S0100000_17.l0).getMActionListener();
        if (mActionListener != null) {
            mActionListener.invoke(new C715600RvP("click_head", ((C1383660m09) aCListenerS54S0100000_17.l0).getMCurUser(), 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.BarrageGoldLikeItemView$2", "com_ss_android_ugc_aweme_interaction_barrage_widget_BarrageGoldLikeItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener = ((C1383660m09) aCListenerS54S0100000_17.l0).getMActionListener();
        if (mActionListener != null) {
            mActionListener.invoke(new C715600RvP("click_item", 6, ((C1383660m09) aCListenerS54S0100000_17.l0).w));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.BarrageGoldLikeItemView$3", "com_ss_android_ugc_aweme_interaction_barrage_widget_BarrageGoldLikeItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mActionListener = ((C1383670m0A) aCListenerS54S0100000_17.l0).getMActionListener()) != null) {
            mActionListener.invoke(new C715600RvP("click_item", 1, ((C1383670m0A) aCListenerS54S0100000_17.l0).x));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.CommentBarrageItemView$2", "com_ss_android_ugc_aweme_interaction_barrage_widget_CommentBarrageItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("operate_type", "close");
        linkedHashMap.put("interactive_name", "like_scene");
        C1608130rqC.LIZIZ("livesdk_sjb_interactive_page_click", linkedHashMap);
        ((EasterEggAnimationDialog) aCListenerS54S0100000_17.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.EasterEggAnimationDialog$onStart$2", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog$onStart$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener = ((C1383640m07) aCListenerS54S0100000_17.l0).getMActionListener();
        if (mActionListener != null) {
            mActionListener.invoke(new C715600RvP("click_item", 2, ((C1383640m07) aCListenerS54S0100000_17.l0).f3293t));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.DiggBarrageItemView$1", "com_ss_android_ugc_aweme_interaction_barrage_widget_DiggBarrageItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mActionListener = ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).getMActionListener()) != null) {
            mActionListener.invoke(new C715600RvP("click_item", ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).C, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoDescBarrageItemView$bind$1", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        Function1<C715600RvP, Unit> mActionListener;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mActionListener = ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).getMActionListener()) != null) {
            mActionListener.invoke(new C715600RvP("click_item", ((VideoDescBarrageItemView) aCListenerS54S0100000_17.l0).C, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoDescBarrageItemView$bind$2", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        ((BottomBar) aCListenerS54S0100000_17.l0).LIZ(true);
        BottomBar bottomBar = (BottomBar) aCListenerS54S0100000_17.l0;
        C15LY.LIZ("location_float_guide_bar_click", bottomBar.LIZ, "close", bottomBar.LJII);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.BottomBar$show$1$3$1", "com_ss_android_ugc_aweme_location_permission_BottomBar$show$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String str;
        String str2;
        ((BottomBarV2Fragment) aCListenerS54S0100000_17.l0).closeDialog(true, false);
        C15LS c15ls = ((BottomBarV2Fragment) aCListenerS54S0100000_17.l0).data;
        if (c15ls == null || (str = c15ls.LIZ) == null) {
            str = "";
        }
        String simpleName = null;
        if (c15ls != null) {
            str2 = c15ls.LJI;
        } else {
            str2 = null;
        }
        C15LY.LIZ("location_float_guide_bar_click", str, "close", str2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.bottombarv2.BottomBarV2Fragment$onCreated$5", "com_ss_android_ugc_aweme_location_permission_bottombarv2_BottomBarV2Fragment$onCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        C2265941Dfp.LIZJ("click_outside");
        InterfaceC2385491IJs interfaceC2385491IJs = ((NewPadMultiScreenDrawerLayout) aCListenerS54S0100000_17.l0).f;
        if (interfaceC2385491IJs != null) {
            interfaceC2385491IJs.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.NewPadMultiScreenDrawerLayout$updateMaskViewClick$1", "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_NewPadMultiScreenDrawerLayout$updateMaskViewClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        C2265941Dfp.LIZJ("click_outside");
        InterfaceC2385491IJs interfaceC2385491IJs = ((PadMultiScreenDrawerLayout) aCListenerS54S0100000_17.l0).e;
        if (interfaceC2385491IJs != null) {
            interfaceC2385491IJs.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.PadMultiScreenDrawerLayout$updateMaskViewClick$1", "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_PadMultiScreenDrawerLayout$updateMaskViewClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        LiveDynamicViewModel liveDynamicViewModel = C11A9.b;
        if (liveDynamicViewModel != null) {
            User user = ((C19408410pj) aCListenerS54S0100000_17.l0).LIZJ;
            Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
            liveDynamicViewModel.LJ(user);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.LiveDynamicCardEntryService$init$1$2", "com_ss_android_ugc_aweme_profile_cardentry_LiveDynamicCardEntryService$init$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        InterfaceC769530U0m interfaceC769530U0mLx;
        ((FeatureTabScene) aCListenerS54S0100000_17.l0).LLJJIJIL().LJJIII();
        PreviewApiComponent previewApiComponentLLJJJ = ((FeatureTabScene) aCListenerS54S0100000_17.l0).LLJJJ();
        if (previewApiComponentLLJJJ != null && (interfaceC769530U0mLx = previewApiComponentLLJJJ.lx()) != null) {
            interfaceC769530U0mLx.LJIIJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.FeatureTabScene$onViewCreated$4", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_FeatureTabScene$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        VideoPublishEditModel videoPublishEditModel = ((EditAwemePublishFragment) aCListenerS54S0100000_17.l0).d;
        String simpleName = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        HashTagMentionEditText hashTagMentionEditText = ((EditAwemePublishFragment) aCListenerS54S0100000_17.l0).g;
        if (hashTagMentionEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
            hashTagMentionEditText = null;
        }
        C746350T9i.LIZIZ(videoPublishEditModel, hashTagMentionEditText);
        ((EditAwemePublishFragment) aCListenerS54S0100000_17.l0).uV();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.EditAwemePublishFragment$initView$5$1", "com_ss_android_ugc_aweme_shortvideo_ui_update_EditAwemePublishFragment$initView$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName = null;
        if (((PortraitEvaluationKeyboardFragmentPanel) aCListenerS54S0100000_17.l0).getActivity() instanceof EvaluationKeyboardActivity) {
            FragmentActivity activity = ((PortraitEvaluationKeyboardFragmentPanel) aCListenerS54S0100000_17.l0).getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            ((PortraitEvaluationKeyboardFragmentPanel) aCListenerS54S0100000_17.l0).hide(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.ref4.PortraitEvaluationKeyboardFragmentPanel$onViewCreated$3", "com_ss_android_ugc_aweme_comment_keyboard_ref_PortraitEvaluationKeyboardFragmentPanel$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        KtvTuningViewModel ktvTuningViewModelLLJJIJIIJIL = ((KtvTuningPanelScene) aCListenerS54S0100000_17.l0).LLJJIJIIJIL();
        ktvTuningViewModelLLJJIJIIJIL.c.LJIIIZ();
        ktvTuningViewModelLLJJIJIIJIL.b.A0();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.kt.edi.tuning.ui.KtvTuningPanelScene$initView$1", "com_ss_android_ugc_aweme_tools_ktv_edit_tuning_ui_KtvTuningPanelScene$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        PoiStickerStyleEditViewModel poiStickerStyleEditViewModelLLJJIJIL = ((PoiStickerStyleEditScene) aCListenerS54S0100000_17.l0).LLJJIJIL();
        poiStickerStyleEditViewModelLLJJIJIL.getClass();
        poiStickerStyleEditViewModelLLJJIJIL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(349));
        poiStickerStyleEditViewModelLLJJIJIL.setState(AFLambdaS373S0000000_17.get$arr$(350));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.sty.edi.PoiStickerStyleEditScene$initView$4", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_business_sticker_poi_style_edit_PoiStickerStyleEditScene$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        C724740SOf c724740SOf;
        Function0<Unit> function0;
        C0SOS c0sos = ((AbstractC724690SOa) aCListenerS54S0100000_17.l0).d;
        if (c0sos != null && (c724740SOf = c0sos.LIZIZ) != null && (function0 = c724740SOf.LJFF) != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.ba.resourcepanel.MultiPagesFragment$initViewPager$1$2$1", "com_ss_ugc_android_editor_components_base_resourcepanel_MultiPagesFragment$initViewPager$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ(true);
        C0SX5 c0sx5 = ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ;
        if (c0sx5 != null) {
            ((C726800SWd) c0sx5).LIZ.getClass();
        }
        ((C0SWA) aCListenerS54S0100000_17.l0).LJI.LJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.bub.InfoStickerBubbleView$getLayout$1", "com_ss_android_ugc_aweme_teen_edit_sticker_bubble_InfoStickerBubbleView$getLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        IMapStrategy iMapStrategy;
        String simpleName;
        LocationDetailActivity locationDetailActivity = (LocationDetailActivity) aCListenerS54S0100000_17.l0;
        double d = locationDetailActivity.r;
        if ((d != 0.0d || locationDetailActivity.s != 0.0d) && (iMapStrategy = locationDetailActivity.d) != null) {
            iMapStrategy.moveCamera(d, locationDetailActivity.s, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.loc2.LocationDetailActivity$onCreate$3", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationDetailActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$12(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        int i;
        C741530Sw8 c741530Sw8 = (C741530Sw8) aCListenerS54S0100000_17.l0;
        int adapterPosition = c741530Sw8.getAdapterPosition();
        if (adapterPosition != -1) {
            C741470Sw2 c741470Sw2 = c741530Sw8.e;
            if (c741470Sw2.e == adapterPosition) {
                c741470Sw2.e = -1;
                i = 2;
            } else {
                if (FileUtils.LIZJ(((EffectModel) ((ArrayList) c741470Sw2.b).get(adapterPosition)).resDir)) {
                    c741530Sw8.e.e = adapterPosition;
                } else {
                    c741530Sw8.e.e = -1;
                }
                i = 1;
            }
            C741470Sw2 c741470Sw22 = c741530Sw8.e;
            InterfaceC741340Svp interfaceC741340Svp = c741470Sw22.d;
            if (interfaceC741340Svp != null) {
                interfaceC741340Svp.LIZ(i, adapterPosition, (EffectModel) ((ArrayList) c741470Sw22.b).get(c741530Sw8.getAdapterPosition()));
            }
            c741530Sw8.e.notifyDataSetChanged();
        }
    }

    public static final void onClick$43(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C0SVY c0svy;
        C0SWH c0swh = (C0SWH) aCListenerS54S0100000_17.l0;
        c0swh.c.LJI();
        c0swh.P.clear();
        C0SWV c0swv = c0swh.f2201O;
        if (c0swv != null && (c0swv instanceof C0SVY)) {
            c0svy = (C0SVY) c0swv;
        } else {
            c0svy = null;
        }
        String str = "";
        boolean z = false;
        if (c0svy != null) {
            PinHelper pinHelper = c0swh.T;
            pinHelper.getClass();
            c0svy.c.getId();
            String str2 = c0svy.c.uuid;
            if (str2 == null) {
                str2 = "";
            }
            pinHelper.LIZLLL = str2;
            pinHelper.LJFF = c0svy;
            pinHelper.LIZIZ.LJIIL(false);
            pinHelper.LIZIZ.LJJJI(pinHelper.LJIIIZ);
            C0SWY c0swy = pinHelper.LJI;
            if (c0swy != null) {
                c0swy.LIZJ();
            }
            z = c0svy.r;
        }
        EditInfoStickerConfigure editInfoStickerConfigure = c0swh.x;
        C0SWV c0swv2 = c0swh.f2201O;
        if (c0swv2 instanceof C0SVY) {
            str = ((C0SVY) c0swv2).c.stickerId;
        } else if (c0swv2 instanceof C744010T0i) {
            str = "text_sticker";
        }
        MobClickBus.LIZ(new C0SX9(editInfoStickerConfigure, str, z));
    }

    public static final void onClick$46(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C0S4G c0s4g = (C0S4G) aCListenerS54S0100000_17.l0;
        c0s4g.getClass();
        int id = view.getId();
        if (id == R.id.oew) {
            c0s4g.r = 0;
            c0s4g.uV(0);
            c0s4g.vV();
            return;
        }
        if (id == R.id.oev) {
            boolean publishPermissionDialogFriend = C2268221DjV.LIZ().LJIJJLI().getPublishPermissionDialogFriend(true);
            if (publishPermissionDialogFriend) {
                C2268221DjV.LIZ().LJIJJLI().setPublishPermissionDialogFriend(false);
            }
            if (publishPermissionDialogFriend) {
                c0s4g.wV(2, c0s4g.n);
                return;
            }
            c0s4g.r = 2;
            c0s4g.uV(2);
            c0s4g.vV();
            return;
        }
        if (id != R.id.oex) {
            return;
        }
        if (C2268221DjV.LIZ().LJIJJLI().getPublishPermissionDialogPrivate(true)) {
            C2268221DjV.LIZ().LJIJJLI().setPublishPermissionDialogPrivate(false);
            c0s4g.wV(1, c0s4g.o);
        } else {
            c0s4g.r = 1;
            c0s4g.uV(1);
            c0s4g.vV();
        }
    }

    public static final void onClick$60(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C0SVZ c0svz;
        C0SWB c0swb = (C0SWB) aCListenerS54S0100000_17.l0;
        InfoStickerEditView infoStickerEditView = c0swb.b;
        C0SE6 c0se6 = infoStickerEditView.i;
        Iterator it = ((ArrayList) c0se6.LIZ).iterator();
        while (it.hasNext()) {
            C0SEB.LIZ("infosep#resetAlpha", c0se6.LJ, new AObjectS308S0100000_17((C0SVZ) it.next(), 50));
        }
        infoStickerEditView.invalidate();
        c0swb.I.clear();
        C0SWV c0swv = c0swb.H;
        if (c0swv != null && (c0swv instanceof C0SVZ) && (c0svz = (C0SVZ) c0swv) != null) {
            com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper = c0swb.L;
            pinHelper.getClass();
            c0svz.c.getId();
            String str = c0svz.c.uuid;
            if (str == null) {
                str = "";
            }
            pinHelper.LIZJ = str;
            pinHelper.LJ = c0svz;
            pinHelper.LIZIZ.LJIIL(false);
            pinHelper.LIZIZ.LJJJI(pinHelper.LJIIJ);
            InterfaceC726980SWv interfaceC726980SWv = pinHelper.LJI;
            if (interfaceC726980SWv != null) {
                ((C726880SWl) interfaceC726980SWv).LIZ.LJII(false, null, true);
            }
        }
    }

    public static final void onClick$87(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        IMBrushLayout iMBrushLayout = (IMBrushLayout) aCListenerS54S0100000_17.l0;
        int i = iMBrushLayout.j;
        if (i == 2) {
            iMBrushLayout.j = 1;
            iMBrushLayout.c.setImageResource(R.drawable.__res_0x7f084b64);
            InterfaceC727150SXm interfaceC727150SXm = iMBrushLayout.h;
            if (interfaceC727150SXm != null) {
                ((C0SXM) interfaceC727150SXm).LIZ(32.0f);
                return;
            }
            return;
        }
        if (i == 3) {
            iMBrushLayout.j = 2;
            iMBrushLayout.c.setImageResource(R.drawable.__res_0x7f084b66);
            InterfaceC727150SXm interfaceC727150SXm2 = iMBrushLayout.h;
            if (interfaceC727150SXm2 == null) {
                return;
            }
            ((C0SXM) interfaceC727150SXm2).LIZ(16.0f);
            return;
        }
        if (i != 1) {
            return;
        }
        iMBrushLayout.j = 3;
        iMBrushLayout.c.setImageResource(R.drawable.__res_0x7f084b65);
        InterfaceC727150SXm interfaceC727150SXm3 = iMBrushLayout.h;
        if (interfaceC727150SXm3 == null) {
            return;
        }
        ((C0SXM) interfaceC727150SXm3).LIZ(8.0f);
    }

    public static void LIZ$0(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1133410fUW c1133410fUWLIZ = C711510Roo.LIZ(UIExtKt.LIZJ((C1130390fPe) aCListenerS54S0100000_17.l0));
            if (c1133410fUWLIZ != null) {
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNullParameter(view, "view");
                c1133410fUWLIZ.c.setValue(Boolean.TRUE);
            }
            ALog.i("PlayletVideoPlayPendant", "centerContainerView is clicked.");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla28.vm.PlayletTabPendant$initView$1", "com_ss_android_ugc_pendant_base_playlet_tab_vm_PlayletTabPendant$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("operate_type", "open");
        linkedHashMap.put("interactive_name", "like_scene");
        C1608130rqC.LIZIZ("livesdk_sjb_interactive_page_click", linkedHashMap);
        Function0<Unit> mConfirmAction = ((EasterEggAnimationDialog) aCListenerS54S0100000_17.l0).getMConfirmAction();
        if (mConfirmAction != null) {
            mConfirmAction.invoke();
        }
        ((EasterEggAnimationDialog) aCListenerS54S0100000_17.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.EasterEggAnimationDialog$onStart$1", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_EasterEggAnimationDialog$onStart$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        Function1<C715600RvP, Unit> mActionListener;
        User user;
        aCListenerS54S0100000_17.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (mActionListener = ((C1383670m0A) aCListenerS54S0100000_17.l0).getMActionListener()) != null) {
            Comment comment = ((C1383670m0A) aCListenerS54S0100000_17.l0).x;
            if (comment != null) {
                user = comment.getUser();
            } else {
                user = null;
            }
            mActionListener.invoke(new C715600RvP("click_head", 1, user));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.CommentBarrageItemView$3", "com_ss_android_ugc_aweme_interaction_barrage_widget_CommentBarrageItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String str;
        String str2;
        InterfaceC20546415Lf interfaceC20546415Lf = ((BottomBarV2Fragment) aCListenerS54S0100000_17.l0).callback;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.LIZ();
        }
        ((BottomBarV2Fragment) aCListenerS54S0100000_17.l0).closeDialog(false, false);
        C15LS c15ls = ((BottomBarV2Fragment) aCListenerS54S0100000_17.l0).data;
        if (c15ls == null || (str = c15ls.LIZ) == null) {
            str = "";
        }
        String simpleName = null;
        if (c15ls != null) {
            str2 = c15ls.LJI;
        } else {
            str2 = null;
        }
        C15LY.LIZ("location_float_guide_bar_click", str, "open", str2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.bottombarv2.BottomBarV2Fragment$onCreated$6", "com_ss_android_ugc_aweme_location_permission_bottombarv2_BottomBarV2Fragment$onCreated$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt, com.ss.android.ugc.aweme.view.DuxPopoverPrompt] */
    public static void LIZ$26(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        boolean z;
        String simpleName;
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aCListenerS54S0100000_17.l0;
        ecAssetListScene.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C715830Rvm c715830Rvm = new C715830Rvm();
        long j = ecAssetListScene.LLJJJIL().LIZIZ;
        C528860Kht.LIZ(AlbumFlag.FROM_CAMERA);
        int i = 0;
        if (j != 70005) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string = ecAssetListScene.getString(R.string.__res_0x7f1114ec);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c715830Rvm.LIZ(string, Integer.valueOf(R.drawable.__res_0x7f0803e9), new ALambdaS485S0200000_12(ecAssetListScene, (EcAssetListScene) objectRef, (Ref.ObjectRef<DuxPopoverPrompt>) 167));
        }
        String string2 = ecAssetListScene.getString(R.string.__res_0x7f1114eb);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c715830Rvm.LIZ(string2, Integer.valueOf(R.drawable.__res_0x7f0803ea), new ALambdaS485S0200000_12(ecAssetListScene, (EcAssetListScene) objectRef, (Ref.ObjectRef<DuxPopoverPrompt>) 168));
        FragmentActivity activity = ecAssetListScene.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C0S0W c0s0w = new C0S0W(c715830Rvm.LIZIZ, c715830Rvm.LIZ);
        View view2 = (View) ecAssetListScene.K.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-popoverBt>(...)");
        DuxPopoverPrompt.ArrowLocation arrowLocation = DuxPopoverPrompt.ArrowLocation.RIGHT;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(arrowLocation, "arrowLocation");
        ?? duxPopoverPrompt = new DuxPopoverPrompt(activity, c0s0w, view2, true, i, null, 48);
        duxPopoverPrompt.LJIIL = 80;
        duxPopoverPrompt.LJIILIIL = arrowLocation;
        objectRef.element = duxPopoverPrompt;
        duxPopoverPrompt.LJFF(0, 0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$13", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String scene;
        ((MemoriesListScene) aCListenerS54S0100000_17.l0).getActivity().finish();
        MemoriesListScene memoriesListScene = (MemoriesListScene) aCListenerS54S0100000_17.l0;
        memoriesListScene.getClass();
        List<Aweme> list = MemoriesDataCenter.LIZ;
        String simpleName = null;
        if (MemoriesDataCenter.LIZLLL(memoriesListScene.B).isEmpty()) {
            IMemoriesDataService iMemoriesDataServiceDataService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService();
            LaunchConfig playerConfig = memoriesListScene.LLJZIJLIL().getPlayerConfig();
            if (playerConfig == null || (scene = playerConfig.getScene()) == null) {
                scene = "";
            }
            iMemoriesDataServiceDataService.clearScene(scene);
            Activity previousActivity = ActivityStack.getPreviousActivity();
            if (previousActivity != null) {
                previousActivity.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.lis.MemoriesListScene$initClick$1$1", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListScene$initClick$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        if (((MemoriesListScene) aCListenerS54S0100000_17.l0).LLJJJ().g) {
            ((MemoriesListScene) aCListenerS54S0100000_17.l0).LLJJIJIL();
        } else {
            MemoriesListScene memoriesListScene = (MemoriesListScene) aCListenerS54S0100000_17.l0;
            memoriesListScene.y = false;
            memoriesListScene.LLJJIJIIJIL();
            MemoriesPlayerMob.LJJIFFI(((MemoriesListScene) aCListenerS54S0100000_17.l0).LLJZIJLIL().getPlayerConfig(), MemoriesPlayerMob.MultiSelectMethod.METHOD_GRIDVIEW_BUTTON, ((MemoriesListScene) aCListenerS54S0100000_17.l0).getActivity());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.lis.MemoriesListScene$initClick$4$1", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListScene$initClick$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C1359940lNt c1359940lNt = (C1359940lNt) aCListenerS54S0100000_17.l0;
        String simpleName = null;
        if (c1359940lNt.LIZJ) {
            boolean z = false;
            if (c1359940lNt.LJIIIIZZ) {
                BaseTransitionView baseTransitionView = c1359940lNt.LJFF;
                if (baseTransitionView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                    baseTransitionView = null;
                }
                if (baseTransitionView.LIZ()) {
                    z = true;
                }
            }
            c1359940lNt.LJIIJ.onNext(Boolean.valueOf(z));
            c1359940lNt.LIZIZ(!z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.v.in.fol29.MediaSelectFolderEntranceView$initContentView$1$1", "com_bytedance_creativex_mediaimport_view_internal_folder_MediaSelectFolderEntranceView$initContentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        C10ZE c10ze = (C10ZE) aCListenerS54S0100000_17.l0;
        c10ze.getClass();
        boolean z = true;
        if (ProfileMenuContentStrategyExp.LIZ() != 1 && ProfileMenuContentStrategyExp.LIZ() != 2) {
            z = false;
        }
        PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther = (PandaHeaderFunctionFollowOther) c10ze.LJJIJ(PandaHeaderFunctionFollowOther.class);
        if (pandaHeaderFunctionFollowOther != null) {
            pandaHeaderFunctionFollowOther.LJLLILLLL("click_relation_management", z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaHeaderFunctionMoreOptionOther$initView$1", "com_ss_android_ugc_aweme_profile_panda_PandaHeaderFunctionMoreOptionOther$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        Function1<? super Effect, Unit> function1;
        StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent = (StreamVCOriginalAudioLogicComponent) aCListenerS54S0100000_17.l0;
        streamVCOriginalAudioLogicComponent.i = true;
        streamVCOriginalAudioLogicComponent.u0();
        C722600SFz c722600SFz = C722600SFz.LIZ;
        String simpleName = null;
        ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, null, 1, null)).cancel();
        ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, null, 1, null)).destroy();
        ((StreamVCOriginalAudioLogicComponent) aCListenerS54S0100000_17.l0).D0();
        StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent2 = (StreamVCOriginalAudioLogicComponent) aCListenerS54S0100000_17.l0;
        Effect effect = streamVCOriginalAudioLogicComponent2.f;
        if (effect != null && (function1 = streamVCOriginalAudioLogicComponent2.f12415m) != null) {
            function1.invoke(effect);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aud1.streamvc.StreamVCOriginalAudioLogicComponent$hideView$1", "com_ss_android_ugc_aweme_shortvideo_edit_audioeffect_streamvc_StreamVCOriginalAudioLogicComponent$hideView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        C0T29 c0t29 = ((NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0).N;
        if (c0t29 != null) {
            c0t29.update();
        }
        NewRecordTextStickerInputLayout newRecordTextStickerInputLayout = (NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0;
        C0T21 c0t21 = newRecordTextStickerInputLayout.H;
        if (c0t21 != null) {
            List<TextStickerTextWrap> textWrapList = newRecordTextStickerInputLayout.getTextWrapList();
            Intrinsics.checkNotNullExpressionValue(textWrapList, "getTextWrapList(...)");
            c0t21.LJIIL(textWrapList);
            NewRecordTextStickerInputLayout newRecordTextStickerInputLayout2 = (NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0;
            newRecordTextStickerInputLayout2.H.LIZLLL(newRecordTextStickerInputLayout2.getAtCount(), ((NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0).getHashTagCount());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.NewRecordTextStickerInputLayout$initOtherView$9", "com_ss_android_ugc_aweme_sticker_text_NewRecordTextStickerInputLayout$initOtherView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        C0T29 c0t29 = ((NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0).N;
        if (c0t29 != null) {
            c0t29.update();
        }
        NewRecordTextStickerInputLayout newRecordTextStickerInputLayout = (NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0;
        C0T21 c0t21 = newRecordTextStickerInputLayout.H;
        if (c0t21 != null) {
            List<TextStickerTextWrap> textWrapList = newRecordTextStickerInputLayout.getTextWrapList();
            Intrinsics.checkNotNullExpressionValue(textWrapList, "getTextWrapList(...)");
            c0t21.LJIIL(textWrapList);
            NewRecordTextStickerInputLayout newRecordTextStickerInputLayout2 = (NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0;
            newRecordTextStickerInputLayout2.H.LIZLLL(newRecordTextStickerInputLayout2.getAtCount(), ((NewRecordTextStickerInputLayout) aCListenerS54S0100000_17.l0).getHashTagCount());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.NewRecordTextStickerInputLayout$initOtherView$sureOnClickListener$1", "com_ss_android_ugc_aweme_sticker_text_NewRecordTextStickerInputLayout$initOtherView$sureOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        List<ErrorTextDataRes> matches;
        ErrorTextDataRes errorTextDataRes;
        String value;
        Replacements replacements;
        Editable text;
        String value2;
        Replacements replacements2;
        TextCorrectResult textCorrectResult = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).Q;
        String simpleName = null;
        if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches, ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).P.LIZLLL)) != null) {
            TextStickerInputLayoutV3 textStickerInputLayoutV3 = (TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0;
            TextStickerEditText mEditText = textStickerInputLayoutV3.getMEditText();
            if (mEditText != null && (text = mEditText.getText()) != null) {
                int offset = errorTextDataRes.getOffset();
                int offset2 = errorTextDataRes.getOffset() + errorTextDataRes.getLength();
                List<Replacements> replacements3 = errorTextDataRes.getReplacements();
                if (replacements3 != null && (replacements2 = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements3, 0)) != null) {
                    value2 = replacements2.getValue();
                } else {
                    value2 = null;
                }
                text.replace(offset, offset2, value2);
            }
            InterfaceC709600Rlj mTextStickerInputMobListener = textStickerInputLayoutV3.getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                String originalText = errorTextDataRes.getOriginalText();
                List<Replacements> replacements4 = errorTextDataRes.getReplacements();
                if (replacements4 != null && (replacements = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements4, 0)) != null) {
                    value = replacements.getValue();
                } else {
                    value = null;
                }
                mTextStickerInputMobListener.LJIILL("replace", originalText, value);
            }
        }
        ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).LJJIIJZLJL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$initOtherView$3", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$initOtherView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        Map<Integer, String> textMap;
        String str;
        AbstractC737950SqM abstractC737950SqM;
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTemplate();
        if (template != null) {
            template.LJFF = 0;
        }
        TextStickerInputLayoutV3.Template template2 = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTemplate();
        String simpleName = null;
        if (template2 != null && (abstractC737950SqM = template2.LIZ) != null && (c733600SjL = abstractC737950SqM.LIZLLL) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            textMap = textTemplateStickerModel.getTextMap();
        } else {
            textMap = null;
        }
        TextStickerInputLayoutV3 textStickerInputLayoutV3 = (TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0;
        if (textMap == null || (str = textMap.get(0)) == null) {
            str = "";
        }
        textStickerInputLayoutV3.LJJIJ(str);
        ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE_INPUT, false, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$refreshBoundingBox$2", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$refreshBoundingBox$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        TestRootScene testRootScene = (TestRootScene) aCListenerS54S0100000_17.l0;
        InterfaceC719760S5b interfaceC719760S5bLLJJIJIL = testRootScene.LLJJIJIL();
        if (interfaceC719760S5bLLJJIJIL != null) {
            interfaceC719760S5bLLJJIJIL.pause(true);
        }
        VideoPublishEditModel videoPublishEditModel = testRootScene.o;
        String simpleName = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        CoverPublishModel coverPublishModel = videoPublishEditModel.getCoverPublishModel();
        Intrinsics.checkNotNullExpressionValue(coverPublishModel, "getCoverPublishModel(...)");
        boolean hasCoverText = coverPublishModel.getEffectTextModel().getHasCoverText();
        ArrayList<ImageStickerItemModel> stickers = testRootScene.getItems().get(testRootScene.x).getStickerInfo().getStickers();
        if ((stickers == null || stickers.isEmpty()) && !hasCoverText) {
            testRootScene.LLJJL(false, true);
        } else {
            Context contextRequireSceneContext = testRootScene.requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = testRootScene.requireActivity().getString(R.string.__res_0x7f1107cc);
            c1drd.LIZIZ(testRootScene.requireActivity().getString(R.string.__res_0x7f1107cb), new ACListenerS47S0110000_17(testRootScene, true, 0));
            c1drd.LIZ(testRootScene.requireActivity().getString(R.string.__res_0x7f1107ca), null);
            CreativeStyleDialogFactory.LIZ(contextRequireSceneContext, -1, c1drd).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tes.TestRootScene$initTestToolBar$1", "com_ss_android_ugc_aweme_test_TestRootScene$initTestToolBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$45(Y.ACListenerS54S0100000_17 r5, android.view.View r6) {
        /*
            r5.getClass()
            boolean r0 = X.C724810SOm.LIZ()
            r4 = 0
            if (r0 == 0) goto L32
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent) r0
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r0.x0()
            X.0Sp3 r0 = r0.hf0()
            X.0SYh r1 = r0.getTextStickerEditApi()
            if (r1 == 0) goto L5a
            X.0Qyv r0 = r1.df1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5a
            X.0SRf r0 = X.C725520SRf.LIZIZ
            r1.Vz0(r0)
            goto L7c
        L32:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent) r0
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r0.x0()
            X.0Sp3 r0 = r0.hf0()
            com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi r1 = r0.getAdvEditorTextStickerEditorApi()
            if (r1 == 0) goto L5a
            X.0Qyv r0 = r1.isShowing()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi$HideEditorFrom r0 = com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi.HideEditorFrom.TOUCH_OUTSIDE
            r1.Tu0(r0)
            goto L7c
        L5a:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent) r0
            X.0SPE r0 = r0.F0()
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.shortvideo.infini.EditMode r1 = r0.Js0()
        L68:
            com.ss.android.ugc.aweme.shortvideo.infini.EditMode r0 = com.ss.android.ugc.aweme.shortvideo.infini.EditMode.SPLIT_EDIT
            if (r1 == r0) goto L7c
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent) r0
            X.0SPE r0 = r0.F0()
            if (r0 == 0) goto L7c
            r0.f0()
            goto L7c
        L7a:
            r1 = r4
            goto L68
        L7c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Ld4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Ld4
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lc8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc8
            r2.<init>()     // Catch: java.lang.Exception -> Lc8
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lc8
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lc8
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lc8
            if (r6 == 0) goto Lb5
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Lc8
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lc8
        Lb5:
            r2.append(r4)     // Catch: java.lang.Exception -> Lc8
            r2.append(r1)     // Catch: java.lang.Exception -> Lc8
            r2.append(r3)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lc8
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lc8
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lc8
            return
        Lc8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.adv.v2.tex34.ADVEditorStickerComponent$enableOuterTouch$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_textsticker_ADVEditorStickerComponent$enableOuterTouch$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0100000_17.LIZ$45(Y.ACListenerS54S0100000_17, android.view.View):void");
    }

    public static void LIZ$46(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        InfiniStreamVCOriginalAudioLogicComponent infiniStreamVCOriginalAudioLogicComponent = (InfiniStreamVCOriginalAudioLogicComponent) aCListenerS54S0100000_17.l0;
        infiniStreamVCOriginalAudioLogicComponent.h = true;
        infiniStreamVCOriginalAudioLogicComponent.u0();
        C722600SFz c722600SFz = C722600SFz.LIZ;
        String simpleName = null;
        ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, null, 1, null)).cancel();
        ((C0SFB) IAudioServiceFactory.DefaultImpls.getAudioService$default(c722600SFz, null, 1, null)).destroy();
        ((InfiniStreamVCOriginalAudioLogicComponent) aCListenerS54S0100000_17.l0).B0();
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110828, C2274291DtI.LJ((InfiniStreamVCOriginalAudioLogicComponent) aCListenerS54S0100000_17.l0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aud1.ef.InfiniStreamVCOriginalAudioLogicComponent$hideView$1", "com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCOriginalAudioLogicComponent$hideView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        List<ErrorTextDataRes> matches;
        ErrorTextDataRes errorTextDataRes;
        TextStickerEditText textStickerEditText;
        Editable text;
        String value;
        Replacements replacements;
        TextCorrectResult textCorrectResult = ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).b;
        String simpleName = null;
        if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches, ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).a.LIZLLL)) != null && (textStickerEditText = ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).d) != null && (text = textStickerEditText.getText()) != null) {
            int offset = errorTextDataRes.getOffset();
            int offset2 = errorTextDataRes.getOffset() + errorTextDataRes.getLength();
            List<Replacements> replacements2 = errorTextDataRes.getReplacements();
            if (replacements2 != null && (replacements = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements2, 0)) != null) {
                value = replacements.getValue();
            } else {
                value = null;
            }
            text.replace(offset, offset2, value);
        }
        ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.v.InfiniTextAutomaticErrorCorrectionView$initAutoCorrectView$2", "com_ss_android_ugc_aweme_tools_infini_text_view_InfiniTextAutomaticErrorCorrectionView$initAutoCorrectView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        StyleSeekBar styleSeekBar = ((KtvTuningPanelScene) aCListenerS54S0100000_17.l0).e;
        String simpleName = null;
        if (styleSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgmVolumeBar");
            styleSeekBar = null;
        }
        styleSeekBar.setProgress(50);
        StyleSeekBar styleSeekBar2 = ((KtvTuningPanelScene) aCListenerS54S0100000_17.l0).d;
        if (styleSeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceVolumeBar");
            styleSeekBar2 = null;
        }
        styleSeekBar2.setProgress(75);
        ((KtvTuningPanelScene) aCListenerS54S0100000_17.l0).LLJJJIL();
        ((KtvTuningPanelScene) aCListenerS54S0100000_17.l0).a.LIZJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.kt.edi.tuning.ui.KtvTuningPanelScene$initView$8", "com_ss_android_ugc_aweme_tools_ktv_edit_tuning_ui_KtvTuningPanelScene$initView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        EditBeautyScene editBeautyScene = (EditBeautyScene) aCListenerS54S0100000_17.l0;
        if (editBeautyScene.p) {
            editBeautyScene.p = false;
            editBeautyScene.LLJJIJIL().Z31().setValue(C715290Ruu.LIZJ());
            ImageView imageView = editBeautyScene.o;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            editBeautyScene.p = true;
            editBeautyScene.LLJJIJIL().Z31().setValue(C715290Ruu.LIZ());
            ImageView imageView2 = editBeautyScene.o;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.bea.im.EditBeautyScene$initView$3$1", "com_ss_android_ugc_gamora_editor_beauty_impl_EditBeautyScene$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) ((StoryChooseMusicScene) aCListenerS54S0100000_17.l0).q.getValue()).Ll().getValue();
        String simpleName = null;
        if (c0s1h != null) {
            StoryChooseMusicScene storyChooseMusicScene = (StoryChooseMusicScene) aCListenerS54S0100000_17.l0;
            if (c0s1h instanceof C1114490f00) {
                C712410RqG c712410RqGLLJJIJI = ((C1114490f00) c0s1h).LLJJIJI();
                NLEModel nLEModelLJIIIZ = c712410RqGLLJJIJI.LIZ.LJIIIZ();
                Intrinsics.checkNotNull(nLEModelLJIIIZ);
                for (NLETrack nLETrack : C721520SBv.LJFF(nLEModelLJIIIZ)) {
                    if (!Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN_VOICE_CONVERSION")) {
                        nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrack);
                    }
                }
                c712410RqGLLJJIJI.LIZ.LIZJ();
                c712410RqGLLJJIJI.LIZ.LJFF();
                storyChooseMusicScene.LLJJJIL().getAdvanceEditorModel().setShowAudioEditTip(false);
                InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) storyChooseMusicScene.s.getValue();
                if (interfaceC716750RxG != null) {
                    interfaceC716750RxG.CC0();
                }
                InterfaceC716750RxG interfaceC716750RxG2 = (InterfaceC716750RxG) storyChooseMusicScene.s.getValue();
                if (interfaceC716750RxG2 != null) {
                    interfaceC716750RxG2.RT0(null);
                }
                storyChooseMusicScene.LLJJIJIIJIL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.to.StoryChooseMusicScene$initDeleteIcon$1$1", "com_ss_android_ugc_gamora_editor_toolbar_StoryChooseMusicScene$initDeleteIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        PoiStickerStyleEditViewModel poiStickerStyleEditViewModelLLJJIJIL = ((PoiStickerStyleEditScene) aCListenerS54S0100000_17.l0).LLJJIJIL();
        poiStickerStyleEditViewModelLLJJIJIL.getClass();
        poiStickerStyleEditViewModelLLJJIJIL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(349));
        poiStickerStyleEditViewModelLLJJIJIL.setState(AFLambdaS373S0000000_17.get$arr$(350));
        ((InterfaceC737800Sq7) ((PoiStickerStyleEditScene) aCListenerS54S0100000_17.l0).o.getValue()).do0();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.sty.edi.PoiStickerStyleEditScene$initView$2", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_business_sticker_poi_style_edit_PoiStickerStyleEditScene$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        PoiStickerStyleEditViewModel poiStickerStyleEditViewModelLLJJIJIL = ((PoiStickerStyleEditScene) aCListenerS54S0100000_17.l0).LLJJIJIL();
        poiStickerStyleEditViewModelLLJJIJIL.getClass();
        poiStickerStyleEditViewModelLLJJIJIL.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(349));
        poiStickerStyleEditViewModelLLJJIJIL.setState(AFLambdaS373S0000000_17.get$arr$(350));
        ((InterfaceC737800Sq7) ((PoiStickerStyleEditScene) aCListenerS54S0100000_17.l0).o.getValue()).do0();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.sty.edi.PoiStickerStyleEditScene$initView$3", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_business_sticker_poi_style_edit_PoiStickerStyleEditScene$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        StickerPinScene stickerPinScene = (StickerPinScene) aCListenerS54S0100000_17.l0;
        C733480Sj9 c733480Sj9 = stickerPinScene.C;
        if (c733480Sj9 != null) {
            C733310Sis c733310SisLLJJJ = stickerPinScene.LLJJJ();
            c733310SisLLJJJ.getClass();
            c733480Sj9.L.LIZIZ.getPath();
            c733480Sj9.L.LIZIZ.getIndex();
            c733310SisLLJJJ.LJ = c733480Sj9.L.LIZIZ.getStickerUuid();
            c733310SisLLJJJ.LJI = c733480Sj9;
            c733310SisLLJJJ.LIZIZ.LJIIJJI(c733310SisLLJJJ.LIZJ.invoke(), false);
            c733310SisLLJJJ.LIZIZ.LJJLIIIIJ(c733310SisLLJJJ.LJIIJ, c733310SisLLJJJ.LIZJ.invoke());
            C0SWY c0swy = c733310SisLLJJJ.LJII;
            if (c0swy != null) {
                c0swy.LIZJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.pin5.StickerPinScene$initPinView$2", "com_ss_android_ugc_gamora_editor_v2_sticker_pin_StickerPinScene$initPinView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        boolean z;
        InterfaceC709600Rlj mTextStickerInputMobListener = ((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            List<TextStickerTextWrap> textWrapList = ((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTextWrapList();
            Integer numValueOf = Integer.valueOf(((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTemplateUsed());
            Boolean boolValueOf = Boolean.valueOf(((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTextSizeChanged());
            if (!((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMShade().LIZJ && !((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMAlign().LIZLLL && !((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMColor().LIZJ) {
                z = false;
            } else {
                z = true;
            }
            mTextStickerInputMobListener.LJ(textWrapList, "touch_outside", numValueOf, boolValueOf, Boolean.valueOf(z), Boolean.valueOf(((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMFont().LIZIZ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.BaseTextStickerInputLayoutV3$initView$1", "com_ss_android_ugc_aweme_editSticker_text_BaseTextStickerInputLayoutV3$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        VideoTrackHolder videoTrackHolder = ((TrackPanel) aCListenerS54S0100000_17.l0).getVideoTrackHolder();
        if (videoTrackHolder != null) {
            videoTrackHolder.LIZJ(true);
        }
        TrackGroup trackGroup = (TrackGroup) ((TrackPanel) aCListenerS54S0100000_17.l0).LJI(R.id.zb__res_0x7f0aa571);
        if (trackGroup != null) {
            trackGroup.getClipHelper().LJIIIIZZ(true);
        }
        C0SQD trackPanelActionListener = ((TrackPanel) aCListenerS54S0100000_17.l0).getTrackPanelActionListener();
        if (trackPanelActionListener != null) {
            trackPanelActionListener.LJJLIIIIJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.TrackPanel$initListener$3", "com_ss_ugc_android_editor_track_TrackPanel$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        ItemTrackLayout itemTrackLayout = (ItemTrackLayout) aCListenerS54S0100000_17.l0;
        InterfaceC726230STy interfaceC726230STy = itemTrackLayout.o;
        if (interfaceC726230STy != null && !interfaceC726230STy.LJFF(itemTrackLayout.getIndex())) {
            C0SU7.LIZIZ(R.string.__res_0x7f11b4b4);
            ItemTrackLayout itemTrackLayout2 = (ItemTrackLayout) aCListenerS54S0100000_17.l0;
            InterfaceC726230STy interfaceC726230STy2 = itemTrackLayout2.o;
            if (interfaceC726230STy2 != null) {
                itemTrackLayout2.getIndex();
                interfaceC726230STy2.LIZIZ();
            }
        } else {
            view.setSelected(true);
            ItemTrackLayout itemTrackLayout3 = (ItemTrackLayout) aCListenerS54S0100000_17.l0;
            InterfaceC726230STy interfaceC726230STy3 = itemTrackLayout3.o;
            if (interfaceC726230STy3 != null) {
                interfaceC726230STy3.LJ(itemTrackLayout3.getIndex());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.ItemTrackLayout$setTransitionView$1", "com_ss_ugc_android_editor_track_widget_ItemTrackLayout$setTransitionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        aCListenerS54S0100000_17.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1133420fUX c1133420fUXLIZ = C711520Rop.LIZ(UIExtKt.LIZJ((C1129510fOE) aCListenerS54S0100000_17.l0));
            if (c1133420fUXLIZ != null) {
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNullParameter(view, "view");
                c1133420fUXLIZ.d.setValue(Boolean.TRUE);
            }
            ALog.i("PlayletVideoPlayPendant", "centerContainerView is clicked.");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.pen1.PlayletVideoPlayPendant$initView$1", "com_ss_android_ugc_pendant_base_playlet_video_pendant_PlayletVideoPlayPendant$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ(true);
        C0SX5 c0sx5 = ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ;
        if (c0sx5 != null) {
            InfoStickerEditView infoStickerEditView = ((C726800SWd) c0sx5).LIZ;
            infoStickerEditView.i.LIZJ(infoStickerEditView.p.LIZ);
        }
        ((C0SWA) aCListenerS54S0100000_17.l0).LJI.LJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.bub.InfoStickerBubbleView$getLayout$2", "com_ss_android_ugc_aweme_teen_edit_sticker_bubble_InfoStickerBubbleView$getLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        InterfaceC726810SWe interfaceC726810SWe;
        ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ(true);
        C0SX5 c0sx5 = ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ;
        if (c0sx5 != null) {
            InfoStickerEditView infoStickerEditView = ((C726800SWd) c0sx5).LIZ;
            C0SVZ c0svz = infoStickerEditView.p.LIZ;
            if (c0svz != null && (interfaceC726810SWe = infoStickerEditView.H) != null) {
                interfaceC726810SWe.w30(c0svz.c);
                infoStickerEditView.setShowHelpBox(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.bub.InfoStickerBubbleView$getLayout$3", "com_ss_android_ugc_aweme_teen_edit_sticker_bubble_InfoStickerBubbleView$getLayout$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ(true);
        C0SX5 c0sx5 = ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ;
        if (c0sx5 != null) {
            InfoStickerEditView infoStickerEditView = ((C726800SWd) c0sx5).LIZ;
            C0SVZ c0svz = infoStickerEditView.p.LIZ;
            if (c0svz == null) {
                infoStickerEditView.setShowHelpBox(false);
            } else {
                infoStickerEditView.q = 1;
                infoStickerEditView.i.getClass();
                c0svz.e = false;
                infoStickerEditView.i.LJI();
                Function1<C0SVZ, Unit> function1 = infoStickerEditView.f12965m;
                if (function1 != null) {
                    function1.invoke(infoStickerEditView.p.LIZ);
                }
            }
        }
        ((C0SWA) aCListenerS54S0100000_17.l0).LJI.LJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.bub.InfoStickerBubbleView$getLayout$4", "com_ss_android_ugc_aweme_teen_edit_sticker_bubble_InfoStickerBubbleView$getLayout$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$67(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ(true);
        C0SX5 c0sx5 = ((C0SWA) aCListenerS54S0100000_17.l0).LIZIZ;
        if (c0sx5 != null) {
            InfoStickerEditView infoStickerEditView = ((C726800SWd) c0sx5).LIZ;
            C0SVZ c0svz = infoStickerEditView.p.LIZ;
            if (c0svz == null) {
                infoStickerEditView.setShowHelpBox(false);
            } else if (infoStickerEditView.z) {
                infoStickerEditView.q = 1;
                C0SE6 c0se6 = infoStickerEditView.i;
                c0se6.getClass();
                c0svz.e = false;
                c0se6.LIZ();
                C0SE7.LIZLLL.setValue(0);
                infoStickerEditView.i.LJI();
                Function1<C0SVZ, Unit> function1 = infoStickerEditView.l;
                if (function1 != null) {
                    function1.invoke(infoStickerEditView.p.LIZ);
                }
            }
        }
        ((C0SWA) aCListenerS54S0100000_17.l0).LJI.LJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.bub.InfoStickerBubbleView$getLayout$5", "com_ss_android_ugc_aweme_teen_edit_sticker_bubble_InfoStickerBubbleView$getLayout$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String str;
        String str2;
        C724500SNh c724500SNh = ((C724530SNk) aCListenerS54S0100000_17.l0).e;
        String simpleName = null;
        if (c724500SNh != null) {
            str = c724500SNh.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "cut")) {
            ((EditModeEvent) C724930SOy.LIZ((C724530SNk) aCListenerS54S0100000_17.l0).get(EditModeEvent.class)).setChangeEditMode(false);
        }
        C724500SNh c724500SNh2 = ((C724530SNk) aCListenerS54S0100000_17.l0).e;
        if (c724500SNh2 != null) {
            str2 = c724500SNh2.LIZLLL;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "canvas")) {
            ((CanvasModeEvent) C724930SOy.LIZ((C724530SNk) aCListenerS54S0100000_17.l0).get(CanvasModeEvent.class)).setChangeCanvasMode(false);
        }
        ((BackClickEvent) C724930SOy.LIZ((C724530SNk) aCListenerS54S0100000_17.l0).get(BackClickEvent.class)).setChanged(((C724530SNk) aCListenerS54S0100000_17.l0).e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.bot.fun1.FunctionBarFragment$onViewCreated$2$1", "com_ss_ugc_android_editor_bottom_function_FunctionBarFragment$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName;
        boolean z;
        InterfaceC709600Rlj mTextStickerInputMobListener = ((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            List<TextStickerTextWrap> textWrapList = ((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTextWrapList();
            Integer numValueOf = Integer.valueOf(((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTemplateUsed());
            Boolean boolValueOf = Boolean.valueOf(((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getTextSizeChanged());
            if (!((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMShade().LIZJ && !((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMAlign().LIZLLL && !((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMColor().LIZJ) {
                z = false;
            } else {
                z = true;
            }
            mTextStickerInputMobListener.LJ(textWrapList, "click_complete", numValueOf, boolValueOf, Boolean.valueOf(z), Boolean.valueOf(((BaseTextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).getMFont().LIZIZ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.BaseTextStickerInputLayoutV3$Sure$initView$1$1", "com_ss_android_ugc_aweme_editSticker_text_BaseTextStickerInputLayoutV3$Sure$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String simpleName = null;
        if (!((C741380Svt) aCListenerS54S0100000_17.l0).f2256m.isEmpty()) {
            EffectPointModel effectPointModel = (EffectPointModel) CollectionsKt___CollectionsKt.last((List) ((C741380Svt) aCListenerS54S0100000_17.l0).f2256m);
            EditEffectVideoModel editEffectVideoModel = ((C741380Svt) aCListenerS54S0100000_17.l0).p;
            if (editEffectVideoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                editEffectVideoModel = null;
            }
            if (editEffectVideoModel.a != null) {
                EditEffectVideoModel editEffectVideoModel2 = ((C741380Svt) aCListenerS54S0100000_17.l0).p;
                if (editEffectVideoModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    editEffectVideoModel2 = null;
                }
                C908020Zcz<C713310Rri> c908020ZczHi = editEffectVideoModel2.Yk1().hi();
                int index = effectPointModel.getIndex();
                String uuid = effectPointModel.getUuid();
                int uiStartPoint = effectPointModel.getUiStartPoint();
                C713310Rri c713310Rri = new C713310Rri();
                c713310Rri.LJI = 2;
                c713310Rri.LIZ = new int[]{index};
                c713310Rri.LIZIZ = new String[]{uuid};
                c713310Rri.LJ = uiStartPoint;
                c908020ZczHi.setValue(c713310Rri);
            }
            ArrayList<EffectPointModel> arrayList = ((C741380Svt) aCListenerS54S0100000_17.l0).f2256m;
            arrayList.remove(arrayList.size() - 1);
            if (((C741380Svt) aCListenerS54S0100000_17.l0).f2256m.isEmpty()) {
                ((C741380Svt) aCListenerS54S0100000_17.l0)._$_findCachedViewById(R.id._1iz_res_0x7f0ab327).setVisibility(8);
            }
        } else {
            ((C741380Svt) aCListenerS54S0100000_17.l0)._$_findCachedViewById(R.id._1iz_res_0x7f0ab327).setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.FilterEffectTabFragment$onViewCreated$3", "com_ss_android_ugc_aweme_effect_FilterEffectTabFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, com.ss.android.ugc.aweme.view.DuxPopoverPrompt] */
    public static void LIZ$28(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        int i;
        int i2;
        MemoriesListScene memoriesListScene = (MemoriesListScene) aCListenerS54S0100000_17.l0;
        memoriesListScene.getClass();
        String simpleName = null;
        Object[] objArr = 0;
        boolean z = !IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().isMemoryTypeAdded(MemoryType.LOCAL);
        if (z) {
            i = R.drawable.__res_0x7f085b98;
            i2 = R.string.__res_0x7f1157ad;
        } else {
            i = R.drawable.__res_0x7f082406;
            i2 = R.string.__res_0x7f1157a1;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C715830Rvm c715830Rvm = new C715830Rvm();
        String string = memoriesListScene.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c715830Rvm.LIZ(string, Integer.valueOf(i), new ALambdaS45S0210000_17(objectRef, (Ref.ObjectRef<DuxPopoverPrompt>) z, (boolean) memoriesListScene, (MemoriesListScene) 1));
        String string2 = memoriesListScene.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        TextView textView = new TextView(memoriesListScene.getActivity());
        textView.setTextSize(16);
        textView.setText(string2);
        int iPx2dip = UIUtils.px2dip(memoriesListScene.getActivity(), Layout.getDesiredWidth(textView.getText().toString(), 0, textView.getText().length(), textView.getPaint()));
        FragmentActivity activity = memoriesListScene.getActivity();
        C0S0W c0s0w = new C0S0W(c715830Rvm.LIZIZ, c715830Rvm.LIZ);
        View view2 = (View) memoriesListScene.o.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-popoverBt>(...)");
        ?? duxPopoverPrompt = new DuxPopoverPrompt(activity, c0s0w, view2, false, iPx2dip + 60, objArr == true ? 1 : 0, 32);
        DuxPopoverPrompt.ArrowLocation location = DuxPopoverPrompt.ArrowLocation.RIGHT;
        Intrinsics.checkNotNullParameter(location, "location");
        duxPopoverPrompt.LJIILIIL = location;
        objectRef.element = duxPopoverPrompt;
        ((DuxMultiStylePrompt) objectRef.element).LJFF((int) UIUtils.dip2Px(memoriesListScene.getActivity(), 10.0f), 0);
        if (!z) {
            CreativeMonitorExperiment.LJII("flashback_local_album_close", AFLambdaS373S0000000_17.get$arr$(17));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.lis.MemoriesListScene$initClick$2$3", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListScene$initClick$2$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        ErrorTextDataRes errorTextDataRes;
        List<ErrorTextDataRes> matches;
        ErrorTextDataRes errorTextDataRes2;
        String originalText;
        String value;
        List<ErrorTextDataRes> matches2;
        ErrorTextDataRes errorTextDataRes3;
        List<Replacements> replacements;
        Replacements replacements2;
        List<ErrorTextDataRes> matches3;
        ErrorTextDataRes errorTextDataRes4;
        TextStickerInputLayoutV3 textStickerInputLayoutV3 = (TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0;
        String simpleName = null;
        if (textStickerInputLayoutV3.P.LIZLLL >= 0) {
            InterfaceC709600Rlj mTextStickerInputMobListener = textStickerInputLayoutV3.getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                TextCorrectResult textCorrectResult = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).Q;
                if (textCorrectResult != null && (matches3 = textCorrectResult.getMatches()) != null && (errorTextDataRes4 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches3, ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).P.LIZLLL)) != null) {
                    originalText = errorTextDataRes4.getOriginalText();
                } else {
                    originalText = null;
                }
                TextCorrectResult textCorrectResult2 = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).Q;
                if (textCorrectResult2 != null && (matches2 = textCorrectResult2.getMatches()) != null && (errorTextDataRes3 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches2, ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).P.LIZLLL)) != null && (replacements = errorTextDataRes3.getReplacements()) != null && (replacements2 = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements, 0)) != null) {
                    value = replacements2.getValue();
                } else {
                    value = null;
                }
                mTextStickerInputMobListener.LJIILL("ignore", originalText, value);
            }
            TextCorrectResult textCorrectResult3 = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).Q;
            if (textCorrectResult3 != null && (matches = textCorrectResult3.getMatches()) != null && (errorTextDataRes2 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches, ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).P.LIZLLL)) != null) {
                TextStickerInputLayoutV3 textStickerInputLayoutV32 = (TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0;
                int offset = errorTextDataRes2.getOffset();
                String originalText2 = errorTextDataRes2.getOriginalText();
                if (originalText2 == null) {
                    originalText2 = "";
                }
                textStickerInputLayoutV32.getClass();
                String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
                ((TextCorrectionApi) CreativeNetworkFactory.LIZ(strLIZIZ, TextCorrectionApi.class, 1112, null)).setIgnoreText(offset, originalText2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS375S0000000_18.get$arr$(171), 83), new AConsumerS107S0100000_20((Function1) AFLambdaS375S0000000_18.get$arr$(172), 83));
            }
            C0X73 c0x73 = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).P;
            List<RectF> list = c0x73.LIZIZ;
            if (list != null) {
                ((ArrayList) list).set(c0x73.LIZLLL, new RectF());
            }
            TextCorrectResult textCorrectResult4 = ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).Q;
            Intrinsics.checkNotNull(textCorrectResult4);
            List<ErrorTextDataRes> matches4 = textCorrectResult4.getMatches();
            if (matches4 != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches4, ((TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0).P.LIZLLL)) != null) {
                errorTextDataRes.setOffset(-1);
            }
            TextStickerInputLayoutV3 textStickerInputLayoutV33 = (TextStickerInputLayoutV3) aCListenerS54S0100000_17.l0;
            textStickerInputLayoutV33.P.LJ++;
            textStickerInputLayoutV33.LJJIIJZLJL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$initOtherView$4", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$initOtherView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        aCListenerS54S0100000_17.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            PublishPresenter publishPresenter = (PublishPresenter) ((EditRootScene) aCListenerS54S0100000_17.l0).o.getValue();
            String str = ((EditRootScene) aCListenerS54S0100000_17.l0).e;
            publishPresenter.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
            eventMapBuilderNewBuilder.appendParam("shoot_way", C722170SEi.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("entrance", C722170SEi.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("edit_page_icon", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("is_multi_content", 0);
            eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("click_download_icon", mapBuilder);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("shoot_type", (String) null);
            eventMapBuilderNewBuilder2.appendParam("shoot_entrance", C722170SEi.LIZIZ);
            eventMapBuilderNewBuilder2.appendParam("enter_from", "video_edit_page");
            eventMapBuilderNewBuilder2.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder2.appendParam("prop_id_list", C717400RyJ.LIZ.getInfoStickerIds());
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1298460jmj.onEvent("teen_download_click", mapBuilder2);
            TimonMedia.withWritePermission(publishPresenter.LIZJ(), new TimonMedia.ExtraInfo("bpea-teen_creation_save_album_request_storage", true, true, UiExtKt.LJIILJJIL(R.string.__res_0x7f118805), false), TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS146S1200000_17(publishPresenter, (Bitmap) null, str, 3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.cre2.edi.EditRootScene$onViewCreated$2", "com_ss_android_ugc_aweme_teen_creation_edit_EditRootScene$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String str;
        TestRootScene testRootScene = (TestRootScene) aCListenerS54S0100000_17.l0;
        VideoPublishEditModel videoPublishEditModel = testRootScene.o;
        String simpleName = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        boolean z = !videoPublishEditModel.autoEnhanceOn;
        Button button = testRootScene.v;
        if (button != null) {
            if (z) {
                str = "画质增强 状态：开启";
            } else {
                str = "画质增强 状态：关闭";
            }
            button.setText(str);
        }
        VideoPublishEditModel videoPublishEditModel2 = testRootScene.o;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        videoPublishEditModel2.autoEnhanceOn = z;
        int i = 0;
        for (Object obj : testRootScene.getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImageEditBean imageEditBean = (ImageEditBean) obj;
            imageEditBean.getHdrInfo().setEnableHDRNet(!imageEditBean.getHdrInfo().getEnableHDRNet());
            if (i != testRootScene.x) {
                imageEditBean.getPreviewInfo().setAsyncTask(AsyncTask.PREVIEW_TO_FILE);
            }
            i = i2;
        }
        testRootScene.LLJJJIL().g8(true);
        testRootScene.LLJJJ().be0();
        if (testRootScene.x > 0) {
            testRootScene.LLJJJ().p80(testRootScene.getItems().get(testRootScene.x - 1));
        }
        if (testRootScene.x < testRootScene.getItems().size() - 1) {
            testRootScene.LLJJJ().p80(testRootScene.getItems().get(testRootScene.x + 1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tes.TestRootScene$initTestToolBar$6", "com_ss_android_ugc_aweme_test_TestRootScene$initTestToolBar$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        List<ErrorTextDataRes> matches;
        ErrorTextDataRes errorTextDataRes;
        List<ErrorTextDataRes> matches2;
        ErrorTextDataRes errorTextDataRes2;
        InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView = (InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0;
        String simpleName = null;
        if (infiniTextAutomaticErrorCorrectionView.a.LIZLLL >= 0) {
            TextCorrectResult textCorrectResult = infiniTextAutomaticErrorCorrectionView.b;
            if (textCorrectResult != null && (matches2 = textCorrectResult.getMatches()) != null && (errorTextDataRes2 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches2, ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).a.LIZLLL)) != null) {
                InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView2 = (InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0;
                int offset = errorTextDataRes2.getOffset();
                String originalText = errorTextDataRes2.getOriginalText();
                if (originalText == null) {
                    originalText = "";
                }
                infiniTextAutomaticErrorCorrectionView2.getClass();
                String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
                ((TextCorrectionApi) CreativeNetworkFactory.LIZ(strLIZIZ, TextCorrectionApi.class, 1112, null)).setIgnoreText(offset, originalText).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(274), 72), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(275), 72));
            }
            C0X73 c0x73 = ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).a;
            List<RectF> list = c0x73.LIZIZ;
            if (list != null) {
                ((ArrayList) list).set(c0x73.LIZLLL, new RectF());
            }
            TextCorrectResult textCorrectResult2 = ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).b;
            if (textCorrectResult2 != null && (matches = textCorrectResult2.getMatches()) != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches, ((InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0).a.LIZLLL)) != null) {
                errorTextDataRes.setOffset(-1);
            }
            InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView3 = (InfiniTextAutomaticErrorCorrectionView) aCListenerS54S0100000_17.l0;
            infiniTextAutomaticErrorCorrectionView3.a.LJ++;
            infiniTextAutomaticErrorCorrectionView3.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.v.InfiniTextAutomaticErrorCorrectionView$initAutoCorrectView$3", "com_ss_android_ugc_aweme_tools_infini_text_view_InfiniTextAutomaticErrorCorrectionView$initAutoCorrectView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        String string;
        String value;
        C744050T0m c744050T0m = (C744050T0m) aCListenerS54S0100000_17.l0;
        RecCoverTitleBean value2 = c744050T0m.LJIJ.d.getValue();
        if (value2 == null || (string = Long.valueOf(value2.getId()).toString()) == null) {
            string = "standard";
        }
        String simpleName = null;
        if (c744050T0m.LJIJ.d.getValue() == null && (value = c744050T0m.LJIJ.e.getValue()) != null && value.length() != 0) {
            FragmentActivity fragmentActivity = c744050T0m.LIZ;
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = c744050T0m.LIZ.getResources().getString(R.string.__res_0x7f11737e);
            c1drd.LIZ(c744050T0m.LIZ.getResources().getString(R.string.__res_0x7f110cca), null);
            c1drd.LIZIZ(c744050T0m.LIZ.getResources().getString(R.string.__res_0x7f110e8b), new ACListenerS72S1100000_17(c744050T0m, string, 1));
            CreativeStyleDialogFactory.LIZ(fragmentActivity, 1212, c1drd).show();
        } else {
            c744050T0m.LJIIJ.LJIIIIZZ();
            C744000T0h c744000T0h = c744050T0m.LJIJ;
            c744000T0h.a.setValue(Unit.INSTANCE);
            c744000T0h.b.setValue(Integer.valueOf(c744050T0m.LJIJJ.Yk1()));
            c744000T0h.d.setValue(null);
            c744000T0h.e.setValue(null);
            InterfaceC743950T0c interfaceC743950T0c = c744050T0m.LJIIJJI;
            if (interfaceC743950T0c != null) {
                interfaceC743950T0c.LJIIJJI(string);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.cov.tex.ef.EffectTextWithRecTitleMgr$addEffectTextPanelWithTitle$4$1", "com_ss_android_ugc_gamora_editor_cover_text_effect_EffectTextWithRecTitleMgr$addEffectTextPanelWithTitle$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS54S0100000_17 aCListenerS54S0100000_17, View view) {
        NLETrack next;
        C0S1H c0s1h = (C0S1H) ((EditMusicScene) aCListenerS54S0100000_17.l0).LLJJL().Ll().getValue();
        String simpleName = null;
        if (c0s1h != null) {
            EditMusicScene editMusicScene = (EditMusicScene) aCListenerS54S0100000_17.l0;
            if (c0s1h instanceof C1114490f00) {
                C712410RqG c712410RqGLLJJIJI = ((C1114490f00) c0s1h).LLJJIJI();
                NLEModel nLEModelLJIIIZ = c712410RqGLLJJIJI.LIZ.LJIIIZ();
                Intrinsics.checkNotNull(nLEModelLJIIIZ);
                List<NLETrack> listLJFF = C721520SBv.LJFF(nLEModelLJIIIZ);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJFF) {
                    if (C721520SBv.LJIILIIL((NLETrack) obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ((NLETrack) it.next());
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        NLETrack nLETrack = next;
                        Intrinsics.checkNotNull(nLETrack);
                        if (C721520SBv.LJIIL(nLETrack)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                NLETrack nLETrack2 = next;
                if (nLETrack2 != null) {
                    nLETrack2.LJJIIJ(0);
                }
                c712410RqGLLJJIJI.LIZ.LIZJ();
                c712410RqGLLJJIJI.LIZ.LJFF();
                InterfaceC744940T3x interfaceC744940T3xLJJJI = C2268221DjV.LIZ().LJJIIJ().LJJJI(editMusicScene.LLJLIL(), null);
                NLEModel nLEModelLJIIIZ2 = c712410RqGLLJJIJI.LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
                EditMusicViewModel editMusicViewModel = editMusicScene.o;
                if (editMusicViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                    editMusicViewModel = null;
                }
                C721230SAs.LJII(nLEModelLJIIIZ2, interfaceC744940T3xLJJJI, editMusicViewModel, editMusicScene.b.LIZ);
                editMusicScene.LLJLLIL().LJJIJIIJIL(editMusicScene.LLJLIL().getAdvanceEditorModel().getShowAudioEditTip());
                editMusicScene.LLJLLIL().LJJIJIIJI(editMusicScene.LLJLIL().getAdvanceEditorModel().getAudioEditTipTitle());
                EditMusicViewModel editMusicViewModel2 = editMusicScene.o;
                if (editMusicViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                    editMusicViewModel2 = null;
                }
                AdvanceEditorModel advanceEditorModel = editMusicScene.LLJLIL().getAdvanceEditorModel();
                Intrinsics.checkNotNullExpressionValue(advanceEditorModel, "getAdvanceEditorModel(...)");
                editMusicViewModel2.rf1(advanceEditorModel);
                AdvancedEditMobHelperKt.LJJJLZIJ("click_banner_dustbin", "clip_edit_music");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS54S0100000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.mu.EditMusicScene$setupListeners$3$onDeleteEditorMusic$1", "com_ss_android_ugc_gamora_editor_music_EditMusicScene$setupListeners$3$onDeleteEditorMusic$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0643  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS54S0100000_17 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS54S0100000_17.LIZ$5(Y.ACListenerS54S0100000_17, android.view.View):void");
    }
}
