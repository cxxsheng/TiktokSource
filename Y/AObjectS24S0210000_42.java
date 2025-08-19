package Y;

import X.C1002310c54;
import X.C20796316Ji;
import X.C20796416Jj;
import X.C20796616Jl;
import X.C20797116Jq;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class AObjectS24S0210000_42 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS24S0210000_42 aObjectS24S0210000_42, Object obj) {
        Map<Object, Object> dataMapForEditActivity;
        String str;
        String str2;
        String str3;
        String str4;
        C20796316Ji c20796316Ji = (C20796316Ji) aObjectS24S0210000_42.l0;
        List list = (List) aObjectS24S0210000_42.l1;
        boolean z = aObjectS24S0210000_42.z2;
        c20796316Ji.getClass();
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            dataMapForEditActivity = iExternalService.infoService().getDataMapForEditActivity(c20796316Ji.getContext());
        } else {
            dataMapForEditActivity = null;
        }
        if (dataMapForEditActivity == null) {
            str = null;
        } else {
            str = (String) dataMapForEditActivity.get("enter_from");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.isEmpty(str)) {
            if (!c20796316Ji.i.isFromLive() && !c20796316Ji.i.isFromNewLive()) {
                str4 = "video_publish_page";
            } else if (c20796316Ji.i.isInRoom()) {
                str4 = "live_take_detail";
            } else {
                str4 = "live_take_entrance";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PoiStruct) it.next()).poiId);
            }
            eventMapBuilderNewBuilder.appendParam("poi_list", arrayList);
        }
        if (TextUtils.isEmpty(c20796316Ji.n)) {
            str2 = "default_search_poi";
        } else {
            str2 = "search_poi";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("publish_type", "add_location");
        eventMapBuilderNewBuilder.appendParam("key_word", c20796316Ji.n);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        C20797116Jq c20797116Jq = c20796316Ji.g;
        if (c20797116Jq != null) {
            str3 = ((C20796616Jl) c20797116Jq.getModel()).a;
        } else {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str3);
        eventMapBuilderNewBuilder.appendParam("search_region_type", c20796316Ji.getPoiSearchRegionType());
        PoiSearchDialogParams poiSearchDialogParams = c20796316Ji.i;
        if (poiSearchDialogParams != null) {
            eventMapBuilderNewBuilder.appendParam("creation_id", poiSearchDialogParams.getCreationId());
        }
        C1002310c54.LIZJ("search_poi_result", eventMapBuilderNewBuilder.builder());
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS24S0210000_42 aObjectS24S0210000_42, Object obj) {
        Map<Object, Object> dataMapForEditActivity;
        String str;
        String str2;
        String str3;
        String str4;
        C20796416Jj c20796416Jj = (C20796416Jj) aObjectS24S0210000_42.l0;
        List<PoiStruct> list = (List) aObjectS24S0210000_42.l1;
        boolean z = aObjectS24S0210000_42.z2;
        c20796416Jj.getClass();
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null) {
            dataMapForEditActivity = iExternalService.infoService().getDataMapForEditActivity(c20796416Jj.getContext());
        } else {
            dataMapForEditActivity = null;
        }
        if (dataMapForEditActivity == null) {
            str = null;
        } else {
            str = (String) dataMapForEditActivity.get("enter_from");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.isEmpty(str)) {
            if (!c20796416Jj.h.isFromLive() && !c20796416Jj.h.isFromNewLive()) {
                str4 = "video_publish_page";
            } else if (c20796416Jj.h.isInRoom()) {
                str4 = "live_take_detail";
            } else {
                str4 = "live_take_entrance";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (PoiStruct poiStruct : list) {
                if (!TextUtils.isEmpty(poiStruct.poiId)) {
                    arrayList.add(poiStruct.poiId);
                }
            }
            eventMapBuilderNewBuilder.appendParam("poi_list", arrayList);
        }
        if (TextUtils.isEmpty(c20796416Jj.k)) {
            str2 = "default_search_poi";
        } else {
            str2 = "search_poi";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("publish_type", "store_promotion");
        eventMapBuilderNewBuilder.appendParam("key_word", c20796416Jj.k);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        C20797116Jq c20797116Jq = c20796416Jj.f;
        if (c20797116Jq != null) {
            str3 = ((C20796616Jl) c20797116Jq.getModel()).a;
        } else {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str3);
        eventMapBuilderNewBuilder.appendParam("search_region_type", c20796416Jj.getPoiSearchRegionType());
        PoiSearchDialogParams poiSearchDialogParams = c20796416Jj.h;
        if (poiSearchDialogParams != null) {
            eventMapBuilderNewBuilder.appendParam("creation_id", poiSearchDialogParams.getCreationId());
        }
        C1002310c54.LIZJ("search_poi_result", eventMapBuilderNewBuilder.builder());
        return null;
    }

    public AObjectS24S0210000_42(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
