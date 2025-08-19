package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991630bnq implements InterfaceC985200bdT {
    public final /* synthetic */ C991710bny LIZ;

    @Override // X.InterfaceC985200bdT
    public final void LIZJ() {
        C991710bny c991710bny = this.LIZ;
        if (c991710bny.LJIIJJI) {
            c991710bny.LJIIJJI = true;
            return;
        }
        Iterator<InterfaceC991700bnx> it = c991710bny.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    public C991630bnq(C991710bny c991710bny) {
        this.LIZ = c991710bny;
    }

    @Override // X.InterfaceC985200bdT
    public final void LIZLLL(int i) {
        Iterator<InterfaceC991700bnx> it = this.LIZ.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(i);
        }
    }

    @Override // X.InterfaceC985200bdT
    public final void LIZIZ(int i, int i2) {
        C991710bny c991710bny = this.LIZ;
        c991710bny.LJIIJJI = false;
        c991710bny.LIZ.requestLayout();
        C991710bny c991710bny2 = this.LIZ;
        c991710bny2.LJIIIIZZ = true;
        Iterator it = ((ArrayList) c991710bny2.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC991700bnx) it.next()).LIZ(c991710bny2.LIZ, i2);
        }
        C991710bny c991710bny3 = this.LIZ;
        c991710bny3.LJII++;
        if (!C423901e6.LIZ(c991710bny3.LIZIZ.f2771m)) {
            C991710bny c991710bny4 = this.LIZ;
            if (c991710bny4.LJI == 0 && c991710bny4.LJII % c991710bny4.LJIIIZ == 0) {
                TimonTransmit.android_view_View_post(c991710bny4.LIZ, new RunnableC991670bnu(c991710bny4));
            }
        }
        RecyclerView.Adapter adapter = this.LIZ.LIZ.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter");
        ((GuessLikeAdapter) adapter).LLLLJI();
    }
}
