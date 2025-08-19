package X;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.wrapper.BdpHostCallWrapper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228471C3u {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ(String str, String str2) {
        BdpNetHeaders bdpNetHeadersBuild;
        if (str == null) {
            bdpNetHeadersBuild = BdpNetHeaders.Companion.getEmpty();
        } else {
            BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
            Lazy<Application> lazy = BdpHostCallWrapper.LJII;
            C1C4A.LIZ(builder, str, BdpFromSource.dns);
            bdpNetHeadersBuild = builder.build();
        }
        BdpHostResponse bdpHostResponseExecute = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).newCall(new BdpHostRequest(str2, "GET", null, false, false, false, false, bdpNetHeadersBuild, null, 60000L, 60000L, 60000L)).execute();
        if (bdpHostResponseExecute.isSuccessful() && bdpHostResponseExecute.getBody() != null) {
            BdpResponseBody body = bdpHostResponseExecute.getBody();
            Intrinsics.checkNotNull(body);
            return body.jsonBody();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSyncNetDns ");
        sb.append(str2);
        sb.append(" failed");
        BdpLogger.e("HttpDnsHelper", StringBuilderCache.release(sb));
        return null;
    }

    public static C19927612rH LIZ(String str, JSONObject jSONObject) throws UnknownHostException {
        if (jSONObject == null) {
            return null;
        }
        try {
            String host = jSONObject.optString("host");
            if (host == null || host.length() == 0) {
                return null;
            }
            long jOptLong = jSONObject.optLong("ttl", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strOptString = jSONObject.optString("cip");
            if (strOptString != null) {
                str = strOptString;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String ip = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(ip, "ip");
                    if (ip.length() > 0) {
                        arrayList.add(ip);
                        if (!TextUtils.isEmpty(ip)) {
                            try {
                                InetAddress byName = InetAddress.getByName(ip);
                                if (byName != null) {
                                    arrayList2.add(byName);
                                }
                            } catch (UnknownHostException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.net6", "paadd", "java/net/UnknownHostException", ProfileManager.VERSION);
                                AppBrandLogger.e("NetAddressUtil", e.getMessage());
                            }
                        }
                    }
                }
            }
            Intrinsics.checkNotNullExpressionValue(host, "host");
            return new C19927612rH(host, jOptLong, jCurrentTimeMillis, arrayList, arrayList2, str);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.n.dn.htt1", "padnrec", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("HttpDnsHelper", "parse Dns error", e2);
            return null;
        }
    }
}
