package X;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763000Tpf {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final PointF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763000Tpf)) {
            return false;
        }
        C763000Tpf c763000Tpf = (C763000Tpf) obj;
        return this.LIZ == c763000Tpf.LIZ && this.LIZIZ == c763000Tpf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c763000Tpf.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        PointF pointF = this.LIZJ;
        return i + (pointF == null ? 0 : pointF.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniShareToStoryStates(shouldShowGuide=");
        sb.append(this.LIZ);
        sb.append(", shouldShowLoading=");
        sb.append(this.LIZIZ);
        sb.append(", showEditCaptionGuide=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C763000Tpf(boolean z, boolean z2, PointF pointF) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = pointF;
    }

    public static C763000Tpf LIZ(C763000Tpf c763000Tpf, boolean z, PointF pointF, int i) {
        boolean z2;
        if ((i & 1) != 0) {
            z2 = c763000Tpf.LIZ;
        } else {
            z2 = false;
        }
        if ((i & 2) != 0) {
            z = c763000Tpf.LIZIZ;
        }
        if ((i & 4) != 0) {
            pointF = c763000Tpf.LIZJ;
        }
        c763000Tpf.getClass();
        return new C763000Tpf(z2, z, pointF);
    }
}
