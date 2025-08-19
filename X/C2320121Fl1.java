package X;

import O.O;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320121Fl1 {
    public static JSONArray LIZJ() {
        List<Plugin> listLJII = C458010Hqu.LIZIZ().LJII();
        Map<String, C21716119s4> preDownloadedPluginMap = PreDownloadManager.getInstance().getPreDownloadedPluginMap();
        ArrayList arrayList = (ArrayList) listLJII;
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Plugin plugin = (Plugin) it.next();
                if (plugin != null) {
                    try {
                        jSONArray.put(LIZIZ(plugin, preDownloadedPluginMap.get(plugin.a)));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.ht.PluginDownloadInfoHelper", "getPluginsInfoJSONObject", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            return jSONArray;
        }
        return null;
    }

    public static String LIZ(JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        jSONObject.put("plugin", jSONArray);
        jSONObject.put("auto_request", true);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static String LJFF(String str) {
        SharedPreferences sharedPreferences = C458990HsU.LIZJ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Backup_MD5_");
        sb.append(str);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), "");
        if (!TextUtils.isEmpty(string)) {
            String strLIZJ = C458640Hrv.LIZJ(str);
            if (!new File(strLIZJ).exists()) {
                C458990HsU.LIZJ().LJIIJ(str, "");
                String str2 = String.format("check backup dir, but there is no file!!! name = %s , path = %s", str, strLIZJ);
                MiraLogger.LIZIZ("DiffPatchInfo", str2, null);
                RuntimeException runtimeException = new RuntimeException(str2);
                C2319741FkP.LIZ().getClass();
                C2319741FkP.LIZJ.LIZJ(12221, str, -1, -1L, -1, runtimeException, System.currentTimeMillis(), -1, null, null);
                return "";
            }
        }
        return string;
    }

    public static String LJ(String str, String str2) {
        try {
            URI uri = new URI(str);
            return new URI(uri.getScheme(), uri.getUserInfo(), str2, uri.getPort(), uri.getPath(), uri.getQuery(), uri.getFragment()).toString();
        } catch (URISyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.ht.PluginDownloadInfoHelper", "replaceHost", "java/net/URISyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static JSONObject LIZIZ(Plugin plugin, C21716119s4 c21716119s4) throws JSONException {
        String strLJ;
        try {
            int iLJIIIZ = plugin.LJIIIZ();
            JSONObject jSONObject = new JSONObject();
            String str = plugin.a;
            jSONObject.putOpt("packagename", str);
            jSONObject.putOpt("versioncode", Integer.valueOf(iLJIIIZ));
            jSONObject.putOpt("maxversion", Integer.valueOf(plugin.k));
            jSONObject.putOpt("minversion", Integer.valueOf(plugin.j));
            if (iLJIIIZ < 0) {
                strLJ = LJFF(str);
                MiraLogger.LIZIZ("PluginDownloadInfoHelper", O.C("getBackupPluginMd5Extend,md5=", strLJ), null);
            } else {
                strLJ = C458990HsU.LIZJ().LJ(iLJIIIZ, str);
                MiraLogger.LIZIZ("PluginDownloadInfoHelper", O.C("getInstalledPluginMd5Extend,md5=", strLJ), null);
                if (TextUtils.isEmpty(strLJ)) {
                    strLJ = plugin.LJIIJ();
                    MiraLogger.LIZIZ("PluginDownloadInfoHelper", O.C("getInstalledMaxVersionMd5,md5=", strLJ), null);
                }
            }
            if (!TextUtils.isEmpty(strLJ)) {
                strLJ = strLJ.toLowerCase();
            }
            jSONObject.putOpt("md5", strLJ);
            C2319901Fkf.LIZJ.LJIIIIZZ();
            jSONObject.putOpt("alg", 2);
            if (c21716119s4 != null) {
                jSONObject.put("pre_download_versioncode", c21716119s4.LIZIZ);
                return jSONObject;
            }
            jSONObject.put("pre_download_versioncode", -1);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.ht.PluginDownloadInfoHelper", "getPluginInfoJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static C2320221FlB LIZLLL(JSONObject jSONObject, boolean z) {
        int iOptInt;
        boolean z2;
        C2320221FlB c2320221FlB = new C2320221FlB();
        c2320221FlB.LIZ = jSONObject.optString("packagename");
        c2320221FlB.LIZIZ = jSONObject.optInt("versioncode");
        c2320221FlB.LIZJ = jSONObject.optString("url");
        c2320221FlB.LJ = jSONObject.optString("md5");
        c2320221FlB.LJFF = jSONObject.optString("sha256");
        c2320221FlB.LJI = jSONObject.optInt("Order");
        c2320221FlB.LJII = jSONObject.optBoolean(BuiltinFetcher.BUILTIN_DIR);
        c2320221FlB.LJIIIIZZ = jSONObject.optBoolean("revert");
        boolean z3 = true;
        c2320221FlB.LJIIIZ = jSONObject.optBoolean("wifionly", true);
        if (!z) {
            c2320221FlB.LJIIJ = jSONObject.optInt("clientversion_min", 0);
            c2320221FlB.LJIIJJI = jSONObject.optInt("clientversion_max", UserPublishActiveness.INVALID_VALUE);
            iOptInt = jSONObject.optInt("download_type", 0);
        } else {
            c2320221FlB.LJIIJ = jSONObject.optInt("pre_download_clientversion_min", 0);
            c2320221FlB.LJIIJJI = jSONObject.optInt("pre_download_clientversion_max", UserPublishActiveness.INVALID_VALUE);
            iOptInt = 3;
        }
        if (iOptInt == 2) {
            iOptInt = 1;
        }
        c2320221FlB.LJIIL = iOptInt;
        if (c2320221FlB.LJIIJJI == 0) {
            c2320221FlB.LJIIJJI = UserPublishActiveness.INVALID_VALUE;
        }
        c2320221FlB.LIZLLL = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("backup_urls");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                ((ArrayList) c2320221FlB.LIZLLL).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
        }
        if (jSONObject.has("diff_package_info")) {
            c2320221FlB.LJIILIIL = new C2320171Fl6(c2320221FlB, JSONObjectProtectorUtils.getJSONObject(jSONObject, "diff_package_info"));
        }
        c2320221FlB.LJIILL = jSONObject.optInt("is_hit_libra", 0);
        String strLIZ = C2319901Fkf.LIZJ.LIZ();
        String strLJI = C2319901Fkf.LIZJ.LJI();
        if (c2320221FlB.LJIILL == 1 && !TextUtils.isEmpty(strLIZ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c2320221FlB.LJIILL != 2 || TextUtils.isEmpty(strLJI)) {
            z3 = false;
        }
        if (!z2) {
            if (z3) {
            }
            C2319901Fkf.LIZJ.LJIIJ(c2320221FlB);
            return c2320221FlB;
        }
        strLJI = strLIZ;
        String strLJ = LJ(c2320221FlB.LIZJ, strLJI);
        if (strLJ != null) {
            c2320221FlB.LIZJ = strLJ;
        }
        for (int i2 = 0; i2 < ((ArrayList) c2320221FlB.LIZLLL).size(); i2++) {
            String strLJ2 = LJ((String) ((ArrayList) c2320221FlB.LIZLLL).get(i2), strLIZ);
            if (strLJ2 != null) {
                ((ArrayList) c2320221FlB.LIZLLL).set(i2, strLJ2);
            }
        }
        C2319901Fkf.LIZJ.LJIIJ(c2320221FlB);
        return c2320221FlB;
    }
}
