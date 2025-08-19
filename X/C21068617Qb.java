package X;

import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.facade.EntranceMVIFacade;
import com.bytedance.android.live.profit.fansclub.widget.entrance.scope.EntranceScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.17Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21068617Qb {
    public static final EntranceDataSource LIZ() {
        InterfaceC1605870rmY interfaceC1605870rmY;
        RevenueInstanceScope scope;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
        if (!(interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) || (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) == null || (scope = interfaceC1605870rmY.getScope()) == null) {
            return null;
        }
        ScopeManager.LIZ.getClass();
        return (EntranceDataSource) ScopeManager.LJFF(scope, EntranceDataSource.class);
    }

    public static final EntranceMVIFacade LIZIZ() {
        InterfaceC1605870rmY interfaceC1605870rmY;
        RevenueInstanceScope scope;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
        if (!(interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) || (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) == null || (scope = interfaceC1605870rmY.getScope()) == null) {
            return null;
        }
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(scope, EntranceScope.class);
        if (interfaceC1530005s7LIZJ == null) {
            return null;
        }
        return (EntranceMVIFacade) ScopeManager.LJFF(interfaceC1530005s7LIZJ, EntranceMVIFacade.class);
    }
}
