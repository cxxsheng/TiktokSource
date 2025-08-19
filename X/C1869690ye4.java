package X;

import com.bytedance.locallife.tempo2.basic.UpdateType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ye4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869690ye4 {
    public final UpdateType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, Object> LJ;
    public final Map<String, Object> LJFF;
    public final Map<String, Object> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869690ye4)) {
            return false;
        }
        C1869690ye4 c1869690ye4 = (C1869690ye4) obj;
        return this.LIZ == c1869690ye4.LIZ && Intrinsics.areEqual(this.LIZIZ, c1869690ye4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1869690ye4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1869690ye4.LIZLLL) && Intrinsics.areEqual(this.LJ, c1869690ye4.LJ) && Intrinsics.areEqual(this.LJFF, c1869690ye4.LJFF) && Intrinsics.areEqual(this.LJI, c1869690ye4.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, Object> map4 = this.LJI;
        return iHashCode4 + (map4 != null ? map4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TempoUpdateAction(type=");
        sb.append(this.LIZ);
        sb.append(", instanceId=");
        sb.append(this.LIZIZ);
        sb.append(", componentName=");
        sb.append(this.LIZJ);
        sb.append(", preProps=");
        sb.append(this.LIZLLL);
        sb.append(", preData=");
        sb.append(this.LJ);
        sb.append(", props=");
        sb.append(this.LJFF);
        sb.append(", data=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1869690ye4(UpdateType type, String instanceId, String componentName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = type;
        this.LIZIZ = instanceId;
        this.LIZJ = componentName;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = map3;
        this.LJI = map4;
    }
}
