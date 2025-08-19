package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.vesdk.VERecorder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764620vub {
    public final Context LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final LifecycleOwner LIZJ;
    public final VERecorder LIZLLL;
    public final BasicWideCameraOperation LJ;
    public final InterfaceC1761530vpc LJFF;
    public final boolean LJI;
    public final Function0<Boolean> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1764620vub)) {
            return false;
        }
        C1764620vub c1764620vub = (C1764620vub) obj;
        return Intrinsics.areEqual(this.LIZ, c1764620vub.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1764620vub.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1764620vub.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1764620vub.LIZLLL) && Intrinsics.areEqual(this.LJ, c1764620vub.LJ) && Intrinsics.areEqual(this.LJFF, c1764620vub.LJFF) && this.LJI == c1764620vub.LJI && Intrinsics.areEqual(this.LJII, c1764620vub.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        LifecycleOwner lifecycleOwner = this.LIZJ;
        int iHashCode2 = (((iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        BasicWideCameraOperation basicWideCameraOperation = this.LJ;
        int iHashCode3 = (iHashCode2 + (basicWideCameraOperation == null ? 0 : basicWideCameraOperation.hashCode())) * 31;
        InterfaceC1761530vpc interfaceC1761530vpc = this.LJFF;
        return ((((iHashCode3 + (interfaceC1761530vpc != null ? interfaceC1761530vpc.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraControllerConfig(context=");
        sb.append(this.LIZ);
        sb.append(", recorderContext=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZJ);
        sb.append(", veRecorder=");
        sb.append(this.LIZLLL);
        sb.append(", wideCameraOperation=");
        sb.append(this.LJ);
        sb.append(", cameraLatencyTracker=");
        sb.append(this.LJFF);
        sb.append(", isPreStartCameraPreview=");
        sb.append(this.LJI);
        sb.append(", interceptCallback=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1764620vub(Context context, InterfaceC1764460vuL recorderContext, LifecycleOwner lifecycleOwner, VERecorder veRecorder, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1761530vpc interfaceC1761530vpc, boolean z, Function0<Boolean> interceptCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        this.LIZ = context;
        this.LIZIZ = recorderContext;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = veRecorder;
        this.LJ = basicWideCameraOperation;
        this.LJFF = interfaceC1761530vpc;
        this.LJI = z;
        this.LJII = interceptCallback;
    }
}
