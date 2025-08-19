package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09SK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09SK extends AbstractC21246917ya {
    public static final C09SJ LJFF;
    public static final C09SK LJI = new C09SK();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.emptySet();
    public final Set<Class<?>> LIZLLL = SetsKt__SetsKt.emptySet();
    public final Set<String> LJ = SetsKt__SetsKt.emptySet();

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SJ] */
    static {
        final int i = 0;
        LJFF = new AbstractC21247017yb(i) { // from class: X.09SJ
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09SK.LJI;
            }
        };
    }
}
