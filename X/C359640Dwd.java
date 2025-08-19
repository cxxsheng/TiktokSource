package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359640Dwd implements InterfaceC359500DwP {
    public final OrderSearchResultViewModel LIZ;
    public final EventActionImpl LIZIZ;
    public boolean LIZJ;
    public Long LIZLLL;

    @Override // X.InterfaceC359500DwP
    public final void LIZIZ() {
        LIZ("ecom_page_screenshot", MapsKt__MapsKt.emptyMap());
    }

    @Override // X.InterfaceC359500DwP
    public final Map<String, Object> LIZJ() {
        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZIZ.LIZLLL());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("log_id", this.LIZ.b.LIZLLL);
        mutableMap.putAll(linkedHashMap);
        return mutableMap;
    }

    public C359640Dwd(OrderSearchResultViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        EventActionImpl eventActionImpl = new EventActionImpl();
        this.LIZIZ = eventActionImpl;
        eventActionImpl.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("page_name", "order_list_search"), TuplesKt.to("btm", "a1.b5418.c0.d0"), TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android"), TuplesKt.to("spma", "a1.b5418.c0.d0"), TuplesKt.to("font_scale", ECAppInfoService.INSTANCE.getCurrentFontScale()), TuplesKt.to("gecko_channel_version", String.valueOf(C599240NVn.LIZ("ecommerce_order_list_component")))));
    }

    @Override // X.InterfaceC359500DwP
    public final void LIZ(String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        EventActionImpl eventActionImpl = this.LIZIZ;
        PageFinder pageFinder = this.LIZ.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("log_id", this.LIZ.b.LIZLLL);
        linkedHashMap.putAll(linkedHashMap2);
        linkedHashMap.putAll(params);
        eventActionImpl.nk0(pageFinder, name, linkedHashMap);
    }
}
