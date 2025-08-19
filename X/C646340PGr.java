package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.hybrid_impl.jsb.ReportGameCPViewTrackEventResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646340PGr extends AbstractC667440Pzv<C646350PGs, ReportGameCPViewTrackEventResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        String string;
        C646350PGs params = (C646350PGs) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(params.LIZ())) {
            JsonObject jsonObjectLIZIZ = params.LIZIZ();
            if (jsonObjectLIZIZ != null) {
                setEntrySet = jsonObjectLIZIZ.entrySet();
            } else {
                setEntrySet = null;
            }
            HashMap map = new HashMap();
            if (setEntrySet != null) {
                for (Map.Entry<String, JsonElement> entry : setEntrySet) {
                    if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()) {
                        string = entry.getValue().getAsString();
                    } else {
                        string = entry.getValue().toString();
                    }
                    map.put(entry.getKey(), string);
                }
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            String strLIZ = params.LIZ();
            Intrinsics.checkNotNull(strLIZ);
            GamecpTracker.LJJII(strLIZ, map);
            ReportGameCPViewTrackEventResultModel reportGameCPViewTrackEventResultModel = new ReportGameCPViewTrackEventResultModel();
            reportGameCPViewTrackEventResultModel.LIZ(ReportGameCPViewTrackEventResultModel.Code.Success);
            finishWithResult(reportGameCPViewTrackEventResultModel);
            return;
        }
        ReportGameCPViewTrackEventResultModel reportGameCPViewTrackEventResultModel2 = new ReportGameCPViewTrackEventResultModel();
        reportGameCPViewTrackEventResultModel2.LIZ(ReportGameCPViewTrackEventResultModel.Code.Failed);
        finishWithResult(reportGameCPViewTrackEventResultModel2);
    }
}
