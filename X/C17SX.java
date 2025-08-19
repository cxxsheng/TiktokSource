package X;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17SX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17SX extends AbstractC21246917ya {
    public static final C21075017Sn LJ;
    public static final C17SX LJFF = new C17SX();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C17SJ.class, C17SK.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.android.live.profit.redpacket.model.GetTempStateDurationResponse", "__serializable_object__.com.bytedance.android.live.profit.redpacket.model.ObserveLuckyBoxShortTouchTempStateResponse"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.17Sn] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.17Sn
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C17SX.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        C17SJ.LJJJJZI.getClass();
        C17SK.LJJJLIIL.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C17SJ.class, C21077217Tj.LIZJ), TuplesKt.to(C17SK.class, C21077317Tk.LIZJ));
    }
}
