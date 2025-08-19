package X;

import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage__ProtoDecoder;
import com.bytedance.locallife.live.model.RoomLifeGrouponInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2420109To extends AbstractC21246917ya {
    public static final C2419909Tm LJ;
    public static final C2420109To LJFF = new C2420109To();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{LiveLocalLifeMessage.class, RoomLifeGrouponInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.DataLifeLiveMessage", "webcast.data.LifeGrouponInfo"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Tm] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Tm
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2420109To.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        LiveLocalLifeMessage__ProtoDecoder.Companion.getClass();
        RoomLifeGrouponInfo.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(LiveLocalLifeMessage.class, LiveLocalLifeMessage__ProtoDecoder.META), TuplesKt.to(RoomLifeGrouponInfo.class, RoomLifeGrouponInfo.META));
    }
}
