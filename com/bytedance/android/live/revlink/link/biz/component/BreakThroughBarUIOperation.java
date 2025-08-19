package com.bytedance.android.live.revlink.link.biz.component;

import X.C1641050shI;
import X.C170D;
import X.C17AR;
import X.C17MI;
import X.C20523015Cf;
import X.C20900316jm;
import X.C20924616nh;
import X.C20977616wF;
import X.C21223317um;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20966516uS;
import X.InterfaceC20968816up;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class BreakThroughBarUIOperation implements InterfaceC20523115Cg, InterfaceC20966516uS {
    public final InterfaceC20901616jz a;
    public final String b;
    public C17MI c;
    public final String d;
    public boolean e;
    public final CompositeDisposable f;

    @Override // X.InterfaceC20966516uS
    public final void LIZ(String lynxUrl) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
    }

    @Override // X.InterfaceC20966516uS
    public final void LJ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20966516uS
    public final void LIZJ() {
        this.a.n0().LIZLLL(this.c, this.d);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.e = false;
        LJIIIIZZ();
        this.f.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        this.e = true;
        DisposableKt.bind(C17AR.LJII(this.a.W1(), new BreakThroughBarUIOperation$attach$1(this)), this.f);
    }

    @Override // X.InterfaceC20966516uS
    public final void LJI() {
        if (!this.e) {
            C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "BreakThroughUIOperationImpl notifyLynxLoadSuccess return for not in life", null);
        } else {
            LJII();
            C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "BreakThroughUIOperationImpl notifyLynxLoadSuccess", null);
        }
    }

    public final void LJIIIIZZ() {
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl call remove all lynxTag: ");
        sb.append(this.d);
        sb.append(", hybridCard: ");
        sb.append(this.c);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        this.a.n0().LIZLLL(this.c, this.d);
        this.c = null;
    }

    public final void LJII() {
        C20977616wF value;
        C17MI c17mi;
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl refreshLayout with layoutStatus: ");
        sb.append(this.a.W1().getValue());
        sb.append(", hybridCard: ");
        sb.append(this.c);
        sb.append(", inLife: ");
        sb.append(this.e);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        if (!this.e || (value = this.a.W1().getValue()) == null || (c17mi = this.c) == null) {
            return;
        }
        InterfaceC20968816up interfaceC20968816upN0 = this.a.n0();
        int iWidth = (int) value.LIZIZ.width();
        int iLIZIZ = C1641050shI.LIZIZ(48);
        RectF rectF = value.LIZIZ;
        interfaceC20968816upN0.LIZIZ(new C170D(iWidth, iLIZIZ, (int) rectF.left, ((int) rectF.top) - C1641050shI.LIZIZ(16), 0), c17mi, this.d);
    }

    @Override // X.InterfaceC20966516uS
    public final void LIZLLL(boolean z) {
        this.a.n0().LIZ(this.c, !z);
    }

    public BreakThroughBarUIOperation(InterfaceC20901616jz context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "MultiBreakThroughBarUIOperation";
        this.d = "multi_breakthrough";
        this.f = new CompositeDisposable();
    }

    @Override // X.InterfaceC20966516uS
    public final void LJFF(String lynxUrl, String source) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.e) {
            return;
        }
        C20900316jm.LJJJZ(this).LIZIZ(C20523015Cf.LIZ(this));
        C20924616nh c20924616nhLJJIIJZLJL = C20900316jm.LJJIIJZLJL(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context is null source");
        sb.append(source);
        C20924616nh.LJIILJJIL(c20924616nhLJJIIJZLJL, "link_break_through_top_bar_load_failed", lynxUrl, StringBuilderCache.release(sb), 7, 0, 16);
    }
}
