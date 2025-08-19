package X;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342218Xh implements InterfaceC21342018Xf {
    public final List<String> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final List<String> LJI;
    public String LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC21342018Xf
    public final String getKey() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21342018Xf
    public final String getDownloadUrl() {
        if (!LIZJ()) {
            return null;
        }
        return C21342318Xi.LJIIJJI(this);
    }

    public final boolean LIZJ() {
        if (this.LIZIZ <= 0 || this.LIZJ <= 0 || C18XM.LIZ(this.LIZ) || C20464714vi.LIZIZ(this.LIZLLL)) {
            return false;
        }
        String str = this.LIZ.get(0);
        if (C20464714vi.LIZIZ(str) && this.LIZ.size() >= 2) {
            str = this.LIZ.get(1);
            if (C20464714vi.LIZIZ(str) && this.LIZ.size() >= 3) {
                str = this.LIZ.get(2);
            }
        }
        return !C20464714vi.LIZIZ(str);
    }

    public static List<String> LIZIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt != null) {
                if (objOpt instanceof JSONObject) {
                    String strOptString = ((JSONObject) objOpt).optString("url");
                    if (!C20464714vi.LIZIZ(strOptString)) {
                        arrayList.add(strOptString);
                    }
                } else if (objOpt instanceof String) {
                    arrayList.add(objOpt);
                }
            }
        }
        return arrayList;
    }

    public static C21342218Xh LIZ(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        List<String> listLIZIZ = null;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("url_list")) == null) {
            return null;
        }
        List<String> listLIZIZ2 = LIZIZ(jSONArrayOptJSONArray);
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("uri");
        String strOptString2 = jSONObject.optString("secret_key");
        if (C20464714vi.LIZIZ(strOptString)) {
            return null;
        }
        String strOptString3 = jSONObject.optString("uri_origin");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_list_origin");
        if (jSONArrayOptJSONArray2 != null) {
            listLIZIZ = LIZIZ(jSONArrayOptJSONArray2);
        }
        jSONObject.optInt("resource_type");
        return new C21342218Xh(listLIZIZ2, iOptInt, iOptInt2, strOptString, strOptString2, listLIZIZ, strOptString3);
    }

    public C21342218Xh(List list, int i, int i2, String str, String str2, List list2, String str3) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = list2;
    }
}
