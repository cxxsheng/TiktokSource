package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110300etF {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final HashMap<String, String> LJI;

    public C1110300etF() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110300etF)) {
            return false;
        }
        C1110300etF c1110300etF = (C1110300etF) obj;
        return Intrinsics.areEqual(this.LIZ, c1110300etF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110300etF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110300etF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110300etF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1110300etF.LJ) && this.LJFF == c1110300etF.LJFF && Intrinsics.areEqual(this.LJI, c1110300etF.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopAppIncrementStatusInfo(traceId=");
        sb.append(this.LIZ);
        sb.append(", installType=");
        sb.append(this.LIZIZ);
        sb.append(", installName=");
        sb.append(this.LIZJ);
        sb.append(", eventType=");
        sb.append(this.LIZLLL);
        sb.append(", triggerType=");
        sb.append(this.LJ);
        sb.append(", updateTime=");
        sb.append(this.LJFF);
        sb.append(", extraParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1110300etF(String str, String installType, String installName, String eventType, String triggerType, long j, int i) {
        HashMap<String, String> extraParams;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 64) != 0) {
            extraParams = new HashMap<>();
        } else {
            extraParams = null;
        }
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = str;
        this.LIZIZ = installType;
        this.LIZJ = installName;
        this.LIZLLL = eventType;
        this.LJ = triggerType;
        this.LJFF = j;
        this.LJI = extraParams;
    }
}
