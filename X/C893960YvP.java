package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893960YvP {
    public AnnieXLynxModel LIZ;
    public final IDynamicServerData LIZIZ;
    public final Map<String, ? extends Object> LIZJ;
    public Map<String, ? extends Object> LIZLLL;
    public Map<String, ? extends Object> LJ;
    public final Map<String, ? extends Object> LJFF;
    public final InterfaceC893600Yup LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C893960YvP)) {
            return false;
        }
        C893960YvP c893960YvP = (C893960YvP) obj;
        return Intrinsics.areEqual(this.LIZ, c893960YvP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c893960YvP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c893960YvP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c893960YvP.LIZLLL) && Intrinsics.areEqual(this.LJ, c893960YvP.LJ) && Intrinsics.areEqual(this.LJFF, c893960YvP.LJFF) && Intrinsics.areEqual(this.LJI, c893960YvP.LJI);
    }

    public final int hashCode() {
        AnnieXLynxModel annieXLynxModel = this.LIZ;
        int iHashCode = (((annieXLynxModel == null ? 0 : annieXLynxModel.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, ? extends Object> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, ? extends Object> map3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, ? extends Object> map4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (map4 == null ? 0 : map4.hashCode())) * 31;
        InterfaceC893600Yup interfaceC893600Yup = this.LJI;
        return iHashCode5 + (interfaceC893600Yup != null ? interfaceC893600Yup.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicData(lynxModel=");
        sb.append(this.LIZ);
        sb.append(", serverData=");
        sb.append(this.LIZIZ);
        sb.append(", clientData=");
        sb.append(this.LIZJ);
        sb.append(", extraFeData=");
        sb.append(this.LIZLLL);
        sb.append(", extraClientData=");
        sb.append(this.LJ);
        sb.append(", globalProps=");
        sb.append(this.LJFF);
        sb.append(", hostDataProvider=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C893960YvP(IDynamicServerData iDynamicServerData, Map map, Map map2, Map map3, InterfaceC893600Yup interfaceC893600Yup, int i) {
        this(null, iDynamicServerData, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : map2, (i & 16) != 0 ? null : map3, null, (i & 64) != 0 ? null : interfaceC893600Yup);
    }

    public C893960YvP(AnnieXLynxModel annieXLynxModel, IDynamicServerData serverData, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4, InterfaceC893600Yup interfaceC893600Yup) {
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        this.LIZ = annieXLynxModel;
        this.LIZIZ = serverData;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = map4;
        this.LJI = interfaceC893600Yup;
    }
}
