package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183190gmo implements InterfaceC1182810gmC {
    public static final C1183190gmo LIZ = new C1183190gmo();

    @Override // X.InterfaceC1182810gmC
    public final void LIZ(SearchResultShowEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1182810gmC
    public final void LIZLLL(List<ChunkMetrics> chunkList) {
        Intrinsics.checkNotNullParameter(chunkList, "chunkList");
    }

    @Override // X.InterfaceC1182810gmC
    public final void LIZJ(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C1183200gmp.LIZ.LIZJ(jsonObject);
    }

    @Override // X.InterfaceC1182810gmC
    public final void LIZIZ(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C1183200gmp.LIZ.LIZIZ(jsonObject);
        int i = 0;
        try {
            int iOptInt = jsonObject.optInt("view_draw_cost", 0);
            int iOptInt2 = jsonObject.optInt("view_draw_cost_precise", 0);
            int i2 = iOptInt - iOptInt2;
            jsonObject.put("ecom_search_view_draw_cost_precise_gap", i2);
            if (i2 > 0) {
                int iOptInt3 = jsonObject.optInt("cost", 0);
                int iOptInt4 = jsonObject.optInt("client_cost", 0);
                int iOptInt5 = jsonObject.optInt("client_cost_v2", 0);
                jsonObject.put("cost_loose", iOptInt3);
                int i3 = iOptInt3 - i2;
                if (i3 < 0) {
                    i3 = 0;
                }
                jsonObject.put("cost", i3);
                int i4 = iOptInt4 - i2;
                if (i4 < 0) {
                    i4 = 0;
                }
                jsonObject.put("client_cost", i4);
                int i5 = iOptInt5 - i2;
                if (i5 >= 0) {
                    i = i5;
                }
                jsonObject.put("client_cost_v2", i);
                jsonObject.put("view_draw_cost", iOptInt2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.sea267", "bepoe", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchCommodityResultShowEventListener", "beforePostEvent with exception.", e);
        }
    }
}
