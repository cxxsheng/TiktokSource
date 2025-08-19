package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639130OvM {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C639130OvM)) {
            return false;
        }
        C639130OvM c639130OvM = (C639130OvM) obj;
        return Intrinsics.areEqual(this.LIZ, c639130OvM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c639130OvM.LIZIZ) && this.LIZJ == c639130OvM.LIZJ && this.LIZLLL == c639130OvM.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return ((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TempoEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", eventParams=");
        sb.append(this.LIZIZ);
        sb.append(", isSticky=");
        sb.append(this.LIZJ);
        sb.append(", onlyConsumeOnce=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C639130OvM(Map map, String eventName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = map;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
