package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968630bCk implements InterfaceC968640bCl {
    public final boolean LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968630bCk)) {
            return false;
        }
        C968630bCk c968630bCk = (C968630bCk) obj;
        return this.LIZ == c968630bCk.LIZ && Intrinsics.areEqual(this.LIZIZ, c968630bCk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968630bCk.LIZJ) && this.LIZLLL == c968630bCk.LIZLLL && Intrinsics.areEqual(this.LJ, c968630bCk.LJ) && this.LJFF == c968630bCk.LJFF && Intrinsics.areEqual(this.LJI, c968630bCk.LJI);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Integer num = this.LJI;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzComponentCheckRespLog(result=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", locs=");
        sb.append(this.LIZJ);
        sb.append(", onlyCheckRegister=");
        sb.append(this.LIZLLL);
        sb.append(", cause=");
        sb.append(this.LJ);
        sb.append(", downgrade=");
        sb.append(this.LJFF);
        sb.append(", dataSource=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C968630bCk(boolean z, String str, List list, boolean z2, String str2, Integer num) {
        this(z, str, list, z2, str2, false, num);
    }

    public C968630bCk(boolean z, String componentId, List<String> list, boolean z2, String str, boolean z3, Integer num) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = z;
        this.LIZIZ = componentId;
        this.LIZJ = list;
        this.LIZLLL = z2;
        this.LJ = str;
        this.LJFF = z3;
        this.LJI = num;
    }
}
