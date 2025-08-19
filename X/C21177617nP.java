package X;

import Y.AObjectS1S0100100_43;
import Y.AObjectS27S1000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21177617nP {
    public static final Map<String, WeakReference<C21177617nP>> LJIIL = new LinkedHashMap();
    public final C21170117mC LIZ;
    public final InterfaceC21181217nz LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ;
    public final IImageModel LJFF;
    public final C02ZS LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;
    public final String LJIIJ;
    public final C21178617nZ LJIIJJI;

    public final long LIZJ() {
        Long lLIZIZ = this.LIZIZ.LIZIZ(C21188917pE.LIZ);
        if (lLIZIZ != null) {
            return lLIZIZ.longValue();
        }
        return 0L;
    }

    public final void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        C21223317um.LIZLLL("Incentive/IncomeExchangeContext", "context callback: cancel");
        C21177517nO.LIZ(this, "exchange_session_cancel", new AObjectS27S1000000_43(reason, 9));
        this.LIZ.LIZLLL.LIZJ();
        this.LJ.dispose();
        LJIIL.remove(this.LJII);
    }

    public final void LIZIZ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context callback: fail, throwable = ");
        sb.append(throwable);
        C21223317um.LIZLLL("Incentive/IncomeExchangeContext", StringBuilderCache.release(sb));
        C21177517nO.LIZ(this, "exchange_session_fail", new AObjectS332S0100000_43(throwable, 330));
        this.LIZ.LIZLLL.LIZ(throwable);
        this.LJ.dispose();
        LJIIL.remove(this.LJII);
    }

    public final void LIZLLL(long j) {
        String str;
        if (this.LIZLLL) {
            return;
        }
        boolean z = true;
        this.LIZLLL = true;
        if (j >= this.LIZ.LIZJ) {
            z = false;
        }
        if (z) {
            C21223317um.LIZLLL("Incentive/IncomeExchangeContext", "context callback: succeed but still insufficient");
            str = "exchange_session_partial_succeed";
        } else {
            C21223317um.LIZLLL("Incentive/IncomeExchangeContext", "context callback: succeed");
            str = "exchange_session_succeed";
        }
        C21177517nO.LIZ(this, str, new AObjectS1S0100100_43(j, this, 14));
        if (z) {
            this.LIZ.LIZLLL.LIZIZ();
        } else {
            this.LIZ.LIZLLL.LIZLLL(this.LJIIJJI);
        }
        this.LJ.dispose();
        LJIIL.remove(this.LJII);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009e  */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.17nZ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C21177617nP(X.C21170117mC r5, X.InterfaceC21181217nz r6, boolean r7) {
        /*
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "balanceRepository"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.<init>()
            r4.LIZ = r5
            r4.LIZIZ = r6
            r4.LIZJ = r7
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r4.LJ = r0
            com.bytedance.android.live.api.IImageModel r0 = r5.LJ
            r4.LJFF = r0
            X.02ZS r1 = new X.02ZS
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.LJFF
            if (r0 != 0) goto L28
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L28:
            r1.<init>(r0)
            r4.LJI = r1
            java.lang.String r3 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZLLL(r4)
            r4.LJII = r3
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "context created, diamondDifference = "
            r2.append(r0)
            long r0 = r5.LIZJ
            r2.append(r0)
            java.lang.String r0 = ", incomeBalance = "
            r2.append(r0)
            long r0 = r4.LIZJ()
            r2.append(r0)
            java.lang.String r0 = ", exchangeSessionId = "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "Incentive/IncomeExchangeContext"
            X.C21223317um.LIZLLL(r0, r1)
            java.util.Map<java.lang.String, java.lang.ref.WeakReference<X.17nP>> r1 = X.C21177617nP.LJIIL
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            r1.put(r3, r0)
            java.lang.Class<X.0ogW> r0 = X.InterfaceC1486810ogW.class
            X.06Cg r0 = X.C1486800ogV.LIZ(r0)
            X.0ogW r0 = (X.InterfaceC1486810ogW) r0
            java.lang.String r0 = r0.getCurrentUserId()
            r4.LJIIIIZZ = r0
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            r3 = 0
            if (r0 == 0) goto Laf
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = r0.getRoom()
            if (r2 == 0) goto Lb0
            long r0 = r2.getRoomId()
        L94:
            r4.LJIIIZ = r0
            if (r2 == 0) goto L9e
            java.lang.String r0 = r2.getAnchorId()
            if (r0 != 0) goto La0
        L9e:
            java.lang.String r0 = ""
        La0:
            r4.LJIIJ = r0
            java.lang.String r0 = "exchange_session_create"
            X.C21177517nO.LIZ(r4, r0, r3)
            X.17nZ r0 = new X.17nZ
            r0.<init>()
            r4.LJIIJJI = r0
            return
        Laf:
            r2 = r3
        Lb0:
            r0 = 0
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21177617nP.<init>(X.17mC, X.17nz, boolean):void");
    }
}
