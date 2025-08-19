package X;

import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;

/* renamed from: X.0YBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874190YBa extends C874210YBc {
    public final C874220YBd k;
    public boolean l;

    @Override // X.C874210YBc, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        return "SearchVideoCoverCellAutoPlayHelper";
    }

    public final void LJJIIZ() {
        this.c = true;
        this.l = false;
    }

    @Override // X.C874210YBc, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJII() {
        super.LJJII();
        ScrollStateObserver.a aVar = this.h;
        if (aVar != null) {
            ((C882640Yd9) aVar).LJIIJJI = LJIIJJI();
        }
    }

    public C874190YBa(InterfaceC874230YBe interfaceC874230YBe) {
        super(interfaceC874230YBe);
        this.k = new C874220YBd(this, interfaceC874230YBe);
    }

    @Override // X.C874210YBc, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        super.LJIJJLI(i);
        ScrollStateObserver.a aVar = this.h;
        if (aVar != null) {
            ((C882640Yd9) aVar).LJIIJJI = LJIIJJI();
        }
    }
}
