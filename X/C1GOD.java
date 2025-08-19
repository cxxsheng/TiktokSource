package X;

import com.bytedance.android.ec.yata.store.core.YataState;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.1GOD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GOD implements C1GOC<Object> {
    public final /* synthetic */ C1GOF[] LIZ;

    public C1GOD(C1GOF[] c1gofArr) {
        this.LIZ = c1gofArr;
    }

    @Override // X.C1GOC
    public final C1GO8<Object> LIZ(final C1GO8<Object> c1go8) {
        return new C1GO8<Object>() { // from class: X.1GOE
            @Override // X.C1GO8
            public final C0E71 LIZ(C363460E6r c363460E6r, YataState yataState) {
                C0E71 c0e71LIZ = c1go8.LIZ(c363460E6r, yataState);
                C0E7J c0e7jLIZJ = c0e71LIZ.LIZJ();
                C1GOF[] c1gofArr = this.LIZ.LIZ;
                final ArrayList arrayList = new ArrayList(c1gofArr.length);
                for (C1GOF c1gof : c1gofArr) {
                    arrayList.add(c1gof.LIZ());
                }
                c0e71LIZ.LJ(new C1GOH() { // from class: X.1GOI
                    @Override // X.C1GOH
                    public final C0E7J LIZ(C0E7J c0e7j) {
                        List list = arrayList;
                        if (!list.isEmpty()) {
                            ListIterator listIterator = list.listIterator(list.size());
                            while (listIterator.hasPrevious()) {
                                c0e7j = ((C1GOH) listIterator.previous()).LIZ(c0e7j);
                            }
                        }
                        return c0e7j;
                    }
                }.LIZ(c0e7jLIZJ));
                return c0e71LIZ;
            }
        };
    }
}
