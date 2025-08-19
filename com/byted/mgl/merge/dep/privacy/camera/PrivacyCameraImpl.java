package com.byted.mgl.merge.dep.privacy.camera;

import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PrivacyCameraImpl implements IPrivacyCamera {
    public static final PrivacyCameraImpl INSTANCE = new PrivacyCameraImpl();

    public static void android_hardware_camera2_CameraManager_fork_by_transmit_openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (stateCallback != null) {
            CallbackContextCarrier.captureAndSet(stateCallback);
        }
        com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_609638702_android_hardware_camera2_CameraManager_openCamera(cameraManager, str, stateCallback, handler);
    }

    /* renamed from: com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_-1746505808_android_hardware_Camera_release, reason: not valid java name */
    public static void m247xf909f20(Camera camera) {
        if (HeliosOptimize.shouldSkip(100101, camera)) {
            camera.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100101, camera, objArr)) {
            camera.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1746505808);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            camera.release();
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, null, extraInfo, true);
        }
    }

    public static Camera com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_1092447462_android_hardware_Camera_open(int i) {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(1092447462);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Camera) resultPreInvoke.getReturnValue();
        }
        Camera cameraOpen = Camera.open(i);
        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
        return cameraOpen;
    }

    public static void com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_2082017801_android_hardware_camera2_CameraDevice_close(CameraDevice cameraDevice) {
        if (HeliosOptimize.shouldSkip(100201, cameraDevice)) {
            cameraDevice.close();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100201, cameraDevice, objArr)) {
            cameraDevice.close();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(2082017801);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraDevice.close();
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, null, extraInfo, true);
        }
    }

    public static void com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_609638702_android_hardware_camera2_CameraManager_openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (HeliosOptimize.shouldSkip(100206, cameraManager)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        Object[] objArr = {str, stateCallback, handler};
        if (HeliosOptimize.shouldSkip(100206, cameraManager, objArr)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(609638702);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraManager.openCamera(str, stateCallback, handler);
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, null, extraInfo, true);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
    public void close(CameraDevice cameraDevice, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.camera", StringBuilderCache.release(sb));
        if (cameraDevice != null) {
            com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_2082017801_android_hardware_camera2_CameraDevice_close(cameraDevice);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
    public Camera open(int i, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open() called with cameraId=");
        sb.append(i);
        sb.append(", token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.camera", StringBuilderCache.release(sb));
        return com_byted_mgl_merge_dep_privacy_camera_PrivacyCameraImpl_1092447462_android_hardware_Camera_open(i);
    }

    @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
    public void release(Camera camera, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.camera", StringBuilderCache.release(sb));
        if (camera != null) {
            m247xf909f20(camera);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
    public void openCamera(CameraManager cameraManager, String cameraId, CameraDevice.StateCallback callback, Handler handler, String token) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCamera() called with cameraId=");
        sb.append(cameraId);
        sb.append(", token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.camera", StringBuilderCache.release(sb));
        if (cameraManager != null) {
            android_hardware_camera2_CameraManager_fork_by_transmit_openCamera(cameraManager, cameraId, callback, handler);
        }
    }
}
