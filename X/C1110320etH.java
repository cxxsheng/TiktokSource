package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110320etH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final HashMap<String, String> LJI;

    public C1110320etH() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110320etH)) {
            return false;
        }
        C1110320etH c1110320etH = (C1110320etH) obj;
        return Intrinsics.areEqual(this.LIZ, c1110320etH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110320etH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110320etH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110320etH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1110320etH.LJ) && this.LJFF == c1110320etH.LJFF && Intrinsics.areEqual(this.LJI, c1110320etH.LJI);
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
        sb.append((Object) this.LIZ);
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

    public C1110320etH(String installName, String eventType, long j) {
        HashMap<String, String> map = new HashMap<>();
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = "";
        this.LIZIZ = "widget";
        this.LIZJ = installName;
        this.LIZLLL = eventType;
        this.LJ = "user_operation";
        this.LJFF = j;
        this.LJI = map;
    }
}
