package X;

import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJW, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJW implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final InterfaceC315720CJb<LinkCheckResult> LIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZIZ;

    public C0CJW(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        this.LIZ = interfaceC315720CJb;
    }

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZIZ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZIZ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onResult(LinkCheckResult linkCheckResult) {
        LivePluginSPIManager.LJFF.getClass();
        C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
        c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.0C7E
            @Override // X.InterfaceC2320531Flg
            public final void onSuccess(String track) {
                Intrinsics.checkNotNullParameter(track, "track");
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                scopeManager.getClass();
                C0C79 c0c79 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
                if (c0c79 != null && c0c79.isOpen()) {
                    C0C79 c0c792 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
                    if (c0c792 != null) {
                        c0c792.init();
                        return;
                    }
                    return;
                }
                ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).init();
            }
        });
        c2320511Fle.LIZ();
        c2320511Fle.LIZIZ();
        c2320511Fle.LIZJ();
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZIZ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.onResult(linkCheckResult);
    }
}
