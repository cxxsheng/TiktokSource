package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0et9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110240et9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110240et9)) {
            return false;
        }
        C1110240et9 c1110240et9 = (C1110240et9) obj;
        return Intrinsics.areEqual(this.LIZ, c1110240et9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110240et9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110240et9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110240et9.LIZLLL) && this.LJ == c1110240et9.LJ && Intrinsics.areEqual(this.LJFF, c1110240et9.LJFF) && Intrinsics.areEqual(this.LJI, c1110240et9.LJI) && Intrinsics.areEqual(this.LJII, c1110240et9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1110240et9.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1110240et9.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LJFF;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, String> map = this.LJIIIZ;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopAppStatusChangeInfo(installType=");
        sb.append(this.LIZ);
        sb.append(", installName=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", triggerType=");
        sb.append(this.LIZLLL);
        sb.append(", updateTime=");
        sb.append(this.LJ);
        sb.append(", popType=");
        sb.append(this.LJFF);
        sb.append(", guideMidType=");
        sb.append(this.LJI);
        sb.append(", sceneName=");
        sb.append(this.LJII);
        sb.append(", enterFrom=");
        sb.append(this.LJIIIIZZ);
        sb.append(", extraParams=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1110240et9(String installType, String installName, String eventType, String triggerType, long j, String str, String str2, String str3, String str4, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = installType;
        this.LIZIZ = installName;
        this.LIZJ = eventType;
        this.LIZLLL = triggerType;
        this.LJ = j;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = map;
    }
}
