package X;

import com.bytedance.android.livesdk.message.model.SubscribeVipLiveMessage;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2415109Rq extends AbstractC21246917ya {
    public static final C2415209Rr LJ;
    public static final C2415109Rq LJFF = new C2415109Rq();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{SubscribeVipLiveMessage.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.SubscribeVipLiveMessage"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Rr] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Rr
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2415109Rq.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(SubscribeVipLiveMessage.class, SubscribeVipLiveMessage.c));
    }
}
