package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911280ZiF implements InterfaceC595702Dw, InterfaceC912780Zkf {
    public static void LIZ() throws JSONException {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            List<Integer> listLIZIZ = C911830Zj8.LIZ.getValue().LIZIZ();
            if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                int iIntValue = ((Number) featureManager.getFeature("inner_room_index", -1)).intValue();
                if (!listLIZIZ.contains(Integer.valueOf(iIntValue))) {
                    boolean z = C911390ZiQ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not in allowed room index list, curIndex: ");
                    sb.append(iIntValue);
                    sb.append(", allowedPredictRoomIndexList: ");
                    sb.append(listLIZIZ);
                    C911390ZiQ.LIZLLL("LAI-InnerPredictFilter", StringBuilderCache.release(sb));
                    return;
                }
            }
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("predict_type", "inner_first_room_slide");
            C911790Zj4 c911790Zj4 = C911790Zj4.a;
            Intrinsics.checkNotNull(jSONObjectPutOpt);
            c911790Zj4.LIZ(jSONObjectPutOpt, null);
        }
    }

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "handle_room_params")) {
            LIZ();
        }
    }

    @Override // X.InterfaceC595702Dw
    public void onEvent(String eventName, Map<String, String> params) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, "livesdk_handle_room")) {
            LIZ();
        }
    }
}
