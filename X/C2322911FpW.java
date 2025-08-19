package X;

import android.os.Bundle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322911FpW {
    public JSONObject LIZ;
    public JSONObject LIZIZ;
    public String LIZJ;
    public IHunterPreserveData LIZLLL;
    public Map<String, ? extends Object> LJ;
    public Map<String, Object> LJFF;
    public Bundle LJI;
    public Map<String, ? extends Object> LJII;
    public Integer LJIIIIZZ;
    public ContextProviderFactory LJIIIZ;

    public C2322911FpW() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2322911FpW)) {
            return false;
        }
        C2322911FpW c2322911FpW = (C2322911FpW) obj;
        return Intrinsics.areEqual(this.LIZ, c2322911FpW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2322911FpW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2322911FpW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2322911FpW.LIZLLL) && Intrinsics.areEqual(this.LJ, c2322911FpW.LJ) && Intrinsics.areEqual(this.LJFF, c2322911FpW.LJFF) && Intrinsics.areEqual(this.LJI, c2322911FpW.LJI) && Intrinsics.areEqual(this.LJII, c2322911FpW.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2322911FpW.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2322911FpW.LJIIIZ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        IHunterPreserveData iHunterPreserveData = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iHunterPreserveData == null ? 0 : iHunterPreserveData.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LJ;
        int iHashCode5 = (((iHashCode4 + (map == null ? 0 : map.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Bundle bundle = this.LJI;
        int iHashCode6 = (iHashCode5 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.LJII;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        ContextProviderFactory contextProviderFactory = this.LJIIIZ;
        return iHashCode8 + (contextProviderFactory != null ? contextProviderFactory.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HunterInjectData(clientData=");
        sb.append(this.LIZ);
        sb.append(", storageData=");
        sb.append(this.LIZIZ);
        sb.append(", serverData=");
        sb.append(this.LIZJ);
        sb.append(", preserveData=");
        sb.append(this.LIZLLL);
        sb.append(", extraFeData=");
        sb.append(this.LJ);
        sb.append(", extraClientData=");
        sb.append(this.LJFF);
        sb.append(", bundleData=");
        sb.append(this.LJI);
        sb.append(", globalProps=");
        sb.append(this.LJII);
        sb.append(", sessionId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", contextProviderFactory=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2322911FpW(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = linkedHashMap;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
