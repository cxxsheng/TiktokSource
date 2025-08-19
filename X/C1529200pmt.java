package X;

import java.util.HashMap;

/* renamed from: X.0pmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529200pmt {
    public final String LIZ;
    public final HashMap<String, C1529190pms> LIZIZ;
    public final Boolean LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:11:0x0032, B:13:0x0039, B:15:0x0041, B:17:0x0045, B:18:0x0050, B:20:0x0054, B:21:0x005a, B:28:0x0068, B:29:0x006e, B:31:0x0072, B:32:0x0078, B:35:0x009f, B:36:0x00a2), top: B:42:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:11:0x0032, B:13:0x0039, B:15:0x0041, B:17:0x0045, B:18:0x0050, B:20:0x0054, B:21:0x005a, B:28:0x0068, B:29:0x006e, B:31:0x0072, B:32:0x0078, B:35:0x009f, B:36:0x00a2), top: B:42:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:11:0x0032, B:13:0x0039, B:15:0x0041, B:17:0x0045, B:18:0x0050, B:20:0x0054, B:21:0x005a, B:28:0x0068, B:29:0x006e, B:31:0x0072, B:32:0x0078, B:35:0x009f, B:36:0x00a2), top: B:42:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1529200pmt(org.json.JSONObject r12) throws org.json.JSONException {
        /*
            r11 = this;
            r11.<init>()
            java.lang.String r0 = "predefineEnable"
            boolean r0 = r12.optBoolean(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r11.LIZJ = r0
            java.lang.String r0 = "meta"
            org.json.JSONObject r1 = r12.optJSONObject(r0)
            r9 = 0
            if (r1 == 0) goto L30
            java.lang.String r0 = "publicPath"
            java.lang.String r0 = r1.optString(r0)
        L1e:
            r11.LIZ = r0
            if (r1 == 0) goto Lce
            java.lang.String r0 = "externals"
            org.json.JSONArray r8 = r1.optJSONArray(r0)
            if (r8 == 0) goto Lce
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            goto L32
        L30:
            r0 = r9
            goto L1e
        L32:
            int r7 = r8.length()     // Catch: java.lang.Exception -> La5
            r6 = 0
        L37:
            if (r6 >= r7) goto Lcd
            java.lang.Object r4 = r8.get(r6)     // Catch: java.lang.Exception -> La5
            boolean r0 = r4 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto L60
            org.json.JSONObject r4 = (org.json.JSONObject) r4     // Catch: java.lang.Exception -> La5
            if (r4 == 0) goto L61
            java.lang.String r0 = "name"
            r4.optString(r0)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = "requiredDependencies"
            org.json.JSONObject r3 = r4.optJSONObject(r0)     // Catch: java.lang.Exception -> La5
        L50:
            X.0pmy r2 = new X.0pmy     // Catch: java.lang.Exception -> La5
            if (r4 == 0) goto L5e
            java.lang.String r0 = "filePath"
            org.json.JSONObject r0 = r4.optJSONObject(r0)     // Catch: java.lang.Exception -> La5
        L5a:
            r2.<init>(r0)     // Catch: java.lang.Exception -> La5
            goto L63
        L5e:
            r0 = r9
            goto L5a
        L60:
            r4 = r9
        L61:
            r3 = r9
            goto L50
        L63:
            if (r4 == 0) goto L66
            goto L68
        L66:
            r10 = r9
            goto L6e
        L68:
            java.lang.String r0 = "matchRule"
            java.lang.String r10 = r4.optString(r0)     // Catch: java.lang.Exception -> La5
        L6e:
            X.0pmx r1 = new X.0pmx     // Catch: java.lang.Exception -> La5
            if (r4 == 0) goto L9b
            java.lang.String r0 = "signature"
            org.json.JSONObject r0 = r4.optJSONObject(r0)     // Catch: java.lang.Exception -> La5
        L78:
            r1.<init>(r0)     // Catch: java.lang.Exception -> La5
            X.0pms r4 = new X.0pms     // Catch: java.lang.Exception -> La5
            r4.<init>(r3, r2, r1)     // Catch: java.lang.Exception -> La5
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE     // Catch: java.lang.Exception -> La5
            java.lang.String r2 = "predefine"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = "convert success:"
            r1.append(r0)     // Catch: java.lang.Exception -> La5
            r1.append(r4)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> La5
            r3.getClass()     // Catch: java.lang.Exception -> La5
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger.LIZIZ(r2, r0, r9, r9)     // Catch: java.lang.Exception -> La5
            goto L9d
        L9b:
            r0 = r9
            goto L78
        L9d:
            if (r10 == 0) goto La2
            r5.put(r10, r4)     // Catch: java.lang.Exception -> La5
        La2:
            int r6 = r6 + 1
            goto L37
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.int1.pre4.mo.met22"
            java.lang.String r2 = "con1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "XPredefine"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "convert error:"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.e(r2, r1, r0, r0)
        Lcd:
            r9 = r5
        Lce:
            r11.LIZIZ = r9
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "XPredefine"
            java.lang.String r1 = "metaModel init"
            r0 = 0
            r3.i(r2, r1, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1529200pmt.<init>(org.json.JSONObject):void");
    }
}
