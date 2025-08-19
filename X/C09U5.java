package X;

import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09U5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09U5 extends AbstractC21246917ya {
    public static final C09U4 LJ;
    public static final C09U5 LJFF = new C09U5();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{PlatformSupportPkg.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.gamecp.api.PlatformSupportPkg"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09U4] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09U4
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09U5.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        PlatformSupportPkg.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(PlatformSupportPkg.class, PlatformSupportPkg.META));
    }
}
