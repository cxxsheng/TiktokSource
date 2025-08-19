package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780120UcB extends AbstractC780110UcA {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public C02ZL LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780120UcB)) {
            return false;
        }
        C780120UcB c780120UcB = (C780120UcB) obj;
        return Intrinsics.areEqual(this.LIZ, c780120UcB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780120UcB.LIZIZ) && this.LIZJ == c780120UcB.LIZJ && this.LIZLLL == c780120UcB.LIZLLL && this.LJ == c780120UcB.LJ && Intrinsics.areEqual(this.LJFF, c780120UcB.LJFF) && this.LJI == c780120UcB.LJI && Intrinsics.areEqual(this.LJII, c780120UcB.LJII) && this.LJIIIIZZ == c780120UcB.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int iHashCode2 = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31;
        String str = this.LJII;
        return ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenerateUsage(engineName=");
        sb.append(this.LIZ);
        sb.append(", modelName=");
        sb.append(this.LIZIZ);
        sb.append(", firstTokenTime=");
        sb.append(this.LIZJ);
        sb.append(", latency=");
        sb.append(this.LIZLLL);
        sb.append(", success=");
        sb.append(this.LJ);
        sb.append(", speed=");
        sb.append(this.LJFF);
        sb.append(", tokens=");
        sb.append(this.LJI);
        sb.append(", message=");
        sb.append(this.LJII);
        sb.append(", code=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Pair<String, Map<String, String>> LIZ(Map<String, String> map) {
        Map<String, String> mapEmptyMap;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("engine", this.LIZ);
        pairArr[1] = TuplesKt.to("model", this.LIZIZ);
        pairArr[2] = TuplesKt.to("first_token", String.valueOf(this.LIZJ));
        pairArr[3] = TuplesKt.to("latency", String.valueOf(this.LIZLLL));
        pairArr[4] = TuplesKt.to("success", String.valueOf(this.LJ));
        pairArr[5] = TuplesKt.to("speed", this.LJFF);
        pairArr[6] = TuplesKt.to("token", String.valueOf(this.LJI));
        String str = this.LJII;
        if (str == null) {
            str = "";
        }
        pairArr[7] = TuplesKt.to("message", str);
        pairArr[8] = TuplesKt.to("code", String.valueOf(this.LJIIIIZZ));
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Map mapPlus = MapsKt__MapsKt.plus(mapMapOf, map);
        C02ZL c02zl = this.LJIIIZ;
        if (c02zl == null || (mapEmptyMap = c02zl.LJIIJ) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return TuplesKt.to("device_llm_forward_metric", MapsKt__MapsKt.plus(mapPlus, mapEmptyMap));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C780120UcB(String engineName, String modelName, long j, long j2, boolean z, String speed, int i, String str, int i2) {
        super(0);
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(speed, "speed");
        this.LIZ = engineName;
        this.LIZIZ = modelName;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = speed;
        this.LJI = i;
        this.LJII = str;
        this.LJIIIIZZ = i2;
    }
}
