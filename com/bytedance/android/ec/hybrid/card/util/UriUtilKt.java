package com.bytedance.android.ec.hybrid.card.util;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class UriUtilKt {
    public static final String LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("surl");
                if (queryParameter == null) {
                    return uri.getQueryParameter("url");
                }
                return queryParameter;
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.uri3", "getUrlFromSchema", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final HashMap<String, String> getQueryMap(Uri uri) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Object obj2 = null;
        try {
            HashMap<String, String> map = new HashMap<>();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                boolean z2 = false;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) {
                        z2 = true;
                    }
                    if (!(!z2)) {
                        queryParameter = null;
                    }
                    if (queryParameter != null) {
                        map.put(str, queryParameter);
                    }
                }
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.uri3", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        HashMap<String, String> map2 = (HashMap) obj2;
        if (map2 == null) {
            return new HashMap<>();
        }
        return map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String safeGetQuery(android.net.Uri r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            java.util.Set r0 = r6.getQueryParameterNames()     // Catch: java.lang.Throwable -> L31
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L2c
            java.lang.String r3 = r6.getQueryParameter(r7)     // Catch: java.lang.Throwable -> L31
            r2 = 0
            if (r3 == 0) goto L29
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L31
            r1 = 1
            if (r0 <= 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            if (r0 != r1) goto L29
            r2 = 1
        L29:
            if (r2 == 0) goto L2c
            goto L2d
        L2c:
            r3 = r5
        L2d:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L31
            goto L45
        L31:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.hy.car.uti.uri3"
            java.lang.String r0 = "safgq"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L45:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto L4c
            r5 = r3
        L4c:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.card.util.UriUtilKt.safeGetQuery(android.net.Uri, java.lang.String):java.lang.String");
    }
}
