package X;

/* renamed from: X.18Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21326618Rh {
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.hunter.base.HunterContext r10, X.C18N9 r11) {
        /*
            java.lang.String r0 = "apiInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = r11.LIZIZ
            if (r0 == 0) goto L91
            int r0 = r0.length()
            if (r0 == 0) goto L91
            r4 = 0
            if (r10 == 0) goto L8f
            android.net.Uri r5 = r10.LIZIZ
        L14:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            kotlin.Pair r0 = com.bytedance.ies.hunter.utils.HunterUtilsKt.LIZIZ(r5)
            if (r0 != 0) goto L25
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r0)
        L25:
            java.lang.Object r3 = r0.getFirst()
            java.lang.Object r2 = r0.getSecond()
            java.lang.String r1 = "client_type"
            java.lang.String r0 = "native"
            r6.put(r1, r0)
            java.lang.String r0 = "channel"
            r6.put(r0, r3)
            java.lang.String r0 = "bundle"
            r6.put(r0, r2)
            java.lang.String r1 = "surl"
            if (r5 == 0) goto L8d
            java.lang.String r0 = r5.getQueryParameter(r1)
            if (r0 != 0) goto L50
            if (r5 == 0) goto L8d
            java.lang.String r0 = "url"
            java.lang.String r0 = r5.getQueryParameter(r0)
        L50:
            r6.put(r1, r0)
            if (r5 == 0) goto L8b
            java.lang.String r1 = r5.toString()
        L59:
            java.lang.String r0 = "resolved_url"
            r6.put(r0, r1)
            java.lang.String r0 = "scene"
            if (r5 == 0) goto L66
            java.lang.String r4 = r5.getQueryParameter(r0)
        L66:
            r6.put(r0, r4)
            com.bytedance.ies.hunter.ability.ApiType r0 = r11.LIZ
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "type"
            r6.put(r0, r1)
            java.lang.String r1 = r11.LIZIZ
            java.lang.String r0 = "cur_hunter_api_name"
            r6.put(r0, r1)
            java.lang.String r5 = "hunter_api_env_info"
            java.lang.String r7 = "com.bytedance.ies.hunter.ability.HunterApiLogAbility"
            java.lang.String r8 = "com.bytedance.ies.hunter.ability.HunterApiLogAbility$Companion"
            java.lang.String r9 = "sendLog"
            java.lang.String r10 = "(Landroid/net/Uri;Lcom/bytedance/ies/hunter/ability/ApiInfo;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L8b:
            r1 = r4
            goto L59
        L8d:
            r0 = r4
            goto L50
        L8f:
            r5 = r4
            goto L14
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21326618Rh.LIZ(com.bytedance.ies.hunter.base.HunterContext, X.18N9):void");
    }
}
