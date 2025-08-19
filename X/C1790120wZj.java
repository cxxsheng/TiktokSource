package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790120wZj extends AbstractC1790110wZi implements InterfaceC1790640waZ {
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
            obj = mapLIZ.get("exit_time");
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
        C1789860wZJ c1789860wZJ;
        C1790010wZY c1790010wZY;
        C1790010wZY c1790010wZY2;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LJI <= 0) {
            C1790600waV.LIZ.LJI("PzUnconsumCoolDown", "exitTime <= 0");
            return true;
        }
        if (this.LJII <= 0) {
            C1790600waV.LIZ.LJI("PzUnconsumCoolDown", "countLimit <= 0");
            return true;
        }
        C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
        String str = "";
        if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LJFF)) {
            int i = (int) this.LJII;
            String strId = component.id();
            String strDomain = component.domain();
            if (strDomain != null) {
                str = strDomain;
            }
            List listTake = CollectionsKt___CollectionsKt.take(LJIIIZ(0L, strId, Integer.valueOf(i), str), i);
            if (listTake.size() >= i) {
                Iterator it = listTake.iterator();
                long jMax = 0;
                while (true) {
                    if (it.hasNext()) {
                        C1789860wZJ c1789860wZJ2 = (C1789860wZJ) it.next();
                        jMax = Math.max(jMax, c1789860wZJ2.LIZ.LJFF);
                        if (c1789860wZJ2.LIZ.LJII > 0) {
                            break;
                        }
                    } else if (AbstractC1790110wZi.LJIIIIZZ() - jMax <= this.LJI) {
                        return false;
                    }
                }
            }
            return true;
        }
        String strId2 = component.id();
        String strDomain2 = component.domain();
        if (strDomain2 != null) {
            str = strDomain2;
        }
        List listLJIIIZ = LJIIIZ(0L, strId2, null, str);
        long jLJIIIIZZ = AbstractC1790110wZi.LJIIIIZZ();
        Long lValueOf = null;
        if (!listLJIIIZ.isEmpty() && (c1789860wZJ = (C1789860wZJ) CollectionsKt___CollectionsKt.last(listLJIIIZ)) != null && (c1790010wZY = c1789860wZJ.LIZ) != null && c1790010wZY.LJII > 0) {
            C1790600waV c1790600waV = C1790600waV.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last consume time:");
            if (c1789860wZJ != null && (c1790010wZY2 = c1789860wZJ.LIZ) != null) {
                lValueOf = Long.valueOf(c1790010wZY2.LJII);
            }
            sb.append(lValueOf);
            c1790600waV.LIZJ("PzUnconsumCoolDown", StringBuilderCache.release(sb));
            return true;
        }
        long j = 0;
        int i2 = 0;
        for (int size = listLJIIIZ.size() - 1; -1 < size && ((C1789860wZJ) listLJIIIZ.get(size)).LIZ.LJII <= 0; size--) {
            i2++;
            if (j <= 0) {
                j = ((C1789860wZJ) listLJIIIZ.get(size)).LIZ.LJFF;
                if (j > 0 && j <= jLJIIIIZZ - this.LJI) {
                    C1790600waV c1790600waV2 = C1790600waV.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("last failed time:");
                    sb2.append(j);
                    sb2.append("\ttimeStamp:");
                    sb2.append(jLJIIIIZZ);
                    sb2.append("\texitTime:");
                    sb2.append(this.LJI);
                    c1790600waV2.LIZJ("PzUnconsumCoolDown", StringBuilderCache.release(sb2));
                    return true;
                }
            }
        }
        if (j <= 0) {
            C1790600waV.LIZ.LIZJ("PzUnconsumCoolDown", "lastFailedTime <= 0");
            return true;
        }
        if (i2 % ((int) this.LJII) != 0) {
            return true;
        }
        C1790600waV.LIZ.LIZJ("PzUnconsumCoolDown", "failedCount % countLimit == 0");
        return false;
    }
}
