package X;

import com.bytedance.android.live.effect.model.PropsBGData;
import com.bytedance.android.live.effect.sticker.api.model.ListMultiAnchorEffectResponse__ProtoDecoder;
import com.bytedance.android.live.effect.sticker.api.model.MultiAnchorEffect__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09UT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09UT extends AbstractC21246917ya {
    public static final C2418909Tc LJ;
    public static final C09UT LJFF = new C09UT();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C09VU.class, C2424909Vk.class, PropsBGData.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.room.ListMultiAnchorEffectResponse.Data", "webcast.api.room.MultiAnchorEffect", "webcast.data.PropsBGData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Tc] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Tc
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09UT.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        ListMultiAnchorEffectResponse__ProtoDecoder.Companion.getClass();
        MultiAnchorEffect__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C09VU.class, ListMultiAnchorEffectResponse__ProtoDecoder.META), TuplesKt.to(C2424909Vk.class, MultiAnchorEffect__ProtoDecoder.META), TuplesKt.to(PropsBGData.class, PropsBGData.f));
    }
}
