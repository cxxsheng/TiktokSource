package com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager;

import X.C0ZP0;
import X.C1503405np;
import X.C17CL;
import X.C17CM;
import X.C17CN;
import X.C17CP;
import X.C17ET;
import X.C17EU;
import X.C17EV;
import X.C17EW;
import X.C17EX;
import X.C21031317Bs;
import X.C21031617Bv;
import X.C21039517Ew;
import X.C21223317um;
import X.C903170ZOm;
import X.C903240ZOt;
import X.C903360ZPf;
import X.InterfaceC1650830sx4;
import X.InterfaceC20896516jA;
import X.InterfaceC903180ZOn;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class StreamLayoutManager implements InterfaceC903180ZOn {
    public final Function1<C903170ZOm, Unit> LIZ;
    public C17EV LIZIZ;
    public C21039517Ew LIZJ;
    public C17EW LIZLLL;
    public final CompositeDisposable LJ;
    public C21031617Bv LJFF;
    public C17CN LJI;
    public RevenueDataScope LJII;
    public LivePlayScope LJIIIIZZ;
    public boolean LJIIIZ;
    public C17EX LJIIJ;
    public final C17ET LJIIJJI;

    @Override // X.InterfaceC903180ZOn
    public final void Oi() {
        C17EV c17ev = this.LIZIZ;
        if (c17ev != null) {
            c17ev.Oi();
        }
        C21039517Ew c21039517Ew = this.LIZJ;
        if (c21039517Ew != null) {
            c21039517Ew.Oi();
        }
        this.LJ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StreamLayoutManager(Function1<? super C903170ZOm, Unit> requestLayout) {
        Intrinsics.checkNotNullParameter(requestLayout, "requestLayout");
        this.LIZ = requestLayout;
        this.LJ = new CompositeDisposable();
        this.LJIIJJI = new C17ET(this);
    }

    public final C17EV LIZJ(C0ZP0 c0zp0) {
        C17EV c17ev;
        if (c0zp0.LJI) {
            C21039517Ew c21039517Ew = this.LIZJ;
            if (c21039517Ew == null) {
                C21039517Ew c21039517Ew2 = new C21039517Ew();
                this.LIZJ = c21039517Ew2;
                return c21039517Ew2;
            }
            return c21039517Ew;
        }
        C17EV c17ev2 = this.LIZIZ;
        if (c17ev2 != null) {
            return c17ev2;
        }
        LivePlayScope livePlayScope = this.LJIIIIZZ;
        if (livePlayScope != null) {
            ScopeManager.LIZ.getClass();
            c17ev = (C17EV) ScopeManager.LJFF(livePlayScope, C17EV.class);
        } else {
            c17ev = null;
        }
        this.LIZIZ = c17ev;
        return c17ev;
    }

    @Override // X.InterfaceC903180ZOn
    public final void LJJIII(LivePlayScope livePlayScope) {
        RevenueDataScope revenueDataScopeD4;
        this.LJIIIIZZ = livePlayScope;
        if (livePlayScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1650830sx4 interfaceC1650830sx4 = (InterfaceC1650830sx4) ScopeManager.LJFF(livePlayScope, InterfaceC1650830sx4.class);
            if (interfaceC1650830sx4 != null && (revenueDataScopeD4 = interfaceC1650830sx4.d4()) != null) {
                this.LJII = revenueDataScopeD4;
                ScopeManager.LIZ.getClass();
                this.LJIIJ = new C17EX((InterfaceC20896516jA) ScopeManager.LJFF(revenueDataScopeD4, InterfaceC20896516jA.class));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C0ZP0 r14) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager.StreamLayoutManager.LIZLLL(X.0ZP0):void");
    }

    @Override // X.InterfaceC903180ZOn
    public final boolean LIZ(String sei, C0ZP0 layoutContextExternal) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(layoutContextExternal, "layoutContextExternal");
        C17EV c17evLIZJ = LIZJ(layoutContextExternal);
        if (c17evLIZJ == null) {
            return false;
        }
        c17evLIZJ.JS(this.LJIIJJI);
        this.LIZLLL = layoutContextExternal.LJIILIIL;
        LIZLLL(layoutContextExternal);
        boolean zW2 = c17evLIZJ.W2(sei);
        if (!this.LJIIIZ && zW2) {
            this.LJIIIZ = true;
            RxUtilKt.LIZIZ(c17evLIZJ.Ta1().subscribe(new AConsumerS130S0100000_43((Function1) new StreamLayoutManager$shouldDeal$1(this), 305)), this.LJ);
        }
        C17ET c17et = this.LJIIJJI;
        if (!zW2 && c17et.isEnabled() && !c17et.W2(sei)) {
            c17et.LIZ();
        }
        return zW2;
    }

    @Override // X.InterfaceC903180ZOn
    public final C903170ZOm LIZIZ(String sei, C0ZP0 layoutContextExternal) {
        boolean zLIZJ;
        String strLIZIZ;
        C21031617Bv c21031617Bv;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(layoutContextExternal, "layoutContextExternal");
        if (layoutContextExternal.LJI) {
            boolean z = layoutContextExternal.LJ;
            Context context = layoutContextExternal.LJIIL;
            zLIZJ = false;
            if (context != null && C17CL.LIZ() != DeviceType.NORMAL_MOBILE) {
                zLIZJ = C17CM.LIZJ(z, C17CM.LIZIZ(context), false);
            }
        } else {
            zLIZJ = C17CM.LIZJ(layoutContextExternal.LJ, C17CM.LIZIZ(layoutContextExternal.LJIIL), true ^ layoutContextExternal.LJI);
        }
        this.LJI = new C17CN(zLIZJ, C1503405np.LIZ(layoutContextExternal.LJIIL));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outer ");
        C17CN c17cn = this.LJI;
        if (c17cn != null) {
            strLIZIZ = C17CP.LIZIZ(c17cn);
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append("  context: ");
        sb.append(layoutContextExternal.LJIIL);
        sb.append("   ");
        sb.append(layoutContextExternal.LJI);
        C21223317um.LIZJ(4, "xuzr", StringBuilderCache.release(sb), null);
        if (layoutContextExternal.LJI) {
            C903240ZOt c903240ZOt = layoutContextExternal.LIZ;
            if (c903240ZOt != null) {
                c21031617Bv = new C21031617Bv(new C903360ZPf(c903240ZOt.LIZ, Integer.valueOf(c903240ZOt.LIZIZ)), new C21031317Bs(c903240ZOt.LIZJ, c903240ZOt.LIZLLL));
            } else {
                c21031617Bv = null;
            }
            this.LJFF = c21031617Bv;
        }
        LIZLLL(layoutContextExternal);
        C17EV c17evLIZJ = LIZJ(layoutContextExternal);
        if (c17evLIZJ == null) {
            return null;
        }
        c17evLIZJ.LJIILJJIL(this.LJI);
        c17evLIZJ.LJIIIZ(this.LJFF);
        c17evLIZJ.JS(this.LJIIJJI);
        C17EU c17euDb = c17evLIZJ.db(sei);
        if (c17euDb == null) {
            return null;
        }
        return new C903170ZOm(c17euDb.LIZ, c17euDb.LIZIZ, c17euDb.LIZJ, c17euDb.LIZLLL);
    }
}
