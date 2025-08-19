package com.bytedance.android.live.liveinteract.digitavatar;

import O.O;
import X.C0BST;
import X.C0CB7;
import X.C0CGH;
import X.C0CGN;
import X.C0CGS;
import X.C0CGU;
import X.C0CGX;
import X.C0CGZ;
import X.C0CKT;
import X.C0Q6W;
import X.C0Q6Y;
import X.C0Q7I;
import X.C0XNL;
import X.C12M5;
import X.C1480860oWv;
import X.C1480900oWz;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C197309121o;
import X.C274780Aj3;
import X.C289910BHu;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C310700Bzt;
import X.C311320C2d;
import X.C311340C2f;
import X.C311350C2g;
import X.C314960CGd;
import X.C314990CGg;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1480980oX7;
import X.InterfaceC314930CGa;
import X.InterfaceC315010CGi;
import X.InterfaceC639450Ovs;
import X.InterfaceC659450Pn2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.event.ReleaseStatus;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.voicechat.api.KtvDigitAvatarApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareLiveSDKService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.config.KtvAvatarResourceConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.UploadAvatar2AuditResponse;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.file.FileUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.livestreamv2.ILiveStream;
import defpackage.v2;
import io.reactivex.Observable;
import java.io.File;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public abstract class DigitAvatarRecognitionDialog extends LiveDialogFragment {
    public static final C314960CGd Companion = new Object() { // from class: X.0CGd
    };
    public ImageView agreementBackView;
    public HSImageView agreementIcon;
    public TextView agreementOkBtn;
    public TextView agreementTitleView;
    public LinearLayout agreementTitleViewContainer;
    public HSImageView avatarImage;
    public String avatarModel;
    public InterfaceC315010CGi avatarStickerDownloadListener;
    public boolean avatarStickerReady;
    public DataCenter dataCenter;
    public FrameLayout digitAvatarRecognitionRoot;
    public ImageView digitAvatarRecognitionRule;
    public Sticker digitAvatarSticker;
    public LiveDoubleColorBallAnimationView douyinLoadingView;
    public DigitAvatarMsgController effectMsgController;
    public boolean effectReady;
    public LinearLayout followFaceBtn;
    public ImageView hotsoonLoadingView;
    public File imageFile;
    public C0Q7I imagePicker;
    public boolean isStaticResultPreview;
    public LinearLayout loadingLayout;
    public TextView loadingTextView;
    public TextView okBtn;
    public ImageView openCameraBtn;
    public ImageView openPhotoBtn;
    public Sticker pendingSticker;
    public HSImageView photoPreviewImage;
    public InterfaceC314930CGa preSurfaceView;
    public IMiddlewareLiveComposerManager previewComposerManager;
    public FrameLayout previewContainer;
    public InterfaceC639450Ovs previewLiveStream;
    public TextView reRecognitionBtn;
    public RecognitionType recType;
    public ConstraintLayout recognitionLayout;
    public ConstraintLayout recognitionResultLayout;
    public Sticker recognitionSticker;
    public InterfaceC315010CGi recognitionStickerDownloadListener;
    public boolean recognitionStickerReady;
    public View rootView;
    public FrameLayout userAgreementLayout;
    public long lastTime = System.currentTimeMillis();
    public AvatarGender avatarGender = C311350C2g.LIZJ();
    public final Lazy uiHandler$delegate = LazyKt__LazyJVMKt.lazy((DigitAvatarRecognitionDialog$uiHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog$uiHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DigitAvatarRecognitionDialog$uiHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C0CGN effectMsgListener = new C0CGS() { // from class: X.0CGN
        @Override // X.C0CGS
        public final void LIZIZ(DigitAvatarMsgController.AvatarStickerType stickerType) throws JSONException {
            Intrinsics.checkNotNullParameter(stickerType, "stickerType");
            C0CB7.LJIIIIZZ("recognition", stickerType.name());
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            String strName = stickerType.name();
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJIIL("recognition", strName);
            int i = C0CGO.LIZ[stickerType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.LIZ.logInfo("avatar sticker ready!");
                    DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
                    digitAvatarRecognitionDialog.avatarStickerReady = true;
                    digitAvatarRecognitionDialog.onAvatarStickerReady(stickerType);
                    final DigitAvatarRecognitionDialog digitAvatarRecognitionDialog2 = this.LIZ;
                    String str = digitAvatarRecognitionDialog2.avatarModel;
                    if (str != null) {
                        digitAvatarRecognitionDialog2.logInfo("发送识别出来的模型数据给avatar演唱道具");
                        DigitAvatarMsgController effectMsgController = digitAvatarRecognitionDialog2.getEffectMsgController();
                        if (effectMsgController != null) {
                            effectMsgController.LJ(str);
                        }
                        if (digitAvatarRecognitionDialog2.getRecType() != DigitAvatarRecognitionDialog.RecognitionType.RESULT) {
                            digitAvatarRecognitionDialog2.getUiHandler().postDelayed(new Runnable() { // from class: X.0CGP
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (digitAvatarRecognitionDialog2.isViewValid()) {
                                        digitAvatarRecognitionDialog2.captureImage();
                                    }
                                }
                            }, 1000L);
                        }
                    }
                    this.LIZ.hideLoading();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.LIZ.logInfo("recognition sticker ready!");
            DigitAvatarRecognitionDialog digitAvatarRecognitionDialog3 = this.LIZ;
            digitAvatarRecognitionDialog3.recognitionStickerReady = true;
            File file = digitAvatarRecognitionDialog3.imageFile;
            if (file == null) {
                return;
            }
            digitAvatarRecognitionDialog3.logInfo("recognition sticker ready，and image picked");
            digitAvatarRecognitionDialog3.sendMsgEffect2StartRecognition(file);
        }

        @Override // X.C0CGS
        public final void LIZJ(AvatarGender gender, String avatarMode) {
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(avatarMode, "avatarMode");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive形象识别成功回调：gender=");
            sb.append(gender);
            sb.append(", avatarData=");
            sb.append(avatarMode);
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            if (this.LIZ.isViewValid()) {
                this.LIZ.setAvatarModeData(avatarMode, gender);
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d89));
                this.LIZ.onAvatarRecognitionSuccess(gender, avatarMode);
            }
        }

        @Override // X.C0CGS
        public final void LIZLLL(int i, String errMsg) throws JSONException {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            ALogger.i("KtvDigitAvatar", "receive形象识别失败回调");
            if (i >= 0) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119d84, errMsg));
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d83));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effect recognition fail, errCode=");
            sb.append(i);
            sb.append(", errMsg=");
            sb.append(errMsg);
            C0CB7.LJIIIZ(StringBuilderCache.release(sb));
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("effect recognition fail, errCode=");
            sb2.append(i);
            sb2.append(", errMsg=");
            sb2.append(errMsg);
            String strRelease = StringBuilderCache.release(sb2);
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJIILIIL(strRelease);
            this.LIZ.dismissAllowingStateLoss();
        }

        @Override // X.C0CGS
        public final void LIZ(int i, long j, InterfaceC639450Ovs interfaceC639450Ovs) {
            KtvSingMode value;
            C15873063g status;
            InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
            if (i == 0 && C309430Bxq.LJ() == 9 && LiveInfraPluginProperties.LIVE_KTV_DIGIT_AVATAR_FOLLOW_FACE.LIZ().booleanValue()) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
                    value = interfaceC1162204ZtHl1.getValue();
                } else {
                    value = null;
                }
                if (value == KtvSingMode.DIGIT_AVATAR && interfaceC639450Ovs != null && (status = interfaceC639450Ovs.getStatus()) != null && status.LIZ()) {
                    DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
                    if (j - digitAvatarRecognitionDialog.lastTime > PageSessionHandleDelay.DEFAULT) {
                        digitAvatarRecognitionDialog.lastTime = j;
                        ALogger.i("KtvDigitAvatar", "The camera is driven in real time, and no face is recognized");
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b288));
                        return;
                    }
                    return;
                }
            }
            this.LIZ.lastTime = j;
        }
    };
    public final InterfaceC659450Pn2 effectInitListener = new InterfaceC659450Pn2() { // from class: X.0CGc
        @Override // X.InterfaceC659450Pn2
        public final void LJLJL() {
            DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
            digitAvatarRecognitionDialog.effectReady = true;
            Sticker sticker = digitAvatarRecognitionDialog.pendingSticker;
            if (sticker != null) {
                digitAvatarRecognitionDialog.pendingSticker = null;
                digitAvatarRecognitionDialog.addSticker(sticker);
            }
        }
    };

    public abstract DigitAvatarRecognitionScene getRecognitionScene();

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarRecognitionDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public void onAvatarStickerDownloaded(AvatarGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
    }

    public abstract boolean useStaticPreview();

    public final ImageView getAgreementBackView() {
        return this.agreementBackView;
    }

    public final HSImageView getAgreementIcon() {
        return this.agreementIcon;
    }

    public final TextView getAgreementOkBtn() {
        return this.agreementOkBtn;
    }

    public final TextView getAgreementTitleView() {
        return this.agreementTitleView;
    }

    public final LinearLayout getAgreementTitleViewContainer() {
        return this.agreementTitleViewContainer;
    }

    public final HSImageView getAvatarImage() {
        return this.avatarImage;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final FrameLayout getDigitAvatarRecognitionRoot() {
        return this.digitAvatarRecognitionRoot;
    }

    public final ImageView getDigitAvatarRecognitionRule() {
        return this.digitAvatarRecognitionRule;
    }

    public final LiveDoubleColorBallAnimationView getDouyinLoadingView() {
        return this.douyinLoadingView;
    }

    public final DigitAvatarMsgController getEffectMsgController() {
        return this.effectMsgController;
    }

    public final LinearLayout getFollowFaceBtn() {
        return this.followFaceBtn;
    }

    public final ImageView getHotsoonLoadingView() {
        return this.hotsoonLoadingView;
    }

    public final LinearLayout getLoadingLayout() {
        return this.loadingLayout;
    }

    public final TextView getLoadingTextView() {
        return this.loadingTextView;
    }

    public final TextView getOkBtn() {
        return this.okBtn;
    }

    public final ImageView getOpenCameraBtn() {
        return this.openCameraBtn;
    }

    public final ImageView getOpenPhotoBtn() {
        return this.openPhotoBtn;
    }

    public final HSImageView getPhotoPreviewImage() {
        return this.photoPreviewImage;
    }

    public final InterfaceC314930CGa getPreSurfaceView() {
        return this.preSurfaceView;
    }

    public final FrameLayout getPreviewContainer() {
        return this.previewContainer;
    }

    public final TextView getReRecognitionBtn() {
        return this.reRecognitionBtn;
    }

    public final RecognitionType getRecType() {
        return this.recType;
    }

    public final ConstraintLayout getRecognitionLayout() {
        return this.recognitionLayout;
    }

    public final ConstraintLayout getRecognitionResultLayout() {
        return this.recognitionResultLayout;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final FrameLayout getUserAgreementLayout() {
        return this.userAgreementLayout;
    }

    public final boolean isStaticResultPreview() {
        return this.isStaticResultPreview;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RecognitionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RecognitionType[] $VALUES;
        public static final RecognitionType CAMERA;
        public static final RecognitionType DEFAULT;
        public static final RecognitionType PHOTO;
        public static final RecognitionType RESULT;

        public static EnumEntries<RecognitionType> getEntries() {
            return $ENTRIES;
        }

        public static RecognitionType[] values() {
            return (RecognitionType[]) $VALUES.clone();
        }

        static {
            RecognitionType recognitionType = new RecognitionType("DEFAULT", 0);
            DEFAULT = recognitionType;
            RecognitionType recognitionType2 = new RecognitionType("PHOTO", 1);
            PHOTO = recognitionType2;
            RecognitionType recognitionType3 = new RecognitionType("CAMERA", 2);
            CAMERA = recognitionType3;
            RecognitionType recognitionType4 = new RecognitionType("RESULT", 3);
            RESULT = recognitionType4;
            RecognitionType[] recognitionTypeArr = {recognitionType, recognitionType2, recognitionType3, recognitionType4};
            $VALUES = recognitionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(recognitionTypeArr);
        }

        public static RecognitionType valueOf(String str) {
            return (RecognitionType) Enum.valueOf(RecognitionType.class, str);
        }

        public RecognitionType(String str, int i) {
        }
    }

    public final Handler getUiHandler() {
        return (Handler) this.uiHandler$delegate.getValue();
    }

    public final boolean isAnchor() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || !DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false)) {
            return false;
        }
        return true;
    }

    private final void showLoading() {
        LinearLayout linearLayout = this.loadingLayout;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(linearLayout);
        }
        boolean z = C0BST.LIZ;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.douyinLoadingView;
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.douyinLoadingView;
        if (liveDoubleColorBallAnimationView2 != null) {
            liveDoubleColorBallAnimationView2.startAnimate();
        }
    }

    public final void hideLoading() {
        LinearLayout linearLayout = this.loadingLayout;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
        boolean z = C0BST.LIZ;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.douyinLoadingView;
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.douyinLoadingView;
        if (liveDoubleColorBallAnimationView2 != null) {
            liveDoubleColorBallAnimationView2.stopAnimate();
        }
    }

    private final void addPreSurfaceView() {
        SurfaceView surfaceView;
        InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
        if (interfaceC314930CGa != null && (surfaceView = interfaceC314930CGa.getSurfaceView()) != null) {
            ViewParent parent = surfaceView.getParent();
            if (!Intrinsics.areEqual(parent, this.previewContainer) && (parent instanceof ViewGroup)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, surfaceView);
            }
            FrameLayout frameLayout = this.previewContainer;
            if (frameLayout != null) {
                frameLayout.addView(surfaceView, new ViewGroup.LayoutParams(-1, -1));
            }
            UtilityKotlinExtentionsKt.LJIJI(surfaceView);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).setIsOpenCropImagePage(false);
        DigitAvatarMsgController digitAvatarMsgController = this.effectMsgController;
        if (digitAvatarMsgController != null) {
            MessageCenter.removeListener(digitAvatarMsgController);
            QmiHandler.removeCallbacksAndMessages2(digitAvatarMsgController.b, null);
        }
        QmiHandler.removeCallbacksAndMessages2(getUiHandler(), null);
        this.avatarStickerDownloadListener = null;
        this.recognitionStickerDownloadListener = null;
        InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
        if (interfaceC314930CGa != null) {
            interfaceC314930CGa.LIZ(this.effectInitListener);
        }
        InterfaceC314930CGa interfaceC314930CGa2 = this.preSurfaceView;
        if (interfaceC314930CGa2 != null) {
            interfaceC314930CGa2.release();
        }
    }

    public final void showAvatarPreviewView() {
        IMiddlewareLiveComposerManager iMiddlewareLiveComposerManager;
        Sticker sticker = this.recognitionSticker;
        if (sticker != null && (iMiddlewareLiveComposerManager = this.previewComposerManager) != null) {
            iMiddlewareLiveComposerManager.removeCurrentSticker("livedigitavatar", sticker, "KtvDigitAvatar_showAvatarPreviewView");
        }
        Sticker sticker2 = this.digitAvatarSticker;
        if (sticker2 != null) {
            addSticker(sticker2);
            switch2RecognitionResultView();
            logInfo("waiting avatar sticker ready...");
            return;
        }
        logError$default(this, "形象识别成功后，形象道具还未下载完成", null, 2, null);
    }

    private final void initData() {
        InterfaceC314930CGa interfaceC314930CGaCreateDigitAvatarPreView;
        Context context = getContext();
        InterfaceC639450Ovs liveStream = null;
        if (context != null) {
            interfaceC314930CGaCreateDigitAvatarPreView = ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).createDigitAvatarPreView(context);
        } else {
            interfaceC314930CGaCreateDigitAvatarPreView = null;
        }
        this.preSurfaceView = interfaceC314930CGaCreateDigitAvatarPreView;
        if (interfaceC314930CGaCreateDigitAvatarPreView != null) {
            liveStream = interfaceC314930CGaCreateDigitAvatarPreView.getLiveStream();
        }
        this.previewLiveStream = liveStream;
        this.previewComposerManager = ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(LiveEffectContextFactoryType.DIGIT_AVATAR).getComposerManager();
        this.effectMsgController = new DigitAvatarMsgController(this.previewLiveStream);
        this.imagePicker = ((IMiddlewareLiveSDKService) ServiceManager.LJIIJ(IMiddlewareLiveSDKService.class)).createImagePicker(getActivity(), this, "KtvDigitAvatarRecognitionImagePicker", 10, 15, 360, 640, new InterfaceC1480980oX7() { // from class: X.0CGY
            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onError(String str) {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
            }

            @Override // X.InterfaceC1480980oX7
            public final void onCanceled() throws JSONException {
                C0CB7.LJIIIZ("user cancel pick/take photo");
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJIILIIL("user cancel pick/take photo");
                Handler uiHandler = this.a.getUiHandler();
                final DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.a;
                uiHandler.post(new Runnable() { // from class: X.0CGb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC314930CGa preSurfaceView = digitAvatarRecognitionDialog.getPreSurfaceView();
                        if (preSurfaceView != null) {
                            preSurfaceView.closeCamera();
                        }
                        digitAvatarRecognitionDialog.dismissAllowingStateLoss();
                    }
                });
            }

            @Override // X.InterfaceC1480980oX7
            public final void onPicked(String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) throws JSONException {
                boolean z;
                InterfaceC314930CGa preSurfaceView = this.a.getPreSurfaceView();
                if (preSurfaceView != null) {
                    preSurfaceView.closeCamera();
                }
                if (!this.a.isViewValid()) {
                    this.a.logInfo("image picked, but recognition dialog view invalid");
                    return;
                }
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    ALogger.e("KtvDigitAvatar", "user selected photo path is null or empty");
                    ToastUtil.centerToast(R.string.__res_0x7f119d80);
                    C0CB7.LJIIIZ("user selected photo path is null or empty");
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIILIIL("user selected photo path is null or empty");
                    this.a.dismissAllowingStateLoss();
                    return;
                }
                File file = new File(str);
                if (!file.exists()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("user selected photo don't exists in path ");
                    sb.append(str);
                    ALogger.e("KtvDigitAvatar", StringBuilderCache.release(sb));
                    ToastUtil.centerToast(R.string.__res_0x7f119d80);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user selected photo don't exists in path ");
                    sb2.append(str);
                    C0CB7.LJIIIZ(StringBuilderCache.release(sb2));
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("user selected photo don't exists in path ");
                    sb3.append(str);
                    String strRelease = StringBuilderCache.release(sb3);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIILIIL(strRelease);
                    this.a.dismissAllowingStateLoss();
                    return;
                }
                this.a.onImagePicked(file);
            }
        }, null, ".png");
    }

    private final void initListener() {
        InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
        if (interfaceC314930CGa != null) {
            interfaceC314930CGa.LIZIZ(this.effectInitListener);
        }
        DigitAvatarMsgController digitAvatarMsgController = this.effectMsgController;
        if (digitAvatarMsgController != null) {
            digitAvatarMsgController.c = this.effectMsgListener;
        }
        ImageView imageView = this.openPhotoBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 361));
        }
        ImageView imageView2 = this.openCameraBtn;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 362));
        }
        TextView textView = this.reRecognitionBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog.initListener.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    anonymousClass3.getClass();
                    C310700Bzt.LIZLLL("avatar_panel", DataCenterMiddlewareExKt.isMiddlewareAnchor(DigitAvatarRecognitionDialog.this.getDataCenter(), false));
                    C0CGH.LIZ(DigitAvatarRecognitionDialog.this.getContext(), DigitAvatarRecognitionDialog.this.getFragmentManager(), DigitAvatarRecognitionDialog.this.getDataCenter(), true, new ALambdaS837S0100000_6(DigitAvatarRecognitionDialog.this, 75));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$initListener$3", "com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarRecognitionDialog$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextView textView2 = this.okBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 363));
        }
    }

    public final void captureImage() {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        String str = C0CGZ.LIZ;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI()), C0CGZ.LIZIZ);
        if (!file.exists()) {
            file.mkdirs();
        }
        bundle.putString("outputPathWithEffect", file.getAbsolutePath());
        bundle.putFloat("interval", 0.0f);
        bundle.putInt("frameCount", 1);
        InterfaceC639450Ovs interfaceC639450Ovs = this.previewLiveStream;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.o0(bundle, new ILiveStream.CatchVideoCallback() { // from class: X.0OjT
                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                public final void onComplete() {
                    ALogger.i("KtvDigitAvatar", "capture image success.");
                }

                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                public final void onError(int i, String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("capture image fail. code=");
                    sb.append(i);
                    sb.append(", msg=");
                    sb.append(str2);
                    ALogger.e("KtvDigitAvatar", StringBuilderCache.release(sb));
                }

                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                public final void onCompleteOnce(String str2, long j, long j2, int i, int i2, int i3) {
                    ILiveStream.CatchMediaDataCallback.CC.$default$onCompleteOnce(this, str2, j, j2, i, i2, i3);
                }
            });
        }
    }

    public final void pickImageWidthCamera() {
        InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
        if (interfaceC314930CGa != null) {
            interfaceC314930CGa.closeCamera();
        }
        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
        C0Q7I c0q7i = this.imagePicker;
        if (c0q7i != null) {
            C1480900oWz c1480900oWz = (C1480900oWz) c0q7i;
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
            c1480900oWz.LJFF = String.valueOf(System.currentTimeMillis());
            ((IRoomService) ServiceManager.getService(IRoomService.class)).savePermissionGrantStatus(PermissionGrantStatus.GRANT_DOING);
            C1480860oWv.LJIIJ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40004, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
        }
    }

    public final void pickImageWithGallery() {
        InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
        if (interfaceC314930CGa != null) {
            interfaceC314930CGa.closeCamera();
        }
        RxBus.LIZJ().LIZ(new ReleaseSensitivePermissionEvent(ReleaseStatus.Start));
        C0Q7I c0q7i = this.imagePicker;
        if (c0q7i != null) {
            C1480900oWz c1480900oWz = (C1480900oWz) c0q7i;
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
            c1480900oWz.LJFF = String.valueOf(System.currentTimeMillis());
            ((IRoomService) ServiceManager.getService(IRoomService.class)).savePermissionGrantStatus(PermissionGrantStatus.GRANT_DOING);
            C1480860oWv.LJIILL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40003, C1480900oWz.LJJII, c1480900oWz.LJJI);
        }
    }

    private final void uploadImage2Audit() {
        boolean z;
        long id;
        IRoom iRoomSafeRoom;
        logInfo("fire uploadImage2Audit()...");
        File file = this.imageFile;
        File fileLIZ = C0CGZ.LIZ();
        if (file != null && fileLIZ != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter)) != null) {
                id = iRoomSafeRoom.getId();
            } else {
                id = 0;
            }
            logInfo("start 上传图片去审核...");
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("origin_file", new TypedFile("image/jpeg", file));
            multipartTypedOutput.addPart("avatar_file", new TypedFile("image/jpeg", fileLIZ));
            Observable<C12M5<UploadAvatar2AuditResponse>> observableUploadImage4Audit = ((KtvDigitAvatarApi) LiveClient.get().getService(KtvDigitAvatarApi.class)).uploadImage4Audit(id, multipartTypedOutput);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableUploadImage4Audit.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 96), 46), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 97), 46));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("originFile is null (");
        boolean z2 = true;
        if (file == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(") or avatarFile is null (");
        if (fileLIZ != null) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(").");
        logInfo(StringBuilderCache.release(sb));
    }

    public void onOkBtnClick() {
        boolean z;
        String str;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        boolean z2;
        if (this.recType != RecognitionType.RESULT) {
            String str2 = C0CGZ.LIZ;
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI()), C0CGZ.LIZIZ);
            if (!file.exists()) {
                file.mkdirs();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                File fileLIZIZ = C0CGZ.LIZIZ();
                for (File file2 : fileArrListFiles) {
                    File file3 = new File(fileLIZIZ, file2.getName());
                    try {
                        FileUtils.LIZIZ(file2, file3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.dig6.dig14", "movcapftem1", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("KtvDigitAvatar", O.C("file rename to fail. srcfile=", file2.getPath(), ", dstFile=", file3.getPath()), e);
                    }
                }
            }
            C310650Bzo c310650Bzo = C311320C2d.q;
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null && (interfaceC1162204ZtCl1 = c311320C2dLIZ.cl1()) != null) {
                if (this.recType == RecognitionType.DEFAULT) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                interfaceC1162204ZtCl1.setValue(new C311340C2f(z2, this.avatarGender, this.avatarModel, 48));
            }
            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
            if (c311320C2dLIZ2 != null) {
                c311320C2dLIZ2.kl1();
            }
            if (this.recType != RecognitionType.DEFAULT) {
                uploadImage2Audit();
            }
        }
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_KTV_DIGIT_AVATAR_NO_YET_SET;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        }
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
        LinearLayout linearLayout = this.followFaceBtn;
        if (linearLayout != null && linearLayout.isSelected()) {
            z = true;
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C310700Bzt.LJ(linkedHashMap, zIsMiddlewareAnchor);
        linkedHashMap.put("avatar_type", "undefault");
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("is_emoji_allow", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_avatar_model_confirm_click", linkedHashMap, C274780Aj3.class, IRoom.class);
        dismissAllowingStateLoss();
    }

    private final void initView() {
        ConstraintLayout constraintLayout;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        HSImageView hSImageView;
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        ConstraintLayout constraintLayout2;
        HSImageView hSImageView2;
        ImageView imageView;
        ImageView imageView2;
        LinearLayout linearLayout2;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        ImageView imageView3;
        TextView textView3;
        FrameLayout frameLayout3;
        ImageView imageView4;
        HSImageView hSImageView3;
        LinearLayout linearLayout3;
        TextView textView4;
        ImageView imageView5;
        View view = this.rootView;
        TextView textView5 = null;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vkq);
        } else {
            constraintLayout = null;
        }
        this.recognitionResultLayout = constraintLayout;
        View view2 = this.rootView;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f66);
        } else {
            frameLayout = null;
        }
        this.digitAvatarRecognitionRoot = frameLayout;
        View view3 = this.rootView;
        if (view3 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.tym);
        } else {
            frameLayout2 = null;
        }
        this.previewContainer = frameLayout2;
        View view4 = this.rootView;
        if (view4 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.bci);
        } else {
            hSImageView = null;
        }
        this.avatarImage = hSImageView;
        View view5 = this.rootView;
        if (view5 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.jbk);
        } else {
            linearLayout = null;
        }
        this.followFaceBtn = linearLayout;
        View view6 = this.rootView;
        if (view6 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.vf__res_0x7f0a8cc8);
        } else {
            textView = null;
        }
        this.reRecognitionBtn = textView;
        View view7 = this.rootView;
        if (view7 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.sia);
        } else {
            textView2 = null;
        }
        this.okBtn = textView2;
        View view8 = this.rootView;
        if (view8 != null) {
            constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.vkp);
        } else {
            constraintLayout2 = null;
        }
        this.recognitionLayout = constraintLayout2;
        View view9 = this.rootView;
        if (view9 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.s_w_res_0x7f0a7f19);
        } else {
            hSImageView2 = null;
        }
        this.photoPreviewImage = hSImageView2;
        View view10 = this.rootView;
        if (view10 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.sjx);
        } else {
            imageView = null;
        }
        this.openPhotoBtn = imageView;
        View view11 = this.rootView;
        if (view11 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.sju);
        } else {
            imageView2 = null;
        }
        this.openCameraBtn = imageView2;
        View view12 = this.rootView;
        if (view12 != null) {
            linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.pws);
        } else {
            linearLayout2 = null;
        }
        this.loadingLayout = linearLayout2;
        View view13 = this.rootView;
        if (view13 != null) {
            liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.gb__res_0x7f0a2d5a);
        } else {
            liveDoubleColorBallAnimationView = null;
        }
        this.douyinLoadingView = liveDoubleColorBallAnimationView;
        View view14 = this.rootView;
        if (view14 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.ktd);
        } else {
            imageView3 = null;
        }
        this.hotsoonLoadingView = imageView3;
        View view15 = this.rootView;
        if (view15 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.pwy);
        } else {
            textView3 = null;
        }
        this.loadingTextView = textView3;
        View view16 = this.rootView;
        if (view16 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id._3zi_res_0x7f0ac262);
        } else {
            frameLayout3 = null;
        }
        this.userAgreementLayout = frameLayout3;
        View view17 = this.rootView;
        if (view17 != null) {
            imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id._94_res_0x7f0a05f7);
        } else {
            imageView4 = null;
        }
        this.agreementBackView = imageView4;
        View view18 = this.rootView;
        if (view18 != null) {
            hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id._95_res_0x7f0a05f8);
        } else {
            hSImageView3 = null;
        }
        this.agreementIcon = hSImageView3;
        View view19 = this.rootView;
        if (view19 != null) {
            linearLayout3 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view19, R.id._98_res_0x7f0a05fb);
        } else {
            linearLayout3 = null;
        }
        this.agreementTitleViewContainer = linearLayout3;
        View view20 = this.rootView;
        if (view20 != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view20, R.id._97_res_0x7f0a05fa);
        } else {
            textView4 = null;
        }
        this.agreementTitleView = textView4;
        View view21 = this.rootView;
        if (view21 != null) {
            imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view21, R.id.f65);
        } else {
            imageView5 = null;
        }
        this.digitAvatarRecognitionRule = imageView5;
        View view22 = this.rootView;
        if (view22 != null) {
            textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view22, R.id._96_res_0x7f0a05f9);
        }
        this.agreementOkBtn = textView5;
    }

    private final void switch2RecognitionResultView() {
        SurfaceView surfaceView;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        C311340C2f value;
        boolean z;
        FileCache smallImageFileCache;
        FileCache mainFileCache;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl12;
        C311340C2f value2;
        boolean z2;
        String str;
        SurfaceView surfaceView2;
        if (this.recType != RecognitionType.RESULT) {
            InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
            if (interfaceC314930CGa != null && (surfaceView2 = interfaceC314930CGa.getSurfaceView()) != null) {
                UtilityKotlinExtentionsKt.LJIL(surfaceView2);
            }
        } else {
            if (this.isStaticResultPreview) {
                HSImageView hSImageView = this.avatarImage;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                }
                File fileLIZ = C0CGZ.LIZ();
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && (interfaceC1162204ZtCl12 = c311320C2dLIZ.cl1()) != null && (value2 = interfaceC1162204ZtCl12.getValue()) != null && value2.LIZIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && fileLIZ != null) {
                    Uri uriFromFile = Uri.fromFile(fileLIZ);
                    ImagePipeline imagePipeline = Fresco.getImagePipeline();
                    if (imagePipeline != null) {
                        imagePipeline.evictFromCache(uriFromFile);
                    }
                    ImagePipelineFactory imagePipelineFactory = Fresco.getImagePipelineFactory();
                    if (imagePipelineFactory != null && (mainFileCache = imagePipelineFactory.getMainFileCache()) != null) {
                        mainFileCache.remove(new SimpleCacheKey(uriFromFile.toString()));
                    }
                    ImagePipelineFactory imagePipelineFactory2 = Fresco.getImagePipelineFactory();
                    if (imagePipelineFactory2 != null && (smallImageFileCache = imagePipelineFactory2.getSmallImageFileCache()) != null) {
                        smallImageFileCache.remove(new SimpleCacheKey(uriFromFile.toString()));
                    }
                    HSImageView hSImageView2 = this.avatarImage;
                    if (hSImageView2 != null) {
                        hSImageView2.setImageURI(uriFromFile, (Object) null);
                    }
                } else if (this.avatarGender == AvatarGender.Female) {
                    HSImageView hSImageView3 = this.avatarImage;
                    if (hSImageView3 != null) {
                        hSImageView3.setImageURI(((KtvAvatarResourceConfig) C0Q6Y.LJIIJJI.getValue(null, C0Q6Y.LIZ[10])).getGirlWithBg(), this);
                    }
                } else {
                    HSImageView hSImageView4 = this.avatarImage;
                    if (hSImageView4 != null) {
                        hSImageView4.setImageURI(((KtvAvatarResourceConfig) C0Q6Y.LJIIJJI.getValue(null, C0Q6Y.LIZ[10])).getBoyWithBg(), this);
                    }
                }
            } else {
                InterfaceC314930CGa interfaceC314930CGa2 = this.preSurfaceView;
                if (interfaceC314930CGa2 != null && (surfaceView = interfaceC314930CGa2.getSurfaceView()) != null) {
                    UtilityKotlinExtentionsKt.LJIL(surfaceView);
                }
            }
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
            if (c311320C2dLIZ2 != null && (interfaceC1162204ZtCl1 = c311320C2dLIZ2.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && value.LJ && !value.LIZJ) {
                ToastUtil.centerToast(R.string.__res_0x7f119d73);
            }
        }
        ConstraintLayout constraintLayout = this.recognitionResultLayout;
        if (constraintLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(constraintLayout);
        }
        ConstraintLayout constraintLayout2 = this.recognitionLayout;
        if (constraintLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(constraintLayout2);
        }
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
        if (this.recType == RecognitionType.DEFAULT) {
            z2 = true;
        } else {
            z2 = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C310700Bzt.LJ(linkedHashMap, zIsMiddlewareAnchor);
        if (z2) {
            str = "default";
        } else {
            str = "undefault";
        }
        linkedHashMap.put("avatar_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_avatar_model_confirm_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public final void setAgreementBackView(ImageView imageView) {
        this.agreementBackView = imageView;
    }

    public final void setAgreementIcon(HSImageView hSImageView) {
        this.agreementIcon = hSImageView;
    }

    public final void setAgreementOkBtn(TextView textView) {
        this.agreementOkBtn = textView;
    }

    public final void setAgreementTitleView(TextView textView) {
        this.agreementTitleView = textView;
    }

    public final void setAgreementTitleViewContainer(LinearLayout linearLayout) {
        this.agreementTitleViewContainer = linearLayout;
    }

    public final void setAvatarImage(HSImageView hSImageView) {
        this.avatarImage = hSImageView;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setDigitAvatarRecognitionRoot(FrameLayout frameLayout) {
        this.digitAvatarRecognitionRoot = frameLayout;
    }

    public final void setDigitAvatarRecognitionRule(ImageView imageView) {
        this.digitAvatarRecognitionRule = imageView;
    }

    public final void setDouyinLoadingView(LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView) {
        this.douyinLoadingView = liveDoubleColorBallAnimationView;
    }

    public final void setEffectMsgController(DigitAvatarMsgController digitAvatarMsgController) {
        this.effectMsgController = digitAvatarMsgController;
    }

    public final void setFollowFaceBtn(LinearLayout linearLayout) {
        this.followFaceBtn = linearLayout;
    }

    public final void setHotsoonLoadingView(ImageView imageView) {
        this.hotsoonLoadingView = imageView;
    }

    public final void setLoadingLayout(LinearLayout linearLayout) {
        this.loadingLayout = linearLayout;
    }

    public final void setLoadingTextView(TextView textView) {
        this.loadingTextView = textView;
    }

    public final void setOkBtn(TextView textView) {
        this.okBtn = textView;
    }

    public final void setOpenCameraBtn(ImageView imageView) {
        this.openCameraBtn = imageView;
    }

    public final void setOpenPhotoBtn(ImageView imageView) {
        this.openPhotoBtn = imageView;
    }

    public final void setPhotoPreviewImage(HSImageView hSImageView) {
        this.photoPreviewImage = hSImageView;
    }

    public final void setPreSurfaceView(InterfaceC314930CGa interfaceC314930CGa) {
        this.preSurfaceView = interfaceC314930CGa;
    }

    public final void setPreviewContainer(FrameLayout frameLayout) {
        this.previewContainer = frameLayout;
    }

    public final void setReRecognitionBtn(TextView textView) {
        this.reRecognitionBtn = textView;
    }

    public final void setRecType(RecognitionType recognitionType) {
        this.recType = recognitionType;
    }

    public final void setRecognitionLayout(ConstraintLayout constraintLayout) {
        this.recognitionLayout = constraintLayout;
    }

    public final void setRecognitionResultLayout(ConstraintLayout constraintLayout) {
        this.recognitionResultLayout = constraintLayout;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setStaticResultPreview(boolean z) {
        this.isStaticResultPreview = z;
    }

    public final void setUserAgreementLayout(FrameLayout frameLayout) {
        this.userAgreementLayout = frameLayout;
    }

    private final void updateLoadingText(int i) {
        TextView textView = this.loadingTextView;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public final void logInfo(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("KtvDigitAvatar", msg);
    }

    public final void addSticker(Sticker sticker) {
        if (this.effectReady) {
            IMiddlewareLiveComposerManager iMiddlewareLiveComposerManager = this.previewComposerManager;
            if (iMiddlewareLiveComposerManager != null) {
                iMiddlewareLiveComposerManager.addCurrentSticker("livedigitavatar", sticker, "KtvDigitAvatar_addSticker");
                return;
            }
            return;
        }
        this.pendingSticker = sticker;
    }

    private final void downloadAvatarSticker(final AvatarGender avatarGender) {
        showLoading();
        updateLoadingText(R.string.__res_0x7f119d8a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download sticker: [");
        sb.append(avatarGender);
        sb.append("] avatar sticker[id:");
        sb.append(avatarGender.getStickId());
        sb.append(']');
        logInfo(StringBuilderCache.release(sb));
        this.avatarStickerDownloadListener = new InterfaceC315010CGi() { // from class: X.0CG4
            @Override // X.InterfaceC315010CGi
            public final void LIZIZ(Sticker sticker) {
                String str;
                AvatarGender avatarGenderLIZJ;
                InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
                C311340C2f value;
                InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl12;
                C311340C2f value2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(avatarGender);
                sb2.append("] avatar sticker download success，id=");
                sb2.append(avatarGender.getStickId());
                digitAvatarRecognitionDialog.logInfo(StringBuilderCache.release(sb2));
                if (!this.LIZ.isViewValid()) {
                    this.LIZ.logInfo("recogniton dialog view invalid");
                    return;
                }
                DigitAvatarRecognitionDialog digitAvatarRecognitionDialog2 = this.LIZ;
                digitAvatarRecognitionDialog2.digitAvatarSticker = sticker;
                digitAvatarRecognitionDialog2.onAvatarStickerDownloaded(avatarGender);
                if (this.LIZ.getRecType() != DigitAvatarRecognitionDialog.RecognitionType.CAMERA && this.LIZ.getRecType() != DigitAvatarRecognitionDialog.RecognitionType.PHOTO) {
                    if (this.LIZ.getRecType() == DigitAvatarRecognitionDialog.RecognitionType.DEFAULT) {
                        this.LIZ.setAvatarModeData("{}", C311350C2g.LIZJ());
                        this.LIZ.showAvatarPreviewView();
                        return;
                    }
                    if (this.LIZ.getRecType() != DigitAvatarRecognitionDialog.RecognitionType.RESULT || this.LIZ.isStaticResultPreview()) {
                        return;
                    }
                    DigitAvatarRecognitionDialog digitAvatarRecognitionDialog3 = this.LIZ;
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ == null || (interfaceC1162204ZtCl12 = c311320C2dLIZ.cl1()) == null || (value2 = interfaceC1162204ZtCl12.getValue()) == null || (str = value2.LIZLLL) == null) {
                        str = "";
                    }
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 == null || (interfaceC1162204ZtCl1 = c311320C2dLIZ2.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null || (avatarGenderLIZJ = value.LIZIZ) == null) {
                        avatarGenderLIZJ = C311350C2g.LIZJ();
                    }
                    digitAvatarRecognitionDialog3.setAvatarModeData(str, avatarGenderLIZJ);
                    this.LIZ.showAvatarPreviewView();
                    return;
                }
                DigitAvatarRecognitionDialog digitAvatarRecognitionDialog4 = this.LIZ;
                if (digitAvatarRecognitionDialog4.avatarModel == null) {
                    return;
                }
                digitAvatarRecognitionDialog4.logInfo("形象道具下载完后， 形象识别数据已经有了，so 直接直接加载道具，展示");
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d89));
                digitAvatarRecognitionDialog4.showAvatarPreviewView();
            }

            @Override // X.InterfaceC315010CGi
            public final void onError(Exception e) throws JSONException {
                Intrinsics.checkNotNullParameter(e, "e");
                DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(avatarGender);
                sb2.append("] avatar sticker download fail，id=");
                sb2.append(avatarGender.getStickId());
                digitAvatarRecognitionDialog.logError(StringBuilderCache.release(sb2), e);
                ToastUtil.centerToast("形象资源下载失败,请重新识别");
                if (this.LIZ.getRecType() != DigitAvatarRecognitionDialog.RecognitionType.RESULT) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('[');
                    sb3.append(avatarGender);
                    sb3.append("] avatar sticker download fail，id=");
                    sb3.append(avatarGender.getStickId());
                    C0CB7.LJIIIZ(StringBuilderCache.release(sb3));
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('[');
                    sb4.append(avatarGender);
                    sb4.append("] avatar sticker download fail，id=");
                    sb4.append(avatarGender.getStickId());
                    String strRelease = StringBuilderCache.release(sb4);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIILIIL(strRelease);
                }
                this.LIZ.dismissAllowingStateLoss();
            }
        };
        C314990CGg.LIZIZ(avatarGender, this.avatarStickerDownloadListener);
    }

    public final void onImagePicked(File file) throws JSONException {
        this.imageFile = file;
        showLoading();
        if (!this.recognitionStickerReady) {
            logInfo("image picked, but not ready. so waiting for ready");
            updateLoadingText(R.string.__res_0x7f119d88);
        } else {
            logInfo("image picked, and recognition sticker ready");
            updateLoadingText(R.string.__res_0x7f119d7a);
            sendMsgEffect2StartRecognition(file);
        }
    }

    public final void sendMsgEffect2StartRecognition(File photoPath) throws JSONException {
        logInfo("send message to effect to start recognition");
        DigitAvatarMsgController digitAvatarMsgController = this.effectMsgController;
        if (digitAvatarMsgController != null) {
            Intrinsics.checkNotNullParameter(photoPath, "photoPath");
            ALogger.i("KtvDigitAvatar", "send cmd to effect： start recognition");
            new JSONObject().put("picPath", photoPath.getAbsolutePath());
            digitAvatarMsgController.LIZIZ(8192, 201, 0, photoPath.getAbsolutePath());
        }
    }

    public void onAvatarStickerReady(DigitAvatarMsgController.AvatarStickerType stickerType) {
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        if (stickerType == DigitAvatarMsgController.AvatarStickerType.DigitAvatar) {
            if (C0Q6W.LJJIII() && C197309121o.LJ(getContext(), "android.permission.CAMERA")) {
                if (C309430Bxq.LJ() == 9 && LiveInfraPluginProperties.LIVE_KTV_DIGIT_AVATAR_FOLLOW_FACE.LIZ().booleanValue()) {
                    InterfaceC314930CGa interfaceC314930CGa = this.preSurfaceView;
                    if (interfaceC314930CGa != null) {
                        interfaceC314930CGa.openCamera();
                        return;
                    }
                    return;
                }
                InterfaceC314930CGa interfaceC314930CGa2 = this.preSurfaceView;
                if (interfaceC314930CGa2 == null) {
                    return;
                }
                interfaceC314930CGa2.openCamera();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recognition can not open camera: enable=");
            sb.append(C0Q6W.LJJIII());
            ALogger.w("KtvDigitAvatar", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws JSONException {
        RecognitionType recognitionType;
        String strName;
        String strName2;
        super.onCreate(bundle);
        setStyle(2, getTheme());
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("rec_type");
        }
        if (!(serializable instanceof RecognitionType) || (recognitionType = (RecognitionType) serializable) == null) {
            recognitionType = RecognitionType.PHOTO;
        }
        this.recType = recognitionType;
        initData();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DigitAvatarRecognitionDialog: recType=");
        sb.append(this.recType);
        logInfo(StringBuilderCache.release(sb));
        RecognitionType recognitionType2 = this.recType;
        if (recognitionType2 != RecognitionType.RESULT) {
            String str = "";
            if (recognitionType2 == null || (strName = recognitionType2.name()) == null) {
                strName = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", strName);
            C0CB7.LJLJJL("digit_avatar_start_recognition", linkedHashMap);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            RecognitionType recognitionType3 = this.recType;
            if (recognitionType3 != null && (strName2 = recognitionType3.name()) != null) {
                str = strName2;
            }
            talkRoomBusinessFullLinkMonitor.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            C0CKT.LJIJJ(LinkMonitorData.AvatarStartRecognitionMonitorData, jSONObject, 0, null, false, 28);
        }
    }

    public final void onAvatarRecognitionSuccess(AvatarGender avatarGender, String str) {
        downloadAvatarSticker(avatarGender);
    }

    public final void setAvatarModeData(String str, AvatarGender avatarGender) {
        this.avatarModel = str;
        this.avatarGender = avatarGender;
    }

    public final void logError(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("KtvDigitAvatar", msg, th);
    }

    private final void showUserAgreementView(RecognitionType recognitionType, Function0<Unit> function0) {
        FrameLayout frameLayout = this.userAgreementLayout;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
        }
        HSImageView hSImageView = this.agreementIcon;
        if (hSImageView != null) {
            hSImageView.setImageURI(((KtvAvatarResourceConfig) C0Q6Y.LJIIJJI.getValue(null, C0Q6Y.LIZ[10])).getAuthIcon());
        }
        if (recognitionType == RecognitionType.CAMERA) {
            TextView textView = this.agreementTitleView;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d71));
            }
            TextView textView2 = this.agreementOkBtn;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d6f));
            }
        } else {
            TextView textView3 = this.agreementTitleView;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d72));
            }
            TextView textView4 = this.agreementOkBtn;
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d70));
            }
        }
        ImageView imageView = this.agreementBackView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 364));
        }
        ImageView imageView2 = this.digitAvatarRecognitionRule;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 365));
        }
        TextView textView5 = this.agreementOkBtn;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS16S0200000_2(this, function0, 79));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AvatarGender avatarGenderLIZJ;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        C311340C2f value;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            if (PadConfigUtils.LIZJ() && !OrientationUtils.LJIIL()) {
                window.setLayout(-1, (int) (C1621630sBy.LJIL() * 0.5f));
            } else {
                window.setLayout(-1, (int) (C1621630sBy.LJIL() * 0.75f));
            }
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (PadConfigUtils.LIZJ() && !OrientationUtils.LJIIL()) {
            UIUtils.updateLayout(view, -3, (int) (C1621630sBy.LJIL() * 0.5f));
        } else {
            UIUtils.updateLayout(view, -3, (int) (C1621630sBy.LJIL() * 0.75f));
        }
        addPreSurfaceView();
        LinearLayout linearLayout = this.followFaceBtn;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
        DigitAvatarMsgController digitAvatarMsgController = this.effectMsgController;
        if (digitAvatarMsgController != null) {
            MessageCenter.setListener(digitAvatarMsgController);
        }
        FrameLayout frameLayout = this.userAgreementLayout;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
        }
        RecognitionType recognitionType = this.recType;
        if (recognitionType != null) {
            int i = C0CGX.LIZ[recognitionType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.isStaticResultPreview = useStaticPreview();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("是否是静态预览：");
                            sb.append(this.isStaticResultPreview);
                            logInfo(StringBuilderCache.release(sb));
                            if (this.isStaticResultPreview) {
                                switch2RecognitionResultView();
                            } else {
                                C311320C2d.q.getClass();
                                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                                if (c311320C2dLIZ == null || (interfaceC1162204ZtCl1 = c311320C2dLIZ.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null || (avatarGenderLIZJ = value.LIZIZ) == null) {
                                    avatarGenderLIZJ = C311350C2g.LIZJ();
                                }
                                downloadAvatarSticker(avatarGenderLIZJ);
                            }
                        }
                    } else {
                        downloadAvatarSticker(C311350C2g.LIZJ());
                    }
                } else if (LiveInfraPluginProperties.LIVE_KTV_DIGIT_AVATAR_USER_AGREEMENT_AGREED.LIZ().booleanValue()) {
                    pickImageWithGallery();
                } else {
                    showUserAgreementView(RecognitionType.PHOTO, new ALambdaS837S0100000_6(this, 77));
                }
            } else if (LiveInfraPluginProperties.LIVE_KTV_DIGIT_AVATAR_USER_AGREEMENT_AGREED.LIZ().booleanValue()) {
                pickImageWidthCamera();
            } else {
                showUserAgreementView(RecognitionType.CAMERA, new ALambdaS837S0100000_6(this, 76));
            }
        }
        RecognitionType recognitionType2 = this.recType;
        if (recognitionType2 == RecognitionType.CAMERA || recognitionType2 == RecognitionType.PHOTO) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start download sticker: recognition sticker[id:");
            sb2.append(C0CGU.LIZ);
            sb2.append(']');
            logInfo(StringBuilderCache.release(sb2));
            this.recognitionStickerDownloadListener = new InterfaceC315010CGi() { // from class: X.0CGT
                @Override // X.InterfaceC315010CGi
                public final void LIZIZ(Sticker sticker) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("recognition sticker download success，id=");
                    String str = C0CGU.LIZ;
                    sb3.append(C0CGU.LIZ);
                    digitAvatarRecognitionDialog.logInfo(StringBuilderCache.release(sb3));
                    if (!this.LIZ.isViewValid()) {
                        this.LIZ.logInfo("recognition dialog view invalid");
                        return;
                    }
                    DigitAvatarRecognitionDialog digitAvatarRecognitionDialog2 = this.LIZ;
                    digitAvatarRecognitionDialog2.recognitionSticker = sticker;
                    digitAvatarRecognitionDialog2.addSticker(sticker);
                    this.LIZ.logInfo("recognition sticker added, waiting for it ready");
                }

                @Override // X.InterfaceC315010CGi
                public final void onError(Exception e) throws JSONException {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DigitAvatarRecognitionDialog digitAvatarRecognitionDialog = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("recognition sticker download fail，id=");
                    String str = C0CGU.LIZ;
                    sb3.append(str);
                    digitAvatarRecognitionDialog.logError(StringBuilderCache.release(sb3), e);
                    ToastUtil.centerToast("形象生成资源下载失败,请重新识别");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("recognition sticker download fail，id=");
                    sb4.append(str);
                    C0CB7.LJIIIZ(StringBuilderCache.release(sb4));
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("recognition sticker download fail，id=");
                    sb5.append(str);
                    String strRelease = StringBuilderCache.release(sb5);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIILIIL(strRelease);
                    this.LIZ.dismissAllowingStateLoss();
                }
            };
            C314990CGg.LIZ(this.recognitionStickerDownloadListener);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39e6, viewGroup, false);
        initView();
        initListener();
        return this.rootView;
    }

    public void com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarRecognitionDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (((Boolean) C0Q6W.o0.getValue(null, C0Q6W.LIZ[298])).booleanValue() && i == 40003) {
            C0Q7I c0q7i = this.imagePicker;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LJIILJJIL(i, i2, intent);
                return;
            }
            return;
        }
        C0Q7I c0q7i2 = this.imagePicker;
        if (c0q7i2 == null) {
            return;
        }
        ((C1480900oWz) c0q7i2).LJIILIIL(i, i2, intent);
    }

    public static /* synthetic */ void logError$default(DigitAvatarRecognitionDialog digitAvatarRecognitionDialog, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            digitAvatarRecognitionDialog.logError(str, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logError");
    }
}
