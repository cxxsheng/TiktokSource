package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.CKCameraViewLayer;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.CKCameraView;

/* renamed from: X.0RAV, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RAV {
    boolean LIZ(Runnable runnable);

    void LIZIZ(View view, CKCameraViewLayer cKCameraViewLayer);

    int LIZJ();

    int LIZLLL();

    void LJ(View view, ViewGroup.LayoutParams layoutParams, CKCameraViewLayer cKCameraViewLayer);

    void addView(View view);

    void addView(View view, ViewGroup.LayoutParams layoutParams);

    CKCameraView getView();

    void removeView(View view);
}
