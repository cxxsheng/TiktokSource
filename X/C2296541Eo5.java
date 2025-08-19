package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296541Eo5 {
    public static final /* synthetic */ int LJII = 0;
    public float LIZ;
    public float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final List<C2296541Eo5> LJ;
    public String LJFF;
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2296541Eo5)) {
            return false;
        }
        C2296541Eo5 c2296541Eo5 = (C2296541Eo5) obj;
        return Float.compare(this.LIZ, c2296541Eo5.LIZ) == 0 && Float.compare(this.LIZIZ, c2296541Eo5.LIZIZ) == 0 && Float.compare(this.LIZJ, c2296541Eo5.LIZJ) == 0 && Float.compare(this.LIZLLL, c2296541Eo5.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c2296541Eo5.LJ) && Intrinsics.areEqual(this.LJFF, c2296541Eo5.LJFF) && Intrinsics.areEqual(this.LJI, c2296541Eo5.LJI);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        List<C2296541Eo5> list = this.LJ;
        int iHashCode = (iFloatToIntBits + (list != null ? list.hashCode() : 0)) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LJI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Layout(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(", id='");
        sb.append(this.LJFF);
        sb.append("' idPath='");
        sb.append(this.LJI);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C2296541Eo5(float f, float f2, float f3, float f4, List<C2296541Eo5> children, String id, String idPath) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(idPath, "idPath");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = children;
        this.LJFF = id;
        this.LJI = idPath;
    }
}
