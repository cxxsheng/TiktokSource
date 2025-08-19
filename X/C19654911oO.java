package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19654911oO implements InterfaceC673990QPa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19654911oO)) {
            return false;
        }
        C19654911oO c19654911oO = (C19654911oO) obj;
        return Intrinsics.areEqual(this.LIZ, c19654911oO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19654911oO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19654911oO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19654911oO.LIZLLL) && Intrinsics.areEqual(this.LJ, c19654911oO.LJ) && Intrinsics.areEqual(this.LJFF, c19654911oO.LJFF) && Intrinsics.areEqual(this.LJI, c19654911oO.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameLynxTabPropsV4(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", lynxContentData=");
        sb.append(this.LJ);
        sb.append(", commonParams=");
        sb.append(this.LJFF);
        sb.append(", lynxCardLocation=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19654911oO(String tabId, String tabName, String str, String str2, String str3, String str4, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabId;
        this.LIZIZ = tabName;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = map;
    }
}
