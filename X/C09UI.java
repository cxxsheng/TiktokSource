package X;

import com.bytedance.android.livesdk.skin.ISkinRoom;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09UI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09UI extends AbstractC21246917ya {
    public static final C09UJ LJ;
    public static final C09UI LJFF = new C09UI();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ISkinRoom.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.data.Room"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09UJ] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09UJ
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09UI.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        ISkinRoom.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ISkinRoom.class, ISkinRoom.Companion.LIZJ));
    }
}
