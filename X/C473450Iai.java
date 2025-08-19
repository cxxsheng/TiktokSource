package X;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Iai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473450Iai {
    public static final C473450Iai LIZ = new C473450Iai();

    public final synchronized List<C473460Iaj> LIZ() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(IMg…ass.java).hostApplication");
        JSONArray jSONArray = new JSONArray(BdpAppKVUtil.getInstance().getProcessSafeSp(hostApplication, "sp_sc").getString("installed_games", "[]"));
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                C473460Iaj c473460IajLIZ = C473440Iah.LIZ(jSONObjectOptJSONObject);
                Intrinsics.checkNotNull(c473460IajLIZ);
                arrayList.add(c473460IajLIZ);
            }
        }
        BdpLogger.d("ScGameInfoCenter", "getInstalledGameList: ", arrayList);
        return arrayList;
    }

    public static void LIZJ(List list) throws JSONException {
        Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(IMg…ass.java).hostApplication");
        SharedPreferences processSafeSp = BdpAppKVUtil.getInstance().getProcessSafeSp(hostApplication, "sp_sc");
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C473460Iaj c473460Iaj = (C473460Iaj) it.next();
            c473460Iaj.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", c473460Iaj.LIZ);
            jSONObject.put("appName", c473460Iaj.LIZIZ);
            jSONObject.put("appIcon", c473460Iaj.LIZJ);
            jSONObject.put("version", c473460Iaj.LIZLLL);
            jSONObject.put("versionType", c473460Iaj.LJ);
            jSONObject.put(MiPushMessage.KEY_EXTRA, c473460Iaj.LJFF);
            jSONArray.put(jSONObject);
        }
        processSafeSp.edit().putString("installed_games", jSONArray.toString()).apply();
    }

    public final synchronized void LIZIZ(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        List<C473460Iaj> listLIZ = LIZ();
        Iterator it = ((ArrayList) listLIZ).iterator();
        C473460Iaj c473460Iaj = null;
        while (it.hasNext()) {
            C473460Iaj c473460Iaj2 = (C473460Iaj) it.next();
            if (TextUtils.equals(gameId, c473460Iaj2.LIZ)) {
                c473460Iaj = c473460Iaj2;
            }
        }
        if (c473460Iaj != null) {
            ((ArrayList) listLIZ).remove(c473460Iaj);
            BdpLogger.d("ScGameInfoCenter", "onGameUninstalled, ", c473460Iaj);
            LIZ.getClass();
            LIZJ(listLIZ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        BdpLogger.d("ScGameInfoCenter", "gameId not found,not need to uninstall ,", gameId);
    }
}
