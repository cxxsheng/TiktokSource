package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OL1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OL1 {
    public volatile Long LIZ;
    public volatile Long LIZIZ;
    public volatile Integer LIZJ;
    public volatile C621970OKy LIZLLL;

    public C0OL1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OL1)) {
            return false;
        }
        C0OL1 c0ol1 = (C0OL1) obj;
        return Intrinsics.areEqual(this.LIZ, c0ol1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ol1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ol1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ol1.LIZLLL);
    }

    public final int hashCode() {
        return ((((((this.LIZ == null ? 0 : this.LIZ.hashCode()) * 31) + (this.LIZIZ == null ? 0 : this.LIZIZ.hashCode())) * 31) + (this.LIZJ == null ? 0 : this.LIZJ.hashCode())) * 31) + (this.LIZLLL != null ? this.LIZLLL.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECImageFinalSetData(requestEndTime=");
        sb.append(this.LIZ);
        sb.append(", finalImageSetTime=");
        sb.append(this.LIZIZ);
        sb.append(", imageFrom=");
        sb.append(this.LIZJ);
        sb.append(", reportData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OL1(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
