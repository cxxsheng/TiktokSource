package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.container.bullet.prefetch.ILuckyCatBulletPrefetchNetworkApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455850HnQ implements INetworkExecutor {
    public static RequestContext LIZ(Map map) throws NumberFormatException {
        if (map == null) {
            return null;
        }
        try {
            String str = (String) map.get("timeout");
            if (str != null) {
                long j = Long.parseLong(str);
                if (j > 0) {
                    RequestContext requestContext = new RequestContext();
                    requestContext.timeout_connect = j;
                    requestContext.timeout_read = j;
                    requestContext.timeout_write = j;
                    return requestContext;
                }
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.bul.pre3.LuckyCatBulletPrefetchNetworkExecutor", "buildRequestContext", "java/lang/NumberFormatException", ProfileManager.VERSION);
            e.getMessage();
        }
        return null;
    }

    public static List LIZIZ(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if ((!StringsKt__StringsKt.isBlank(str)) && (!StringsKt__StringsKt.isBlank(str2))) {
                arrayList.add(new Header(str, str2));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.bullet.prefetchv2.INetworkExecutor
    public final void get(String str, Map<String, String> map, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start get prefetch url : ");
        sb.append(str);
        C1160410gC4.LIZJ("luckycat_bullet_prefetch", StringBuilderCache.release(sb));
        ILuckyCatBulletPrefetchNetworkApi iLuckyCatBulletPrefetchNetworkApi = (ILuckyCatBulletPrefetchNetworkApi) RetrofitUtils.createSsService(str, ILuckyCatBulletPrefetchNetworkApi.class);
        String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(str, true);
        Intrinsics.checkExpressionValueIsNotNull(strAddCommonParams, "LuckyCatConfigManager.ge…ddCommonParams(url, true)");
        Call<String> call = iLuckyCatBulletPrefetchNetworkApi.get(strAddCommonParams, z, LIZIZ(map), null, LIZ(map2));
        if (call == null) {
            C1160410gC4.LIZJ("luckycat_bullet_prefetch", "create get call null");
            callback.onRequestFailed(new RuntimeException("XApp create get call null"));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get request[url: ");
        sb2.append(str);
        sb2.append("] enqueue");
        C1160410gC4.LIZJ("luckycat_bullet_prefetch", StringBuilderCache.release(sb2));
        call.enqueue(new C461760Hwx(this, callback));
    }

    @Override // com.bytedance.ies.bullet.prefetchv2.INetworkExecutor
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) throws JSONException {
        LinkedHashMap linkedHashMap;
        String strOptString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start post prefetch url [mimeType: ");
        sb.append(str2);
        sb.append("] : ");
        sb.append(str);
        C1160410gC4.LIZJ("luckycat_bullet_prefetch", StringBuilderCache.release(sb));
        ILuckyCatBulletPrefetchNetworkApi iLuckyCatBulletPrefetchNetworkApi = (ILuckyCatBulletPrefetchNetworkApi) RetrofitUtils.createSsService(str, ILuckyCatBulletPrefetchNetworkApi.class);
        int iHashCode = str2.hashCode();
        if (iHashCode != -1485569826) {
            if (iHashCode == -43840953 && str2.equals("application/json")) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                TypedByteArray typedByteArray = new TypedByteArray(str2, bytes, new String[0]);
                String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(str, true);
                Intrinsics.checkExpressionValueIsNotNull(strAddCommonParams, "LuckyCatConfigManager.ge…ddCommonParams(url, true)");
                Call<String> callPost = iLuckyCatBulletPrefetchNetworkApi.post(strAddCommonParams, z, LIZIZ(map), typedByteArray, LIZ(map2));
                if (callPost == null) {
                    C1160410gC4.LIZJ("luckycat_bullet_prefetch", "create post call [application/x-www-form-urlencoded] null");
                    callback.onRequestFailed(new RuntimeException("XApp create post [application/x-www-form-urlencoded] call null"));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("post request[url [[application/x-www-form-urlencoded]]: ");
                sb2.append(str);
                sb2.append("] enqueue");
                C1160410gC4.LIZJ("luckycat_bullet_prefetch", StringBuilderCache.release(sb2));
                callPost.enqueue(new C461760Hwx(this, callback));
                return;
            }
        } else if (str2.equals("application/x-www-form-urlencoded")) {
            String strAddCommonParams2 = LuckyCatConfigManager.getInstance().addCommonParams(str, true);
            Intrinsics.checkExpressionValueIsNotNull(strAddCommonParams2, "LuckyCatConfigManager.ge…ddCommonParams(url, true)");
            List<Header> listLIZIZ = LIZIZ(map);
            if (jSONObject == null) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && (!StringsKt__StringsKt.isBlank(next)) && (strOptString = jSONObject.optString(next)) != null && strOptString.length() > 0) {
                        linkedHashMap.put(next, strOptString);
                    }
                }
            }
            Call<String> callPost2 = iLuckyCatBulletPrefetchNetworkApi.post(strAddCommonParams2, z, listLIZIZ, linkedHashMap, LIZ(map2));
            if (callPost2 == null) {
                C1160410gC4.LIZJ("luckycat_bullet_prefetch", "create post call [application/x-www-form-urlencoded] null");
                callback.onRequestFailed(new RuntimeException("XApp create post [application/x-www-form-urlencoded] call null"));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("post request[url [[application/x-www-form-urlencoded]]: ");
            sb3.append(str);
            sb3.append("] enqueue");
            C1160410gC4.LIZJ("luckycat_bullet_prefetch", StringBuilderCache.release(sb3));
            callPost2.enqueue(new C461760Hwx(this, callback));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("XApp unSupported mimeType[");
        sb4.append(str2);
        sb4.append(']');
        callback.onRequestFailed(new RuntimeException(StringBuilderCache.release(sb4)));
    }
}
