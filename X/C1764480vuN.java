package X;

import android.content.Context;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$getRecordInitBack$1;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VERecorder;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764480vuN {
    public final Context LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final Function4<Integer, Integer, Float, Long, Unit> LJFF;
    public final InterfaceC1764520vuR LJI;
    public final Lazy LJII;
    public VERecorder LJIIIIZZ;

    public final synchronized void LIZ(VECameraCapture vECameraCapture, boolean z) {
        VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
        AtomicBoolean atomicBoolean = VERecordPreInitManager.LJFF;
        if (atomicBoolean.get()) {
            return;
        }
        if (vECameraCapture == null) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCameraCapture=");
            sb.append(C1766180vx7.LIZ);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            vECameraCapture = C1766180vx7.LIZ;
            if (vECameraCapture == null) {
                return;
            }
        }
        C705580RfF c705580RfF2 = C705580RfF.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VERecordPreInitManager real preStartCameraView capture=");
        sb2.append(vECameraCapture);
        sb2.append(", useGLReady=");
        sb2.append(z);
        c705580RfF2.logE(StringBuilderCache.release(sb2));
        VERecorder vERecorder = this.LJIIIIZZ;
        if (vERecorder != null) {
            vERecorder.LJIILJJIL(vECameraCapture, z);
        }
        Function4<Integer, Integer, Float, Long, Unit> function4 = this.LJFF;
        if (function4 != null) {
            function4.invoke(2147473564, 0, Float.valueOf(0.0f), Long.valueOf(System.currentTimeMillis()));
        }
        VERecorder vERecorder2 = this.LJIIIIZZ;
        if (vERecorder2 != null) {
            this.LJI.LIZLLL(vERecorder2);
        }
        atomicBoolean.set(true);
    }

    public final void LIZIZ(VECameraCapture vECameraCapture, boolean z, boolean z2) {
        VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
        if (VERecordPreInitManager.LJFF.get()) {
            return;
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager  currEnvIsGLAndReady=");
        sb.append(z);
        sb.append(", isPreInit=");
        sb.append(z2);
        sb.append(", preStartCameraPreviewStrategy=");
        sb.append(this.LJ);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        if (z) {
            boolean zLIZIZ = C1766180vx7.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VERecordPreInitManager cameraState=");
            sb2.append(zLIZIZ);
            c705580RfF.LIZ(StringBuilderCache.release(sb2));
            if (!z2 || zLIZIZ) {
                if (this.LJ > 0) {
                    LIZ(vECameraCapture, false);
                    return;
                } else {
                    LIZ(vECameraCapture, z);
                    return;
                }
            }
            return;
        }
        if (this.LJ > 0) {
            LIZ(vECameraCapture, false);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VERecordPreInitManager glready=");
        sb3.append(((C1764360vuB) this.LJII.getValue()).LIZJ);
        c705580RfF.LIZ(StringBuilderCache.release(sb3));
        if (!((C1764360vuB) this.LJII.getValue()).LIZJ) {
            return;
        }
        LIZ(vECameraCapture, z);
    }

    public C1764480vuN(Context context, RecorderContext recorderContext, long j, Function4 function4, RecordInitUtilsKt$getRecordInitBack$1 initCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        this.LIZ = context;
        this.LIZIZ = recorderContext;
        this.LIZJ = j;
        this.LIZLLL = true;
        this.LJ = 0;
        this.LJFF = function4;
        this.LJI = initCallback;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 151));
    }
}
