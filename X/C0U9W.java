package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9W, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9W {
    public final int LIZ;
    public final Boolean LIZIZ;
    public final C693630R2o<Boolean> LIZJ;
    public final C693630R2o<Boolean> LIZLLL;
    public final C693630R2o<Boolean> LJ;
    public final C693630R2o<Boolean> LJFF;
    public final C693630R2o<Boolean> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U9W)) {
            return false;
        }
        C0U9W c0u9w = (C0U9W) obj;
        return this.LIZ == c0u9w.LIZ && Intrinsics.areEqual(this.LIZIZ, c0u9w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0u9w.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0u9w.LIZLLL) && Intrinsics.areEqual(this.LJ, c0u9w.LJ) && Intrinsics.areEqual(this.LJFF, c0u9w.LJFF) && Intrinsics.areEqual(this.LJI, c0u9w.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o = this.LIZJ;
        int iHashCode2 = (iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o5 = this.LJI;
        return iHashCode5 + (c693630R2o5 != null ? c693630R2o5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverPanelRootState(heightPx=");
        sb.append(this.LIZ);
        sb.append(", needShowShadow=");
        sb.append(this.LIZIZ);
        sb.append(", switchToTextTab=");
        sb.append(this.LIZJ);
        sb.append(", changeRatio=");
        sb.append(this.LIZLLL);
        sb.append(", hasUndo=");
        sb.append(this.LJ);
        sb.append(", hasRedo=");
        sb.append(this.LJFF);
        sb.append(", onTextTemplateUndo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0U9W(int i, Boolean bool, C693630R2o<Boolean> c693630R2o, C693630R2o<Boolean> c693630R2o2, C693630R2o<Boolean> c693630R2o3, C693630R2o<Boolean> c693630R2o4, C693630R2o<Boolean> c693630R2o5) {
        this.LIZ = i;
        this.LIZIZ = bool;
        this.LIZJ = c693630R2o;
        this.LIZLLL = c693630R2o2;
        this.LJ = c693630R2o3;
        this.LJFF = c693630R2o4;
        this.LJI = c693630R2o5;
    }

    public static C0U9W LIZ(C0U9W c0u9w, int i, Boolean bool, C693630R2o c693630R2o, C693630R2o c693630R2o2, C693630R2o c693630R2o3, C693630R2o c693630R2o4, C693630R2o c693630R2o5, int i2) {
        C693630R2o c693630R2o6 = c693630R2o5;
        C693630R2o c693630R2o7 = c693630R2o4;
        C693630R2o c693630R2o8 = c693630R2o3;
        C693630R2o c693630R2o9 = c693630R2o2;
        C693630R2o c693630R2o10 = c693630R2o;
        Boolean bool2 = bool;
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 = c0u9w.LIZ;
        }
        if ((i2 & 2) != 0) {
            bool2 = c0u9w.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            c693630R2o10 = c0u9w.LIZJ;
        }
        if ((i2 & 8) != 0) {
            c693630R2o9 = c0u9w.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            c693630R2o8 = c0u9w.LJ;
        }
        if ((i2 & 32) != 0) {
            c693630R2o7 = c0u9w.LJFF;
        }
        if ((i2 & 64) != 0) {
            c693630R2o6 = c0u9w.LJI;
        }
        c0u9w.getClass();
        return new C0U9W(i3, bool2, c693630R2o10, c693630R2o9, c693630R2o8, c693630R2o7, c693630R2o6);
    }
}
