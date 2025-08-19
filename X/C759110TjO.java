package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759110TjO {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Rect LJ;
    public final Rect LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C759110TjO)) {
            return false;
        }
        C759110TjO c759110TjO = (C759110TjO) obj;
        return Intrinsics.areEqual(this.LIZ, c759110TjO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c759110TjO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c759110TjO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c759110TjO.LIZLLL) && Intrinsics.areEqual(this.LJ, c759110TjO.LJ) && Intrinsics.areEqual(this.LJFF, c759110TjO.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Rect rect = this.LJ;
        int iHashCode5 = (iHashCode4 + (rect == null ? 0 : rect.hashCode())) * 31;
        Rect rect2 = this.LJFF;
        return iHashCode5 + (rect2 != null ? rect2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpandButtonStyle(expandTitle=");
        sb.append(this.LIZ);
        sb.append(", reverseTitle=");
        sb.append(this.LIZIZ);
        sb.append(", expandIcon=");
        sb.append(this.LIZJ);
        sb.append(", reverseIcon=");
        sb.append(this.LIZLLL);
        sb.append(", hasTitlePadding=");
        sb.append(this.LJ);
        sb.append(", noTitlePadding=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C759110TjO(String str, String str2, Integer num, Integer num2, Rect rect, Rect rect2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = rect;
        this.LJFF = rect2;
    }
}
