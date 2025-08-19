package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.plugin.config.PluginFetchMode;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319531Fk4 {
    public static volatile C2319531Fk4 LIZIZ;
    public static final Object LIZJ = new Object();
    public static final Map<String, C2319521Fk3> LIZLLL = new ConcurrentHashMap();
    public int LIZ;

    public static C2319531Fk4 LIZ() {
        if (LIZIZ == null) {
            synchronized (LIZJ) {
                if (LIZIZ == null) {
                    LIZIZ = new C2319531Fk4();
                }
            }
        }
        return LIZIZ;
    }

    public C2319531Fk4() {
        List<Plugin> listLIZJ = Mira.LIZJ();
        if (listLIZJ != null) {
            for (Plugin plugin : listLIZJ) {
                C2319521Fk3 c2319521Fk3 = new C2319521Fk3(plugin);
                switch (plugin.n) {
                    case 2:
                        c2319521Fk3.LJII = 5;
                        break;
                    case 3:
                        c2319521Fk3.LJII = 6;
                        break;
                    case 4:
                        c2319521Fk3.LJII = 7;
                        break;
                    case 5:
                    case 7:
                        c2319521Fk3.LJII = 8;
                        break;
                    case 6:
                        c2319521Fk3.LJII = 9;
                        break;
                    case 8:
                        c2319521Fk3.LJII = 10;
                        break;
                }
                c2319521Fk3.LJI = c2319521Fk3.LJII;
                ((ConcurrentHashMap) LIZLLL).put(plugin.a, c2319521Fk3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initPluginInfo(): packageName=");
                sb.append(plugin.a);
                sb.append(", versionCode=");
                sb.append(plugin.c);
                sb.append(", previousVersionCode=");
                sb.append(c2319521Fk3.LIZJ);
                C2319721FkN.LJI(StringBuilderCache.release(sb), true);
            }
        }
    }

    public static void LJ(int i, String str) {
        C2319521Fk3 c2319521Fk3 = (C2319521Fk3) ((ConcurrentHashMap) LIZLLL).get(str);
        if (c2319521Fk3 != null) {
            c2319521Fk3.LJ = i | c2319521Fk3.LJ;
        }
    }

    public static void LIZJ(int i, JSONObject jSONObject) throws JSONException {
        PluginFetchMode pluginFetchMode;
        if (jSONObject.optBoolean("offline_mode", false)) {
            pluginFetchMode = PluginFetchMode.FROM_OFFLINE;
        } else {
            pluginFetchMode = PluginFetchMode.FROM_ONLINE;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("plugin");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("invalid_plugin");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("pre_download_plugin");
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            try {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                if (jSONObject2 != null) {
                    LIZLLL(jSONObject2, i, pluginFetchMode);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.mir.plu5", "sapluifet6", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i3);
                if (jSONObject3 != null) {
                    jSONArray.put(C2319721FkN.LIZLLL(jSONObject3).putOpt("valid", Boolean.TRUE));
                }
            }
            if (jSONArrayOptJSONArray2 != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                    JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i4);
                    if (jSONObject4 != null) {
                        jSONArray.put(C2319721FkN.LIZLLL(jSONObject4).putOpt("valid", Boolean.FALSE));
                    }
                }
            }
            if (jSONArrayOptJSONArray3 != null) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                    JSONObject jSONObject5 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray3, i5);
                    if (jSONObject5 != null) {
                        jSONArray.put(C2319721FkN.LIZLLL(jSONObject5).putOpt("download_type", 3));
                    }
                }
            }
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.putOpt("plugins", jSONArray);
            jSONObject6.putOpt("fetch_source", Integer.valueOf(i));
            jSONObject6.putOpt("launch_duration", Long.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
            C2319721FkN.LJII("mira_plugins_fetched", null, jSONObject6);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.uti.PluginLogger", "reportPluginsFetched", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void LIZIZ(int i, int i2, String str) {
        C2319521Fk3 c2319521Fk3;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZLLL;
        C2319521Fk3 c2319521Fk32 = (C2319521Fk3) concurrentHashMap.get(str);
        if (c2319521Fk32 != null) {
            int i3 = c2319521Fk32.LIZ;
            if (i3 != -1 && i3 != i) {
                if (i2 == 21000 && (c2319521Fk3 = (C2319521Fk3) concurrentHashMap.get(str)) != null) {
                    int i4 = c2319521Fk3.LIZ;
                    c2319521Fk3.LIZJ = i4;
                    Keva keva = C459580HtR.LIZ;
                    if (!TextUtils.isEmpty(str)) {
                        Keva keva2 = C459580HtR.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PREVIOUS_VERSION_");
                        sb.append(str);
                        keva2.storeInt(StringBuilderCache.release(sb), i4);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setPreviousVersionCode in refreshPluginInfo(): packageName=");
                    sb2.append(str);
                    sb2.append(", versionCode=");
                    sb2.append(i);
                    sb2.append(", previousVersionCode=");
                    sb2.append(c2319521Fk3.LIZJ);
                    C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
                    if (c2319521Fk3.LJII != 10) {
                        c2319521Fk3.LIZ = i;
                        c2319521Fk3.LIZ(i2);
                        return;
                    }
                    return;
                }
                return;
            }
            c2319521Fk32.LIZ(i2);
        }
    }

    public static void LIZLLL(JSONObject jSONObject, int i, PluginFetchMode pluginFetchMode) {
        int i2;
        String string = JSONObjectProtectorUtils.getString(jSONObject, "packagename");
        C2319521Fk3 c2319521Fk3 = (C2319521Fk3) ((ConcurrentHashMap) LIZLLL).get(string);
        if (c2319521Fk3 == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("versioncode", -1);
        c2319521Fk3.LIZIZ = iOptInt;
        c2319521Fk3.LIZLLL |= i;
        if (iOptInt != -1 && ((i2 = c2319521Fk3.LIZ) == -1 || i2 == iOptInt)) {
            c2319521Fk3.LIZ = iOptInt;
        }
        if (c2319521Fk3.LIZ == iOptInt) {
            c2319521Fk3.LJII = 1;
        }
        LocalTest.get().saveValidPluginInfoFetched(jSONObject, i, pluginFetchMode.getCode());
        PluginStateRegistry pluginStateRegistry = PluginStateRegistry.LIZ;
        PluginStateRegistry.LIZJ(string);
    }
}
