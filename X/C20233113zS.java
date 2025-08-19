package X;

import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13zS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20233113zS implements IDetailFeedListener {
    public final /* synthetic */ C20233013zR a;

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void O1(DetailDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void onExit() {
        IDetailFeedListener.DefaultImpls.onExit(this);
    }

    public C20233113zS(C20233013zR c20233013zR) {
        this.a = c20233013zR;
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void LJLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid != null) {
            C20233013zR c20233013zR = this.a;
            InterfaceC20233513zW interfaceC20233513zW = c20233013zR.LJIIL;
            if (interfaceC20233513zW != null) {
                interfaceC20233513zW.LIZIZ(aid);
            }
            c20233013zR.LJIILIIL = aid;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void LJIIJ(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        C20233013zR c20233013zR = this.a;
        c20233013zR.LIZIZ = null;
        if (c20233013zR.LJIIZILJ) {
            InterfaceC20233513zW interfaceC20233513zW = c20233013zR.LJIIL;
            if (interfaceC20233513zW != null) {
                interfaceC20233513zW.LIZJ(c20233013zR.LJIJ, aid2);
            }
        } else {
            InterfaceC20233513zW interfaceC20233513zW2 = c20233013zR.LJIIL;
            if (interfaceC20233513zW2 != null) {
                interfaceC20233513zW2.LIZJ(c20233013zR.LJIIJ(aid2), aid2);
            }
        }
        InterfaceC20233313zU interfaceC20233313zU = this.a.LIZLLL;
        if (interfaceC20233313zU != null) {
            aid = interfaceC20233313zU.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            C20232213zJ c20232213zJ = this.a.LIZ;
            if (c20232213zJ != null) {
                C1690670tzK c1690670tzK = c20232213zJ.LIZLLL;
                if (c1690670tzK != null) {
                    c20232213zJ.LIZ.offerLast(c1690670tzK);
                }
                c20232213zJ.LIZIZ = null;
                c20232213zJ.LIZJ = null;
                c20232213zJ.LIZLLL = null;
            }
        } else {
            C20233013zR c20233013zR2 = this.a;
            C20232213zJ c20232213zJ2 = c20233013zR2.LIZ;
            if (c20232213zJ2 != null) {
                String str = c20233013zR2.LJIILLIIL;
                c20232213zJ2.LIZIZ = aid2;
                c20232213zJ2.LIZJ = str;
            }
            InterfaceC20233313zU interfaceC20233313zU2 = c20233013zR2.LIZLLL;
            if (interfaceC20233313zU2 != null) {
                interfaceC20233313zU2.LIZIZ();
            }
        }
        C20233013zR c20233013zR3 = this.a;
        c20233013zR3.LIZLLL = null;
        c20233013zR3.LJIILIIL = null;
    }
}
