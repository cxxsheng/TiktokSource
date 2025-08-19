package X;

import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11JU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11JU {
    public static final /* synthetic */ int LIZIZ = 0;
    public final JSONObject LIZ;

    public C11JU(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public final void LIZ(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject2 = this.LIZ;
        C557140LmP.LIZ(jSONObject2, "client_duration", Long.valueOf(System.currentTimeMillis() - jSONObject2.optLong("client_base_time")));
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C557140LmP.LIZ(jSONObject2, next, jSONObject.opt(next));
            }
        }
        CJHelper.LIZ().onEventV3(eventName, jSONObject2);
    }
}
