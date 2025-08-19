package X;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09U3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09U3 extends AbstractC21246917ya {
    public static final C2417609Sp LJ;
    public static final C09U3 LJFF = new C09U3();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C09W6.class, InterfaceC2424509Vg.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.android.live.revenue.common.settings.RevenueDynamicSwitches", "__serializable_object__.com.bytedance.android.live.revenue.common.settings.RevenueFoldFixConfig"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sp] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sp
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09U3.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        C09W6.LJJLIIIJLLLLLLLZ.getClass();
        InterfaceC2424509Vg.LJJLIIJ.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C09W6.class, C09W5.LJ), TuplesKt.to(InterfaceC2424509Vg.class, C2424409Vf.LJ));
    }
}
