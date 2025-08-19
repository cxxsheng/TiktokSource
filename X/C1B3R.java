package X;

import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3R, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B3R implements InterfaceC934060aIz<C1701930uHU, C1B3P> {
    @Override // X.InterfaceC934060aIz
    public final Class<C1B3P> LIZ() {
        return C1B3P.class;
    }

    @Override // X.InterfaceC934060aIz
    public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU c1701930uHU, C1B3P c1b3p) {
        C1701930uHU data = c1701930uHU;
        C1B3P action = c1b3p;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1B3Q) {
            return C1701930uHU.LIZ(data, ((C1B3Q) action).LIZ, false, null, 12);
        }
        if (action instanceof C1B3S) {
            C1B3S c1b3s = (C1B3S) action;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1b3s.LIZ);
            int i = C1AD0.LIZ[c1b3s.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        dispatcher.Ej0(C1B3T.LIZ, false);
                    }
                } else {
                    dispatcher.Ej0(C1B3U.LIZ, false);
                    mutableList.addAll(0, data.LIZJ);
                    if (data.LIZJ.isEmpty()) {
                        C1B4L.LIZ(mutableList);
                    }
                }
            } else {
                dispatcher.Ej0(C1B3V.LIZ, false);
                C1B4L.LIZ(mutableList);
            }
            return C1701930uHU.LIZ(data, false, false, mutableList, 8);
        }
        if (action instanceof C1B3O) {
            return C1701930uHU.LIZ(data, false, true, null, 12);
        }
        throw new NoWhenBranchMatchedException();
    }
}
