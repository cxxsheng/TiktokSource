package X;

import com.bytedance.android.anya.MVIState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21102717bK<STATE extends MVIState<?>> {
    public boolean LIZIZ;
    public C21108117cC LJ;
    public C21102717bK<?> LJFF;
    public final C1651970syu<STATE> LJI;
    public final Set<C21102717bK<?>> LIZ = new LinkedHashSet();
    public final Map<Object, Integer> LIZJ = new LinkedHashMap();
    public final Map<Object, Integer> LIZLLL = new LinkedHashMap();

    public final C21108117cC LIZ() {
        C21108117cC c21108117cC = this.LJ;
        if (c21108117cC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return c21108117cC;
    }

    public final void LIZIZ() {
        this.LIZIZ = true;
        C21102717bK<?> c21102717bK = this.LJFF;
        if (c21102717bK != null) {
            c21102717bK.LIZIZ();
        }
    }

    public final void LIZJ() {
        ((LinkedHashMap) this.LIZLLL).clear();
        ((LinkedHashMap) this.LIZJ).clear();
        this.LIZIZ = false;
        Iterator<C21102717bK<?>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    public C21102717bK(C1651970syu<STATE> c1651970syu) {
        this.LJI = c1651970syu;
    }
}
