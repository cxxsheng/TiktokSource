package X;

import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router.VoucherApi;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router.VoucherLiveResponse;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L0Y<V> implements Callable {
    public static final C0L0Y<V> a = new C0L0Y<>();

    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException, InterruptedException {
        VoucherLiveResponse voucherLiveResponse = ((VoucherApi.RealApi) VoucherApi.LIZ.getValue()).applyEcologyCoupon().get();
        Intrinsics.checkNotNullExpressionValue(voucherLiveResponse, "get(...)");
        return voucherLiveResponse;
    }
}
