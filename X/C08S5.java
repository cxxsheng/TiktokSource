package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.search.PoiListBannerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08S5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08S5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PoiListBannerView a;
    public final /* synthetic */ String b;

    public C08S5(PoiListBannerView poiListBannerView, String str) {
        this.a = poiListBannerView;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "poi_choose_page");
        SearchTab searchTab = this.a.f;
        if (searchTab != null) {
            eventMapBuilder.appendParam("tab_id", searchTab.getValue());
        }
        String str = this.b;
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }
}
