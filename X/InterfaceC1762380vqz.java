package X;

import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VERenderCallbackSettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VERecPreviewPerfData;

/* renamed from: X.0vqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1762380vqz {
    VERecPreviewPerfData LJ();

    VECameraFrameTime LJI();

    void LJIL(VEFrame vEFrame, VEGetFrameSettings vEGetFrameSettings);

    void LJJII();

    int LJJIIJZLJL(VECameraCapture vECameraCapture, boolean z);

    int LJJIJIIJIL(VEGetFrameSettings vEGetFrameSettings, VEGetFrameCallback vEGetFrameCallback);

    int LJJJI(VEPreviewSettings vEPreviewSettings);

    int LJJJJLL(C1761780vq1 c1761780vq1, VERetCallback vERetCallback);

    int LJJJJZI(VECameraCapture vECameraCapture, boolean z);

    int LJJJLZIJ(VERenderCallbackSettings vERenderCallbackSettings, C1762230vqk c1762230vqk);

    void preventTextureRender(boolean z);
}
