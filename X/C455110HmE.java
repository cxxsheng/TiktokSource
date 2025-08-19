package X;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;

/* renamed from: X.0HmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455110HmE {
    public static final String[] LJFF = {"com.ss.android.article.news", "com.ss.android.ugc.aweme", "com.dragon.read", "ro.com.ss.android.article.news", "ro.com.ss.android.ugc.aweme", "ro.com.dragon.read"};
    public boolean LIZ;
    public String LIZIZ = "key_has_report_preinstall_file_list";
    public final ArrayList<String> LIZJ = new ArrayList<>();
    public ArrayList<String> LIZLLL = new ArrayList<>();
    public final ArrayList<String> LJ = new ArrayList<>();

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        File file = new File(str);
        String parent = file.getParent();
        if (!file.exists() || TextUtils.isEmpty(parent)) {
            return "";
        }
        return parent;
    }

    public static ArrayList<String> LIZIZ(JSONArray jSONArray) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C455110HmE LIZJ(org.json.JSONObject r12) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455110HmE.LIZJ(org.json.JSONObject):X.0HmE");
    }
}
