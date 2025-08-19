package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C0B, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0B {
    @JvmStatic
    public static C1C0C LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C1C0C c1c0c = new C1C0C(json);
        Boolean boolValueOf = null;
        c1c0c.LIZ = json.optString("pageCode", null);
        c1c0c.LIZIZ = json.optString("code", null);
        c1c0c.LIZJ = json.optString(MiPushMessage.KEY_TITLE, null);
        c1c0c.LIZLLL = json.optString("subTitle", null);
        c1c0c.LJ = json.optString(MiPushMessage.KEY_CONTENT, null);
        if (json.has("included")) {
            boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "included"));
        }
        c1c0c.LJFF = boolValueOf;
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("enableValue");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
            c1c0c.LJI = arrayList;
        }
        JSONArray jSONArrayOptJSONArray2 = json.optJSONArray("titleKeyWords");
        if (jSONArrayOptJSONArray2 != null) {
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList2.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i2));
            }
            c1c0c.LJII = arrayList2;
        }
        return c1c0c;
    }
}
