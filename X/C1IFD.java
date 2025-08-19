package X;

import com.bytedance.android.livesdk.feed.feed.ItemTabExtra__ProtoDecoder;
import com.bytedance.android.livesdk.feed.tab.model.NewItemTab__ProtoDecoder;
import com.bytedance.android.livesdk.feed.tab.model.NewTabItemConfig__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.1IFD, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFD extends AbstractC21246917ya {
    public static final C09SO LJ;
    public static final C1IFD LJFF = new C1IFD();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1IFF.class, C2284351EMs.class, C2284801EOl.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.tab.TabItemConfig", "webcast.api.tab.TabItem", "webcast.api.setting.TabExtra"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09SO] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09SO
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C1IFD.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        NewTabItemConfig__ProtoDecoder.Companion.getClass();
        NewItemTab__ProtoDecoder.Companion.getClass();
        ItemTabExtra__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1IFF.class, NewTabItemConfig__ProtoDecoder.META), TuplesKt.to(C2284351EMs.class, NewItemTab__ProtoDecoder.META), TuplesKt.to(C2284801EOl.class, ItemTabExtra__ProtoDecoder.META));
    }
}
