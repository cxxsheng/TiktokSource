package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.xiaomi.push.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2236601CZb implements C1CZP {
    public C1695330u6q LIZ;
    public C909680Zff LIZIZ;
    public InterfaceC2236631CZe LIZJ;

    @Override // X.C1CZL
    public final void LIZ() {
    }

    @Override // X.C1CZL
    public final void LJFF() {
    }

    @Override // X.C1CZL
    public final void LJII() {
    }

    @Override // X.C1CZP
    public void LJIIJJI(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C1CZL
    public final void LJIIL(float f, long j) {
    }

    @Override // X.C1CZL
    public void onHide() {
    }

    @Override // X.C1CZL
    public final void onShow() {
    }

    @Override // X.C1CZL
    public void release() {
        ALog.i(LJIJJLI(), BuildConfig.BUILD_TYPE);
    }

    private final String LJIJJLI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentAuthenticationAbility[");
        sb.append(hashCode());
        sb.append("][");
        C1695330u6q c1695330u6q = this.LIZ;
        Integer num = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("][");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            num = c1695330u6q2.LIZLLL;
        }
        sb.append(num);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1CZP
    public final boolean LJIJJ() {
        Long l;
        C1695420u6z c1695420u6z;
        Long l2;
        C1695420u6z c1695420u6z2;
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasAdChargeFullRight: unlock type=");
        C1695330u6q c1695330u6q = this.LIZ;
        C1695420u6z c1695420u6z3 = null;
        if (c1695330u6q != null && (c1695420u6z2 = c1695330u6q.LJI) != null) {
            l = c1695420u6z2.LJIILL;
        } else {
            l = null;
        }
        sb.append(l);
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            c1695420u6z3 = c1695330u6q2.LJI;
        }
        if (c1695420u6z3 == null || (c1695330u6q2 != null && (c1695420u6z = c1695330u6q2.LJI) != null && (l2 = c1695420u6z.LJIILL) != null && l2.longValue() == 1)) {
            return true;
        }
        return false;
    }

    @Override // X.C1CZL
    public final void LJIIJ(C1CZZ paymentDataProvider) {
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        ALog.i(LJIJJLI(), "onInit");
        this.LIZ = paymentDataProvider.LIZ;
        paymentDataProvider.LIZIZ.get();
        this.LIZJ = paymentDataProvider.LJ;
        this.LIZIZ = paymentDataProvider.LIZJ;
    }
}
