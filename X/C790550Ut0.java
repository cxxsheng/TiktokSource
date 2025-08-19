package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ut0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790550Ut0 {
    public final String LIZ;
    public final FpsMonitor LIZIZ;
    public final List<String> LIZJ;
    public final long LIZLLL;
    public final Map<String, Long> LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZIZ() {
        Long l;
        if (this.LJFF) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, this.LIZ);
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!Intrinsics.areEqual(str, "monitor_start") && (l = (Long) ((LinkedHashMap) this.LJ).get(str)) != null) {
                eventMapBuilderNewBuilder.appendParam(str, l.longValue() - this.LIZLLL);
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_image_preview_perf", mapBuilder);
        this.LIZIZ.stop();
        this.LJFF = true;
    }

    public final void LIZ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LJFF) {
            return;
        }
        ((ArrayList) this.LIZJ).add(event);
        this.LJ.put(event, Long.valueOf(System.currentTimeMillis()));
    }

    public C790550Ut0(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(scene);
        this.LIZIZ = fpsMonitorCreate;
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJ = linkedHashMap;
        fpsMonitorCreate.start();
        arrayList.add("monitor_start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZLLL = jCurrentTimeMillis;
        linkedHashMap.put("monitor_start", Long.valueOf(jCurrentTimeMillis));
    }
}
