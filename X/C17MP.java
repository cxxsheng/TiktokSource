package X;

import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScopeExt;
import com.bytedance.android.scope.ScopeManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.17MP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17MP implements InterfaceC1605870rmY, InterfaceC1936107bQ, InterfaceC1935207bH {
    public final InterfaceC1935207bH LIZ;
    public final RevenueInstanceScopeExt LIZIZ;
    public final RevenueInstanceScope LIZJ;
    public final Map<Class<?>, InterfaceC1530005s7> LIZLLL;

    @Override // X.InterfaceC1936107bQ
    public final RevenueInstanceScopeExt LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1605870rmY
    public final RevenueInstanceScope getScope() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1936107bQ, X.InterfaceC1935207bH
    public final InterfaceC1936207bR LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1935207bH
    public final LiveRoomScope LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1936107bQ, X.InterfaceC1935207bH
    public final void start() {
        C21234017wV.LIZ(this.LIZIZ);
        C21234017wV.LIZ(this.LIZJ);
    }

    @Override // X.InterfaceC1935207bH
    public final void stop() {
        C21234017wV.LIZJ(this.LIZJ);
        C21234017wV.LIZJ(this.LIZIZ);
        ((HashMap) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC1936107bQ
    public final <T extends InterfaceC1458510nws> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        InterfaceC1530005s7 interfaceC1530005s7 = (InterfaceC1530005s7) ((HashMap) this.LIZLLL).get(serviceCls);
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            return (T) ScopeManager.LJFF(interfaceC1530005s7, serviceCls);
        }
        return null;
    }

    public C17MP(InterfaceC1935207bH roomInstance) {
        Intrinsics.checkNotNullParameter(roomInstance, "roomInstance");
        this.LIZ = roomInstance;
        RevenueInstanceScopeExt.__ScopeImpl __scopeimpl = new RevenueInstanceScopeExt.__ScopeImpl(LIZLLL());
        __scopeimpl.setRevenueInstanceExt(this);
        __scopeimpl.__buildScope();
        this.LIZIZ = __scopeimpl;
        RevenueInstanceScope.__ScopeImpl __scopeimpl2 = new RevenueInstanceScope.__ScopeImpl(__scopeimpl);
        __scopeimpl2.setRevenueInstance(this);
        __scopeimpl2.__buildScope();
        this.LIZJ = __scopeimpl2;
        this.LIZLLL = new HashMap();
    }

    @Override // X.InterfaceC1605870rmY
    public final void LJ(KClass serviceCls, RevenueInstanceScope scope) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(scope, "scope");
        LIZJ(scope, JvmClassMappingKt.getJavaClass(serviceCls));
    }

    @Override // X.InterfaceC1605870rmY
    public final void LIZJ(InterfaceC1530005s7 scope, Class serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(scope, "scope");
        ScopeManager.LIZ.getClass();
        if (ScopeManager.LJFF(scope, serviceCls) != null) {
            ((HashMap) this.LIZLLL).put(serviceCls, scope);
            return;
        }
        throw new IllegalArgumentException("Service is not accessible");
    }
}
