package X;

import com.ss.android.ugc.aweme.live_ad.room.message.model.CommerceMessage;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2419609Tj extends AbstractC21246917ya {
    public static final C2419509Ti LJ;
    public static final C2419609Tj LJFF = new C2419609Tj();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{CommerceMessage.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.CommerceMessage"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Ti] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Ti
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2419609Tj.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        CommerceMessage.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(CommerceMessage.class, CommerceMessage.META));
    }
}
