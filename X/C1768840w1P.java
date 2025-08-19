package X;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.os.Handler;
import com.ss.android.ttvecamera.TEXmV2Camera;
import com.xiaomi.camera.sdk.MiCamera;

/* renamed from: X.0w1P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768840w1P extends C1768820w1N {
    public final MiCamera LJLJJI;
    public ImageReader LJLJJL;
    public ImageReader LJLJJLL;
    public boolean LJLJL;

    @Override // X.C1768820w1N, com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIIL() {
        super.LJIIL();
        this.LJLJL = false;
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final void LJIIJJI() {
        super.LJIIJJI();
        ImageReader imageReader = this.LJLJJLL;
        if (imageReader != null) {
            imageReader.close();
            this.LJLJJLL = null;
        }
        ImageReader imageReader2 = this.LJLJJL;
        if (imageReader2 != null) {
            imageReader2.close();
            this.LJLJJL = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0284  */
    @Override // X.C1768820w1N, com.ss.android.ttvecamera.framework.TECameraModeBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJJJIZL() throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768840w1P.LJJJJIZL():int");
    }

    @Override // com.ss.android.ttvecamera.framework.TECameraModeBase
    public final C1769190w1y LJJL(CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
        this.LJLJJI.applyCommonParam(this.LIZJ);
        if (this.LJII.f8348X && !this.LJLJL) {
            this.LJLJJI.applyVideoStabilization(this.LIZJ, true);
        }
        return super.LJJL(builder, captureCallback, handler);
    }

    public C1768840w1P(TEXmV2Camera tEXmV2Camera, Context context, CameraManager cameraManager, Handler handler) {
        super(tEXmV2Camera, context, cameraManager, handler);
        this.LJLJJI = tEXmV2Camera.LJJJLL;
    }
}
