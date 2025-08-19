package X;

import com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider;
import com.ss.android.ugc.aweme.horizon.playcontrol.StrategyResult;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1657300t7V implements InterfaceC818400Vwp {
    public C1657310t7W LIZIZ;
    public InterfaceC1657240t7P LJ;
    public final C1657440t7j LIZ = new C1657440t7j();
    public final C1657340t7Z LIZJ = new C1657340t7Z(0);
    public final List<IPhotosPlayStrategyProvider> LIZLLL = LIZIZ();
    public final AtomicBoolean LJFF = new AtomicBoolean(false);

    public List<IPhotosPlayStrategyProvider> LIZIZ() {
        throw null;
    }

    @Override // X.InterfaceC818400Vwp
    public final <STATE extends C04T2> void LIZ(STATE state) {
        List<C1657360t7b<?>> listEmptyList;
        List<InterfaceC1657320t7X<STATE>> listLIZ;
        C1657490t7o c1657490t7oLIZ;
        Object next;
        InterfaceC1657330t7Y<STATE> interfaceC1657330t7Y;
        Intrinsics.checkNotNullParameter(state, "state");
        C1657310t7W c1657310t7W = this.LIZIZ;
        if (c1657310t7W != null) {
            Class<?> clazz = state.getClass();
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            List<C1657360t7b<?>> list = c1657310t7W.LIZ.get(clazz);
            if ((!(list instanceof List) || (listEmptyList = list) == null) && (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null) {
                return;
            }
            C1657310t7W c1657310t7W2 = this.LIZIZ;
            if (c1657310t7W2 != null) {
                listLIZ = c1657310t7W2.LIZ(state.getClass());
            } else {
                listLIZ = null;
            }
            InterfaceC1657240t7P interfaceC1657240t7P = this.LJ;
            if (interfaceC1657240t7P != null && (c1657490t7oLIZ = interfaceC1657240t7P.LIZ()) != null) {
                this.LIZJ.LIZ = c1657490t7oLIZ;
                c1657490t7oLIZ.LIZLLL(state);
            } else {
                c1657490t7oLIZ = null;
            }
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1657320t7X) it.next()).LIZ(state);
                }
            }
            Iterator<T> it2 = listEmptyList.iterator();
            StrategyResult strategyResultLIZJ = null;
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    C1657360t7b c1657360t7b = (C1657360t7b) next;
                    if (c1657490t7oLIZ != null) {
                        c1657490t7oLIZ.LIZJ = c1657360t7b.LIZIZ;
                    }
                    strategyResultLIZJ = c1657360t7b.LIZIZ.LIZJ(state);
                    if (strategyResultLIZJ == StrategyResult.Finish || strategyResultLIZJ == StrategyResult.Error) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1657360t7b c1657360t7b2 = (C1657360t7b) next;
            if (listLIZ != null) {
                Iterator<T> it3 = listLIZ.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1657320t7X) it3.next()).LIZIZ(state);
                }
            }
            if (c1657490t7oLIZ != null) {
                if (c1657360t7b2 != null) {
                    interfaceC1657330t7Y = c1657360t7b2.LIZIZ;
                } else {
                    interfaceC1657330t7Y = null;
                }
                c1657490t7oLIZ.LIZJ(interfaceC1657330t7Y, strategyResultLIZJ);
            }
            this.LIZJ.LIZ = null;
        }
    }
}
