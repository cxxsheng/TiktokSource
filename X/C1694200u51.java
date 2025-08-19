package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0u51, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694200u51 extends AbstractC1694160u4x {
    public final Aweme LIZIZ;

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public final String description() {
        return "iap";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        return LIZLLL(this.LIZIZ);
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        boolean z;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && C1693080u3D.LJIIIZ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "success";
        }
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && aweme2.chargeInfo != null) {
            if (aweme2 != null && C1693090u3E.LJIIJ(aweme2)) {
                return "success";
            }
            return "lock";
        }
        return "";
    }

    public C1694200u51(Aweme aweme, InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = aweme;
    }
}
