package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.container.prefetch.IPrefetchNetworkApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455840HnP implements INetworkExecutor {
    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(String str, Map<String, String> map, INetworkExecutor.Callback callback) {
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, INetworkExecutor.Callback callback) {
    }

    public static RequestContext LIZ(Map map) throws NumberFormatException {
        if (map != null) {
            try {
                long j = Long.parseLong((String) map.get("timeout"));
                if (j > 0) {
                    RequestContext requestContext = new RequestContext();
                    requestContext.timeout_connect = j;
                    requestContext.timeout_read = j;
                    requestContext.timeout_write = j;
                    return requestContext;
                }
                return null;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.pre3.PrefetchNetworkConfig", "buildRequestContext", "java/lang/NumberFormatException", ProfileManager.VERSION);
                e.getMessage();
                return null;
            }
        }
        return null;
    }

    public static List LIZIZ(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(String str, Map<String, String> map, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) {
        String strLJFF = C602202Gj.LJFF(str);
        ((IPrefetchNetworkApi) RetrofitUtils.createSsService(strLJFF, IPrefetchNetworkApi.class)).fetchGet(LuckyCatConfigManager.getInstance().addCommonParams(strLJFF, true), z, LIZIZ(map), null, LIZ(map2)).enqueue(new C457340Hpp(this, callback));
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) throws JSONException {
        String string;
        String strLJFF = C602202Gj.LJFF(str);
        C457340Hpp c457340Hpp = new C457340Hpp(this, callback);
        IPrefetchNetworkApi iPrefetchNetworkApi = (IPrefetchNetworkApi) RetrofitUtils.createSsService(strLJFF, IPrefetchNetworkApi.class);
        if (str2.contains("application/x-www-form-urlencoded")) {
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(strLJFF, true);
            List<Header> listLIZIZ = LIZIZ(map);
            TreeMap treeMap = new TreeMap();
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        string = JSONObjectProtectorUtils.getString(jSONObject, next);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.pre3.PrefetchNetworkConfig", "jsonObjectToSortedMap", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        string = null;
                    }
                    treeMap.put(next, string);
                }
            }
            iPrefetchNetworkApi.fetchPost(strAddCommonParams, z, listLIZIZ, treeMap, LIZ(map2)).enqueue(c457340Hpp);
            return;
        }
        if (str2.contains("application/json")) {
            iPrefetchNetworkApi.fetchPost(LuckyCatConfigManager.getInstance().addCommonParams(strLJFF, true), z, LIZIZ(map), new TypedByteArray(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), new String[0]), LIZ(map2)).enqueue(c457340Hpp);
        }
    }
}
