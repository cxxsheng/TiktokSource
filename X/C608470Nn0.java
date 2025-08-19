package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Nn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608470Nn0 {
    public static final JSONObject LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (!(activity instanceof InterfaceC612190Nt0)) {
            return C608830Nna.LIZ.get(Integer.valueOf(activity.hashCode()));
        }
        return C337620D5h.LJIJI(LIZLLL(activity));
    }

    public static final String LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (!(activity instanceof InterfaceC612190Nt0)) {
            return String.valueOf(C608830Nna.LIZ.get(Integer.valueOf(activity.hashCode())));
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            return intent.getStringExtra("entrance_info");
        }
        return null;
    }

    public static final HashMap<String, String> LJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    public static final void LIZIZ(Activity activity, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLIZJ;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (activity != null && (jSONObjectLIZJ = LIZJ(activity)) != null) {
            LIZ(jSONObject, jSONObjectLIZJ);
        }
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next) || (strOptString = jSONObject.optString(next)) == null || StringsKt__StringsKt.isBlank(strOptString)) {
                    jSONObject.putOpt(next, jSONObject2.opt(next));
                }
            }
        }
    }

    public static final void LJFF(Intent intent, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (str != null) {
            intent.putExtra("entrance_info", str);
        }
        if (jSONObject != null) {
            intent.putExtra("ec_shop_inner_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
