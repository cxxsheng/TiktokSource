package X;

import android.os.SystemClock;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906130zaq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DitoViewModel viewModel, C1908520zeh processData) {
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(processData, "processData");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DitoPage ditoPage = processData.LIZIZ;
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
            Gson gson = viewModel.f7976m;
            String dataStr = GsonProtectorUtils.toJson(gson, data);
            ConcurrentHashMap<String, Object> concurrentHashMap = viewModel.A;
            Intrinsics.checkNotNullExpressionValue(dataStr, "dataStr");
            concurrentHashMap.put("poi_detail_str", dataStr);
            viewModel.A.put("poi_detail", GsonProtectorUtils.fromJson(gson, dataStr, PoiDetail.class));
            viewModel.g.LJJJJZI(2, "dito_fmp_request_biz_data").setValue(new JSONObject().put("duration", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
        }
    }
}
