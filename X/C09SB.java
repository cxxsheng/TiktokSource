package X;

import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09SB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09SB extends AbstractC21246917ya {
    public static final C09SC LJ;
    public static final C09SB LJFF = new C09SB();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[0]);
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[0]);

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(new Pair[0]);
    }

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SC] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09SC
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09SB.LJFF;
            }
        };
    }
}
