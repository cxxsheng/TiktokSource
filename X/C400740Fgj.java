package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400740Fgj {

    @SerializedName("nearby_preload_scene")
    public final Integer LIZ;

    @SerializedName("nearby_pre_create_scene")
    public final Integer LIZIZ;

    @SerializedName("nearby_lynx_url_list")
    public final ArrayList<C990380blp> LIZJ;

    @SerializedName("nearby_lynx_card_thread_strategy_map")
    public final HashMap<String, Integer> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400740Fgj)) {
            return false;
        }
        C400740Fgj c400740Fgj = (C400740Fgj) obj;
        return Intrinsics.areEqual(this.LIZ, c400740Fgj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400740Fgj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c400740Fgj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c400740Fgj.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        ArrayList<C990380blp> arrayList = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        HashMap<String, Integer> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyDiamondPreloadOptConfig(nearbyDiamondPreloadScene=");
        sb.append(this.LIZ);
        sb.append(", nearbyDiamondPreCreateScene=");
        sb.append(this.LIZIZ);
        sb.append(", nearbyDiamondPreloadUrlList=");
        sb.append(this.LIZJ);
        sb.append(", nearbyDiamondThreadStrategyMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final ArrayList<C990380blp> LIZJ() {
        return this.LIZJ;
    }

    public final HashMap<String, Integer> LIZLLL() {
        return this.LIZLLL;
    }

    public C400740Fgj() {
        this(0, 0, new ArrayList(), new HashMap());
    }

    public C400740Fgj(Integer num, Integer num2, ArrayList<C990380blp> arrayList, HashMap<String, Integer> map) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = arrayList;
        this.LIZLLL = map;
    }
}
