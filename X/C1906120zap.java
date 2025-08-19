package X;

import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906120zap {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DitoViewModel viewModel, C1908530zei processData) {
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(processData, "processData");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DitoPage ditoPage = processData.LIZIZ;
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
            Gson gson = viewModel.n;
            viewModel.z.put("poi_detail", GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, data), PoiDetail.class));
            viewModel.g.LJJJJZ(2, "dito_fmp_request_biz_data").setValue(new JSONObject().put("duration", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
        }
    }
}
