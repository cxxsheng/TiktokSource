package X;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2422509Um extends AbstractC21246917ya {
    public static final C2421009Tx LJ;
    public static final C2422509Um LJFF = new C2422509Um();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C09VR.class, C09VQ.class, C09VS.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.kmp.gamecp.base.settings.GameCPSettingFilterConfig", "__serializable_object__.com.bytedance.kmp.gamecp.base.settings.FilterRule", "__serializable_object__.com.bytedance.kmp.gamecp.base.settings.FilterConfig"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Tx] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Tx
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2422509Um.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        C09VR.LLLLLJIL.getClass();
        C09VQ.LLLLLILLIL.getClass();
        C09VS.LLLLLIL.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C09VR.class, C09VC.LIZLLL), TuplesKt.to(C09VQ.class, C09VJ.LIZLLL), TuplesKt.to(C09VS.class, C09WY.LIZLLL));
    }
}
