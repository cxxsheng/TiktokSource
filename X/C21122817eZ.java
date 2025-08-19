package X;

import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17eZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21122817eZ extends AbstractC21246917ya {
    public static final C2417809Sr LJ;
    public static final C21122817eZ LJFF = new C21122817eZ();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{NotifyServiceCenterStateRequest.class, InterfaceC21123417ef.class, InterfaceC21122617eX.class, InterfaceC21123317ee.class, InterfaceC21123517eg.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest", "__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateStarted", "__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateLoaded", "__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateLoaded.Services", "__serializable_object__.com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest.StateStopped"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sr] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sr
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C21122817eZ.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        NotifyServiceCenterStateRequest.LJJZZIII.getClass();
        InterfaceC21123417ef.LJJZ.getClass();
        InterfaceC21122617eX.LJJLL.getClass();
        InterfaceC21123317ee.LJJLJLI.getClass();
        InterfaceC21123517eg.LJJZZI.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(NotifyServiceCenterStateRequest.class, C21122917ea.LJI), TuplesKt.to(InterfaceC21123417ef.class, C21123117ec.LIZIZ), TuplesKt.to(InterfaceC21122617eX.class, C21122717eY.LIZJ), TuplesKt.to(InterfaceC21123317ee.class, C21123017eb.LIZJ), TuplesKt.to(InterfaceC21123517eg.class, C21123217ed.LIZIZ));
    }
}
