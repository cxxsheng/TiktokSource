package X;

import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.jsonadapter.YataFieldsAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363060E5d implements C0E3X<C363060E5d>, InterfaceC1757550vjC {
    public static final /* synthetic */ int LJFF = 0;
    public transient Map<String, ? extends Object> LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("fields")
    @JsonAdapter(YataFieldsAdapter.class)
    public Map<String, Object> LIZJ;

    @SerializedName("next")
    public final C359060Dvh LIZLLL;

    @SerializedName("event_control_flow")
    public final String LJ;

    public final Object[] LJIIIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C363060E5d) {
            return CheckNpe.checkEqual(((C363060E5d) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Event:%s,%s,%s,%s", LJIIIZ());
    }

    @Override // X.InterfaceC1757550vjC
    public final Map<String, Object> LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1757550vjC
    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final C359060Dvh LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1757550vjC
    public final String getEventName() {
        return this.LIZIZ;
    }

    public C363060E5d() {
        this(null, null, null, null);
    }

    public final boolean LJIIJJI() {
        boolean z;
        List<InterfaceC1757550vjC> list;
        Map<String, List<InterfaceC1757550vjC>> mapLJ = LJ();
        if (mapLJ != null && (list = mapLJ.get("failed")) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("type", this.LIZIZ), TuplesKt.to("fields", this.LIZJ), TuplesKt.to("next", C0E3Y.LIZ(this.LIZLLL)), TuplesKt.to("event_control_flow", this.LJ));
    }

    @Override // X.InterfaceC1757550vjC
    public final Map<String, List<InterfaceC1757550vjC>> LJ() {
        List<C363060E5d> listLJ;
        Pair[] pairArr = new Pair[2];
        C359060Dvh c359060Dvh = this.LIZLLL;
        List<C363060E5d> listLIZ = null;
        if (c359060Dvh != null) {
            listLJ = c359060Dvh.LJ();
        } else {
            listLJ = null;
        }
        pairArr[0] = TuplesKt.to("success", listLJ);
        C359060Dvh c359060Dvh2 = this.LIZLLL;
        if (c359060Dvh2 != null) {
            listLIZ = c359060Dvh2.LIZ();
        }
        pairArr[1] = TuplesKt.to("failed", listLIZ);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LJIIL(Map<String, Object> map) {
        this.LIZJ = map;
    }

    @Deprecated(message = "废弃", replaceWith = @ReplaceWith(expression = "setOriginFields", imports = {}))
    public final void LJIILIIL(Map<String, ? extends Object> map) {
        Map<String, Object> map2 = this.LIZJ;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Object> map3 = this.LIZJ;
        if (map3 != null) {
            map3.putAll(map);
        }
    }

    public static C363060E5d LJFF(C363060E5d c363060E5d) {
        String str = c363060E5d.LIZIZ;
        Map<String, Object> map = c363060E5d.LIZJ;
        C359060Dvh c359060Dvh = c363060E5d.LIZLLL;
        String str2 = c363060E5d.LJ;
        c363060E5d.getClass();
        return new C363060E5d(str, map, c359060Dvh, str2);
    }

    @Override // X.C0E3X
    public final C363060E5d LIZJ(int i) {
        if (i != 1 && i != 2) {
            return LJFF(this);
        }
        return new C363060E5d(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public final Map<String, Object> LJII(C0E62 c0e62) {
        Map<String, ? extends Object> map = this.LIZ;
        if (map != null && !map.isEmpty()) {
            return this.LIZ;
        }
        Map<String, Object> map2 = this.LIZJ;
        if (map2 != null && !map2.isEmpty() && Intrinsics.areEqual(c0e62.LIZ, "empty")) {
            YataErrorManager yataErrorManagerLIZLLL = c0e62.LJIILIIL().LIZLLL();
            C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
            c363660E7lLJIIIZ.LIZ("fields_not_process");
            C363340E6f.LIZ(c363660E7lLJIIIZ, c0e62);
            c363660E7lLJIIIZ.LJIIIZ = true;
            c363660E7lLJIIIZ.LJIIJ = "事件fields执行流程异常 没有经过表达式处理";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
        }
        return this.LIZJ;
    }

    public C363060E5d(String str, Map<String, Object> map, C359060Dvh c359060Dvh, String str2) {
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = c359060Dvh;
        this.LJ = str2;
    }
}
