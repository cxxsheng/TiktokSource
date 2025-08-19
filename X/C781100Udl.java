package X;

import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.ss.android.ugc.aweme.popview.pizza.PopViewForceUsePizzaList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781100Udl {
    public static final boolean LIZ(IPizzaPopViewRegistry iPizzaPopViewRegistry) {
        Intrinsics.checkNotNullParameter(iPizzaPopViewRegistry, "<this>");
        if (!(iPizzaPopViewRegistry instanceof InterfaceC781110Udm) || !((InterfaceC781110Udm) iPizzaPopViewRegistry).LIZ()) {
            return false;
        }
        List<String> list = PopViewForceUsePizzaList.LIZ;
        String pizzaId = iPizzaPopViewRegistry.getComponentId();
        Intrinsics.checkNotNullParameter(pizzaId, "pizzaId");
        Lazy lazy = PopViewForceUsePizzaList.LIZIZ;
        if (!((List) lazy.getValue()).isEmpty() && ((List) lazy.getValue()).contains(pizzaId)) {
            return false;
        }
        return true;
    }
}
