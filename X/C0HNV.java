package X;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.sync.v4.ttnet.ISyncNetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0HNV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNV {
    public static Pair<String, String> LIZ(String str) {
        Uri uri = Uri.parse(str);
        StringBuilder sb = new StringBuilder();
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (host != null) {
            if (scheme != null) {
                sb.append(scheme);
                sb.append("://");
            }
            sb.append(host);
            if (port > 0) {
                sb.append(':');
                sb.append(port);
            }
        }
        String string = sb.toString();
        String path = uri.getPath();
        String query = uri.getQuery();
        if (query != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(path);
            sb2.append("?");
            sb2.append(query);
            path = StringBuilderCache.release(sb2);
        }
        return new Pair<>(string, path);
    }

    public static SsResponse LIZIZ(String str, byte[] bArr, Map<String, String> map, NetworkClient.ReqContext reqContext) throws CommonHttpException {
        try {
            Pair<String, String> pairLIZ = LIZ(str);
            String str2 = (String) pairLIZ.first;
            String str3 = (String) pairLIZ.second;
            ISyncNetworkApi iSyncNetworkApi = (ISyncNetworkApi) RetrofitUtils.createSsService(str2, ISyncNetworkApi.class);
            String str4 = (String) ((LinkedHashMap) map).get("Content-Type");
            map.remove("Content-Type");
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
            return iSyncNetworkApi.postData(-1, str3, new TypedByteArray(str4, bArr, new String[0]), arrayList, reqContext.addCommonParams).execute();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.ttn.SyncNetworkClient", "po", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof HttpResponseException) {
                throw new CommonHttpException(((HttpResponseException) e).getStatusCode(), e.getMessage());
            }
            throw new CommonHttpException(0, e.getMessage());
        }
    }
}
