package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790980wb7 implements InterfaceC1790640waZ {
    public long LIZ;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        long jLongValue;
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Object, Object> mapLIZ = model.LIZ();
        if (mapLIZ != null && (obj = mapLIZ.get("time_limit")) != null && (obj instanceof Number)) {
            jLongValue = ((Number) obj).longValue();
        } else {
            jLongValue = 0;
        }
        this.LIZ = jLongValue;
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LIZ <= 0) {
            return true;
        }
        List<String> listLJII = component.LJII();
        if (listLJII == null || listLJII.isEmpty()) {
            return false;
        }
        String str = listLJII.get(0);
        InterfaceC1656190t5i homepageStayTimeAbility = EzHomePage.getHomepageStayTimeAbility();
        if (homepageStayTimeAbility == null || (lValueOf = Long.valueOf(homepageStayTimeAbility.h61(str))) == null || lValueOf.longValue() / 1000 >= this.LIZ) {
            return true;
        }
        return false;
    }
}
