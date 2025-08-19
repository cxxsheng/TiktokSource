package X;

import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21175717n6 implements InterfaceC21186017ol {
    public final InterfaceC21179317ng LIZ;

    public C21175717n6(C21174417mt handle) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = handle;
        handle.Og(IExchangeService.ExchangeProgress.START);
    }

    @Override // X.InterfaceC21186017ol
    public final void LIZ(C21170517mG result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.Og(IExchangeService.ExchangeProgress.SUCCESS);
        this.LIZ.Qg(result);
    }

    @Override // X.InterfaceC21186017ol
    public final void onFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ.Og(IExchangeService.ExchangeProgress.FAIL);
        this.LIZ.Sg(throwable);
    }
}
