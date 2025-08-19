package X;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0skU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643030skU extends AbstractC21246917ya {
    public static final C1643040skV LJ;
    public static final C1643030skU LJFF = new C1643030skU();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1633180sUb.class, C0AA8.class, InterfaceC1643050skW.class, InterfaceC1643070skY.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService.JsonPostBody", "__serializable_object__.com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService.FormPostBody", "__serializable_object__.com.bytedance.android.live.revenue.platform.trace.api.IDynamicHostTraceService.TraceMeta", "__serializable_object__.com.bytedance.android.live.revenue.platform.trace.api.MonitorRequest"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0skV] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.0skV
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C1643030skU.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        InterfaceC1633180sUb.LJLIIIL.getClass();
        C0AA8.LJLI.getClass();
        InterfaceC1643050skW.LJLJLJ.getClass();
        InterfaceC1643070skY.LJLJLLL.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(InterfaceC1633180sUb.class, C1633190sUc.LIZJ), TuplesKt.to(C0AA8.class, C0AA7.LIZJ), TuplesKt.to(InterfaceC1643050skW.class, C1643060skX.LJIILIIL), TuplesKt.to(InterfaceC1643070skY.class, C1643080skZ.LJFF));
    }
}
