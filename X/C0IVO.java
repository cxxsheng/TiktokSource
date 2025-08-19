package X;

import android.net.Uri;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IVO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVO {
    public static final C0IVP LIZ = new C0IVP();
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();

    public static String LIZ(String str) {
        String host = Uri.parse(str).getHost();
        if (host == null) {
            return "";
        }
        return host;
    }

    public static ArrayList LIZIZ(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("jsb_list");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
            Intrinsics.checkNotNull(string);
            if (StringsKt__StringsJVMKt.startsWith$default(string, "ofg.", false, 2, null)) {
                String strSubstring = string.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
            } else {
                arrayList.add(string);
            }
        }
        return arrayList;
    }
}
