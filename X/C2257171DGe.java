package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257171DGe implements InterfaceC2257411DHc {
    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    @Override // X.InterfaceC2257411DHc
    public final ExecutorService get() {
        ExecutorService executor = this.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(executor, "executor");
        return executor;
    }
}
