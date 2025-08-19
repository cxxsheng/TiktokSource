package X;

import com.bytedance.android.live.recharge.platform.service.PayService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17n5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21175617n5 implements InterfaceC21186117om {
    public final WeakReference<InterfaceC21179317ng> LIZ;

    public C21175617n5(C21174417mt handle) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = new WeakReference<>(handle);
        handle.Og(PayService.PayProgress.START);
    }

    @Override // X.InterfaceC21186117om
    public final void LIZ(PayService.PayProgress progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        InterfaceC21179317ng interfaceC21179317ng = this.LIZ.get();
        if (interfaceC21179317ng == null) {
            return;
        }
        interfaceC21179317ng.Og(progress);
    }

    @Override // X.InterfaceC21186117om
    public final void LIZIZ(C21170717mI result) {
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC21179317ng interfaceC21179317ng = this.LIZ.get();
        if (interfaceC21179317ng == null) {
            return;
        }
        int i = result.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 6) {
                    interfaceC21179317ng.Sg(result);
                    return;
                } else {
                    interfaceC21179317ng.Rg(result);
                    return;
                }
            }
            interfaceC21179317ng.Ng(result);
            return;
        }
        interfaceC21179317ng.Qg(result);
    }
}
