package X;

import Y.AObjectS496S0100000_16;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703940Rcb {
    public final Context LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final LifecycleOwner LIZJ;
    public final BasicWideCameraOperation LIZLLL;
    public final InterfaceC1764440vuJ LJ;
    public final InterfaceC705330Req LJFF;
    public final InterfaceC1761530vpc LJI;
    public final Function0<Boolean> LJII;
    public final C515460K3h LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C703940Rcb)) {
            return false;
        }
        C703940Rcb c703940Rcb = (C703940Rcb) obj;
        return Intrinsics.areEqual(this.LIZ, c703940Rcb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c703940Rcb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c703940Rcb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c703940Rcb.LIZLLL) && Intrinsics.areEqual(this.LJ, c703940Rcb.LJ) && Intrinsics.areEqual(this.LJFF, c703940Rcb.LJFF) && Intrinsics.areEqual(this.LJI, c703940Rcb.LJI) && Intrinsics.areEqual(this.LJII, c703940Rcb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c703940Rcb.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        BasicWideCameraOperation basicWideCameraOperation = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (basicWideCameraOperation == null ? 0 : basicWideCameraOperation.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        InterfaceC1761530vpc interfaceC1761530vpc = this.LJI;
        int iHashCode3 = (((iHashCode2 + (interfaceC1761530vpc == null ? 0 : interfaceC1761530vpc.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        C515460K3h c515460K3h = this.LJIIIIZZ;
        return iHashCode3 + (c515460K3h != null ? c515460K3h.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptureSessionServiceConfig(context=");
        sb.append(this.LIZ);
        sb.append(", recorderContext=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZJ);
        sb.append(", wideCameraOperation=");
        sb.append(this.LIZLLL);
        sb.append(", nativeInitListener=");
        sb.append(this.LJ);
        sb.append(", onCameraListener=");
        sb.append(this.LJFF);
        sb.append(", cameraLatencyTracker=");
        sb.append(this.LJI);
        sb.append(", interceptCallback=");
        sb.append(this.LJII);
        sb.append(", mobRecorderCommonCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C703940Rcb(Context context, InterfaceC1764460vuL recorderContext, C703880RcV lifecycleOwner, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1764440vuJ nativeInitListener, InterfaceC705330Req onCameraListener, InterfaceC1761530vpc interfaceC1761530vpc, AObjectS496S0100000_16 interceptCallback, C515460K3h c515460K3h) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(nativeInitListener, "nativeInitListener");
        Intrinsics.checkNotNullParameter(onCameraListener, "onCameraListener");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        this.LIZ = context;
        this.LIZIZ = recorderContext;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = basicWideCameraOperation;
        this.LJ = nativeInitListener;
        this.LJFF = onCameraListener;
        this.LJI = interfaceC1761530vpc;
        this.LJII = interceptCallback;
        this.LJIIIIZZ = c515460K3h;
    }
}
