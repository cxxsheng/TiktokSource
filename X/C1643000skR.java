package X;

import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0skR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643000skR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ() {
        LIZJ(0, C1640780sgr.LIZ("ttlive_get_effect_sdk_version_status"), new JSONObject());
    }

    public static void LIZJ(int i, String str, JSONObject jSONObject) throws JSONException {
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(i);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = jSONObject.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(str, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    @JvmStatic
    public static final void LIZ(Integer num, Long l, Long l2, String str) throws JSONException {
        long jLongValue;
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C946760adT.LIZIZ(jSONObject, "asset_id", Long.valueOf(jLongValue));
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        C946760adT.LIZIZ(jSONObject, "download_assets_from", Long.valueOf(jLongValue2));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C946760adT.LIZIZ(jSONObject, "error_code", Integer.valueOf(iIntValue));
        if (str == null) {
            str = "";
        }
        C946760adT.LIZIZ(jSONObject, "error_msg", str);
        LIZJ(1, C1640780sgr.LIZ("ttlive_download_befview_resource_status"), jSONObject);
        LIZJ(1, C1640780sgr.LIZIZ("ttlive_download_befview_resource_status"), jSONObject);
    }
}
