package com.bytedance.android.ec.yata.common.protocol;

import X.C0E3F;
import X.C0E3X;
import X.C0E3Y;
import X.C0E5Z;
import X.C363290E6a;
import com.bytedance.android.ec.yata.common.jsonadapter.YataFieldsAdapter;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataProtocol implements C0E3F, C0E3X<YataProtocol> {
    public static final /* synthetic */ int LJIIIIZZ = 0;

    @SerializedName("facade")
    public Facade LIZ;

    @SerializedName("container")
    public List<C363290E6a> LIZIZ;

    @SerializedName("data")
    public Map<String, NodeData> LIZJ;

    @SerializedName("linkage")
    @JsonAdapter(YataFieldsAdapter.class)
    public Map<String, ? extends Object> LIZLLL;

    @SerializedName("global")
    @JsonAdapter(YataFieldsAdapter.class)
    public Map<String, ? extends Object> LJ;

    @SerializedName("end_point")
    @JsonAdapter(YataFieldsAdapter.class)
    public Map<String, ? extends Object> LJFF;

    @SerializedName("reload")
    public Boolean LJI;

    @SerializedName("clear")
    public Boolean LJII;

    public final Boolean LJ() {
        return this.LJII;
    }

    public final List<C363290E6a> LJFF() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LJIIIZ() {
        return this.LJFF;
    }

    public final Facade LJIIJ() {
        return this.LIZ;
    }

    public final Map<String, Object> LJIIJJI() {
        return this.LIZLLL;
    }

    public final Boolean LJIILL() {
        return this.LJI;
    }

    @Override // X.C0E3F
    public final Map<String, NodeData> getData() {
        return this.LIZJ;
    }

    public Map<String, Object> getGlobal() {
        return this.LJ;
    }

    public YataProtocol() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void LIZIZ() {
        this.LJII = Boolean.FALSE;
        this.LJI = Boolean.TRUE;
    }

    public final Map<String, Object> LJII() {
        Object obj;
        Map<String, ? extends Object> map = this.LJFF;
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

    public final String LJIIIIZZ() {
        Object obj;
        Map<String, ? extends Object> map = this.LJFF;
        if (map != null && (obj = map.get("protocol_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final Map<?, ?> LJIIL() {
        Object obj;
        Map<String, ? extends Object> map = this.LIZLLL;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("common");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            obj2 = obj;
        }
        return (Map) obj2;
    }

    public final String LJIILIIL() {
        Object obj;
        Map<?, ?> mapLJIIL = LJIIL();
        Object obj2 = null;
        if (mapLJIIL != null) {
            obj = mapLJIIL.get("yata_session");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    public final List<String> LJIILJJIL() {
        Object obj;
        Map<String, ? extends Object> map = this.LIZLLL;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("input");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        return (List) obj2;
    }

    public final boolean LJIILLIIL() {
        if (this.LIZ != null) {
            return false;
        }
        List<C363290E6a> list = this.LIZIZ;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        Map<String, NodeData> map = this.LIZJ;
        if ((map != null && !map.isEmpty()) || this.LIZLLL != null || getGlobal() != null || this.LJFF != null || this.LJII != null) {
            return false;
        }
        return true;
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        Object objLIZ;
        Object objLIZ2;
        Pair[] pairArr = new Pair[8];
        Facade facade = this.LIZ;
        Object objLIZ3 = null;
        if (facade != null) {
            objLIZ = C0E3Y.LIZ(facade);
        } else {
            objLIZ = null;
        }
        pairArr[0] = TuplesKt.to("facade", objLIZ);
        List<C363290E6a> list = this.LIZIZ;
        if (list != null) {
            objLIZ2 = C0E3Y.LIZ(list);
        } else {
            objLIZ2 = null;
        }
        pairArr[1] = TuplesKt.to("container", objLIZ2);
        Map<String, NodeData> map = this.LIZJ;
        if (map != null) {
            objLIZ3 = C0E3Y.LIZ(map);
        }
        pairArr[2] = TuplesKt.to("data", objLIZ3);
        pairArr[3] = TuplesKt.to("linkage", this.LIZLLL);
        pairArr[4] = TuplesKt.to("global", getGlobal());
        pairArr[5] = TuplesKt.to("end_point", this.LJFF);
        pairArr[6] = TuplesKt.to("reload", this.LJI);
        pairArr[7] = TuplesKt.to("clear", this.LJII);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        Facade facade = this.LIZ;
        int iHashCode8 = 0;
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
        Map<String, NodeData> map = this.LIZJ;
        if (map != null) {
            iHashCode3 = map.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Map<String, ? extends Object> map2 = this.LIZLLL;
        if (map2 != null) {
            iHashCode4 = map2.hashCode();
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
        Map<String, ? extends Object> map3 = this.LJFF;
        if (map3 != null) {
            iHashCode6 = map3.hashCode();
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
        }
        return i7 + iHashCode8;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YataProtocol(facade=");
        sb.append(this.LIZ);
        sb.append(", container=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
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
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final void LJIIZILJ(Boolean bool) {
        this.LJII = bool;
    }

    public final void LJIJ(List<C363290E6a> list) {
        this.LIZIZ = list;
    }

    public final void LJIJI(Map<String, NodeData> map) {
        this.LIZJ = map;
    }

    public final void LJIJJ(Map<String, ? extends Object> map) {
        this.LJFF = map;
    }

    public final void LJIJJLI(Facade facade) {
        this.LIZ = facade;
    }

    public final void LJIL(Map<String, ? extends Object> map) {
        this.LJ = map;
    }

    public final void LJJ(Map<String, ? extends Object> map) {
        this.LIZLLL = map;
    }

    public final void LJJI(Boolean bool) {
        this.LJI = bool;
    }

    public final C363290E6a LJI(String str) {
        NodeData nodeData;
        C0E5Z c0e5zLJIIIIZZ;
        String strLJIIIIZZ;
        List<C363290E6a> list;
        Map<String, NodeData> map = this.LIZJ;
        Object obj = null;
        if (map == null || (nodeData = map.get(str)) == null || (c0e5zLJIIIIZZ = nodeData.LJIIIIZZ()) == null || (strLJIIIIZZ = c0e5zLJIIIIZZ.LJIIIIZZ()) == null || (list = this.LIZIZ) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            List<String> listLJFF = ((C363290E6a) next).LJFF();
            if (listLJFF != null && listLJFF.contains(strLJIIIIZZ)) {
                obj = next;
                break;
            }
        }
        return (C363290E6a) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001e  */
    @Override // X.C0E3X
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.yata.common.protocol.YataProtocol LIZJ(int r11) {
        /*
            r10 = this;
            r2 = 0
            r1 = 1
            if (r11 == r1) goto L3d
            r0 = 2
            if (r11 == r0) goto L3d
            java.util.Map<java.lang.String, com.bytedance.android.ec.yata.common.protocol.data.NodeData> r4 = r10.LIZJ
        L9:
            if (r11 != r1) goto L36
            java.util.List<X.0E6a> r0 = r10.LIZIZ
            if (r0 == 0) goto L34
            java.util.List r3 = X.C0E3W.LIZ(r11, r0)
        L13:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r3)
            if (r0 != 0) goto L38
            r3 = r2
        L1a:
            com.bytedance.android.ec.yata.common.protocol.data.Facade r0 = r10.LIZ
            if (r0 == 0) goto L22
            com.bytedance.android.ec.yata.common.protocol.data.Facade r2 = r0.LJFF()
        L22:
            com.bytedance.android.ec.yata.common.protocol.YataProtocol r1 = new com.bytedance.android.ec.yata.common.protocol.YataProtocol
            java.util.Map<java.lang.String, ? extends java.lang.Object> r5 = r10.LIZLLL
            java.util.Map r6 = r10.getGlobal()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r7 = r10.LJFF
            java.lang.Boolean r9 = r10.LJII
            java.lang.Boolean r8 = r10.LJI
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        L34:
            r3 = r2
            goto L13
        L36:
            java.util.List<X.0E6a> r3 = r10.LIZIZ
        L38:
            if (r11 == r1) goto L1a
            com.bytedance.android.ec.yata.common.protocol.data.Facade r2 = r10.LIZ
            goto L22
        L3d:
            java.util.Map<java.lang.String, com.bytedance.android.ec.yata.common.protocol.data.NodeData> r0 = r10.LIZJ
            if (r0 == 0) goto L4d
            java.util.Map r4 = X.C0E3W.LIZIZ(r11, r0)
        L45:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r4)
            if (r0 != 0) goto L9
            r4 = r2
            goto L9
        L4d:
            r4 = r2
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.common.protocol.YataProtocol.LIZJ(int):com.bytedance.android.ec.yata.common.protocol.YataProtocol");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof YataProtocol) {
                YataProtocol yataProtocol = (YataProtocol) obj;
                if (Intrinsics.areEqual(this.LIZ, yataProtocol.LIZ) && Intrinsics.areEqual(this.LIZIZ, yataProtocol.LIZIZ) && Intrinsics.areEqual(this.LIZJ, yataProtocol.LIZJ) && Intrinsics.areEqual(this.LIZLLL, yataProtocol.LIZLLL) && Intrinsics.areEqual(getGlobal(), yataProtocol.getGlobal()) && Intrinsics.areEqual(this.LJFF, yataProtocol.LJFF) && Intrinsics.areEqual(this.LJI, yataProtocol.LJI) && Intrinsics.areEqual(this.LJII, yataProtocol.LJII)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void LJJIFFI(String str, NodeData nodeData) {
        Map<String, NodeData> map;
        if (nodeData != null && str != null && str.length() != 0 && (map = this.LIZJ) != null) {
            HashMap map2 = new HashMap(map);
            map2.put(str, nodeData);
            this.LIZJ = map2;
        }
    }

    public YataProtocol(Facade facade, List<C363290E6a> list, Map<String, NodeData> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4, Boolean bool, Boolean bool2) {
        this.LIZ = facade;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = map4;
        this.LJI = bool;
        this.LJII = bool2;
    }
}
