package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20831816Wz implements InterfaceC20830816Wp {
    public boolean LIZ;
    public final /* synthetic */ PoiPublishExtension LIZIZ;

    public C20831816Wz(PoiPublishExtension poiPublishExtension) {
        this.LIZIZ = poiPublishExtension;
    }

    @Override // X.InterfaceC20830816Wp
    public final void LIZIZ(HashMap<String, String> map) {
        this.LIZIZ.LIZ(map);
    }

    @Override // X.InterfaceC20830816Wp
    public final void onDismiss(String str) {
        IAVPublishExtension.Callback callback = this.LIZIZ.v;
        if (callback != null) {
            callback.hideLayer();
        }
        PoiPublishExtension poiPublishExtension = this.LIZIZ;
        poiPublishExtension.k.LIZLLL = str;
        C16XT c16xt = poiPublishExtension.a;
        boolean z = this.LIZ;
        c16xt.d.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("select", z ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_ugc_select_result_in_search_list", mapBuilder);
    }

    @Override // X.InterfaceC20830816Wp
    public final void LIZ(C20831116Ws poiChangeParams) {
        String poiId;
        Intrinsics.checkNotNullParameter(poiChangeParams, "poiChangeParams");
        C16XY c16xy = this.LIZIZ.k;
        Map<String, String> params = poiChangeParams.LJII;
        c16xy.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        c16xy.LJIIIZ = params;
        PoiStruct poiStruct = poiChangeParams.LIZIZ;
        PoiStruct poiStruct2 = null;
        if (poiStruct != null) {
            poiId = poiStruct.getPoiId();
        } else {
            poiId = null;
        }
        if (!StringsKt__StringsJVMKt.equals("NULL", poiId, true)) {
            poiStruct2 = poiStruct;
        }
        PoiPublishExtension.SelectedPoi selectedPoi = this.LIZIZ.n;
        C1490100olp c1490100olp = poiChangeParams.LIZLLL;
        PoiCpsInfo poiCpsInfo = poiChangeParams.LIZJ;
        SearchTab searchTab = poiChangeParams.LJFF;
        String str = poiChangeParams.LJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = poiChangeParams.LJIIJ;
        if (str3 != null) {
            str2 = str3;
        }
        selectedPoi.LJIILLIIL(poiStruct2, c1490100olp, poiCpsInfo, searchTab, str, str2, poiChangeParams.LJIIIIZZ, poiChangeParams.LJIIIZ, poiChangeParams.LJIIJJI);
        this.LIZIZ.LJ(true);
        this.LIZ = true;
        Map<String, String> map = poiChangeParams.LJIIIIZZ;
        if (map != null && (!map.isEmpty())) {
            this.LIZIZ.a.hl1("commercial_task_page", TypeIntrinsics.asMutableMap(map));
        }
    }
}
