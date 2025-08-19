package com.bytedance.android.ec.yata.common.protocol.data;

import X.C02GR;
import X.C0E3W;
import X.C0E3X;
import X.C0E3Y;
import X.C0E5Z;
import X.C363060E5d;
import com.bytedance.android.ec.yata.common.jsonadapter.YataFieldsAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class NodeData implements C0E3X<NodeData> {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("fields")
    @JsonAdapter(YataFieldsAdapter.class)
    public Map<String, Object> LIZ;

    @SerializedName("events")
    public Map<String, List<C363060E5d>> LIZIZ;

    @SerializedName("features")
    public C0E5Z LIZJ;

    public final Object[] LJIIJJI() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final void LJIILIIL() {
        this.LIZIZ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NodeData) {
            return CheckNpe.checkEqual(((NodeData) obj).LJIIJJI(), LJIIJJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NodeData:%s,%s,%s", LJIIJJI());
    }

    public final Map<String, List<C363060E5d>> LJII() {
        return this.LIZIZ;
    }

    public final C0E5Z LJIIIIZZ() {
        return this.LIZJ;
    }

    public final Map<String, Object> getFields() {
        return this.LIZ;
    }

    public NodeData() {
        this(null, null, null);
    }

    public final NodeData LIZ() {
        return new NodeData(this.LIZ, null, this.LIZJ);
    }

    public final String LJIIJ() {
        C0E5Z c0e5z = this.LIZJ;
        if (c0e5z != null) {
            return c0e5z.LJFF();
        }
        return null;
    }

    public final String LJIIL() {
        C0E5Z c0e5z = this.LIZJ;
        if (c0e5z != null) {
            return c0e5z.LJII();
        }
        return null;
    }

    public final void LJFF() {
        Map<String, Object> map;
        Map<String, Object> map2 = this.LIZ;
        if (map2 != null && !map2.containsKey("custom") && (map = this.LIZ) != null) {
            map.put("custom", new LinkedHashMap());
        }
    }

    public final Map<String, Object> LJI() {
        Object obj;
        Map<String, Object> map = this.LIZ;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("custom");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            obj2 = obj;
        }
        return (Map) obj2;
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        Object objLIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("fields", this.LIZ);
        Map<String, List<C363060E5d>> map = this.LIZIZ;
        Object objLIZ2 = null;
        if (map != null) {
            objLIZ = C0E3Y.LIZ(map);
        } else {
            objLIZ = null;
        }
        pairArr[1] = TuplesKt.to("events", objLIZ);
        C0E5Z c0e5z = this.LIZJ;
        if (c0e5z != null) {
            objLIZ2 = C0E3Y.LIZ(c0e5z);
        }
        pairArr[2] = TuplesKt.to("features", objLIZ2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LJIILJJIL(Map<String, Object> map) {
        this.LIZ = map;
    }

    public final NodeData LIZIZ(Map<String, Object> map) {
        return new NodeData(map, null, this.LIZJ);
    }

    @Deprecated(message = "SDK内部API")
    public final void LJIILLIIL(Object obj) {
        Map<String, Object> map = this.LIZ;
        if (map != null) {
            map.put("state", obj);
        }
    }

    @Override // X.C0E3X
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final NodeData LIZJ(int i) {
        Map<String, Object> mapLIZIZ;
        Map<String, List<C363060E5d>> mapLIZIZ2;
        C0E5Z c0e5zLIZ = null;
        if (i != 1 && i != 2) {
            mapLIZIZ = this.LIZ;
        } else {
            Map<String, Object> map = this.LIZ;
            if (map != null) {
                mapLIZIZ = C0E3W.LIZIZ(i, map);
            } else {
                mapLIZIZ = null;
            }
        }
        if (i == 1) {
            Map<String, List<C363060E5d>> map2 = this.LIZIZ;
            if (map2 != null) {
                mapLIZIZ2 = C0E3W.LIZIZ(i, map2);
            } else {
                mapLIZIZ2 = null;
            }
            if (!TypeIntrinsics.isMutableMap(mapLIZIZ2)) {
                mapLIZIZ2 = null;
            }
        } else {
            mapLIZIZ2 = this.LIZIZ;
            if (i != 1) {
                c0e5zLIZ = this.LIZJ;
            }
            return new NodeData(mapLIZIZ, mapLIZIZ2, c0e5zLIZ);
        }
        C0E5Z c0e5z = this.LIZJ;
        if (c0e5z != null) {
            c0e5zLIZ = c0e5z.LIZ();
        }
        return new NodeData(mapLIZIZ, mapLIZIZ2, c0e5zLIZ);
    }

    public final void LJIILL(Map<String, ? extends Object> map) {
        if (this.LIZ == null) {
            this.LIZ = new LinkedHashMap();
        }
        Map<String, Object> map2 = this.LIZ;
        if (map2 == null) {
            Intrinsics.throwNpe();
        }
        Object obj = map2.get("custom");
        if (!TypeIntrinsics.isMutableMap(obj)) {
            obj = null;
        }
        Map linkedHashMap = (Map) obj;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map2.put("custom", linkedHashMap);
        }
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(map);
    }

    @Deprecated(message = "SDK内部调用，业务不可以调用")
    public final Object LJIIIZ(String str, KClass kClass) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            Map<String, Object> map = this.LIZ;
            if (map == null || (obj4 = map.get(str)) == null) {
                return null;
            }
            return C02GR.LIZLLL(obj4);
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            Map<String, Object> map2 = this.LIZ;
            if (map2 == null || (obj3 = map2.get(str)) == null) {
                return null;
            }
            return C02GR.LJ(obj3);
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            Map<String, Object> map3 = this.LIZ;
            if (map3 == null || (obj2 = map3.get(str)) == null) {
                return null;
            }
            return C02GR.LIZ(obj2);
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            Map<String, Object> map4 = this.LIZ;
            if (map4 == null || (obj = map4.get(str)) == null) {
                return null;
            }
            return C02GR.LIZJ(obj);
        }
        Map<String, Object> map5 = this.LIZ;
        if (map5 == null) {
            return null;
        }
        return map5.get(str);
    }

    public NodeData(Map<String, Object> map, Map<String, List<C363060E5d>> map2, C0E5Z c0e5z) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = c0e5z;
    }
}
