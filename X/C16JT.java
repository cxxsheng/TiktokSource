package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.PoiSearchDialog;

/* renamed from: X.16JT, reason: invalid class name */
/* loaded from: classes38.dex */
public final /* synthetic */ class C16JT implements C16JV {
    public final /* synthetic */ C160X LIZ;
    public final /* synthetic */ PoiSearchDialog LIZIZ;

    public /* synthetic */ C16JT(C160X c160x, PoiSearchDialog poiSearchDialog) {
        this.LIZ = c160x;
        this.LIZIZ = poiSearchDialog;
    }

    public final void LIZ(C16JU c16ju) {
        IPoiSearchService.ResultType resultType;
        C160X c160x = this.LIZ;
        PoiSearchDialog poiSearchDialog = this.LIZIZ;
        if (c16ju.LIZ == 2) {
            resultType = IPoiSearchService.ResultType.RESULT_MANUAL;
        } else {
            resultType = IPoiSearchService.ResultType.RESULT_DEFAULT;
        }
        PoiStruct poiStruct = c16ju.LIZIZ;
        if (poiStruct != null) {
            c160x.LIZ(resultType, poiStruct, poiSearchDialog.getPoiSearchRegionType(), c16ju.LJ);
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        C1903760zX1.LIZIZ("search_poi_hide", eventMapBuilderNewBuilder.builder());
        PoiStruct poiStruct2 = new PoiStruct();
        poiStruct2.setPoiId("NULL");
        c160x.LIZ(resultType, poiStruct2, poiSearchDialog.getPoiSearchRegionType(), c16ju.LJ);
    }
}
