package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744840vOh {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Integer LJ;

    public C1744840vOh() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744840vOh)) {
            return false;
        }
        C1744840vOh c1744840vOh = (C1744840vOh) obj;
        return this.LIZ == c1744840vOh.LIZ && this.LIZIZ == c1744840vOh.LIZIZ && this.LIZJ == c1744840vOh.LIZJ && this.LIZLLL == c1744840vOh.LIZLLL && Intrinsics.areEqual(this.LJ, c1744840vOh.LJ);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadTypeConfig(isGif=");
        sb.append(this.LIZ);
        sb.append(", isOnceView=");
        sb.append(this.LIZIZ);
        sb.append(", isLongPic=");
        sb.append(this.LIZJ);
        sb.append(", isWidePic=");
        sb.append(this.LIZLLL);
        sb.append(", uploadType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        Integer num = this.LJ;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        if (this.LIZ) {
            return 4;
        }
        if (this.LIZIZ) {
            return 5;
        }
        if (this.LIZJ) {
            return 7;
        }
        if (this.LIZLLL) {
            return 8;
        }
        return 3;
    }

    public C1744840vOh(Integer num, int i) {
        num = (i & 16) != 0 ? null : num;
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = num;
    }
}
