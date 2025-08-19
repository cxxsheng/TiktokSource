package X;

import android.content.Context;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VECameraCapture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764490vuO {
    public final Context LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1761530vpc LIZLLL;
    public IVERecorderBusiness LJ;
    public final Lazy LJFF;

    public C1764490vuO(Context context, RecorderContext recorderContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        this.LIZ = context;
        this.LIZIZ = recorderContext;
        this.LIZJ = true;
        this.LIZLLL = null;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(50));
    }

    public final void LIZ(VECameraCapture vECameraCapture, boolean z) {
        InterfaceC1762380vqz previewControl;
        VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
        AtomicBoolean atomicBoolean = VERecordPreInitManager.LJFF;
        if (atomicBoolean.get()) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager  _startCameraPreview interceptor due to isStartCameraPreview=");
            sb.append(vERecordPreInitManager);
            sb.append(".isPreStartCameraPreview()");
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (vECameraCapture == null) {
            C705580RfF c705580RfF2 = C705580RfF.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getCameraCapture=");
            sb2.append(C1766180vx7.LIZ);
            c705580RfF2.LIZ(StringBuilderCache.release(sb2));
            vECameraCapture = C1766180vx7.LIZ;
            if (vECameraCapture == null) {
                c705580RfF2.LIZ("VERecordPreInitManager  _startCameraPreview interceptor due to cameraCapture=null");
                return;
            }
        }
        C705580RfF c705580RfF3 = C705580RfF.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VERecordPreInitManager real preStartCameraView capture=");
        sb3.append(vECameraCapture);
        c705580RfF3.logE(StringBuilderCache.release(sb3));
        IVERecorderBusiness iVERecorderBusiness = this.LJ;
        if (iVERecorderBusiness != null && (previewControl = iVERecorderBusiness.getPreviewControl()) != null) {
            int iLJJIIJZLJL = previewControl.LJJIIJZLJL(vECameraCapture, z);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VERecordPreInitManager, startCameraCaptureWithoutGLReady ret=");
            sb4.append(iLJJIIJZLJL);
            c705580RfF3.LIZ(StringBuilderCache.release(sb4));
            if (iLJJIIJZLJL == 0) {
                atomicBoolean.set(true);
            }
        }
    }
}
