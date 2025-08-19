package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08YF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08YF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ PoiBundle c;

    public C08YF(PoiBundle poiBundle, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = poiBundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap<String, String> map;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("module_type", this.a);
        eventMapBuilderNewBuilder.appendParam("duration", this.b);
        PoiBundle poiBundle = this.c;
        String str2 = null;
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        PoiBundle poiBundle2 = this.c;
        if (poiBundle2 != null) {
            str = poiBundle2.awemeid;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str);
        PoiBundle poiBundle3 = this.c;
        if (poiBundle3 != null) {
            str2 = poiBundle3.authorId;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("stay_time", mapBuilder);
    }
}
