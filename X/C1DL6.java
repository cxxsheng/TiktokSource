package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DL6, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DL6 implements InterfaceC2257411DHc {
    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public final void LIZ() {
        this.LIZ.shutdownNow();
    }

    @Override // X.InterfaceC2257411DHc
    public final ExecutorService get() {
        ExecutorService executor = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(executor, "executor");
        return executor;
    }
}
