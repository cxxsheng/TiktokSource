package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916880zsB {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final List<C965390b7W> LJI;
    public final C16P5 LJII;

    public C1916880zsB() {
        this(0, null, false, false, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916880zsB)) {
            return false;
        }
        C1916880zsB c1916880zsB = (C1916880zsB) obj;
        return this.LIZ == c1916880zsB.LIZ && this.LIZIZ == c1916880zsB.LIZIZ && this.LIZJ == c1916880zsB.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1916880zsB.LIZLLL) && this.LJ == c1916880zsB.LJ && this.LJFF == c1916880zsB.LJFF && Intrinsics.areEqual(this.LJI, c1916880zsB.LJI) && Intrinsics.areEqual(this.LJII, c1916880zsB.LJII);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<C965390b7W> list2 = this.LJI;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadManagerConfig(doLoadWhileDitoRequest=");
        sb.append(this.LIZ);
        sb.append(", preCreatedViewSizeWhenAsync=");
        sb.append(this.LIZIZ);
        sb.append(", preCreatedViewSizeWhenSync=");
        sb.append(this.LIZJ);
        sb.append(", v1SchemaList=");
        sb.append(this.LIZLLL);
        sb.append(", cacheBizData=");
        sb.append(this.LJ);
        sb.append(", enablePreloadOnPoi=");
        sb.append(this.LJFF);
        sb.append(", v2SchemaInfoList=");
        sb.append(this.LJI);
        sb.append(", lynxLoadConfig=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1916880zsB(int i, List list, boolean z, boolean z2, List list2, C16P5 c16p5, int i2) {
        boolean z3;
        C16PI c16pi;
        C16P5 lynxLoadConfig = c16p5;
        if ((i2 & 1) != 0 && (c16pi = C16PK.LIZ) != null && (c16pi.LJJJIL() & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        i = (i2 & 2) != 0 ? 6 : i;
        int i3 = (i2 & 4) != 0 ? 4 : 0;
        list = (i2 & 8) != 0 ? null : list;
        z = (i2 & 16) != 0 ? true : z;
        boolean z4 = (i2 & 32) == 0 ? z2 : true;
        List list3 = (i2 & 64) == 0 ? list2 : null;
        lynxLoadConfig = (i2 & 128) != 0 ? new C16P5(Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE) : lynxLoadConfig;
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        this.LIZ = z3;
        this.LIZIZ = i;
        this.LIZJ = i3;
        this.LIZLLL = list;
        this.LJ = z;
        this.LJFF = z4;
        this.LJI = list3;
        this.LJII = lynxLoadConfig;
    }
}
