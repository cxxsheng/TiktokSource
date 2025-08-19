package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Fkz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320101Fkz {
    public static final C2270681DnT LIZ = new InterfaceC789150Uqk() { // from class: X.1DnT
        @Override // X.InterfaceC789150Uqk
        public final void onFailed(String str, boolean z) {
        }

        @Override // X.InterfaceC789150Uqk
        public final /* synthetic */ void onFailed(String str, boolean z, int i) {
        }

        @Override // X.InterfaceC789150Uqk
        public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
            C789140Uqj.LIZ(this, str, z, i);
        }

        @Override // X.InterfaceC789150Uqk
        public final void onSuccess(String str, boolean z) {
        }

        @Override // X.InterfaceC789150Uqk
        public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
            C789140Uqj.LIZIZ(this, str, z);
        }
    };
    public static final C2270691DnU LIZIZ = new InterfaceC1301440jrX() { // from class: X.1DnU
        @Override // X.InterfaceC1301440jrX
        public final void onDownloadProgressUpdate(int i) {
        }
    };

    public static boolean LIZ(int i, String str) {
        if (C2319651FkG.LJ(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch single plugin config: ");
        sb.append(str);
        C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        C2319531Fk4.LIZ().LIZ = i;
        C1289440jYB.LIZ(i, str, "start");
        C2320111Fl0 c2320111Fl0LJ = C2320111Fl0.LJ();
        c2320111Fl0LJ.getClass();
        try {
            Plugin pluginLJII = C457880Hqh.LJII(str);
            if (pluginLJII == null || pluginLJII.n >= 8) {
                return false;
            }
            Long l = (Long) ((ConcurrentHashMap) c2320111Fl0LJ.LJ).get(str);
            if (l != null && System.currentTimeMillis() - l.longValue() < 5000) {
                return false;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Plugin pluginLJII2 = C457880Hqh.LJII(str);
                if (pluginLJII2 != null) {
                    jSONArray.put(C2320121Fl1.LIZIZ(pluginLJII2, null));
                    jSONObject.put("plugin", jSONArray);
                    jSONObject.put("auto_request", false);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            }
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes();
            if (bytes == null) {
                return false;
            }
            String strLJFF = C2319901Fkf.LIZJ.LJFF(bytes);
            if (TextUtils.isEmpty(strLJFF)) {
                return false;
            }
            JSONArray jSONArrayOptJSONArray = JSONObjectProtectorUtils.getJSONObject(new JSONObject(strLJFF), "data").optJSONArray("plugin");
            ((ConcurrentHashMap) c2320111Fl0LJ.LJ).put(str, Long.valueOf(System.currentTimeMillis()));
            if (jSONArrayOptJSONArray.length() < 1) {
                return false;
            }
            C2320221FlB c2320221FlBLIZLLL = C2320121Fl1.LIZLLL(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0), false);
            if (c2320221FlBLIZLLL.LJII || c2320221FlBLIZLLL.LJIIIIZZ) {
                return false;
            }
            synchronized (c2320111Fl0LJ) {
                if (!C2320111Fl0.LJIIIZ(c2320221FlBLIZLLL, c2320111Fl0LJ.LIZLLL, false)) {
                    C2320111Fl0.LJIIIZ(c2320221FlBLIZLLL, c2320111Fl0LJ.LJFF, true);
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.ht.ServerPluginConfigManager", "hasNewPlugin", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
