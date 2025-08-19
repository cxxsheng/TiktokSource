package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FUU {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Map<String, Object> LIZLLL;
    public C0FUZ LJ;
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FUU)) {
            return false;
        }
        C0FUU c0fuu = (C0FUU) obj;
        return Intrinsics.areEqual(this.LIZ, c0fuu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fuu.LIZIZ) && this.LIZJ == c0fuu.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0fuu.LIZLLL) && Intrinsics.areEqual(this.LJ, c0fuu.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C0FUZ c0fuz = this.LJ;
        return iHashCode2 + (c0fuz != null ? c0fuz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelConfig(popId=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", autoSwitchDayNight=");
        sb.append(this.LIZJ);
        sb.append(", mobParams=");
        sb.append(this.LIZLLL);
        sb.append(", resultCallback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0FUZ c0fuz = this.LJ;
        if (c0fuz != null) {
            c0fuz.onFailure(i, msg);
        }
        this.LJ = null;
    }

    public C0FUU(String popId, String enterFrom, boolean z, Map<String, ? extends Object> map, C0FUZ c0fuz) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = popId;
        this.LIZIZ = enterFrom;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = c0fuz;
    }
}
