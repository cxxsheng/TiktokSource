package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983230baI extends AbstractC982660bZN {
    public boolean h;
    public C983270baM i;

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        GuessLikeRecyclerView recyclerView;
        C983270baM c983270baM = new C983270baM(new InterfaceC983260baL() { // from class: X.0bYT
            @Override // X.InterfaceC983260baL
            public final void LIZ() {
                InterfaceC982050bYO interfaceC982050bYOLJI;
                C982080bYR c982080bYRLIZ;
                C983230baI c983230baI = this.a;
                c983230baI.h = true;
                InterfaceC981650bXk interfaceC981650bXkLIZ = c983230baI.d.LIZ();
                if (interfaceC981650bXkLIZ != null && (interfaceC982050bYOLJI = interfaceC981650bXkLIZ.LJI()) != null && (c982080bYRLIZ = interfaceC982050bYOLJI.LIZ()) != null) {
                    c982080bYRLIZ.LIZ();
                }
            }
        });
        this.i = c983270baM;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            recyclerView = interfaceC982810bZc.getRecyclerView();
        } else {
            recyclerView = null;
        }
        c983270baM.LIZ(recyclerView);
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void onDestroy() {
        C983270baM c983270baM = this.i;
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

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void onResume() {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        C983450bae c983450bae = this.a.LIZ;
        if (c983450bae.LJIIIZ && this.h && c983450bae.LIZJ && (interfaceC983740bb7XR = this.b.xR()) != null) {
            interfaceC983740bb7XR.LJJJJIZL();
        }
        this.h = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983230baI(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
