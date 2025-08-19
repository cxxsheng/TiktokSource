package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15S3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15S3 {
    public static void LIZ(C20562315Ri c20562315Ri, String event, String entranceType, Map params, String btmId, View view, int i) {
        boolean z;
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 64) != 0) {
            btmId = "";
        }
        if ((i & 128) != 0) {
            view = null;
        }
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        params.put("entrance_type", entranceType);
        SlcCommonAction slcCommonAction = new SlcCommonAction(ActionType.TRACKER.getType(), MapsKt__MapsKt.mapOf(TuplesKt.to("event_name", event), TuplesKt.to("params", params), TuplesKt.to("allow_duplicate", Boolean.valueOf(z)), TuplesKt.to("report_type", 0), TuplesKt.to("btm_id", btmId)));
        if (c20562315Ri != null) {
            c20562315Ri.LIZ(new C20562215Rh(slcCommonAction, view, 12));
        }
    }
}
