package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2238301CcL implements InterfaceC1328090kYW {
    public final HashMap<String, C969570bEG> LIZ = new HashMap<>();

    @Override // X.InterfaceC1328090kYW
    public final void LIZIZ() {
        Object obj;
        C2238311CcM c2238311CcM = (C2238311CcM) this;
        int i = 0;
        if (!c2238311CcM.LJIIIIZZ && ((Number) c2238311CcM.LIZJ.getValue()).longValue() > 0 && ((Number) c2238311CcM.LIZLLL.getValue()).longValue() > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, c2238311CcM.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("whole_duration", ((Number) c2238311CcM.LIZJ.getValue()).longValue());
            eventMapBuilderNewBuilder.appendParam("first_refresh_duration", ((Number) c2238311CcM.LIZLLL.getValue()).longValue());
            C969570bEG c969570bEG = c2238311CcM.LIZ.get("first_request_return");
            if (c969570bEG != null && (obj = c969570bEG.LIZIZ.get("first_refresh_network_success")) != null && (obj instanceof Integer) && Intrinsics.areEqual(obj, (Object) 1)) {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("first_refresh_network_success", i);
            if (((Number) c2238311CcM.LJ.getValue()).longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("activity_on_create_duration", ((Number) c2238311CcM.LJ.getValue()).longValue());
            }
            if (((Number) c2238311CcM.LJFF.getValue()).longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("fragment_on_create_duration", ((Number) c2238311CcM.LJFF.getValue()).longValue());
            }
            if (((Number) c2238311CcM.LJI.getValue()).longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("fragment_on_create_view_duration", ((Number) c2238311CcM.LJI.getValue()).longValue());
            }
            if (((Number) c2238311CcM.LJII.getValue()).longValue() > 0) {
                eventMapBuilderNewBuilder.appendParam("fragment_on_view_created_duration", ((Number) c2238311CcM.LJII.getValue()).longValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_and_promotion_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.promotion.monitor.BasicPerformanceMonitor", "com.ss.android.ugc.aweme.promotion.monitor.BasicPerformanceMonitor", "doMob", "()V", "0");
            c2238311CcM.LJIIIIZZ = true;
        }
    }

    @Override // X.InterfaceC1328090kYW
    public final void LIZ(String timeStampKey, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(timeStampKey, "timeStampKey");
        HashMap<String, C969570bEG> map2 = this.LIZ;
        C969570bEG c969570bEG = new C969570bEG();
        if (map != null) {
            c969570bEG.LIZIZ.putAll(MapsKt__MapsKt.toMap(map));
        }
        map2.put(timeStampKey, c969570bEG);
    }

    public final long LIZJ(String start, String end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        C969570bEG c969570bEG = this.LIZ.get(start);
        if (c969570bEG != null) {
            Long lValueOf = Long.valueOf(c969570bEG.LIZ);
            if (lValueOf.longValue() > 0 && 1 != 0) {
                long jLongValue = lValueOf.longValue();
                C969570bEG c969570bEG2 = this.LIZ.get(end);
                if (c969570bEG2 != null) {
                    Long lValueOf2 = Long.valueOf(c969570bEG2.LIZ);
                    if (lValueOf2.longValue() > 0) {
                        Long lValueOf3 = Long.valueOf(lValueOf2.longValue() - jLongValue);
                        if (lValueOf3.longValue() > 0) {
                            return lValueOf3.longValue();
                        }
                        return -1L;
                    }
                    return -1L;
                }
                return -1L;
            }
            return -1L;
        }
        return -1L;
    }
}
