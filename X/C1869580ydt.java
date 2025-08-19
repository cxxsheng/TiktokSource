package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869580ydt {
    public Function0<Unit> LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Unit> LIZJ;
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;
    public Function0<Unit> LJFF;

    public C1869580ydt() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869580ydt)) {
            return false;
        }
        C1869580ydt c1869580ydt = (C1869580ydt) obj;
        return Intrinsics.areEqual(this.LIZ, c1869580ydt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1869580ydt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1869580ydt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1869580ydt.LIZLLL) && Intrinsics.areEqual(this.LJ, c1869580ydt.LJ) && Intrinsics.areEqual(this.LJFF, c1869580ydt.LJFF);
    }

    public final int hashCode() {
        Function0<Unit> function0 = this.LIZ;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Function0<Unit> function02 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function0<Unit> function03 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Function0<Unit> function04 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function04 == null ? 0 : function04.hashCode())) * 31;
        Function0<Unit> function05 = this.LJ;
        int iHashCode5 = (iHashCode4 + (function05 == null ? 0 : function05.hashCode())) * 31;
        Function0<Unit> function06 = this.LJFF;
        return iHashCode5 + (function06 != null ? function06.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutCallBacks(measureStart=");
        sb.append(this.LIZ);
        sb.append(", measureEnd=");
        sb.append(this.LIZIZ);
        sb.append(", layoutStart=");
        sb.append(this.LIZJ);
        sb.append(", layoutEnd=");
        sb.append(this.LIZLLL);
        sb.append(", drawStart=");
        sb.append(this.LJ);
        sb.append(", drawEnd=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1869580ydt(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
