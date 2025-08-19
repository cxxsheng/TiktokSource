package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NYP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYP {
    public static final JSONObject LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (!(activity instanceof C0NYR)) {
            return C0NYJ.LIZ.get(Integer.valueOf(activity.hashCode()));
        }
        return C337620D5h.LJIJI(LJ(activity));
    }

    public static final String LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (!(activity instanceof C0NYR)) {
            return String.valueOf(C0NYJ.LIZ.get(Integer.valueOf(activity.hashCode())));
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            return intent.getStringExtra("entrance_info");
        }
        return null;
    }

    public static final HashMap<String, String> LJFF(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    public static final void LIZJ(Activity activity, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (activity != null && (jSONObjectLIZLLL = LIZLLL(activity)) != null) {
            LIZIZ(jSONObject, jSONObjectLIZLLL, false);
        }
    }

    public static final void LIZ(FragmentActivity fragmentActivity, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObjectLIZLLL = LIZLLL(fragmentActivity);
        if (jSONObjectLIZLLL == null) {
            jSONObjectLIZLLL = new JSONObject();
        }
        if (!jSONObjectLIZLLL.has("live_guide_store")) {
            jSONObjectLIZLLL.putOpt("live_guide_store", value);
            if (!(fragmentActivity instanceof C0NYR)) {
                C0NYJ.LIZ.put(Integer.valueOf(fragmentActivity.hashCode()), jSONObjectLIZLLL);
                return;
            }
            Intent intent = fragmentActivity.getIntent();
            if (intent == null) {
                return;
            }
            intent.putExtra("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
        }
    }

    public static final void LJI(Intent intent, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (str != null) {
            intent.putExtra("entrance_info", str);
        }
        if (jSONObject != null) {
            intent.putExtra("ec_shop_inner_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public static final void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next) || (string = JSONObjectProtectorUtils.getString(jSONObject, next)) == null || StringsKt__StringsKt.isBlank(string) || z) {
                    jSONObject.putOpt(next, jSONObject2.get(next));
                }
            }
        }
    }
}
