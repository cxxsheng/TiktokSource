package X;

import O.O;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455940HnZ {
    public final NetworkClient LIZ;

    public C455940HnZ(NetworkClient mNetworkClient) {
        Intrinsics.checkNotNullParameter(mNetworkClient, "mNetworkClient");
        this.LIZ = mNetworkClient;
    }

    public static Map LIZ(Map map) {
        Map mutableMap;
        if (map == null) {
            mutableMap = null;
        } else {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        }
        C463210HzI c463210HzI = C463110Hz8.LIZIZ;
        Intrinsics.checkNotNull(c463210HzI);
        if (c463210HzI.LIZJ) {
            String ppeChannel = C0HD8.LIZIZ().LIZ("log.tag.engagement.X-TT-ENV");
            if (!TextUtils.isEmpty(ppeChannel)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ppeChannel is ");
                sb.append((Object) ppeChannel);
                sb.append(",add it to request header");
                C463080Hz5.LIZ("DefaultNetworkAbility", StringBuilderCache.release(sb));
                if (mutableMap == null) {
                    mutableMap = new LinkedHashMap();
                }
                Intrinsics.checkNotNullExpressionValue(ppeChannel, "ppeChannel");
                mutableMap.put("X-TT-ENV", ppeChannel);
                mutableMap.put("X-USE-PPE", ProfileManager.VERSION);
            }
        }
        return mutableMap;
    }

    public static Map LIZIZ(Map map) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C463210HzI c463210HzI = C463110Hz8.LIZIZ;
            Intrinsics.checkNotNull(c463210HzI);
            Map<String, String> mapLIZ = c463210HzI.LJII.LIZ();
            if (!mapLIZ.isEmpty()) {
                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    new StringBuilder();
                    C463080Hz5.LIZ("DefaultNetworkAbility", O.C("Header: ", key, " = ", value));
                }
                linkedHashMap.putAll(mapLIZ);
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            return LIZ(linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.com.abi.default.NetworkAbilityImpl", "mergeHeaders", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZIZ("DefaultNetworkAbility", e.getMessage());
            return LIZ(map);
        }
    }

    public final String LIZJ(String url, Map<String, String> form, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(form, "form");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = form.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
        reqContext.addCommonParams = true;
        StringBuilder sb = new StringBuilder("");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            Pair pair = (Pair) arrayList.get(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) pair.first);
            sb2.append('=');
            sb2.append((Object) URLEncoder.encode((String) pair.second, "UTF-8"));
            sb.append(StringBuilderCache.release(sb2));
            if (i < arrayList.size() - 1) {
                sb.append("&");
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "parmaStrBuild.toString()");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = string.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return this.LIZ.post(url, bytes, LIZIZ(map), reqContext);
    }
}
