package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G71, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1G71 {
    public static C1G7L LIZ(String str) {
        C1G7L c1g7l = new C1G7L();
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("{}", str)) {
            JSONObject jSONObject = new JSONObject(str);
            c1g7l.LIZ = jSONObject.optString("hostAppVersion");
            HashSet hashSet = new HashSet();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("patchRecordInfoSet");
            if (jSONArrayOptJSONArray == null) {
                return c1g7l;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                C1G7C c1g7c = new C1G7C();
                c1g7c.LIZIZ = jSONObject2.optBoolean("hasJavaPatch");
                c1g7c.LIZLLL = jSONObject2.optBoolean("hasSoLibraries");
                c1g7c.LJIIJ = jSONObject2.optString("hostAppVersion");
                c1g7c.LIZ = new File(jSONObject2.optString("installDirPath"));
                c1g7c.LJIIJJI = jSONObject2.optBoolean("isAsyncLoad", true);
                c1g7c.LJIIL = jSONObject2.optBoolean("isSupportSubProcess", false);
                c1g7c.LIZJ = new File(jSONObject2.optString("javaPatchRootDirPath"));
                c1g7c.LJIIIZ = jSONObject2.optString("patchId");
                c1g7c.LJII = jSONObject2.optString("issueId");
                c1g7c.LJI = jSONObject2.optString("patchMd5");
                c1g7c.LJIIIIZZ = jSONObject2.optString("patchVersion");
                c1g7c.LJFF = new File(jSONObject2.optString("soInfoFilePath"));
                hashSet.add(c1g7c);
            }
            c1g7l.LIZIZ = hashSet;
        }
        return c1g7l;
    }

    public static String LIZIZ(C1G7L c1g7l) throws JSONException {
        String absolutePath;
        String absolutePath2;
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(c1g7l.LIZ())) {
            jSONObject.putOpt("hostAppVersion", c1g7l.LIZ());
        }
        Set<C1G7C> setLIZIZ = c1g7l.LIZIZ();
        if (setLIZIZ.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (C1G7C c1g7c : setLIZIZ) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("hostAppVersion", c1g7c.LJIIJ);
                jSONObject2.putOpt("hasJavaPatch", Boolean.valueOf(c1g7c.LIZIZ));
                jSONObject2.putOpt("hasSoLibraries", Boolean.valueOf(c1g7c.LIZLLL));
                File file = c1g7c.LIZ;
                String absolutePath3 = "";
                if (file == null) {
                    absolutePath = "";
                } else {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObject2.putOpt("installDirPath", absolutePath);
                jSONObject2.putOpt("isAsyncLoad", Boolean.valueOf(c1g7c.LJIIJJI));
                jSONObject2.putOpt("isSupportSubProcess", Boolean.valueOf(c1g7c.LJIIL));
                File file2 = c1g7c.LIZJ;
                if (file2 == null) {
                    absolutePath2 = "";
                } else {
                    absolutePath2 = file2.getAbsolutePath();
                }
                jSONObject2.putOpt("javaPatchRootDirPath", absolutePath2);
                jSONObject2.putOpt("patchId", c1g7c.LJIIIZ);
                jSONObject2.putOpt("issueId", c1g7c.LJII);
                jSONObject2.putOpt("patchMd5", c1g7c.LJI);
                jSONObject2.putOpt("patchVersion", c1g7c.LJIIIIZZ);
                File file3 = c1g7c.LJFF;
                if (file3 != null) {
                    absolutePath3 = file3.getAbsolutePath();
                }
                jSONObject2.putOpt("soInfoFilePath", absolutePath3);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("patchRecordInfoSet", jSONArray);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
