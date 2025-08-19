package X;

import java.util.HashMap;

/* renamed from: X.0pn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529270pn0 {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final HashMap<String, C1529280pn1> LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:5:0x0020, B:7:0x0027, B:9:0x002f, B:11:0x0033, B:12:0x003e, B:14:0x0042, B:15:0x0048, B:22:0x0056, B:23:0x005c, B:25:0x0060, B:26:0x0066, B:29:0x0086, B:30:0x0089), top: B:36:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060 A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:5:0x0020, B:7:0x0027, B:9:0x002f, B:11:0x0033, B:12:0x003e, B:14:0x0042, B:15:0x0048, B:22:0x0056, B:23:0x005c, B:25:0x0060, B:26:0x0066, B:29:0x0086, B:30:0x0089), top: B:36:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:5:0x0020, B:7:0x0027, B:9:0x002f, B:11:0x0033, B:12:0x003e, B:14:0x0042, B:15:0x0048, B:22:0x0056, B:23:0x005c, B:25:0x0060, B:26:0x0066, B:29:0x0086, B:30:0x0089), top: B:36:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1529270pn0(org.json.JSONObject r13) throws org.json.JSONException {
        /*
            r12 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r12.<init>()
            java.lang.String r0 = "publicPath"
            java.lang.String r0 = r13.optString(r0)
            r12.LIZ = r0
            java.lang.String r0 = "externals"
            org.json.JSONArray r9 = r13.optJSONArray(r0)
            java.lang.String r6 = "interactive_predefine"
            r5 = 0
            if (r9 == 0) goto L8c
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            int r8 = r9.length()     // Catch: java.lang.Exception -> L8e
            r4 = 0
        L25:
            if (r4 >= r8) goto Lb1
            java.lang.Object r2 = r9.get(r4)     // Catch: java.lang.Exception -> L8e
            boolean r0 = r2 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L4e
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L4f
            java.lang.String r0 = "name"
            r2.optString(r0)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "requiredDependencies"
            org.json.JSONObject r11 = r2.optJSONObject(r0)     // Catch: java.lang.Exception -> L8e
        L3e:
            X.0pn3 r10 = new X.0pn3     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L4c
            java.lang.String r0 = "filePath"
            org.json.JSONObject r0 = r2.optJSONObject(r0)     // Catch: java.lang.Exception -> L8e
        L48:
            r10.<init>(r0)     // Catch: java.lang.Exception -> L8e
            goto L51
        L4c:
            r0 = r5
            goto L48
        L4e:
            r2 = r5
        L4f:
            r11 = r5
            goto L3e
        L51:
            if (r2 == 0) goto L54
            goto L56
        L54:
            r3 = r5
            goto L5c
        L56:
            java.lang.String r0 = "matchRule"
            java.lang.String r3 = r2.optString(r0)     // Catch: java.lang.Exception -> L8e
        L5c:
            X.0pn2 r1 = new X.0pn2     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L82
            java.lang.String r0 = "signature"
            org.json.JSONObject r0 = r2.optJSONObject(r0)     // Catch: java.lang.Exception -> L8e
        L66:
            r1.<init>(r0)     // Catch: java.lang.Exception -> L8e
            X.0pn1 r2 = new X.0pn1     // Catch: java.lang.Exception -> L8e
            r2.<init>(r11, r10, r1)     // Catch: java.lang.Exception -> L8e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "convert success:"
            r1.append(r0)     // Catch: java.lang.Exception -> L8e
            r1.append(r2)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L8e
            X.C1501000p3P.LJ(r6, r0, r5)     // Catch: java.lang.Exception -> L8e
            goto L84
        L82:
            r0 = r5
            goto L66
        L84:
            if (r3 == 0) goto L89
            r7.put(r3, r2)     // Catch: java.lang.Exception -> L8e
        L89:
            int r4 = r4 + 1
            goto L25
        L8c:
            r7 = r5
            goto Lb1
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.b.int1.gam.ext2.gol.pre4.mo.met24"
            java.lang.String r2 = "con1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "convert error:"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1501000p3P.LIZIZ(r6, r0, r5)
        Lb1:
            r12.LIZIZ = r7
            java.lang.String r0 = "metaModel init"
            X.C1501000p3P.LJ(r6, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1529270pn0.<init>(org.json.JSONObject):void");
    }
}
