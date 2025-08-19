package X;

import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GK1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GK1 implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final C1GK3 LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onResult(final LinkCheckResult linkCheckResult) {
        LivePluginSPIManager.LJFF.getClass();
        if (!LivePluginSPIManager.LIZIZ()) {
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
            if (interfaceC315710CJa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                interfaceC315710CJa = null;
            }
            interfaceC315710CJa.onResult(linkCheckResult);
            return;
        }
        C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
        c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.1GK4
            @Override // X.InterfaceC2320531Flg
            public final void onSuccess(String track) {
                Intrinsics.checkNotNullParameter(track, "track");
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.LIZ.LIZJ;
                if (interfaceC315710CJa2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa2 = null;
                }
                interfaceC315710CJa2.onResult(linkCheckResult);
            }
        });
        c2320511Fle.LIZLLL(new InterfaceC2320491Flc() { // from class: X.1GK2
            @Override // X.InterfaceC2320491Flc
            public final void onFail(String track) {
                Intrinsics.checkNotNullParameter(track, "track");
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.LIZ.LIZJ;
                if (interfaceC315710CJa2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa2 = null;
                }
                C1GK3 c1gk3 = this.LIZ.LIZ;
                interfaceC315710CJa2.LIZ(new BaseCheckException(c1gk3.LIZIZ, c1gk3.LIZ, BaseCheckException.CheckType.BroadcastPlugin, "check broadcast plugin installed fail."));
            }
        });
        c2320511Fle.LIZ();
        c2320511Fle.LIZIZ();
        c2320511Fle.requireByUser("broadcast_plugin_check");
    }

    public C1GK1(C1GK3 createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
