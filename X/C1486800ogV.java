package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486800ogV {
    @JvmStatic
    public static final <T extends InterfaceC1610706Cg> T LIZ(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C1486650ogG.LIZIZ();
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(companion, serviceCls);
        if (t2 != null) {
            return t2;
        }
        C1486660ogH.LIZ(serviceCls);
        throw null;
    }

    @JvmStatic
    public static final <T extends InterfaceC1147730frc> T LIZJ(InterfaceC1936107bQ instance, Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C1486650ogG.LIZIZ();
        return (T) LIZIZ((InterfaceC1605870rmY) instance, serviceCls);
    }

    @JvmStatic
    public static final <T extends InterfaceC1147730frc> T LIZLLL(InterfaceC1605870rmY interfaceC1605870rmY, Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C1486650ogG.LIZIZ();
        if (interfaceC1605870rmY != null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            RevenueInstanceScope scope = interfaceC1605870rmY.getScope();
            scopeManager.getClass();
            return (T) ScopeManager.LJFF(scope, serviceCls);
        }
        return null;
    }

    @JvmStatic
    public static final <T extends InterfaceC1147730frc> T LJ(InterfaceC1936107bQ interfaceC1936107bQ, Class<T> serviceCls) {
        InterfaceC1605870rmY interfaceC1605870rmY;
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C1486650ogG.LIZIZ();
        if (!(interfaceC1936107bQ instanceof InterfaceC1605870rmY) || (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQ) == null) {
            return null;
        }
        return (T) LIZLLL(interfaceC1605870rmY, serviceCls);
    }

    @JvmStatic
    public static final <T extends InterfaceC1147730frc> T LIZIZ(InterfaceC1605870rmY instance, Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C1486650ogG.LIZIZ();
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueInstanceScope scope = instance.getScope();
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(scope, serviceCls);
        if (t2 != null) {
            return t2;
        }
        C1486660ogH.LIZ(serviceCls);
        throw null;
    }
}
