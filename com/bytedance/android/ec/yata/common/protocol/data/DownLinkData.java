package com.bytedance.android.ec.yata.common.protocol.data;

import X.C0E3F;
import X.C0E6M;
import X.C363290E6a;
import com.bytedance.android.ec.yata.common.jsonadapter.YataFieldsAdapter;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class DownLinkData implements C0E3F {

    @SerializedName("facade")
    public final Facade LIZ;

    @SerializedName("container")
    public final List<C363290E6a> LIZIZ;

    @SerializedName("data")
    public final Map<String, NodeData> LIZJ;

    @SerializedName("linkage")
    @JsonAdapter(YataFieldsAdapter.class)
    public final Map<String, Object> LIZLLL;

    @SerializedName("global")
    @JsonAdapter(YataFieldsAdapter.class)
    public final Map<String, Object> LJ;

    @SerializedName("end_point")
    @JsonAdapter(YataFieldsAdapter.class)
    public final Map<String, Object> LJFF;

    @SerializedName("reload")
    public final Boolean LJI;

    @SerializedName("clear")
    public final Boolean LJII;

    @SerializedName("patches")
    public final C0E6M LJIIIIZZ;

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final List<C363290E6a> LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LJI() {
        return this.LJFF;
    }

    public final Facade LJII() {
        return this.LIZ;
    }

    public final Map<String, Object> LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final C0E6M LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJIIJ() {
        return this.LJI;
    }

    @Override // X.C0E3F
    public Map<String, NodeData> getData() {
        return this.LIZJ;
    }

    public Map<String, Object> getGlobal() {
        return this.LJ;
    }

    public DownLinkData() {
        this(null, null, null, null, null, null, Boolean.TRUE, Boolean.FALSE, null);
    }

    public final Map<String, Object> LIZLLL() {
        Object obj;
        Map<String, Object> map = this.LJFF;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("biz_info");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            obj2 = obj;
        }
        return (Map) obj2;
    }

    public final List<String> LJ() {
        Object obj;
        Map<String, Object> map = this.LJFF;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("cut_node_list");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        return (List) obj2;
    }

    public final Long LJFF() {
        Object obj;
        String string;
        Map<String, Object> map = this.LJFF;
        if (map != null && (obj = map.get("timeout")) != null && (string = obj.toString()) != null) {
            return StringsKt__StringNumberConversionsKt.toLongOrNull(string);
        }
        return null;
    }

    public final Boolean LJIIJJI() {
        Object obj;
        Map<String, Object> map = this.LJFF;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("is_diff_cut");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        return (Boolean) obj2;
    }

    public final boolean LJIIL() {
        boolean z;
        List<PatchInfo> listLIZIZ;
        C0E6M c0e6m = this.LJIIIIZZ;
        if (c0e6m != null && (listLIZIZ = c0e6m.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        Facade facade = this.LIZ;
        int iHashCode9 = 0;
        if (facade != null) {
            iHashCode = facade.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<C363290E6a> list = this.LIZIZ;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Map<String, NodeData> data = getData();
        if (data != null) {
            iHashCode3 = data.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            iHashCode4 = map.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        Map<String, Object> global = getGlobal();
        if (global != null) {
            iHashCode5 = global.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        Map<String, Object> map2 = this.LJFF;
        if (map2 != null) {
            iHashCode6 = map2.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        Boolean bool = this.LJI;
        if (bool != null) {
            iHashCode7 = bool.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        Boolean bool2 = this.LJII;
        if (bool2 != null) {
            iHashCode8 = bool2.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        C0E6M c0e6m = this.LJIIIIZZ;
        if (c0e6m != null) {
            iHashCode9 = c0e6m.hashCode();
        }
        return i8 + iHashCode9;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownLinkData(facade=");
        sb.append(this.LIZ);
        sb.append(", container=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(getData());
        sb.append(", linkage=");
        sb.append(this.LIZLLL);
        sb.append(", global=");
        sb.append(getGlobal());
        sb.append(", endpoint=");
        sb.append(this.LJFF);
        sb.append(", reload=");
        sb.append(this.LJI);
        sb.append(", clear=");
        sb.append(this.LJII);
        sb.append(", patches=");
        sb.append(this.LJIIIIZZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DownLinkData) {
                DownLinkData downLinkData = (DownLinkData) obj;
                if (Intrinsics.areEqual(this.LIZ, downLinkData.LIZ) && Intrinsics.areEqual(this.LIZIZ, downLinkData.LIZIZ) && Intrinsics.areEqual(getData(), downLinkData.getData()) && Intrinsics.areEqual(this.LIZLLL, downLinkData.LIZLLL) && Intrinsics.areEqual(getGlobal(), downLinkData.getGlobal()) && Intrinsics.areEqual(this.LJFF, downLinkData.LJFF) && Intrinsics.areEqual(this.LJI, downLinkData.LJI) && Intrinsics.areEqual(this.LJII, downLinkData.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, downLinkData.LJIIIIZZ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static DownLinkData LIZ(DownLinkData downLinkData, Facade facade, Map map, Map map2, Map map3, int i) {
        List<C363290E6a> list;
        Map<String, Object> map4;
        Boolean bool;
        Boolean bool2;
        Map global = map3;
        Map map5 = map2;
        Map data = map;
        Facade facade2 = facade;
        if ((i & 1) != 0) {
            facade2 = downLinkData.LIZ;
        }
        C0E6M c0e6m = null;
        if ((i & 2) != 0) {
            list = downLinkData.LIZIZ;
        } else {
            list = null;
        }
        if ((i & 4) != 0) {
            data = downLinkData.getData();
        }
        if ((i & 8) != 0) {
            map5 = downLinkData.LIZLLL;
        }
        if ((i & 16) != 0) {
            global = downLinkData.getGlobal();
        }
        if ((i & 32) != 0) {
            map4 = downLinkData.LJFF;
        } else {
            map4 = null;
        }
        if ((i & 64) != 0) {
            bool = downLinkData.LJI;
        } else {
            bool = null;
        }
        if ((i & 128) != 0) {
            bool2 = downLinkData.LJII;
        } else {
            bool2 = null;
        }
        if ((i & 256) != 0) {
            c0e6m = downLinkData.LJIIIIZZ;
        }
        downLinkData.getClass();
        return new DownLinkData(facade2, list, data, map5, global, map4, bool, bool2, c0e6m);
    }

    public DownLinkData(Facade facade, List<C363290E6a> list, Map<String, NodeData> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4, Boolean bool, Boolean bool2, C0E6M c0e6m) {
        this.LIZ = facade;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = map4;
        this.LJI = bool;
        this.LJII = bool2;
        this.LJIIIIZZ = c0e6m;
    }
}
