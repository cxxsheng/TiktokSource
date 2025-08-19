package X;

import android.content.Context;
import com.ss.android.ugc.aweme.payment.IPaymentInnerService;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CZZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CZZ {
    public final C1695330u6q LIZ;
    public final WeakReference<Context> LIZIZ;
    public final C909680Zff LIZJ;
    public final IPaymentInnerService LIZLLL;
    public final InterfaceC2236631CZe LJ;
    public final Map<String, String> LJFF;

    public C1CZZ(C1695330u6q paymentData, WeakReference<Context> contextWeakReference, C909680Zff c909680Zff, IPaymentInnerService iPaymentInnerService, InterfaceC2236631CZe interfaceC2236631CZe, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(contextWeakReference, "contextWeakReference");
        this.LIZ = paymentData;
        this.LIZIZ = contextWeakReference;
        this.LIZJ = c909680Zff;
        this.LIZLLL = iPaymentInnerService;
        this.LJ = interfaceC2236631CZe;
        this.LJFF = map;
    }
}
