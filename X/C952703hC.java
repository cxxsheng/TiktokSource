package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03hC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C952703hC {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final List<Float> LJFF;
    public final boolean LJI;
    public final Function2<? super View, ? super Float, Unit> LJII;

    public C952703hC() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C952703hC)) {
            return false;
        }
        C952703hC c952703hC = (C952703hC) obj;
        return Intrinsics.areEqual(this.LIZ, c952703hC.LIZ) && this.LIZIZ == c952703hC.LIZIZ && this.LIZJ == c952703hC.LIZJ && Float.compare(this.LIZLLL, c952703hC.LIZLLL) == 0 && Float.compare(this.LJ, c952703hC.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c952703hC.LJFF) && this.LJI == c952703hC.LJI && Intrinsics.areEqual(this.LJII, c952703hC.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        List<Float> list = this.LJFF;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Function2<? super View, ? super Float, Unit> function2 = this.LJII;
        return iHashCode2 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeAnimationData(animationType=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", fromValue=");
        sb.append(this.LIZLLL);
        sb.append(", toValue=");
        sb.append(this.LJ);
        sb.append(", pathValue=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C952703hC(String str, int i, int i2, float f, float f2, boolean z, Function2 function2, int i3) {
        str = (i3 & 1) != 0 ? null : str;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        z = (i3 & 64) != 0 ? true : z;
        function2 = (i3 & 128) != 0 ? null : function2;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = null;
        this.LJI = z;
        this.LJII = function2;
    }
}
