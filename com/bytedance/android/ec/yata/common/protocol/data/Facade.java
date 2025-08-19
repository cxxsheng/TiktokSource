package com.bytedance.android.ec.yata.common.protocol.data;

import X.C0E3W;
import X.C0E3X;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes53.dex */
public final class Facade implements C0E3X<Facade> {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("root")
    public final String LIZ;

    @SerializedName("popup_root_list")
    public List<String> LIZIZ;

    @SerializedName("structure")
    public Map<String, List<String>> LIZJ;

    public final Object[] LJII() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Facade) {
            return CheckNpe.checkEqual(((Facade) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Facade:%s,%s,%s", LJII());
    }

    public final List<String> LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LJIIJ() {
        return this.LIZJ;
    }

    public Facade() {
        this(null, null, null);
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("root", this.LIZ), TuplesKt.to("popup_root_list", this.LIZIZ), TuplesKt.to("structure", this.LIZJ));
    }

    public final Facade LJFF() {
        Map mapLIZIZ;
        List mutableList;
        Map<String, List<String>> map = this.LIZJ;
        if (map != null) {
            mapLIZIZ = C0E3W.LIZIZ(1, map);
        } else {
            mapLIZIZ = null;
        }
        if (!TypeIntrinsics.isMutableMap(mapLIZIZ)) {
            mapLIZIZ = null;
        }
        List<String> list = this.LIZIZ;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        return LJ(this, null, mutableList, mapLIZIZ, 1);
    }

    public final void LIZ() {
        Iterator<Map.Entry<String, List<String>>> it;
        Map<String, List<String>> map = this.LIZJ;
        if (map != null && (it = map.entrySet().iterator()) != null) {
            while (it.hasNext()) {
                Map.Entry<String, List<String>> next = it.next();
                if (Intrinsics.areEqual(next.getKey(), "null_null")) {
                    it.remove();
                }
                Iterator<String> it2 = next.getValue().iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), "null_null")) {
                        it2.remove();
                    }
                }
            }
        }
    }

    public final void LIZIZ() {
        Iterator<Map.Entry<String, List<String>>> it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = this.LIZ;
        if (str != null) {
            arrayList2.add(str);
        }
        List<String> list = this.LIZIZ;
        if (list != null) {
            arrayList2.addAll(list);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            LJI((String) it2.next(), arrayList);
        }
        Map<String, List<String>> map = this.LIZJ;
        if (map != null && (it = map.entrySet().iterator()) != null) {
            while (it.hasNext()) {
                if (!arrayList.contains(it.next().getKey())) {
                    it.remove();
                }
            }
        }
    }

    public final void LJIIJJI(List<String> list) {
        this.LIZIZ = list;
    }

    public final void LJIIL(Map<String, List<String>> map) {
        this.LIZJ = map;
    }

    @Override // X.C0E3X
    public final /* bridge */ /* synthetic */ Facade LIZJ(int i) {
        return LJFF();
    }

    public final void LJI(String str, List<String> list) {
        List<String> list2;
        if (str != null && str.length() != 0) {
            ((ArrayList) list).add(str);
            Map<String, List<String>> map = this.LIZJ;
            if (map != null && (list2 = map.get(str)) != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    LJI((String) it.next(), list);
                }
            }
        }
    }

    public Facade(String str, List<String> list, Map<String, List<String>> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
    }

    public static Facade LJ(Facade facade, String str, List list, Map map, int i) {
        if ((i & 1) != 0) {
            str = facade.LIZ;
        }
        if ((i & 2) != 0) {
            list = facade.LIZIZ;
        }
        if ((i & 4) != 0) {
            map = facade.LIZJ;
        }
        facade.getClass();
        return new Facade(str, list, map);
    }
}
