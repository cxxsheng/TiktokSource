package X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1782500wNR extends CameraDevice.StateCallback {
    public final /* synthetic */ Camera LIZ;
    public AsyncContext _async_context;

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(i);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        Object[] objArr = {cameraDevice};
        if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
            extraInfo.setHashTokenValue(-1963685505);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100200, "com/minigame/merge/miniapp/component/nativeview/camera/Camera$1", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(cameraDevice);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C1782500wNR(Camera camera) {
        this.LIZ = camera;
    }

    public final void LIZIZ(CameraDevice cameraDevice) throws CameraAccessException {
        try {
            Camera camera = this.LIZ;
            camera.u = cameraDevice;
            cameraDevice.createCaptureSession(Arrays.asList(camera.p, camera.k), new CameraCaptureSession.StateCallback() { // from class: X.0wNS
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                    AppBrandLogger.e("tmg_Camera", "cameraDevice configure failed");
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public final void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
                    try {
                        Camera camera2 = this.LIZ.LIZ;
                        camera2.v = cameraCaptureSession;
                        cameraCaptureSession.setRepeatingRequest(camera2.LIZ(camera2.u), null, this.LIZ.LIZ.w);
                        publishEventToJsc("onCameraInitDone", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("data", this.LIZ.LIZ.e)));
                        Camera.C = 0;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.Camera$1$1", "ocon72", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Camera", e);
                    }
                }
            }, this.LIZ.w);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.Camera$1", "com_minigame_merge_miniapp_component_nativeview_camera_Camera$1_fork_by_transmit_onOpened", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_Camera", e);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        int i;
        AppBrandLogger.e("tmg_Camera", "camera disconnected");
        if (Build.VERSION.SDK_INT <= 23 && (i = Camera.C) < 1) {
            Camera.C = i + 1;
            this.LIZ.LIZJ();
        }
    }

    public final void LIZ(int i) {
        try {
            ((JsRuntimeService) this.LIZ.c.a.getService(JsRuntimeService.class)).sendMsgToJsCore("onCameraError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("data", this.LIZ.e).putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, "Device not support camera").putOpt("type", "error")), this.LIZ.b);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.Camera$1", "com_minigame_merge_miniapp_component_nativeview_camera_Camera$1_fork_by_transmit_onError", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_Camera", e);
        }
        AppBrandLogger.e("tmg_Camera", String.format("camera open error (errCode: %s)", Integer.valueOf(i)));
    }
}
