package com.bytedance.android.ec.core.utils;

import android.net.Uri;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WebEventUtil {
    public static final WebEventUtil INSTANCE = new WebEventUtil();

    public final void mergeTwoJson(JSONObject output, JSONObject input) throws JSONException {
        int length;
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(input, "input");
        JSONArray jSONArrayNames = input.names();
        if (jSONArrayNames != null) {
            length = jSONArrayNames.length();
        } else {
            length = 0;
        }
        Iterator<Integer> it = RangesKt___RangesKt.until(0, length).iterator();
        while (it.hasNext()) {
            String string = input.names().get(((IntIterator) it).nextInt()).toString();
            output.put(string, input.get(string));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String appendScreenOrientationParamsFromV3EventAdditions(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            if (r5 == 0) goto L4c
            if (r7 == 0) goto L4c
            if (r6 == 0) goto L4c
            android.net.Uri r3 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L40
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Exception -> L40
            java.lang.String r1 = r3.getQueryParameter(r6)     // Catch: java.lang.Exception -> L40
            if (r1 == 0) goto L21
            int r0 = r1.length()     // Catch: java.lang.Exception -> L40
            if (r0 != 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L24
        L21:
            java.lang.String r1 = "{}"
        L24:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L40
            r2.<init>(r1)     // Catch: java.lang.Exception -> L40
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L40
            r0.<init>(r7)     // Catch: java.lang.Exception -> L40
            com.bytedance.android.ec.core.utils.WebEventUtil r1 = com.bytedance.android.ec.core.utils.WebEventUtil.INSTANCE     // Catch: java.lang.Exception -> L40
            r1.mergeTwoJson(r2, r0)     // Catch: java.lang.Exception -> L40
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L40
            android.net.Uri r0 = r1.replaceOrAppendParameter(r3, r6, r0)     // Catch: java.lang.Exception -> L40
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L40
            return r0
        L40:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.ut.web55"
            java.lang.String r0 = "apscrori2pfv3eadd3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.WebEventUtil.appendScreenOrientationParamsFromV3EventAdditions(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private final Uri replaceOrAppendParameter(Uri uri, String str, String str2) {
        if (str != null && str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            boolean z = false;
            for (String str3 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str3, str2);
                    z = true;
                }
            }
            if (!z) {
                builderBuildUpon.appendQueryParameter(str, str2);
            }
            return builderBuildUpon.build();
        }
        return uri;
    }
}
