package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "此api已被废弃，请使用RetrofitFactory方式请求网络")
/* renamed from: X.0I7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465690I7w {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, Map map, JSONObject jSONObject) throws JSONException {
        String strRelease;
        String string;
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (TextUtils.isEmpty(str)) {
                Intrinsics.checkNotNull(next);
                strRelease = next;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('[');
                sb.append(next);
                sb.append(']');
                strRelease = StringBuilderCache.release(sb);
            }
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                LIZJ(strRelease, map, (JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    LIZJ(strRelease, map, JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                }
            } else {
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                ((HashMap) map).put(strRelease, string);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SsResponse LIZ(String url, String str, JSONObject jSONObject, List list) {
        CommonApi commonApi;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(url, "url");
        byte[] bytes = null;
        String str2 = (String) UrlUtils.parseUrl(url, null).first;
        Intrinsics.checkNotNull(str2);
        if (!StringUtils.isEmpty(str2) && (commonApi = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str2).create(CommonApi.class)) != 0) {
            if (list == null) {
                list = new ArrayList();
            }
            if (!TextUtils.isEmpty(str)) {
                list.add(new Header("Content-Type", str));
            }
            if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "application/json", false, 2, null)) {
                if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                }
                return commonApi.postBody(url, new TypedByteArray(str, bytes, new String[0]), list).execute();
            }
            HashMap map = new HashMap();
            LIZJ("", map, jSONObject);
            return commonApi.doPost(url, map, (List<Header>) list).execute();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonApi is null,url=");
        sb.append(url);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SsResponse LIZIZ(String url, String str, JSONObject jSONObject, List list) {
        CommonApi commonApi;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(url, "url");
        byte[] bytes = null;
        String str2 = (String) UrlUtils.parseUrl(url, null).first;
        Intrinsics.checkNotNull(str2);
        if (!StringUtils.isEmpty(str2) && (commonApi = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(str2).create(CommonApi.class)) != 0) {
            if (list == null) {
                list = new ArrayList();
            }
            if (!TextUtils.isEmpty(str)) {
                list.add(new Header("Content-Type", str));
            }
            if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            return commonApi.putBody(url, new TypedByteArray(str, bytes, new String[0]), list).execute();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonApi is null,url=");
        sb.append(url);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
