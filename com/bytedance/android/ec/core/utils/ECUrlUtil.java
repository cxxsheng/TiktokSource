package com.bytedance.android.ec.core.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class ECUrlUtil {
    public static final ECUrlUtil INSTANCE = new ECUrlUtil();

    public final String appendOrReplaceParamsToOrderSchema(String str, Map<String, String> map) {
        try {
            Uri uri = Uri.parse(str);
            Uri element = Uri.parse(uri.getQueryParameter("url"));
            if (element != null) {
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        ECUrlUtil eCUrlUtil = INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        element = eCUrlUtil.replaceOrAppendParameter(element, entry.getKey(), entry.getValue());
                    }
                }
                Intrinsics.checkNotNull(uri);
                str = String.valueOf(replaceOrAppendParameter(uri, "url", element.toString()));
                return str;
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecu1", "aporrepptordsc", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public final String appendOrReplaceParamsToSchema(String str, Map<String, String> map) {
        Object objCreateFailure;
        Uri uriReplaceOrAppendParameter;
        try {
            uriReplaceOrAppendParameter = Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.ecu1", "aporrepptsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                ECUrlUtil eCUrlUtil = INSTANCE;
                Intrinsics.checkNotNull(uriReplaceOrAppendParameter);
                uriReplaceOrAppendParameter = eCUrlUtil.replaceOrAppendParameter(uriReplaceOrAppendParameter, key, value);
            }
            return uriReplaceOrAppendParameter.toString();
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return str;
    }

    public final Uri replaceOrAppendParameters(Uri uri, Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str : queryParameterNames) {
            if (paramsMap.containsKey(str)) {
                builderClearQuery.appendQueryParameter(str, paramsMap.get(str));
                paramsMap.remove(str);
            } else {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        for (Map.Entry<String, String> entry : paramsMap.entrySet()) {
            builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final String replaceOrAppendUriParameter(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        return String.valueOf(replaceOrAppendParameter(uri, str, str2));
    }

    public final String append(String url, String key, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(key)) {
            String string = Uri.parse(url).buildUpon().appendQueryParameter(key, value).toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        return url;
    }

    public final String replaceOrAppend(String url, String key, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(key)) {
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) key, false, 2, (Object) null)) {
                return replace(url, key, value);
            }
            return append(url, key, value);
        }
        return url;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String appendOrReplaceSchemaJsonParams(java.lang.String r7, java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9) throws org.json.JSONException {
        /*
            r6 = this;
            android.net.Uri r5 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L5d
            java.lang.String r1 = r5.getQueryParameter(r8)     // Catch: java.lang.Exception -> L5d
            if (r1 == 0) goto L15
            int r0 = r1.length()     // Catch: java.lang.Exception -> L5d
            if (r0 != 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            if (r0 == 0) goto L18
        L15:
            java.lang.String r1 = "{}"
        L18:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5d
            r4.<init>(r1)     // Catch: java.lang.Exception -> L5d
            if (r9 == 0) goto L4d
            java.util.Set r0 = r9.entrySet()     // Catch: java.lang.Exception -> L5d
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> L5d
        L27:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L4d
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L5d
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L5d
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L27
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L27
            java.lang.Object r1 = r2.getKey()     // Catch: java.lang.Exception -> L5d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5d
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Exception -> L5d
            r4.put(r1, r0)     // Catch: java.lang.Exception -> L5d
            goto L27
        L4d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)     // Catch: java.lang.Exception -> L5d
            android.net.Uri r0 = r6.replaceOrAppendParameter(r5, r8, r0)     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L5d
            return r0
        L5d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.ut.ecu1"
            java.lang.String r0 = "aporrepscjp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.ECUrlUtil.appendOrReplaceSchemaJsonParams(java.lang.String, java.lang.String, java.util.Map):java.lang.String");
    }

    public final String replace(String url, String originKey, String originValue) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originKey, "originKey");
        Intrinsics.checkNotNullParameter(originValue, "originValue");
        String strEncode = Uri.encode(originKey);
        String strEncode2 = Uri.encode(originValue);
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(strEncode)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(strEncode);
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strEncode);
            sb2.append('=');
            sb2.append(strEncode2);
            return regex.replace(url, StringBuilderCache.release(sb2));
        }
        return url;
    }

    public final Uri replaceOrAppendParameter(Uri uri, String str, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (str != null && str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            try {
                if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                    builderBuildUpon.appendQueryParameter(str, str2);
                } else {
                    builderBuildUpon.clearQuery();
                    for (String str3 : uri.getQueryParameterNames()) {
                        if (!Intrinsics.areEqual(str3, str)) {
                            Iterator<String> it = uri.getQueryParameters(str3).iterator();
                            while (it.hasNext()) {
                                builderBuildUpon.appendQueryParameter(str3, it.next());
                            }
                        } else {
                            builderBuildUpon.appendQueryParameter(str3, str2);
                        }
                    }
                }
                return builderBuildUpon.build();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecu1", "reporappar1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "error uri: " + uri);
            }
        }
        return uri;
    }
}
