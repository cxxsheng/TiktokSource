package X;

import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric;
import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric__ProtoDecoder;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo_RoomCartStateVertical__ProtoDecoder;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo__ProtoDecoder;
import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260180A1l extends AbstractC21246917ya {
    public static final C09UE LJ = new AbstractC21247017yb(0) { // from class: X.09UE
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C260180A1l.LJFF;
        }
    };
    public static final C260180A1l LJFF = new C260180A1l();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{TraceTimeMetricV2.class, UpdatedCartInfo.class, UpdatedCartInfo.RoomCartStateVertical.class, UpdatedCartInfo.RoomCartStateHorizontal.class, UpdatedCartInfo.RoomCartIconsMsg.class, TraceTimeMetric.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.TraceTimeMetricV2", "webcast.im.UpdatedCartInfo", "webcast.data.CartVertical", "webcast.data.CartHorizontal", "webcast.data.GlobalCustomIcons", "webcast.im.TraceTimeMetric"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        TraceTimeMetricV2__ProtoDecoder.Companion.getClass();
        UpdatedCartInfo__ProtoDecoder.Companion.getClass();
        UpdatedCartInfo_RoomCartStateVertical__ProtoDecoder.Companion.getClass();
        UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder.Companion.getClass();
        UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder.Companion.getClass();
        TraceTimeMetric__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(TraceTimeMetricV2.class, TraceTimeMetricV2__ProtoDecoder.META), TuplesKt.to(UpdatedCartInfo.class, UpdatedCartInfo__ProtoDecoder.META), TuplesKt.to(UpdatedCartInfo.RoomCartStateVertical.class, UpdatedCartInfo_RoomCartStateVertical__ProtoDecoder.META), TuplesKt.to(UpdatedCartInfo.RoomCartStateHorizontal.class, UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder.META), TuplesKt.to(UpdatedCartInfo.RoomCartIconsMsg.class, UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder.META), TuplesKt.to(TraceTimeMetric.class, TraceTimeMetric__ProtoDecoder.META));
    }
}
