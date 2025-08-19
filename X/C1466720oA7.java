package X;

import com.bytedance.android.live.broadcastgame.opengame.service.SimplePanelStateDispatchService;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* renamed from: X.0oA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466720oA7 {
    public C1466700oA5 LIZ;
    public final Sequence<Pair<C1466700oA5, C1466700oA5>> LIZIZ;
    public final Sequence<Pair<C1466700oA5, C1466700oA5>> LIZJ;
    public final /* synthetic */ SimplePanelStateDispatchService LIZLLL;

    public final void LIZ(C1466700oA5 c1466700oA5) {
        Iterator<Pair<C1466700oA5, C1466700oA5>> it = this.LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<C1466700oA5, C1466700oA5> next = it.next();
            Pair<C1466700oA5, C1466700oA5> pair = next;
            if (Intrinsics.areEqual(pair.getFirst(), this.LIZ) && Intrinsics.areEqual(pair.getSecond(), c1466700oA5)) {
                if (next != null) {
                    Iterator it2 = ((ArrayList) this.LIZLLL.c).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC1466740oA9) it2.next()).LIZIZ();
                    }
                }
            }
        }
        Iterator<Pair<C1466700oA5, C1466700oA5>> it3 = this.LIZJ.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Pair<C1466700oA5, C1466700oA5> next2 = it3.next();
            Pair<C1466700oA5, C1466700oA5> pair2 = next2;
            if (Intrinsics.areEqual(pair2.getFirst(), this.LIZ) && Intrinsics.areEqual(pair2.getSecond(), c1466700oA5)) {
                if (next2 != null) {
                    Iterator it4 = ((ArrayList) this.LIZLLL.c).iterator();
                    while (it4.hasNext()) {
                        ((InterfaceC1466740oA9) it4.next()).LIZJ();
                    }
                }
            }
        }
        this.LIZ = c1466700oA5;
    }

    public C1466720oA7(SimplePanelStateDispatchService simplePanelStateDispatchService, C1466700oA5 curState) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        this.LIZLLL = simplePanelStateDispatchService;
        this.LIZ = curState;
        this.LIZIZ = SequencesKt__SequencesKt.sequenceOf(new Pair(new C1466700oA5(false, true), new C1466700oA5(true, true)), new Pair(new C1466700oA5(true, false), new C1466700oA5(true, true)));
        this.LIZJ = SequencesKt__SequencesKt.sequenceOf(new Pair(new C1466700oA5(true, true), new C1466700oA5(false, true)), new Pair(new C1466700oA5(true, true), new C1466700oA5(true, false)));
    }
}
