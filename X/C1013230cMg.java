package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013230cMg {
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC2208541BPd LIZJ;
    public final InterfaceC1223740hqD LIZLLL;
    public final Map<String, Object> LJ;
    public final AbstractC2210941BYj LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013230cMg)) {
            return false;
        }
        C1013230cMg c1013230cMg = (C1013230cMg) obj;
        return Intrinsics.areEqual(this.LIZ, c1013230cMg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1013230cMg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1013230cMg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1013230cMg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1013230cMg.LJ) && Intrinsics.areEqual(this.LJFF, c1013230cMg.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC2208541BPd interfaceC2208541BPd = this.LIZJ;
        int iHashCode2 = (iHashCode + (interfaceC2208541BPd == null ? 0 : interfaceC2208541BPd.hashCode())) * 31;
        InterfaceC1223740hqD interfaceC1223740hqD = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (interfaceC1223740hqD == null ? 0 : interfaceC1223740hqD.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        AbstractC2210941BYj abstractC2210941BYj = this.LJFF;
        return iHashCode4 + (abstractC2210941BYj != null ? abstractC2210941BYj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinTopConfig(componentId=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", pinTopListener=");
        sb.append(this.LIZJ);
        sb.append(", uiListener=");
        sb.append(this.LIZLLL);
        sb.append(", mobExtra=");
        sb.append(this.LJ);
        sb.append(", styleConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1013230cMg(String componentId, String tabId, InterfaceC2208541BPd interfaceC2208541BPd, InterfaceC1223740hqD interfaceC1223740hqD, Map<String, Object> map, AbstractC2210941BYj abstractC2210941BYj) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = componentId;
        this.LIZIZ = tabId;
        this.LIZJ = interfaceC2208541BPd;
        this.LIZLLL = interfaceC1223740hqD;
        this.LJ = map;
        this.LJFF = abstractC2210941BYj;
    }

    public /* synthetic */ C1013230cMg(String str, String str2, InterfaceC2208541BPd interfaceC2208541BPd, InterfaceC1223740hqD interfaceC1223740hqD, Map map, AbstractC2210941BYj abstractC2210941BYj, int i) {
        this(str, str2, interfaceC2208541BPd, (i & 8) != 0 ? null : interfaceC1223740hqD, (i & 16) != 0 ? null : map, (i & 32) == 0 ? abstractC2210941BYj : null);
    }
}
