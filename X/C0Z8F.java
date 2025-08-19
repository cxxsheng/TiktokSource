package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8F, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8F {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Long LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z8F)) {
            return false;
        }
        C0Z8F c0z8f = (C0Z8F) obj;
        return Intrinsics.areEqual(this.LIZ, c0z8f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z8f.LIZIZ) && this.LIZJ == c0z8f.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0z8f.LIZLLL) && Intrinsics.areEqual(this.LJ, c0z8f.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LIZLLL;
        return ((i + (l == null ? 0 : l.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardCreateRecord(scene=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", cost=");
        sb.append(this.LIZJ);
        sb.append(", start=");
        sb.append(this.LIZLLL);
        sb.append(", extraParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z8F(String scene, String type, long j, Long l, Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = scene;
        this.LIZIZ = type;
        this.LIZJ = j;
        this.LIZLLL = l;
        this.LJ = extraParams;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJFF = linkedHashMap;
        this.LJI = "";
        if (!extraParams.isEmpty()) {
            linkedHashMap.putAll(extraParams);
        }
    }
}
