package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2331041G6h {
    public static C2331031G6g LIZ(String str) {
        C2331031G6g c2331031G6g = new C2331031G6g();
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("{}", str)) {
            JSONObject jSONObject = new JSONObject(str);
            c2331031G6g.LIZ = jSONObject.optString("hostAppVersion");
            HashSet hashSet = new HashSet();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("patchRecordInfoSet");
            if (jSONArrayOptJSONArray == null) {
                return c2331031G6g;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                C2331051G6i c2331051G6i = new C2331051G6i();
                c2331051G6i.LIZJ = jSONObject2.optBoolean("hasJavaPatch");
                c2331051G6i.LJFF = jSONObject2.optBoolean("hasSoLibraries");
                c2331051G6i.LJIIJJI = jSONObject2.optString("hostAppVersion");
                c2331051G6i.LIZIZ = jSONObject2.optString("installDirPath");
                c2331051G6i.LJIIL = jSONObject2.optBoolean("isAsyncLoad", true);
                c2331051G6i.LJIILIIL = jSONObject2.optBoolean("isSupportSubProcess", false);
                c2331051G6i.LJ = jSONObject2.optString("javaPatchFilePath");
                c2331051G6i.LJIIJ = jSONObject2.optString("patchId");
                c2331051G6i.LJIIIIZZ = jSONObject2.optString("patchMd5");
                c2331051G6i.LJIIIZ = jSONObject2.optString("patchVersion");
                c2331051G6i.LJII = jSONObject2.optString("soInfoFilePath");
                c2331051G6i.LJIILJJIL = jSONObject2.optJSONObject("extraInfo");
                hashSet.add(c2331051G6i);
            }
            c2331031G6g.LIZIZ = hashSet;
        }
        return c2331031G6g;
    }

    public static String LIZIZ(C2331031G6g c2331031G6g) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(c2331031G6g.LIZ())) {
            jSONObject.putOpt("hostAppVersion", c2331031G6g.LIZ());
        }
        Set<C2331051G6i> setLIZIZ = c2331031G6g.LIZIZ();
        if (setLIZIZ.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (C2331051G6i c2331051G6i : setLIZIZ) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("hostAppVersion", c2331051G6i.LJIIJJI);
                jSONObject2.putOpt("hasJavaPatch", Boolean.valueOf(c2331051G6i.LIZJ));
                jSONObject2.putOpt("hasSoLibraries", Boolean.valueOf(c2331051G6i.LJFF));
                jSONObject2.putOpt("installDirPath", C2330971G6a.LIZ(c2331051G6i.LIZIZ));
                jSONObject2.putOpt("isAsyncLoad", Boolean.valueOf(c2331051G6i.LJIIL));
                jSONObject2.putOpt("isSupportSubProcess", Boolean.valueOf(c2331051G6i.LJIILIIL));
                jSONObject2.putOpt("javaPatchFilePath", C2330971G6a.LIZ(c2331051G6i.LJ));
                jSONObject2.putOpt("patchId", c2331051G6i.LJIIJ);
                jSONObject2.putOpt("patchMd5", c2331051G6i.LJIIIIZZ);
                jSONObject2.putOpt("patchVersion", c2331051G6i.LJIIIZ);
                jSONObject2.putOpt("soInfoFilePath", C2330971G6a.LIZ(c2331051G6i.LJII));
                jSONObject2.putOpt("extraInfo", c2331051G6i.LJIILJJIL);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("patchRecordInfoSet", jSONArray);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
