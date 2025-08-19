package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KZ {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final Map<Integer, ECHybridLynxPreDecodeConfigDTO> LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01KZ)) {
            return false;
        }
        C01KZ c01kz = (C01KZ) obj;
        return this.LIZ == c01kz.LIZ && this.LIZIZ == c01kz.LIZIZ && this.LIZJ == c01kz.LIZJ && this.LIZLLL == c01kz.LIZLLL && this.LJ == c01kz.LJ && Intrinsics.areEqual(this.LJFF, c01kz.LJFF) && this.LJI == c01kz.LJI;
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Map<Integer, ECHybridLynxPreDecodeConfigDTO> map = this.LJFF;
        return ((i + (map == null ? 0 : map.hashCode())) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AirPredecodeConfig(enablePreFetchDecodeBeforeMall=");
        sb.append(this.LIZ);
        sb.append(", asyncDecodeBeforeMall=");
        sb.append(this.LIZIZ);
        sb.append(", enableFetchDecodeInMall=");
        sb.append(this.LIZJ);
        sb.append(", asyncFetchDecodeInMall=");
        sb.append(this.LIZLLL);
        sb.append(", inPredecodeBlockList=");
        sb.append(this.LJ);
        sb.append(", preloadLynxCardData=");
        sb.append(this.LJFF);
        sb.append(", enableSetGlobalPropsByInitData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01KZ() {
        this(false, false, false, false, false, null, false);
    }

    public C01KZ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Map<Integer, ECHybridLynxPreDecodeConfigDTO> map, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = map;
        this.LJI = z6;
    }
}
