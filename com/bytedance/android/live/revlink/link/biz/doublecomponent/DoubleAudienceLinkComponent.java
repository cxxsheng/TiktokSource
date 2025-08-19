package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20975316vs;
import X.C17AR;
import X.C20523015Cf;
import X.C20864816e3;
import X.C20900316jm;
import X.C20907916l0;
import X.C20976616w5;
import X.C20976916w8;
import X.C21223317um;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleAudienceLinkComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final AnchorUILayoutManager b;
    public final String c;
    public final CompositeDisposable d;
    public boolean e;
    public boolean f;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.d.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().zN0(), new DoubleAudienceLinkComponent$attach$1(this)), this.d);
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().IF0(), new DoubleAudienceLinkComponent$attach$2(this)), this.d);
    }

    public final void LIZ() {
        AbstractC20975316vs c20976616w5;
        if (!this.e && !this.f) {
            if (!C20864816e3.LIZ()) {
                c20976616w5 = C20976916w8.LJ;
            } else {
                c20976616w5 = this.a.getUiLayout().getValue();
                if (c20976616w5 instanceof C20976616w5) {
                    c20976616w5 = C20976916w8.LJ;
                } else if (c20976616w5 == null) {
                    c20976616w5 = C20907916l0.LIZ(this.a);
                }
            }
        } else {
            boolean z = this.e;
            boolean z2 = this.f;
            String strY5 = this.a.Y5();
            String strLJIJ = C20900316jm.LJIJ(this);
            if (strLJIJ == null) {
                strLJIJ = "";
            }
            c20976616w5 = new C20976616w5(z, z2, strY5, strLJIJ);
        }
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLayout selfHasAudience: ");
        sb.append(this.e);
        sb.append(", guestHasAudience: ");
        sb.append(this.f);
        sb.append(", uiLayout: ");
        sb.append(c20976616w5);
        C21223317um.LIZ(strLIZ, StringBuilderCache.release(sb));
        this.b.LIZLLL(c20976616w5, "DoubleAudienceLinkComponent requestLayout");
    }

    public DoubleAudienceLinkComponent(InterfaceC20900716jq context, AnchorUILayoutManager uiLayoutManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        this.a = context;
        this.b = uiLayoutManager;
        this.c = "DoubleAudienceLinkComponent";
        this.d = new CompositeDisposable();
    }
}
