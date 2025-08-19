package X;

import com.bytedance.android.xr.interaction.model.DataMessgae;
import com.bytedance.android.xr.interaction.model.OpSendState;
import com.bytedance.android.xr.interaction.model.OperationPullRequest;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822740xQL {
    public static final Map<Long, Long> LIZ = new LinkedHashMap();

    public static void LIZJ(OperationPullRequest request, long j) {
        Intrinsics.checkNotNullParameter(request, "request");
        C1821040xNb.LIZ(C1821040xNb.LIZ, "/maya/interaction/pull/v1/", null, null, null, null, null, null, request.getRoomIds().toString(), null, null, null, null, null, null, null, null, null, ProfileManager.VERSION, Long.valueOf(System.currentTimeMillis() - j), 1703806);
    }

    public static void LIZ(OperationRequest request, DataMessgae dataMessage, long j, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(dataMessage, "dataMessage");
        C1821040xNb c1821040xNb = C1821040xNb.LIZ;
        long sequenceId = request.getSequenceId();
        int businessId = request.getBusinessId();
        int businessMethod = request.getBusinessMethod();
        String strValueOf = String.valueOf(request.getRoomId());
        String string = request.getToUserIds().toString();
        String strValueOf2 = String.valueOf(dataMessage.getType());
        String panel = dataMessage.getPanel();
        String resourceId = dataMessage.getResourceId();
        String effectId = dataMessage.getEffectId();
        Long originSequenceId = dataMessage.getOriginSequenceId();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1821040xNb.LIZ(c1821040xNb, "/maya/interaction/operate/v1/", Long.valueOf(sequenceId), Integer.valueOf(businessId), Integer.valueOf(businessMethod), null, null, strValueOf, null, null, string, strValueOf2, panel, resourceId, effectId, originSequenceId, null, null, str, Long.valueOf(jCurrentTimeMillis), 1671600);
    }

    public static void LIZIZ(OperationRequest operationRequest, OpSendState sendState, Integer num, int i) throws JSONException {
        int i2;
        if ((i & 4) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(operationRequest, "operationRequest");
        Intrinsics.checkNotNullParameter(sendState, "sendState");
        C1821040xNb c1821040xNb = C1821040xNb.LIZ;
        Long lValueOf = Long.valueOf(operationRequest.getSequenceId());
        Integer numValueOf = Integer.valueOf(operationRequest.getBusinessId());
        Integer numValueOf2 = Integer.valueOf(operationRequest.getBusinessMethod());
        String state = sendState.getSTATE();
        String strValueOf = String.valueOf(operationRequest.getRoomId());
        if (operationRequest.getBusinessMethod() == XRStickerBusinessMethod.OTHER.getValue()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        Integer numValueOf3 = Integer.valueOf(i2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        c1821040xNb.getClass();
        if (lValueOf != null) {
            try {
                jSONObject.put("operation_id", lValueOf.longValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.int21", "lint8dev1ope", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (numValueOf != null) {
            jSONObject.put("business_id", numValueOf.intValue());
        }
        if (numValueOf2 != null) {
            jSONObject.put("business_method", numValueOf2.intValue());
        }
        if (state != null) {
            jSONObject.put("send_state", state);
        }
        if (strValueOf != null) {
            jSONObject.put("room_id", strValueOf);
        }
        if (num != null) {
            jSONObject.put("error_code", num.intValue());
        }
        if (numValueOf3 != null) {
            jSONObject.put("need_reply", numValueOf3.intValue());
        }
        C1821040xNb.LIZIZ(c1821040xNb, "interaction_dev_operate", jSONObject, jSONObject2);
        LIZ.put(Long.valueOf(operationRequest.getSequenceId()), Long.valueOf(System.currentTimeMillis()));
    }
}
