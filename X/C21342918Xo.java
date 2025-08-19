package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342918Xo {
    public static final /* synthetic */ int LJ = 0;
    public final C21342218Xh LIZ;
    public final long LIZIZ;
    public final int LIZJ = 0;
    public final int LIZLLL = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21342918Xo)) {
            return false;
        }
        C21342918Xo c21342918Xo = (C21342918Xo) obj;
        return Intrinsics.areEqual(this.LIZ, c21342918Xo.LIZ) && this.LIZIZ == c21342918Xo.LIZIZ && this.LIZJ == c21342918Xo.LIZJ && this.LIZLLL == c21342918Xo.LIZLLL;
    }

    public final int hashCode() {
        C21342218Xh c21342218Xh = this.LIZ;
        int iHashCode = c21342218Xh == null ? 0 : c21342218Xh.hashCode();
        long j = this.LIZIZ;
        return (((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FallbackInfo(imageInfo=");
        sb.append(this.LIZ);
        sb.append(", displayTimeMs=");
        sb.append(this.LIZIZ);
        sb.append(", repeat=");
        sb.append(this.LIZJ);
        sb.append(", imageMode=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21342918Xo(C21342218Xh c21342218Xh, long j) {
        this.LIZ = c21342218Xh;
        this.LIZIZ = j;
    }
}
