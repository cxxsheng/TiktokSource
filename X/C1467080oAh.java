package X;

import com.bytedance.android.live.broadcastgame.xplay.IXplayMainService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467080oAh {
    public static final Set<C0PB3> LIZ = new LinkedHashSet();

    public static void LIZ(IXplayMainService.State state, Integer num, String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1467070oAg.LIZ[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Set<C0PB3> set = LIZ;
                ArrayList arrayList = new ArrayList();
                for (C0PB3 c0pb3 : set) {
                    if (c0pb3 instanceof InterfaceC1467330oB6) {
                        arrayList.add(c0pb3);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1467330oB6) it.next()).LIZIZ();
                }
                return;
            }
            return;
        }
        Set<C0PB3> set2 = LIZ;
        ArrayList arrayList2 = new ArrayList();
        for (C0PB3 c0pb32 : set2) {
            if (c0pb32 instanceof InterfaceC1467330oB6) {
                arrayList2.add(c0pb32);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1467330oB6) it2.next()).LIZJ();
        }
    }
}
