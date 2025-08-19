package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScopeExt;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486680ogJ {
    static {
        C1486650ogG.LIZIZ();
    }

    @JvmStatic
    public static final <T extends InterfaceC926170a6G> T LIZ(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(companion, serviceCls);
        if (t2 != null) {
            return t2;
        }
        C1486670ogI.LIZ(serviceCls);
        throw null;
    }

    @JvmStatic
    public static final <T extends InterfaceC1458120nwF> T LIZJ(InterfaceC1936107bQ interfaceC1936107bQ, Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        if (interfaceC1936107bQ != null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            RevenueInstanceScopeExt revenueInstanceScopeExtLIZIZ = interfaceC1936107bQ.LIZIZ();
            scopeManager.getClass();
            return (T) ScopeManager.LJFF(revenueInstanceScopeExtLIZIZ, serviceCls);
        }
        return null;
    }

    @JvmStatic
    public static final <T extends InterfaceC1458120nwF> T LIZIZ(InterfaceC1936107bQ instance, Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueInstanceScopeExt revenueInstanceScopeExtLIZIZ = instance.LIZIZ();
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(revenueInstanceScopeExtLIZIZ, serviceCls);
        if (t2 != null) {
            return t2;
        }
        C1486670ogI.LIZ(serviceCls);
        throw null;
    }
}
