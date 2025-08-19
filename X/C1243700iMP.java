package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iMP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243700iMP {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final boolean LIZLLL;
    public final Map<String, String> LJ;
    public final Function1<Map<String, String>, Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1243700iMP)) {
            return false;
        }
        C1243700iMP c1243700iMP = (C1243700iMP) obj;
        return Intrinsics.areEqual(this.LIZ, c1243700iMP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1243700iMP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1243700iMP.LIZJ) && this.LIZLLL == c1243700iMP.LIZLLL && Intrinsics.areEqual(this.LJ, c1243700iMP.LJ) && Intrinsics.areEqual(this.LJFF, c1243700iMP.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode2 = (((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LJ;
        return ((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SamplerCallData(channel=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", eventParams=");
        sb.append(this.LIZJ);
        sb.append(", needContext=");
        sb.append(this.LIZLLL);
        sb.append(", tags=");
        sb.append(this.LJ);
        sb.append(", block=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1243700iMP(String channel, String eventType, JSONObject jSONObject, boolean z, Map<String, String> map, Function1<? super Map<String, String>, Unit> block) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = channel;
        this.LIZIZ = eventType;
        this.LIZJ = jSONObject;
        this.LIZLLL = z;
        this.LJ = map;
        this.LJFF = block;
    }
}
