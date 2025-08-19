package X;

import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.CKCameraView;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703930Rca implements InterfaceC704490RdU, C0RAN, IBuiltInCameraFunctionApi {
    public final C0RAN a;
    public final IBuiltInCameraFunctionApi b;

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void delegateTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.b.delegateTouchEvent(event);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableDoubleClick(boolean z) {
        this.b.enableDoubleClick(z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableFocusClick(boolean z) {
        this.b.enableFocusClick(z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableFocusIcon(boolean z) {
        this.b.enableFocusIcon(z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void enableScale(boolean z) {
        this.b.enableScale(z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final C632030Oju getCameraECInfo() {
        return this.b.getCameraECInfo();
    }

    @Override // X.C0RAN
    public final C0RAV getCkCameraViewLikeFunction() {
        return this.a.getCkCameraViewLikeFunction();
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final boolean getExposureCompensationEnable() {
        return this.b.getExposureCompensationEnable();
    }

    @Override // X.C0RAN
    public final InterfaceC705150ReY getFunctionApiMgr() {
        return this.a.getFunctionApiMgr();
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void hideExposureSeekBar() {
        this.b.hideExposureSeekBar();
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void hideFocusIcon() {
        this.b.hideFocusIcon();
    }

    @Override // X.C0RAN
    public final void init(AppCompatActivity appCompatActivity) {
        throw null;
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final boolean isExposureSeekBarShowing() {
        return this.b.isExposureSeekBarShowing();
    }

    @Override // X.C0RAN
    public final void onDestroy() {
        this.a.onDestroy();
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setExposureCompensation(int i) {
        this.b.setExposureCompensation(i);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setExposureCompensationEnable(boolean z) {
        this.b.setExposureCompensationEnable(z);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setExposureSeekBarProgress(float f) {
        this.b.setExposureSeekBarProgress(f);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void setScreenAdapterMarginForUI(int i, int i2) {
        this.b.setScreenAdapterMarginForUI(i, i2);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void showExposureSeekBar(float f, float f2) {
        this.b.showExposureSeekBar(f, f2);
    }

    @Override // com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi
    public final void showFocusIcon(int i, int i2) {
        this.b.showFocusIcon(i, i2);
    }

    public C703930Rca(CKCameraView cameraView, IBuiltInCameraFunctionApi builtinApi) {
        Intrinsics.checkNotNullParameter(cameraView, "cameraView");
        Intrinsics.checkNotNullParameter(builtinApi, "builtinApi");
        this.a = cameraView;
        this.b = builtinApi;
    }
}
