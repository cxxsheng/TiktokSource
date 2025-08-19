package X;

import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHP, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHP {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public NLERefactoredComposerFilter LJ;
    public NLERefactoredComposerFilter LJFF;

    public C0SHP() {
        this(null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SHP)) {
            return false;
        }
        C0SHP c0shp = (C0SHP) obj;
        return Intrinsics.areEqual(this.LIZ, c0shp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0shp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0shp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0shp.LIZLLL) && Intrinsics.areEqual(this.LJ, c0shp.LJ) && Intrinsics.areEqual(this.LJFF, c0shp.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        NLERefactoredComposerFilter nLERefactoredComposerFilter = this.LJ;
        int iHashCode5 = (iHashCode4 + (nLERefactoredComposerFilter == null ? 0 : nLERefactoredComposerFilter.hashCode())) * 31;
        NLERefactoredComposerFilter nLERefactoredComposerFilter2 = this.LJFF;
        return iHashCode5 + (nLERefactoredComposerFilter2 != null ? nLERefactoredComposerFilter2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImportParam(startTime=");
        sb.append(this.LIZ);
        sb.append(", lastTime=");
        sb.append(this.LIZIZ);
        sb.append(", insertIndex=");
        sb.append(this.LIZJ);
        sb.append(", isAllMute=");
        sb.append(this.LIZLLL);
        sb.append(", filter=");
        sb.append(this.LJ);
        sb.append(", adjustment=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SHP(Long l, Long l2, Integer num, Boolean bool, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        num = (i & 4) != 0 ? null : num;
        bool = (i & 8) != 0 ? Boolean.FALSE : bool;
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
        this.LIZLLL = bool;
        this.LJ = null;
        this.LJFF = null;
    }
}
