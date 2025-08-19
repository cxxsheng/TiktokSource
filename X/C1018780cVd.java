package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018780cVd {
    public final C1HO1 LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018780cVd)) {
            return false;
        }
        C1018780cVd c1018780cVd = (C1018780cVd) obj;
        return Intrinsics.areEqual(this.LIZ, c1018780cVd.LIZ) && this.LIZIZ == c1018780cVd.LIZIZ;
    }

    public final int hashCode() {
        C1HO1 c1ho1 = this.LIZ;
        return ((c1ho1 == null ? 0 : c1ho1.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewImageDetailPageData(actionParams=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1018780cVd() {
        this(null, 0);
    }

    public C1018780cVd(C1HO1 c1ho1, int i) {
        this.LIZ = c1ho1;
        this.LIZIZ = i;
    }
}
