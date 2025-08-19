package com.bytedance.android.anniex.utils;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UrlExtKt {
    public static final String getSubUrl(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "a_surl");
            if (strSafeGetQueryParameter == null) {
                String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "surl");
                if (strSafeGetQueryParameter2 == null) {
                    return ExtKt.safeGetQueryParameter(uri, "url");
                }
                return strSafeGetQueryParameter2;
            }
            return strSafeGetQueryParameter;
        }
        return uri.toString();
    }

    public static final String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String subUrl = getSubUrl(uri);
        if (subUrl == null) {
            subUrl = "";
        }
        if (subUrl.length() == 0) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
            String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "bundle");
            if (strSafeGetQueryParameter != null && strSafeGetQueryParameter.length() != 0 && strSafeGetQueryParameter2 != null && strSafeGetQueryParameter2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSafeGetQueryParameter);
                sb.append('_');
                sb.append(strSafeGetQueryParameter2);
                return StringBuilderCache.release(sb);
            }
            if (subUrl.length() == 0) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "this.toString()");
                return string;
            }
            return subUrl;
        }
        String string2 = Uri.parse(subUrl).buildUpon().clearQuery().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "parse(result).buildUpon().clearQuery().toString()");
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:5:0x0025, B:7:0x0035, B:9:0x003d, B:16:0x004b, B:19:0x0061, B:24:0x006c, B:25:0x0081, B:27:0x0092, B:29:0x009c, B:31:0x00a6, B:32:0x00b2), top: B:43:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(android.net.Uri r18, java.lang.String r19, java.lang.String r20) {
        /*
            java.lang.String r6 = "append_common_params"
            java.lang.String r9 = "appended_global_props"
            java.lang.String r5 = "1"
            java.lang.String r0 = "<this>"
            r7 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "bid"
            r11 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "sessionId"
            r10 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "ssr_url"
            java.lang.String r14 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r7, r0)
            r4 = 0
            if (r14 != 0) goto L25
            return r4
        L25:
            android.net.Uri r8 = android.net.Uri.parse(r14)     // Catch: java.lang.Throwable -> Lb8
            android.net.Uri$Builder r3 = r8.buildUpon()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r8, r9)     // Catch: java.lang.Throwable -> Lb8
            r13 = 1
            r2 = 0
            if (r0 != 0) goto L81
            java.lang.String r0 = "append_global_props"
            java.lang.String r15 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r7, r0)     // Catch: java.lang.Throwable -> Lb8
            if (r15 == 0) goto L5e
            int r0 = r15.length()     // Catch: java.lang.Throwable -> Lb8
            if (r0 <= 0) goto L45
            r0 = 1
            goto L46
        L45:
            r0 = 0
        L46:
            if (r0 != 0) goto L49
            r15 = r4
        L49:
            if (r15 == 0) goto L5e
            java.lang.String r0 = ","
            java.lang.String[] r16 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Lb8
            r19 = 6
            r20 = 0
            r18 = r2
            r17 = r2
            java.util.List r12 = kotlin.text.StringsKt.split$default(r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> Lb8
            goto L5f
        L5e:
            r12 = r4
        L5f:
            if (r12 == 0) goto L69
            boolean r0 = r12.isEmpty()     // Catch: java.lang.Throwable -> Lb8
            if (r0 != 0) goto L69
            r0 = 0
            goto L6a
        L69:
            r0 = 1
        L6a:
            if (r0 != 0) goto L81
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb8
            com.bytedance.android.anniex.ability.GlobalPropsHelper r0 = com.bytedance.android.anniex.ability.GlobalPropsHelper.INSTANCE     // Catch: java.lang.Throwable -> Lb8
            r0.getClass()     // Catch: java.lang.Throwable -> Lb8
            java.util.Map r0 = com.bytedance.android.anniex.ability.GlobalPropsHelper.LJIIL(r7, r11, r10, r12)     // Catch: java.lang.Throwable -> Lb8
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Throwable -> Lb8
            r3.appendQueryParameter(r9, r0)     // Catch: java.lang.Throwable -> Lb8
        L81:
            java.lang.String r0 = "disable_offline"
            r3.appendQueryParameter(r0, r5)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r1 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r8, r6)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> Lb8
            if (r0 != 0) goto Lb6
            java.lang.String r0 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r7, r6)     // Catch: java.lang.Throwable -> Lb8
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto Lb6
        L9c:
            android.net.Uri r0 = r3.build()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Lb8
            if (r13 == 0) goto Lb2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb8
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb8
            com.ss.android.common.applog.AppLog.appendCommonParams(r0, r2)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Lb8
        Lb2:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lb8
            goto Lc9
        Lb6:
            r13 = 0
            goto L9c
        Lb8:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.a.ann1.ut.url10"
            java.lang.String r0 = "glyssrreur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
        Lc9:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Ld0
            r4 = r1
        Ld0:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto Ld5
            return r4
        Ld5:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.utils.UrlExtKt.LIZIZ(android.net.Uri, java.lang.String, java.lang.String):java.lang.String");
    }
}
