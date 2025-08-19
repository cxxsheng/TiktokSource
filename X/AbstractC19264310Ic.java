package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.10Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19264310Ic extends AbstractC1040350d4Q<C19264210Ib> {
    public final boolean LJI = true;

    @Override // X.AbstractC1040350d4Q
    public final boolean LJIIJ() {
        return this.LJI;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        Aweme aweme;
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
        if (c19264210Ib == null) {
            c19264210Ib = new C19264210Ib();
        }
        c19264210Ib.LIZ = aweme;
        return c19264210Ib;
    }
}
