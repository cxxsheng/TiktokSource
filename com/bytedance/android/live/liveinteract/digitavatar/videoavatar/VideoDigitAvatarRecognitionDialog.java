package com.bytedance.android.live.liveinteract.digitavatar.videoavatar;

import X.C0C7H;
import X.C0CGR;
import X.C0Q6W;
import X.C197309121o;
import X.C310650Bzo;
import X.C311320C2d;
import X.C314880CFv;
import X.C314920CFz;
import X.InterfaceC1604770rkm;
import X.InterfaceC1616790s4A;
import X.InterfaceC314930CGa;
import X.InterfaceC639450Ovs;
import X.InterfaceC915670ZpK;
import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionScene;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.GaussAvatarHelper;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoDigitAvatarRecognitionDialog extends DigitAvatarRecognitionDialog {
    public static final C314920CFz Companion = new Object() { // from class: X.0CFz
    };
    public VideoDigitAvatarBgController avatarBgController;
    public InterfaceC639450Ovs linkLiveStream;

    public static void com_bytedance_android_live_liveinteract_digitavatar_videoavatar_VideoDigitAvatarRecognitionDialog_435772580_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(435772580);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    public static void com_bytedance_android_live_liveinteract_digitavatar_videoavatar_VideoDigitAvatarRecognitionDialog_633305870_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(633305870);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    @Override // com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog
    public boolean useStaticPreview() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog
    public DigitAvatarRecognitionScene getRecognitionScene() {
        return DigitAvatarRecognitionScene.VIDEO_TALK;
    }

    private final void pushImageStream() {
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && iMiddlewareUserService.user() != null) {
            IImageModel avatarMedium = iMiddlewareUserService.user().getCurrentUser().getAvatarMedium();
            Intrinsics.checkNotNullExpressionValue(avatarMedium, "getAvatarMedium(...)");
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(avatarMedium, new InterfaceC915670ZpK() { // from class: X.06zy
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    InterfaceC639450Ovs interfaceC639450Ovs;
                    LiveCore liveCore;
                    if (bitmap != null && (interfaceC639450Ovs = this.LIZ.linkLiveStream) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
                        liveCore.setBackGroundPhotoPath(GaussAvatarHelper.INSTANCE.getGaussAvatarBitmap(bitmap, 5, 3.0f));
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        VideoShowMode videoShowModeBl1;
        InterfaceC639450Ovs interfaceC639450Ovs;
        super.onDestroy();
        VideoDigitAvatarBgController videoDigitAvatarBgController = this.avatarBgController;
        if (videoDigitAvatarBgController != null) {
            DownloadTask downloadTask = videoDigitAvatarBgController.LIZLLL;
            if (downloadTask != null) {
                downloadTask.subThreadListener(null);
            }
            videoDigitAvatarBgController.LIZJ = false;
            videoDigitAvatarBgController.LJ = null;
            videoDigitAvatarBgController.LJFF.clear();
        }
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (videoShowModeBl1 = c311320C2dLIZ.bl1()) != null) {
            if ((videoShowModeBl1 == VideoShowMode.VIDEO || videoShowModeBl1 == VideoShowMode.DIGIT_AVATAR) && (interfaceC639450Ovs = this.linkLiveStream) != null) {
                com_bytedance_android_live_liveinteract_digitavatar_videoavatar_VideoDigitAvatarRecognitionDialog_435772580_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture(interfaceC639450Ovs, 1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        InterfaceC314930CGa preSurfaceView;
        super.onPause();
        if (C0Q6W.LJJIII() && C197309121o.LJ(getContext(), "android.permission.CAMERA") && (preSurfaceView = getPreSurfaceView()) != null) {
            preSurfaceView.pause();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog
    public void onOkBtnClick() {
        VideoShowMode videoShowModeBl1;
        super.onOkBtnClick();
        if (isAnchor() || C0C7H.LJIIJ().LJIIL()) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null) {
                videoShowModeBl1 = c311320C2dLIZ.bl1();
            } else {
                videoShowModeBl1 = null;
            }
            VideoShowMode videoShowMode = VideoShowMode.DIGIT_AVATAR;
            if (videoShowModeBl1 == videoShowMode) {
                if (getRecType() == DigitAvatarRecognitionDialog.RecognitionType.CAMERA || getRecType() == DigitAvatarRecognitionDialog.RecognitionType.PHOTO) {
                    ToastUtil.centerToast(R.string.__res_0x7f119d78);
                }
                C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                if (c311320C2dLIZ2 != null) {
                    ((InterfaceC1616790s4A) c311320C2dLIZ2.n.LIZ(c311320C2dLIZ2, C311320C2d.r[12])).LIZ(new C314880CFv(c311320C2dLIZ2.cl1().getValue().LIZIZ));
                    return;
                }
                return;
            }
            C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
            if (c311320C2dLIZ3 != null) {
                c311320C2dLIZ3.o = true;
            }
            C311320C2d c311320C2dLIZ4 = C310650Bzo.LIZ();
            if (c311320C2dLIZ4 == null) {
                return;
            }
            c311320C2dLIZ4.ll1(videoShowMode);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        InterfaceC314930CGa preSurfaceView;
        super.onResume();
        if (C0Q6W.LJJIII() && C197309121o.LJ(getContext(), "android.permission.CAMERA")) {
            InterfaceC314930CGa preSurfaceView2 = getPreSurfaceView();
            if (preSurfaceView2 != null) {
                preSurfaceView2.resume();
            }
            if (((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isOpenCropImagePage() && (preSurfaceView = getPreSurfaceView()) != null) {
                preSurfaceView.closeCamera();
            }
        }
        ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).setIsOpenCropImagePage(false);
    }

    @Override // com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog
    public void onAvatarStickerDownloaded(AvatarGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        super.onAvatarStickerDownloaded(gender);
        VideoDigitAvatarBgController videoDigitAvatarBgController = this.avatarBgController;
        if (videoDigitAvatarBgController != null) {
            videoDigitAvatarBgController.LIZ(gender, false);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog
    public void onAvatarStickerReady(DigitAvatarMsgController.AvatarStickerType stickerType) {
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        super.onAvatarStickerReady(stickerType);
        VideoDigitAvatarBgController videoDigitAvatarBgController = this.avatarBgController;
        if (videoDigitAvatarBgController != null && stickerType == DigitAvatarMsgController.AvatarStickerType.DigitAvatar) {
            videoDigitAvatarBgController.LIZJ = true;
            File file = videoDigitAvatarBgController.LJ;
            if (file != null) {
                videoDigitAvatarBgController.LJ = null;
                videoDigitAvatarBgController.LIZIZ(file);
            }
        }
        DigitAvatarMsgController effectMsgController = getEffectMsgController();
        if (effectMsgController != null) {
            effectMsgController.LIZJ();
        }
        DigitAvatarMsgController effectMsgController2 = getEffectMsgController();
        if (effectMsgController2 != null) {
            effectMsgController2.LIZ(new C0CGR(12, 0));
        }
        ToastUtil.centerToast(R.string.__res_0x7f119541);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    @Override // com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r5) throws org.json.JSONException {
        /*
            r4 = this;
            super.onCreate(r5)
            boolean r0 = r4.isAnchor()
            r3 = 0
            if (r0 == 0) goto L57
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.getDataCenter()
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.0rPs r0 = X.C309360Bxj.LJIILJJIL(r0, r2)
            X.06ep r0 = r0.getLiveStream()
            if (r0 == 0) goto L67
            java.lang.Object r1 = r0.getValue()
            X.0Ovs r1 = (X.InterfaceC639450Ovs) r1
        L24:
            r4.linkLiveStream = r1
            if (r1 == 0) goto L2c
            r0 = 5
            com_bytedance_android_live_liveinteract_digitavatar_videoavatar_VideoDigitAvatarRecognitionDialog_633305870_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture(r1, r0)
        L2c:
            X.0Bzo r0 = X.C311320C2d.q
            r0.getClass()
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L55
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r1 = r0.bl1()
        L3b:
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.VIDEO
            if (r1 != r0) goto L42
            r4.pushImageStream()
        L42:
            com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController r2 = r4.getEffectMsgController()
            if (r2 == 0) goto L52
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarBgController r3 = new com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarBgController
            boolean r1 = r4.isAnchor()
            r0 = 0
            r3.<init>(r2, r1, r0)
        L52:
            r4.avatarBgController = r3
            return
        L55:
            r1 = r3
            goto L3b
        L57:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto L67
            X.0Ovs r1 = r0.getLiveStream()
            goto L24
        L67:
            r1 = r3
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarRecognitionDialog.onCreate(android.os.Bundle):void");
    }
}
