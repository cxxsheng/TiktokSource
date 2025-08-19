package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q52, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q52 {
    public final boolean LIZ;
    public final Triple<Boolean, Integer, Integer> LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q52)) {
            return false;
        }
        C0Q52 c0q52 = (C0Q52) obj;
        return this.LIZ == c0q52.LIZ && Intrinsics.areEqual(this.LIZIZ, c0q52.LIZIZ) && this.LIZJ == c0q52.LIZJ;
    }

    public final int hashCode() {
        return ((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{needAdjustXScreen = ");
        sb.append(this.LIZ);
        sb.append(", livePlayerVideoSizeAdapt = ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0Q52(Triple livePlayerVideoSizeAdapt, boolean z) {
        Intrinsics.checkNotNullParameter(livePlayerVideoSizeAdapt, "livePlayerVideoSizeAdapt");
        this.LIZ = false;
        this.LIZIZ = livePlayerVideoSizeAdapt;
        this.LIZJ = z;
    }
}
