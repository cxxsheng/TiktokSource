package com.bytedance.android.ec.core.utils;

import X.C02GJ;
import X.C19884512kK;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class UrlBuilderV2 implements Serializable {
    public String mEncoding;
    public String mHost;
    public final Map<String, String> mMap;
    public String mUrl;

    public final String getEncoding() {
        return this.mEncoding;
    }

    public final String getHost() {
        return this.mHost;
    }

    public final Map<String, String> getMMap() {
        return this.mMap;
    }

    public final String getUrl() {
        return this.mUrl;
    }

    public final Map<String, String> queryMap() {
        return this.mMap;
    }

    public UrlBuilderV2() {
        this((String) null);
    }

    public String toString() {
        return build();
    }

    public final Uri buildUri() {
        String str = this.mUrl;
        if (str == null) {
            str = "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : this.mMap.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final void LIZ() {
        String str = this.mUrl;
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (queryParameter != null) {
                        this.mMap.put(str2, queryParameter);
                    }
                }
                this.mUrl = uri.buildUpon().clearQuery().toString();
                this.mHost = uri.getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.url8", "paur", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    public final String build() {
        Map<String, String> map = this.mMap;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new C19884512kK(entry.getKey(), entry.getValue()));
        }
        if (arrayList.isEmpty()) {
            String str = this.mUrl;
            if (str == null) {
                return "";
            }
            return str;
        }
        String strLIZIZ = C02GJ.LIZIZ(arrayList, this.mEncoding);
        String str2 = this.mUrl;
        if (str2 != null && str2.length() != 0) {
            if (StringsKt__StringsKt.indexOf$default((CharSequence) str2, '?', 0, false, 6, (Object) null) >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mUrl);
                sb.append('&');
                sb.append(strLIZIZ);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.mUrl);
            sb2.append('?');
            sb2.append(strLIZIZ);
            return StringBuilderCache.release(sb2);
        }
        Intrinsics.checkNotNull(strLIZIZ);
        return strLIZIZ;
    }

    public final void setEncoding(String mEncoding) {
        Intrinsics.checkNotNullParameter(mEncoding, "mEncoding");
        this.mEncoding = mEncoding;
    }

    public final void setUrl(String str) {
        this.mUrl = str;
        LIZ();
    }

    public final void addOrReplaceParam(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.mMap.putAll(map);
    }

    public final String getQuery(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mMap.get(key);
    }

    public final void removeParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mMap.remove(key);
    }

    public UrlBuilderV2(String str) {
        this.mUrl = str;
        this.mMap = new ConcurrentHashMap();
        this.mEncoding = "UTF-8";
        LIZ();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UrlBuilderV2(Uri uri) {
        this((String) null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null) {
                    this.mMap.put(str, queryParameter);
                }
            }
            this.mUrl = uri.buildUpon().clearQuery().toString();
            this.mHost = uri.getHost();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.url8", "<i", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void addOrReplaceParam(String name, double d) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mMap.put(name, String.valueOf(d));
    }

    public final void addOrReplaceParam(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mMap.put(name, String.valueOf(j));
    }

    public final void addOrReplaceParam(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mMap.put(name, String.valueOf(i));
    }

    public final void addOrReplaceParam(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.mMap.put(name, value);
    }

    public final void addOrReplaceParam(String name, JSONObject value) {
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = this.mMap.get(name);
        if (str != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null) {
            Iterator<String> itKeys = value.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectOrNull.put(next, value.opt(next));
            }
            value = jSONObjectOrNull;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(value);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        addOrReplaceParam(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
