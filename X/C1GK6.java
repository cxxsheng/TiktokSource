package X;

import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.soloktv.permission.BaseCheckException;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GK6, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GK6 implements InterfaceC270740AcX<LinkCheckResult>, C1GK7<LinkCheckResult> {
    public final InterfaceC270740AcX<LinkCheckResult> LIZ;
    public C1GK7<LinkCheckResult> LIZIZ;

    @Override // X.C1GK7
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZJ() {
        ScopeManager scopeManager = ScopeManager.LIZ;
        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
        scopeManager.getClass();
        C0C79 c0c79 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
        if (c0c79 != null && c0c79.isOpen()) {
            C0C79 c0c792 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
            if (c0c792 != null) {
                c0c792.init();
            }
        } else {
            ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).init();
        }
        C1GK7<LinkCheckResult> c1gk7 = this.LIZIZ;
        if (c1gk7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c1gk7 = null;
        }
        c1gk7.LIZJ();
    }

    public C1GK6(InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcX) {
        this.LIZ = interfaceC270740AcX;
    }

    @Override // X.C1GK7
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        C1GK7<LinkCheckResult> c1gk7 = this.LIZIZ;
        if (c1gk7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c1gk7 = null;
        }
        c1gk7.LIZ(exception);
    }

    @Override // X.InterfaceC270740AcX
    public final void LIZIZ(C1GK7<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZIZ = consumer;
        InterfaceC270740AcX<LinkCheckResult> interfaceC270740AcX = this.LIZ;
        if (interfaceC270740AcX != null) {
            interfaceC270740AcX.LIZIZ(this);
        } else {
            LIZJ();
        }
    }
}
