package X;

import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VEListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766200vx9 implements VEListener.VECameraStateExtListener {
    public final Function4<Integer, Integer, String, Long, Unit> LIZ;
    public VEListener.VECameraStateExtListener LIZJ;
    public VECameraCapture LIZLLL;
    public final List<Object> LIZIZ = new ArrayList();
    public final AtomicBoolean LJ = new AtomicBoolean(false);

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final synchronized void cameraOpenSuccess() {
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.LIZJ;
        if (vECameraStateExtListener != null) {
            Intrinsics.checkNotNull(vECameraStateExtListener);
            vECameraStateExtListener.cameraOpenSuccess();
        } else {
            this.LJ.set(true);
            ((ArrayList) this.LIZIZ).add(new Object() { // from class: X.0vxD
            });
            VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
            VERecordPreInitManager.LJ(this.LIZLLL, false);
        }
    }

    public C1766200vx9(C0QN7 c0qn7) {
        this.LIZ = c0qn7;
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
    public final synchronized void cameraOpenFailed(int i) {
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.LIZJ;
        if (vECameraStateExtListener != null) {
            Intrinsics.checkNotNull(vECameraStateExtListener);
            vECameraStateExtListener.cameraOpenFailed(i);
        } else {
            ((ArrayList) this.LIZIZ).add(new C1766230vxC(i));
        }
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final synchronized void onError(int i, String str) {
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.LIZJ;
        if (vECameraStateExtListener != null) {
            Intrinsics.checkNotNull(vECameraStateExtListener);
            vECameraStateExtListener.onError(i, str);
        } else {
            ((ArrayList) this.LIZIZ).add(new C1766220vxB(i, str));
        }
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final synchronized void onInfo(int i, int i2, String str) {
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.LIZJ;
        if (vECameraStateExtListener != null) {
            Intrinsics.checkNotNull(vECameraStateExtListener);
            vECameraStateExtListener.onInfo(i, i2, str);
        } else {
            ((ArrayList) this.LIZIZ).add(new C1766210vxA(i, i2, str));
        }
    }

    @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
    public final void onInfoForTrack(int i, int i2, String str, long j) {
        Function4<Integer, Integer, String, Long, Unit> function4 = this.LIZ;
        if (function4 != null) {
            function4.invoke(Integer.valueOf(i), Integer.valueOf(i2), str, Long.valueOf(j));
        }
    }
}
