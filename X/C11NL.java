package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11NL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NL {
    public static final List<String> LIZIZ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        if (jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if ((obj instanceof String) && obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static final void LIZ(C11P6 c11p6, JSONObject obj) {
        List<String> listLIZIZ;
        List<String> listLIZIZ2;
        Intrinsics.checkNotNullParameter(c11p6, "<this>");
        Intrinsics.checkNotNullParameter(obj, "obj");
        c11p6.LJIIIIZZ = obj.optString("compressed_download_url");
        c11p6.LJIIIZ = obj.optString("micro_pkg_download_url");
        c11p6.LJIIJ = obj.optString("patch_download_url");
        JSONArray jSONArrayOptJSONArray = obj.optJSONArray("micro_pkg_backup_urls");
        List<String> listLIZIZ3 = null;
        if (jSONArrayOptJSONArray != null) {
            listLIZIZ = C11NK.LIZIZ(jSONArrayOptJSONArray);
        } else {
            listLIZIZ = null;
        }
        c11p6.LJIILIIL = listLIZIZ;
        JSONArray jSONArrayOptJSONArray2 = obj.optJSONArray("compressed_backup_urls");
        if (jSONArrayOptJSONArray2 != null) {
            listLIZIZ2 = C11NK.LIZIZ(jSONArrayOptJSONArray2);
        } else {
            listLIZIZ2 = null;
        }
        c11p6.LJIIL = listLIZIZ2;
        JSONArray jSONArrayOptJSONArray3 = obj.optJSONArray("patch_backup_urls");
        if (jSONArrayOptJSONArray3 != null) {
            listLIZIZ3 = C11NK.LIZIZ(jSONArrayOptJSONArray3);
        }
        c11p6.LJIILJJIL = listLIZIZ3;
    }
}
