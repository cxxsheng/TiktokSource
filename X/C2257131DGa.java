package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257131DGa implements InterfaceC2257411DHc {
    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    @Override // X.InterfaceC2257411DHc
    public final ExecutorService get() {
        ExecutorService executor = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(executor, "executor");
        return executor;
    }
}
