package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0om0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490210om0 {
    public boolean LIZ;

    public final void LIZ(PoiBundle poiBundle, String str) {
        HashMap<String, String> map;
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        if (C041T.LIZ(str)) {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_poi_comment_list_page", mapBuilder);
    }
}
