package X;

import com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage;
import com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder;
import com.bytedance.android.ec.adapter.impl.messagev2.LiveEcomGeneralMessage__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09UD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09UD extends AbstractC21246917ya {
    public static final C09UC LJ;
    public static final C09UD LJFF = new C09UD();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{LiveShoppingMessage.class, C2493309j6.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.LiveShoppingMessage", "webcast.im.LiveEcomGeneralMessage"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09UC] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09UC
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09UD.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        LiveShoppingMessage__ProtoDecoder.Companion.getClass();
        LiveEcomGeneralMessage__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(LiveShoppingMessage.class, LiveShoppingMessage__ProtoDecoder.META), TuplesKt.to(C2493309j6.class, LiveEcomGeneralMessage__ProtoDecoder.META));
    }
}
