package com.android.ttcjpaysdk.ktextension;

import android.net.Uri;
import android.util.Log;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class CJSchemaExtensionKt {
    public static final String host(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String host = null;
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return null;
            }
            host = uri.getHost();
            return host;
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return host;
        }
    }

    public static final String path(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String path = null;
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return null;
            }
            path = uri.getPath();
            return path;
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return path;
        }
    }

    public static final String LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public static final boolean isNetUrl(String str) {
        String scheme;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"});
            Uri uri = Uri.parse(str);
            if (uri != null) {
                scheme = uri.getScheme();
            } else {
                scheme = null;
            }
            return CollectionsKt___CollectionsKt.contains(listListOf, scheme);
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static final String appendQueryParameter(String str, Pair<String, String>... pairs) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        try {
            return appendQueryParameter(str, (Map<String, String>) MapsKt__MapsKt.mapOf((Pair[]) Arrays.copyOf(pairs, pairs.length)));
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getQueryParameter(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4 = 0
            android.net.Uri r2 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r2.isHierarchical()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L1f
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L2a
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L1f
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r1 != 0) goto L23
            r2 = r4
        L23:
            if (r2 == 0) goto L29
            java.lang.String r4 = r2.getQueryParameter(r6)     // Catch: java.lang.Throwable -> L2a
        L29:
            return r4
        L2a:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto L4d
            com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager r1 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.INSTANCE
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.alog.ALogService> r0 = com.bytedance.caijing.sdk.infra.base.api.alog.ALogService.class
            com.bytedance.caijing.sdk.infra.base.core.di.ICJService r2 = r1.getService(r0)
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = (com.bytedance.caijing.sdk.infra.base.api.alog.ALogService) r2
            if (r2 == 0) goto L4d
            java.lang.String r1 = "String.getQueryParameter"
            java.lang.String r0 = android.util.Log.getStackTraceString(r3)
            r2.e(r1, r0)
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt.getQueryParameter(java.lang.String, java.lang.String):java.lang.String");
    }

    public static final String LIZJ(String str, List<String> queryNames) {
        String strJoinToString$default;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(queryNames, "queryNames");
        try {
            Uri uri = Uri.parse(str);
            String query = uri.getQuery();
            if (query != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    String str2 = (String) obj;
                    boolean z = false;
                    if (!(queryNames instanceof Collection) || !queryNames.isEmpty()) {
                        Iterator<T> it = queryNames.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str3 = (String) it.next();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str3);
                            sb.append('=');
                            if (StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb), false, 2, null)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (!z) {
                        arrayList.add(obj);
                    }
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            return uri.buildUpon().encodedQuery(strJoinToString$default).build().toString();
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final String appendQueryParameter(String str, Map<String, String> map) {
        ALogService aLogService;
        Uri.Builder builderBuildUpon;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            if (!uri.isHierarchical()) {
                uri = null;
            }
            if (uri != null && (builderBuildUpon = uri.buildUpon()) != null) {
                if (map != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        boolean z = true;
                        if (!(!StringsKt__StringsKt.isBlank(entry.getKey())) || !(!StringsKt__StringsKt.isBlank(entry.getValue()))) {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
                Uri uriBuild = builderBuildUpon.build();
                if (uriBuild != null) {
                    String string = uriBuild.toString();
                    if (string != null) {
                        return string;
                    }
                }
            }
            return str;
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && (aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class)) != null) {
                aLogService.e("String.appendQueryParameter", Log.getStackTraceString(thM1869exceptionOrNullimpl));
            }
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.net.Uri r2 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> L4c
            boolean r0 = r2.isHierarchical()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L2c
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Throwable -> L4c
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L2c
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L4c
            r0 = r0 ^ 1
            if (r0 == 0) goto L2c
            goto L2d
        L2c:
            r1 = 0
        L2d:
            if (r1 != 0) goto L30
            r2 = 0
        L30:
            if (r2 == 0) goto L4b
            android.net.Uri$Builder r0 = r2.buildUpon()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L4b
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r5, r6)     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L4b
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L4b
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L4b
            return r0
        L4b:
            return r4
        L4c:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto L6f
            com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager r1 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.INSTANCE
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.alog.ALogService> r0 = com.bytedance.caijing.sdk.infra.base.api.alog.ALogService.class
            com.bytedance.caijing.sdk.infra.base.core.di.ICJService r2 = r1.getService(r0)
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = (com.bytedance.caijing.sdk.infra.base.api.alog.ALogService) r2
            if (r2 == 0) goto L6f
            java.lang.String r1 = "String.appendQueryParameter"
            java.lang.String r0 = android.util.Log.getStackTraceString(r3)
            r2.e(r1, r0)
        L6f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt.LIZ(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static final String appendQueryParameter(String str, boolean z, Function0<? extends Map<String, String>> getAppendParams) {
        ALogService aLogService;
        Uri uri;
        Uri.Builder builderBuildUpon;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(getAppendParams, "getAppendParams");
        Map<String, String> mapInvoke = getAppendParams.invoke();
        if (mapInvoke == null) {
            return str;
        }
        Set<String> setKeySet = mapInvoke.keySet();
        try {
            Uri uri2 = Uri.parse(str);
            if (uri2.isHierarchical()) {
                uri = uri2;
            } else {
                uri = null;
            }
            if (uri != null && (builderBuildUpon = uri.buildUpon()) != null) {
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                if (z) {
                    builderBuildUpon.clearQuery();
                    if (queryParameterNames != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : queryParameterNames) {
                            if (!setKeySet.contains((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            builderBuildUpon.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                        }
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                    if ((z || !queryParameterNames.contains(entry.getKey())) && (!StringsKt__StringsKt.isBlank(entry.getKey())) && (!StringsKt__StringsKt.isBlank(entry.getValue()))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
                }
                Uri uriBuild = builderBuildUpon.build();
                if (uriBuild != null) {
                    String string = uriBuild.toString();
                    if (string != null) {
                        return string;
                    }
                }
            }
            return str;
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && (aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class)) != null) {
                aLogService.e("String.appendQueryParameter", Log.getStackTraceString(thM1869exceptionOrNullimpl));
            }
            return str;
        }
    }
}
