package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21177917nS implements C07VH, InterfaceC21178517nY {
    public final InterfaceC21181217nz a;
    public final InterfaceC21183217oJ b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21178517nY
    public final Observable<C21180917nw> observeExchangeInfo() {
        return this.b.observeExchangeInfo();
    }

    public C21177917nS(InterfaceC21181217nz balanceRepository) {
        InterfaceC21183217oJ c21181117ny;
        Intrinsics.checkNotNullParameter(balanceRepository, "balanceRepository");
        this.a = balanceRepository;
        if (C21178417nX.LIZIZ) {
            c21181117ny = new C21181017nx(balanceRepository);
        } else if (C21178417nX.LIZJ) {
            C21171317mO c21171317mO = C21171317mO.LIZ;
            c21181117ny = new C21179817nl(balanceRepository);
        } else {
            c21181117ny = new C21181117ny(balanceRepository);
        }
        this.b = c21181117ny;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    @Override // X.InterfaceC21178517nY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Single<X.C21180917nw> updateExchangeInfo(X.C21190517pU r5) {
        /*
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.17oJ r3 = r4.b
            java.lang.String r2 = r5.LIZ()
            int r1 = r2.hashCode()
            r0 = -1909625014(0xffffffff8e2d6f4a, float:-2.137748E-30)
            if (r1 == r0) goto L46
            r0 = -818431518(0xffffffffcf37b9e2, float:-3.08241254E9)
            if (r1 == r0) goto L3b
            r0 = 480940326(0x1caa9126, float:1.1287176E-21)
            if (r1 != r0) goto L51
            java.lang.String r0 = "after_exchange"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L51
            com.bytedance.android.live.incentive.balance.UpdateReason r1 = com.bytedance.android.live.incentive.balance.UpdateReason.AfterExchange
        L28:
            X.17pT r0 = new X.17pT
            r0.<init>(r1)
            io.reactivex.Observable r0 = r3.LJFF(r0)
            io.reactivex.Single r1 = r0.singleOrError()
            java.lang.String r0 = "singleOrError(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L3b:
            java.lang.String r0 = "enter_room"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L51
            com.bytedance.android.live.incentive.balance.UpdateReason r1 = com.bytedance.android.live.incentive.balance.UpdateReason.EnterRoom
            goto L28
        L46:
            java.lang.String r0 = "open_gift_panel"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L51
            com.bytedance.android.live.incentive.balance.UpdateReason r1 = com.bytedance.android.live.incentive.balance.UpdateReason.OpenGiftPanel
            goto L28
        L51:
            com.bytedance.android.live.incentive.balance.UpdateReason r1 = com.bytedance.android.live.incentive.balance.UpdateReason.Unknown
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21177917nS.updateExchangeInfo(X.17pU):io.reactivex.Single");
    }
}
