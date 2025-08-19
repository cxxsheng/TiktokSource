package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983240baJ extends AbstractC982700bZR {
    public boolean j;
    public C983270baM k;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        RecyclerView recyclerView;
        C983270baM c983270baM = new C983270baM(new InterfaceC983260baL() { // from class: X.0bYU
            @Override // X.InterfaceC983260baL
            public final void LIZ() {
                InterfaceC982050bYO interfaceC982050bYOLJI;
                C982080bYR c982080bYRLIZ;
                C983240baJ c983240baJ = this.a;
                c983240baJ.j = true;
                InterfaceC981650bXk interfaceC981650bXkLIZ = c983240baJ.f.LIZ();
                if (interfaceC981650bXkLIZ != null && (interfaceC982050bYOLJI = interfaceC981650bXkLIZ.LJI()) != null && (c982080bYRLIZ = interfaceC982050bYOLJI.LIZ()) != null) {
                    c982080bYRLIZ.LIZ();
                }
            }
        });
        this.k = c983270baM;
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null) {
            recyclerView = c2Feed.getRecyclerView();
        } else {
            recyclerView = null;
        }
        c983270baM.LIZ(recyclerView);
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        C983270baM c983270baM = this.k;
        if (c983270baM != null) {
            RecyclerView recyclerView = c983270baM.c;
            if (recyclerView != null) {
                recyclerView.removeOnItemTouchListener(c983270baM);
            }
            RecyclerView recyclerView2 = c983270baM.c;
            if (recyclerView2 != null) {
                recyclerView2.removeOnScrollListener(c983270baM.e);
            }
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onResume() {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        C983450bae c983450bae = this.a.LIZIZ;
        if (c983450bae.LJIIIZ && this.j && c983450bae.LIZJ && (interfaceC983740bb7XR = this.b.xR()) != null) {
            interfaceC983740bb7XR.LJJJJIZL();
        }
        this.j = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983240baJ(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
