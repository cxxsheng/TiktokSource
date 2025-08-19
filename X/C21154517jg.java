package X;

import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.17jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21154517jg implements C07VH, InterfaceC21154817jj {
    public RechargeScope a;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        RechargeScope.__ScopeImpl __scopeimpl = new RechargeScope.__ScopeImpl(RevenueGlobalScope.Companion);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.a = __scopeimpl;
    }

    @Override // X.InterfaceC21154717ji
    public final <T extends AnonymousClass0782> T LIZLLL(KClass<T> serviceType) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        ScopeManager scopeManager = ScopeManager.LIZ;
        RechargeScope rechargeScope = this.a;
        if (rechargeScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_rechargeScope");
            rechargeScope = null;
        }
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) serviceType);
        scopeManager.getClass();
        return (T) ScopeManager.LJFF(rechargeScope, javaClass);
    }

    @Override // X.InterfaceC21154717ji
    public final <T extends AnonymousClass0782> T LJIIIZ(KClass<T> serviceType) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        ScopeManager scopeManager = ScopeManager.LIZ;
        RechargeScope rechargeScope = this.a;
        if (rechargeScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_rechargeScope");
            rechargeScope = null;
        }
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) serviceType);
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(rechargeScope, javaClass);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Required service ");
        sb.append(serviceType);
        sb.append(" not found");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
