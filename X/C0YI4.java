package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YI4, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YI4 extends AbstractC884590YgI<C898510Z6o> {
    public abstract FeedStructModel LJIJI(Aweme aweme);

    public abstract C0YI3 LJIJJ(C898510Z6o c898510Z6o);

    @Override // X.InterfaceC884600YgJ
    public final void LIZJ(C21629419e5 event) {
        int i;
        InterfaceC873720Y9f interfaceC873720Y9f;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj;
                FeedStructModel feedStructModelLJIJI = LJIJI(aweme);
                if (feedStructModelLJIJI != null) {
                    Function1<Object, Unit> function1 = this.f;
                    if (function1 != null) {
                        function1.invoke(feedStructModelLJIJI);
                    }
                    a0 a0Var = LJIILLIIL().LJIILIIL;
                    IHittingArea iHittingArea = null;
                    if (a0Var != null) {
                        iHittingArea = a0Var.LJII;
                    }
                    if ((iHittingArea instanceof InterfaceC873720Y9f) && (interfaceC873720Y9f = (InterfaceC873720Y9f) iHittingArea) != null) {
                        interfaceC873720Y9f.LJ(feedStructModelLJIJI);
                    }
                    boolean z = !event.LJIIIZ;
                    Intrinsics.checkNotNullExpressionValue(event.LIZLLL, "getEventType(...)");
                    long j = event.LJFF;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    String strLIZ = p.LIZ(LJIILLIIL().LJ.getIdentifier(), aweme.getAid());
                    q qVar = q.a.LIZ;
                    p pVarLIZJ = qVar.LIZJ(strLIZ);
                    if (pVarLIZJ == null) {
                        pVarLIZJ = new p(aweme, new C0Y1C(1), strLIZ);
                    }
                    pVarLIZJ.LJI = C0Y1L.LIZIZ().LIZ();
                    if (z) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                    pVarLIZJ.LIZIZ = i;
                    pVarLIZJ.LIZLLL = j;
                    qVar.LIZLLL(pVarLIZJ, strLIZ);
                }
            }
        }
    }

    public void LJIILIIL(RecyclerView.ViewHolder holder, Object obj) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C562600LvD.LIZ = this.e;
    }
}
