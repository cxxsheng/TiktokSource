package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomainsManager;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790140wZl extends AbstractC1790110wZi implements InterfaceC1790640waZ {
    public long LJFF;
    public long LJI;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return true;
    }

    @Override // X.AbstractC1790110wZi, X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZJ(model);
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("limit_time");
        } else {
            obj = null;
        }
        this.LJFF = C1790200wZr.LIZIZ(obj);
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("exit_time");
        }
        this.LJI = C1790200wZr.LIZIZ(obj2);
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LJFF <= 0) {
            C1790600waV.LIZ.LJI("PzAvoidLastShowLimit", "verify, lastShowLimitTime <= 0");
            return true;
        }
        if (this.LJI <= 0) {
            C1790600waV.LIZ.LJI("PzAvoidLastShowLimit", "verify, exitTime <= 0");
            return true;
        }
        String componentId = component.id();
        String strDomain = component.domain();
        if (strDomain == null) {
            strDomain = "";
        }
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C1789860wZJ c1789860wZJ = (C1789860wZJ) CollectionsKt___CollectionsKt.firstOrNull(PzDomainsManager.LIZIZ(strDomain).LIZJ().LJ(1, 0L, componentId, this.LIZLLL));
        if (c1789860wZJ == null) {
            C1790600waV c1790600waV = C1790600waV.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify, ");
            sb.append(component.id());
            sb.append(" record null.");
            c1790600waV.LIZJ("PzAvoidLastShowLimit", StringBuilderCache.release(sb));
            return true;
        }
        C1790010wZY c1790010wZY = c1789860wZJ.LIZ;
        if (c1790010wZY.LJII > 0) {
            C1790600waV c1790600waV2 = C1790600waV.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("verify, ");
            sb2.append(component.id());
            sb2.append(" last record consumed.");
            c1790600waV2.LIZJ("PzAvoidLastShowLimit", StringBuilderCache.release(sb2));
            return true;
        }
        long j = c1790010wZY.LJFF;
        long j2 = c1790010wZY.LJI;
        if (j > 0 && j2 > 0) {
            long j3 = j2 - j;
            if (j3 < this.LJFF) {
                C1790600waV c1790600waV3 = C1790600waV.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("verify, ");
                sb3.append(component.id());
                sb3.append(" last record showing time within limit. showingTime ");
                sb3.append(j3);
                sb3.append(" lastShowLimitTime ");
                sb3.append(this.LJFF);
                c1790600waV3.LIZJ("PzAvoidLastShowLimit", StringBuilderCache.release(sb3));
                return true;
            }
            long jLJIIIIZZ = AbstractC1790110wZi.LJIIIIZZ() - j2;
            if (jLJIIIIZZ > this.LJI) {
                C1790600waV c1790600waV4 = C1790600waV.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("verify, ");
                sb4.append(component.id());
                sb4.append(" last record exit time over limit. gapTime ");
                sb4.append(jLJIIIIZZ);
                sb4.append(" exitLimitTime ");
                sb4.append(this.LJI);
                c1790600waV4.LIZJ("PzAvoidLastShowLimit", StringBuilderCache.release(sb4));
                return true;
            }
            C1790600waV c1790600waV5 = C1790600waV.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("verify, ");
            sb5.append(component.id());
            sb5.append(" last record exit time within limit. gapTime ");
            sb5.append(jLJIIIIZZ);
            sb5.append(" exitLimitTime ");
            sb5.append(this.LJI);
            c1790600waV5.LIZJ("PzAvoidLastShowLimit", StringBuilderCache.release(sb5));
            return false;
        }
        C1790600waV c1790600waV6 = C1790600waV.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("verify, ");
        sb6.append(component.id());
        sb6.append(" last record invalid. showTime ");
        sb6.append(j);
        sb6.append(" hideTime ");
        sb6.append(j2);
        c1790600waV6.LIZJ("PzAvoidLastShowLimit", StringBuilderCache.release(sb6));
        return true;
    }
}
