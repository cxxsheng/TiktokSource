package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21428318mk {
    public final AbstractC21428818mp LIZ;
    public final AbstractC21428718mo LIZIZ;
    public final String LIZJ;
    public Object LIZLLL;
    public final Object LJ;

    public C21428318mk() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21428318mk)) {
            return false;
        }
        C21428318mk c21428318mk = (C21428318mk) obj;
        return Intrinsics.areEqual(this.LIZ, c21428318mk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21428318mk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21428318mk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21428318mk.LIZLLL) && Intrinsics.areEqual(this.LJ, c21428318mk.LJ);
    }

    public final int hashCode() {
        AbstractC21428818mp abstractC21428818mp = this.LIZ;
        int iHashCode = (abstractC21428818mp != null ? abstractC21428818mp.hashCode() : 0) * 31;
        AbstractC21428718mo abstractC21428718mo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (abstractC21428718mo != null ? abstractC21428718mo.hashCode() : 0)) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Object obj = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.LJ;
        return iHashCode4 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String LIZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        AbstractC21428818mp abstractC21428818mp = this.LIZ;
        String str2 = null;
        if (abstractC21428818mp != null) {
            str = abstractC21428818mp.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("|");
        AbstractC21428718mo abstractC21428718mo = this.LIZIZ;
        if (abstractC21428718mo != null) {
            str2 = abstractC21428718mo.LIZ;
        }
        sb.append(str2);
        sb.append("|");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("variableType: ");
        AbstractC21428818mp abstractC21428818mp = this.LIZ;
        String str2 = null;
        if (abstractC21428818mp != null) {
            str = abstractC21428818mp.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("|classType: ");
        AbstractC21428718mo abstractC21428718mo = this.LIZIZ;
        if (abstractC21428718mo != null) {
            str2 = abstractC21428718mo.LIZ;
        }
        sb.append(str2);
        sb.append("|defaultValue: ");
        sb.append(this.LIZJ);
        sb.append("|realValue: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C21428318mk(AbstractC21428818mp abstractC21428818mp, AbstractC21428718mo abstractC21428718mo, String str, Object obj, int i) {
        abstractC21428818mp = (i & 1) != 0 ? null : abstractC21428818mp;
        abstractC21428718mo = (i & 2) != 0 ? null : abstractC21428718mo;
        str = (i & 4) != 0 ? null : str;
        obj = (i & 16) != 0 ? null : obj;
        this.LIZ = abstractC21428818mp;
        this.LIZIZ = abstractC21428718mo;
        this.LIZJ = str;
        this.LIZLLL = null;
        this.LJ = obj;
    }
}
