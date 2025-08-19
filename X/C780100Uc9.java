package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780100Uc9 extends AbstractC780110UcA {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780100Uc9)) {
            return false;
        }
        C780100Uc9 c780100Uc9 = (C780100Uc9) obj;
        return Intrinsics.areEqual(this.LIZ, c780100Uc9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780100Uc9.LIZIZ) && this.LIZJ == c780100Uc9.LIZJ && this.LIZLLL == c780100Uc9.LIZLLL && Intrinsics.areEqual(this.LJ, c780100Uc9.LJ) && this.LJFF == c780100Uc9.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelUsage(engineName=");
        sb.append(this.LIZ);
        sb.append(", modelName=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", success=");
        sb.append(this.LIZLLL);
        sb.append(", message=");
        sb.append(this.LJ);
        sb.append(", code=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Pair<String, Map<String, String>> LIZ(Map<String, String> map) {
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("engine", this.LIZ);
        pairArr[1] = TuplesKt.to("model", this.LIZIZ);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(this.LIZJ));
        pairArr[3] = TuplesKt.to("success", String.valueOf(this.LIZLLL));
        String str = this.LJ;
        if (str == null) {
            str = "";
        }
        pairArr[4] = TuplesKt.to("message", str);
        pairArr[5] = TuplesKt.to("code", String.valueOf(this.LJFF));
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        return TuplesKt.to("device_llm_model_metric", MapsKt__MapsKt.plus(mapMapOf, map));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C780100Uc9(int i, long j, boolean z, String engineName, String modelName, String str) {
        super(0);
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        this.LIZ = engineName;
        this.LIZIZ = modelName;
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = i;
    }
}
