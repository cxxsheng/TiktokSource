package X;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* renamed from: X.0Eam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371570Eam {
    public final VelocityTracker1D LIZ = new VelocityTracker1D();
    public final VelocityTracker1D LIZIZ = new VelocityTracker1D();
    public long LIZJ = C0EYM.LIZIZ;
    public long LIZLLL;

    public final void LIZJ() {
        VelocityTracker1D velocityTracker1D = this.LIZ;
        ArraysKt___ArraysJvmKt.fill$default(velocityTracker1D.LIZLLL, (Object) null, 0, 0, 6, (Object) null);
        velocityTracker1D.LJ = 0;
        VelocityTracker1D velocityTracker1D2 = this.LIZIZ;
        ArraysKt___ArraysJvmKt.fill$default(velocityTracker1D2.LIZLLL, (Object) null, 0, 0, 6, (Object) null);
        velocityTracker1D2.LJ = 0;
        this.LIZLLL = 0L;
    }

    public final long LIZIZ(long j) {
        if (C371510Eag.LIZIZ(j) > 0.0f && C371510Eag.LIZJ(j) > 0.0f) {
            return C371460Eab.LIZ(this.LIZ.LIZIZ(C371510Eag.LIZIZ(j)), this.LIZIZ.LIZIZ(C371510Eag.LIZJ(j)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maximumVelocity should be a positive value. You specified=");
        sb.append((Object) C371510Eag.LJFF(j));
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final void LIZ(long j, long j2) {
        this.LIZ.LIZ(C0EYM.LIZLLL(j2), j);
        this.LIZIZ.LIZ(C0EYM.LJ(j2), j);
    }
}
