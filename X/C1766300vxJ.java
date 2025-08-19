package X;

import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VERecorder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766300vxJ implements VERecorder.VECameraZoomListener {
    public final List<Object> LIZ = new ArrayList();
    public VERecorder.VECameraZoomListener LIZIZ;

    @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
    public final synchronized boolean enableSmooth() {
        VERecorder.VECameraZoomListener vECameraZoomListener = this.LIZIZ;
        if (vECameraZoomListener != null) {
            Intrinsics.checkNotNull(vECameraZoomListener);
            return vECameraZoomListener.enableSmooth();
        }
        CukaieManifest.LJFF().i("CameraCapturePreOpener:CameraCapturePreOpener ZoomListenerCachePlayBack enableSmooth return default false");
        return false;
    }

    @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
    public final synchronized void onChange(int i, float f, boolean z) {
        VERecorder.VECameraZoomListener vECameraZoomListener = this.LIZIZ;
        if (vECameraZoomListener != null) {
            Intrinsics.checkNotNull(vECameraZoomListener);
            vECameraZoomListener.onChange(i, f, z);
        } else {
            ((ArrayList) this.LIZ).add(new C1766320vxL(i, f, z));
        }
    }

    @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
    public final synchronized void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
        VERecorder.VECameraZoomListener vECameraZoomListener = this.LIZIZ;
        if (vECameraZoomListener != null) {
            Intrinsics.checkNotNull(vECameraZoomListener);
            vECameraZoomListener.onZoomSupport(i, z, z2, f, list);
        } else {
            ((ArrayList) this.LIZ).add(new C1766310vxK(i, z, z2, f, list));
        }
    }
}
