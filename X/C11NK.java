package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11NK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NK {
    public static final List<String> LIZIZ(JSONArray jSONArray) {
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

    public static final void LIZ(C11P3 c11p3, JSONObject obj) {
        List<String> listLIZIZ;
        List<String> listLIZIZ2;
        Intrinsics.checkNotNullParameter(c11p3, "<this>");
        Intrinsics.checkNotNullParameter(obj, "obj");
        c11p3.LJIIJ = obj.optString("compressed_download_url");
        c11p3.LJIIJJI = obj.optString("micro_pkg_download_url");
        c11p3.LJIIL = obj.optString("patch_download_url");
        JSONArray jSONArrayOptJSONArray = obj.optJSONArray("micro_pkg_backup_urls");
        List<String> listLIZIZ3 = null;
        if (jSONArrayOptJSONArray != null) {
            listLIZIZ = LIZIZ(jSONArrayOptJSONArray);
        } else {
            listLIZIZ = null;
        }
        c11p3.LJIILL = listLIZIZ;
        JSONArray jSONArrayOptJSONArray2 = obj.optJSONArray("compressed_backup_urls");
        if (jSONArrayOptJSONArray2 != null) {
            listLIZIZ2 = LIZIZ(jSONArrayOptJSONArray2);
        } else {
            listLIZIZ2 = null;
        }
        c11p3.LJIILJJIL = listLIZIZ2;
        JSONArray jSONArrayOptJSONArray3 = obj.optJSONArray("patch_backup_urls");
        if (jSONArrayOptJSONArray3 != null) {
            listLIZIZ3 = LIZIZ(jSONArrayOptJSONArray3);
        }
        c11p3.LJIILLIIL = listLIZIZ3;
    }
}
