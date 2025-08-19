package X;

import Y.AObjectS127S0000000_35;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.SensorEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.medialib.qr.ScanSettings;
import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.ugc.asve.context.IASCameraContext;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.familiar.scan.QRScanCropMode;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraParams;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import com.ss.android.ugc.aweme.setting.EnableARCore;
import com.ss.android.ugc.aweme.setting.NewVEScanByAlgorithm;
import com.ss.android.ugc.aweme.shortvideo.CameraVerificationRealRun;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.algorithm.VEBachObjectScanParam;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* renamed from: X.0vvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765360vvn implements IQRCodeScanner {
    public RecorderImpl LIZ;
    public IQRCodeScanner.OnEnigmaScanListener LIZIZ;
    public C0RM3 LIZJ;
    public final Cert LJ;
    public final Cert LJFF;
    public Fragment LJI;
    public final boolean LJIIIZ;
    public C1761670vpq LJIIJ;
    public C1761680vpr LJIIJJI;
    public VEBachObjectScanParam LJIIL;
    public Integer LIZLLL = -1;
    public boolean LJII = false;
    public Boolean LJIIIIZZ = Boolean.TRUE;
    public boolean LJIILIIL = false;
    public int LJIILJJIL = -1;
    public int LJIILL = -1;
    public int LJIILLIIL = -1;

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final int getCameraPosition() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            return recorderImpl.getCameraController().getCameraPosition();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void release() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getScanController().release();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void stopPicScan() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getScanController().stopPicScan();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void closeCamera() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getCameraController().LIZJ(this.LJFF, false);
        }
        if (NewVEScanByAlgorithm.isEnabled() || this.LJIIIZ) {
            VESDK.enableRefactorRecorder(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void closeLight() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getCameraController().LJI(VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF.ordinal());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final boolean isCameraRunning() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null && recorderImpl.getCameraController().getCameraState() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void openCamera() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getCameraController().LLLFZ(AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK.ordinal(), null, this.LJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void openLight() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getCameraController().LJI(VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH.ordinal());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final int switchFrontRearCamera() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            return recorderImpl.getCameraController().LLJL(this.LJ);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void stop() {
        if (this.LIZ != null) {
            if (NewVEScanByAlgorithm.isEnabled()) {
                if (this.LIZLLL.intValue() != -1) {
                    this.LIZ.getScanController().removeTrackAlgorithm(this.LIZLLL.intValue());
                    this.LIZLLL = -1;
                    return;
                }
                return;
            }
            this.LIZ.getScanController().stop();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void stopAutoScan() {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl == null) {
            return;
        }
        IScanController scanController = recorderImpl.getScanController();
        C1761670vpq c1761670vpq = this.LJIIJ;
        if (c1761670vpq != null) {
            scanController.removeAlgorithm(c1761670vpq, this.LJIILJJIL);
            this.LJIIJ = null;
        }
        C1761680vpr c1761680vpr = this.LJIIJJI;
        if (c1761680vpr != null) {
            scanController.removeAlgorithm(c1761680vpr, this.LJIILL);
            this.LJIIJJI = null;
        }
        VEBachObjectScanParam vEBachObjectScanParam = this.LJIIL;
        if (vEBachObjectScanParam != null) {
            scanController.removeAlgorithm(vEBachObjectScanParam, this.LJIILLIIL);
            this.LJIIL = null;
        }
        scanController.removeAlgorithmCallback();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void setAutoOpenCameraBySurfaceDisable(boolean z) {
        this.LJIILIIL = z;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void removeCloseCameraVerification(SurfaceView surfaceView) {
        TimonTransmit.android_view_View_removeCallbacks(surfaceView, this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void pauseEffectAudio(boolean z) {
        this.LIZ.getScanController().pauseEffectAudio(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void zoomByRatio(float f) {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getCameraController().scaleCameraByRatio(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void openCameraWithPosition(int i) {
        AS_CAMERA_LENS_FACING as_camera_lens_facing;
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null && i != -1) {
            ICameraController cameraController = recorderImpl.getCameraController();
            if (i == 0) {
                as_camera_lens_facing = AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK;
            } else {
                as_camera_lens_facing = AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_FRONT;
            }
            cameraController.LLLFZ(as_camera_lens_facing.ordinal(), null, this.LJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void setCloseCameraVerification(SurfaceView surfaceView) {
        C0RM3 c0rm3 = new C0RM3(this.LIZ.getCameraController(), new CameraVerificationRealRun());
        this.LIZJ = c0rm3;
        TimonTransmit.android_view_View_postDelayed(surfaceView, c0rm3, 1000L);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void setScanListener(IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener) {
        this.LIZIZ = onEnigmaScanListener;
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            recorderImpl.getScanController().LIZLLL(new C21327718Rs(this));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void sensorChanged(SensorEvent sensorEvent) {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null && sensorEvent != null) {
            IScanController scanController = recorderImpl.getScanController();
            IEffectController effectController = recorderImpl.getEffectController();
            float[] fArr = sensorEvent.values;
            effectController.LIZLLL(fArr[0], fArr[1], fArr[2], sensorEvent.timestamp);
            scanController.onSensorChanged(sensorEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void processTouchEvent(float f, float f2) {
        this.LIZ.getScanController().processTouchEvent(f, f2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void setCloseCameraInfoCallbackTime(long j, long j2) {
        this.LIZ.getCameraController().LLJJJ(new C0QQL(j, j2));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void enableCameraScan(boolean z, long j) {
        if (this.LIZ != null && !NewVEScanByAlgorithm.isEnabled()) {
            this.LIZ.getScanController().LIZ(z, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void startAutoScan(float f, float f2, IQRCodeScanner.OnAutoScanListener onAutoScanListener) {
        if (this.LIZ == null) {
            return;
        }
        DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, new String[]{"lens_clarity", "tt_object_detection_shopping_mall"}, new C1765350vvm(this, onAutoScanListener, f, f2));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void shotScreenForTakePhoto(int i, int i2, final IQRCodeScanner.OnShotScreenCallback onShotScreenCallback) {
        if (this.LIZ != null && this.LJIIIIZZ.booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FileHelper.LJII());
            sb.append("_photo_search.jpeg");
            final String strRelease = StringBuilderCache.release(sb);
            this.LJIIIIZZ = Boolean.FALSE;
            this.LIZ.getMediaController().LJJ(strRelease, i, i2, Bitmap.CompressFormat.JPEG, new Function1() { // from class: X.0vvp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C1765360vvn c1765360vvn = this.a;
                    IQRCodeScanner.OnShotScreenCallback onShotScreenCallback2 = onShotScreenCallback;
                    String str = strRelease;
                    c1765360vvn.LJIIIIZZ = Boolean.TRUE;
                    if (((Integer) obj).intValue() == 0) {
                        onShotScreenCallback2.onSuccess(str);
                    } else {
                        onShotScreenCallback2.onFail(new Exception("shotScreen Failed!"));
                    }
                    return Unit.INSTANCE;
                }
            }, null, new InterfaceC1759540vmP() { // from class: X.0vmV
                @Override // X.InterfaceC1759540vmP
                public final void LIZ(HashMap<String, String> map) {
                }
            }, false, -1);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void startPicScan(String str, AVScanSettings aVScanSettings, long j) {
        RecorderImpl recorderImpl = this.LIZ;
        if (recorderImpl != null) {
            IScanController scanController = recorderImpl.getScanController();
            ScanSettings scanSettings = new ScanSettings();
            scanSettings.width = aVScanSettings.width;
            scanSettings.height = aVScanSettings.height;
            scanSettings.detectModelDir = aVScanSettings.detectModelDir;
            scanSettings.detectRectLeft = aVScanSettings.detectRectLeft;
            scanSettings.detectRectTop = aVScanSettings.detectRectTop;
            scanSettings.detectRectWidth = aVScanSettings.detectRectWidth;
            scanSettings.detectRectHeight = aVScanSettings.detectRectHeight;
            scanSettings.enableDetectRect = aVScanSettings.enableDetectRect;
            scanSettings.detectRequirement = aVScanSettings.detectRequirement;
            scanSettings.buildChainFlag = aVScanSettings.buildChainFlag;
            scanController.LIZIZ(str, scanSettings, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void switchEffectWithTag(String str, int i, int i2, String str2) {
        this.LIZ.getScanController().switchEffectWithTag(str, i, i2, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void startScan(Context context, AVCameraParams aVCameraParams, SurfaceHolder surfaceHolder, AVScanSettings aVScanSettings) {
        C2317371Fga.LIZLLL(true);
        final Context applicationContext = context.getApplicationContext();
        VESDK.setEffectResourceFinder(new ResourceFinder(applicationContext) { // from class: X.0vwE
            public final AssetResourceFinder LIZ;

            @Override // com.bef.effectsdk.ResourceFinder
            public final void release(long j) {
                this.LIZ.release(j);
            }

            {
                this.LIZ = new AssetResourceFinder(applicationContext.getAssets(), "");
            }

            @Override // com.bef.effectsdk.ResourceFinder
            public final long createNativeResourceFinder(long j) {
                this.LIZ.createNativeResourceFinder(j);
                return DownloadableModelSupport.getInstance().getResourceFinder().getNativeResourceFinder();
            }
        });
        if (this.LIZ != null && NewVEScanByAlgorithm.isEnabled() && this.LIZLLL.intValue() == -1) {
            this.LIZLLL = Integer.valueOf(this.LIZ.getScanController().LIZJ(aVScanSettings.detectRectLeft, aVScanSettings.detectRectTop, aVScanSettings.detectRectWidth, aVScanSettings.detectRectHeight));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner
    public final void takePicture(int i, int i2, final Function1<? super Bitmap, Unit> function1, final Function1<? super Exception, Unit> function12) {
        if (this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FileHelper.LJII());
            sb.append("_photo_search.jpeg");
            this.LIZ.getMediaController().LJJ(StringBuilderCache.release(sb), i, i2, Bitmap.CompressFormat.JPEG, null, new Function2() { // from class: X.0vvs
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Function1 function13 = function1;
                    Function1 function14 = function12;
                    if (obj != null) {
                        function13.invoke(obj);
                    } else {
                        function14.invoke(new Exception("bitmap is null"));
                    }
                    return Unit.INSTANCE;
                }
            }, new InterfaceC1759540vmP() { // from class: X.0vmW
                @Override // X.InterfaceC1759540vmP
                public final void LIZ(HashMap<String, String> map) {
                }
            }, false, -1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1765360vvn(final Context context, final SurfaceHolder surfaceHolder, Cert cert, Cert cert2, C1765430vvu c1765430vvu) {
        LifecycleOwner lifecycleOwner;
        this.LJIIIZ = false;
        this.LJ = cert;
        this.LJFF = cert2;
        boolean enableRefactorRecorder = IQRCodeScanner.Companion.getEnableRefactorRecorder();
        this.LJIIIZ = enableRefactorRecorder;
        C2317371Fga.LJ();
        C0RB7.LIZ = true;
        C704190Rd0 c704190Rd0LIZ = new C703800RcN(true).LIZ();
        if (context instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) context;
        } else {
            lifecycleOwner = null;
        }
        if (NewVEScanByAlgorithm.isEnabled() || enableRefactorRecorder) {
            VESDK.enableRefactorRecorder(true);
        }
        RecorderImpl recorderImpl = new RecorderImpl(new RecorderConfig(lifecycleOwner, new AbstractC705660RfN() { // from class: X.0Reb
            @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
            public final boolean LJI() {
                return true;
            }

            @Override // X.InterfaceC1764460vuL
            public final boolean isAutoPreview() {
                return true;
            }

            @Override // X.InterfaceC1764460vuL
            public final SurfaceHolder getSurfaceHolder() {
                return surfaceHolder;
            }

            @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
            public final boolean LIZLLL() {
                return NewVEScanByAlgorithm.isEnabled();
            }

            @Override // X.AbstractC705660RfN, X.InterfaceC1764460vuL
            public final boolean LJIILJJIL() {
                return EnableARCore.getValue();
            }

            @Override // X.InterfaceC1764460vuL
            public final IASCameraContext getCameraContext() {
                return new C699980RQz() { // from class: X.0Rea
                    @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
                    public final AS_CAMERA_LENS_FACING getDefaultCameraFacing() {
                        return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_BACK;
                    }
                };
            }
        }, context, c704190Rd0LIZ));
        this.LIZ = recorderImpl;
        recorderImpl.init();
        int iIntValue = ((Number) QRScanCropMode.LIZ.getValue()).intValue();
        if ((iIntValue == 1 || (iIntValue == 0 && (NewVEScanByAlgorithm.isEnabled() || enableRefactorRecorder))) && c1765430vvu.LIZ) {
            this.LIZ.getMediaController().LJIILJJIL(new AObjectS127S0000000_35(1));
        }
        this.LIZ.getCameraController().setControllerCallback(new C2301971Ewq("", "", false, null, null, null));
        this.LIZ.getCameraController().LLLIIIL(new InterfaceC704500RdV() { // from class: X.0vvq
            @Override // X.InterfaceC704500RdV
            public final void LIZIZ(int i) {
            }

            @Override // X.InterfaceC704500RdV
            public final void LIZ(int i, int i2, String str) {
                IQRCodeScanner.OnEnigmaScanListener onEnigmaScanListener = this.LIZ.LIZIZ;
                if (onEnigmaScanListener != null) {
                    onEnigmaScanListener.onFail(-1000);
                }
            }
        });
        if (surfaceHolder != null) {
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0vvo
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder surfaceHolder2, int i, int i2, int i3) {
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder surfaceHolder2) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ() {
                    Fragment fragment;
                    C1765360vvn c1765360vvn = this.b;
                    if (c1765360vvn.LJIILIIL) {
                        return;
                    }
                    Object obj = context;
                    if (obj instanceof LifecycleOwner) {
                        if (c1765360vvn.LJII && (fragment = c1765360vvn.LJI) != null) {
                            if (!fragment.isHidden() && ((LifecycleOwner) context).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                                this.b.openCamera();
                                return;
                            }
                            return;
                        }
                        if (((LifecycleOwner) obj).getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                            return;
                        }
                        this.b.openCamera();
                        return;
                    }
                    c1765360vvn.openCamera();
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder surfaceHolder2) {
                    this.b.closeCamera();
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            surfaceHolder.addCallback(callback);
            if (surfaceHolder.getSurface() != null && surfaceHolder.getSurface().isValid()) {
                openCamera();
            }
        }
        this.LIZ.getCameraController().LLJJL(CameraRecordMode.SCAN);
    }
}
