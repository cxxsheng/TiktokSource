package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790130wZk extends AbstractC1790110wZi implements InterfaceC1790640waZ {
    public String LJFF;
    public long LJI;
    public long LJII;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return true;
    }

    @Override // X.AbstractC1790110wZi, X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        Double d;
        long jDoubleValue;
        Double d2;
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZJ(model);
        this.LJFF = model.LJ();
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("time_limit");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        long jDoubleValue2 = 0;
        if (d != null) {
            jDoubleValue = (long) d.doubleValue();
        } else {
            jDoubleValue = 0;
        }
        this.LJI = jDoubleValue;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("count_limit");
        }
        if ((obj2 instanceof Double) && (d2 = (Double) obj2) != null) {
            jDoubleValue2 = (long) d2.doubleValue();
        }
        this.LJII = jDoubleValue2;
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) throws Throwable {
        List listLJIIIZ;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LJI <= 0) {
            C1790600waV.LIZ.LJI("PzPeriodShowLimit", "verify, timeLimit <= 0");
            return true;
        }
        if (this.LJII <= 0) {
            C1790600waV.LIZ.LJI("PzPeriodShowLimit", "verify, countLimit <= 0");
            return true;
        }
        long jLJIIIIZZ = AbstractC1790110wZi.LJIIIIZZ();
        long j = jLJIIIIZZ - this.LJI;
        C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
        String str = "";
        if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LJFF)) {
            String strId = component.id();
            String strDomain = component.domain();
            if (strDomain != null) {
                str = strDomain;
            }
            listLJIIIZ = LJIIIZ(j, strId, Integer.valueOf((int) this.LJII), str);
        } else {
            String strId2 = component.id();
            String strDomain2 = component.domain();
            if (strDomain2 != null) {
                str = strDomain2;
            }
            listLJIIIZ = LJIIIZ(j, strId2, null, str);
            if (listLJIIIZ == null) {
                return true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIIZ) {
            long j2 = ((C1789860wZJ) obj).LIZ.LJFF;
            if (j <= j2 && j2 <= jLJIIIIZZ) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size < this.LJII) {
            return true;
        }
        C1790600waV c1790600waV = C1790600waV.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify failed, showCount:");
        sb.append(size);
        sb.append("\tcountLimit:");
        sb.append(this.LJII);
        sb.append("\ttimeStamp:");
        sb.append(jLJIIIIZZ);
        sb.append("\ttimeLimit:");
        sb.append(this.LJI);
        c1790600waV.LIZJ("PzPeriodShowLimit", StringBuilderCache.release(sb));
        return false;
    }
}
