package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898240zO7 {
    public final ChapterDetail LIZ;
    public final int LIZIZ;
    public final Boolean LIZJ;
    public final float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1898240zO7)) {
            return false;
        }
        C1898240zO7 c1898240zO7 = (C1898240zO7) obj;
        return Intrinsics.areEqual(this.LIZ, c1898240zO7.LIZ) && this.LIZIZ == c1898240zO7.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1898240zO7.LIZJ) && Float.compare(this.LIZLLL, c1898240zO7.LIZLLL) == 0;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Boolean bool = this.LIZJ;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterInfo(detail=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZJ);
        sb.append(", chapterPoint=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1898240zO7(ChapterDetail detail, int i, Boolean bool, float f) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.LIZ = detail;
        this.LIZIZ = i;
        this.LIZJ = bool;
        this.LIZLLL = f;
    }
}
