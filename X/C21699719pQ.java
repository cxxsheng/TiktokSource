package X;

import org.json.JSONObject;

/* renamed from: X.19pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21699719pQ {
    public static boolean LIZ;
    public static JSONObject LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ() throws java.lang.Throwable {
        /*
            boolean r0 = X.C21699719pQ.LIZ
            r12 = 0
            if (r0 == 0) goto Ld6
            org.json.JSONObject r0 = X.C21699719pQ.LIZIZ
            if (r0 != 0) goto Ld3
            java.lang.String r9 = "java/io/IOException"
            java.lang.String r8 = "getJsonObjectFromDebug"
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.getInstance()
            android.content.Context r1 = r0.LIZ
            java.lang.String r3 = "ttwebview.json"
            boolean r0 = X.C21699319pM.LJI(r1, r3)
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r5 = "c.b.ly.we.uti.DebugUtil"
            java.lang.String r4 = "1"
            if (r0 != 0) goto L27
            r2 = r12
        L22:
            X.C21699719pQ.LIZIZ = r2
            if (r2 != 0) goto L67
            return r12
        L27:
            android.content.res.AssetManager r0 = r1.getAssets()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r11 = 0
            r6 = 1
            java.io.BufferedReader r10 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb0
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb0
            java.io.InputStream r0 = r0.open(r3)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb0
            r1.<init>(r0)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb0
            r10.<init>(r1)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb0
        L40:
            java.lang.String r0 = r10.readLine()     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            if (r0 == 0) goto L4a
            r2.append(r0)     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            goto L40
        L4a:
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            r2.<init>(r0)     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            r10.close()     // Catch: java.io.IOException -> L57
            goto L22
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r8, r9, r4)
            java.lang.String[] r1 = new java.lang.String[r6]
            java.lang.String r0 = r0.toString()
            r1[r11] = r0
            X.C21704119q8.LIZIZ(r1)
            goto L22
        L67:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc8
            r2.<init>()     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "[Settings] Get config from assets in debugMode. soVersion:"
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            org.json.JSONObject r1 = X.C21699719pQ.LIZIZ     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = "sdk_upto_so_versioncode"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> Lc8
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> Lc8
            X.C21704019q7.LIZLLL(r0)     // Catch: java.lang.Exception -> Lc8
            goto Ld3
        L84:
            r3 = move-exception
            goto L88
        L86:
            r3 = move-exception
            r10 = r12
        L88:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r5, r8, r7, r4)     // Catch: java.lang.Throwable -> Lae
            java.lang.String[] r2 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "json error:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> Lae
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lae
            r2[r11] = r0     // Catch: java.lang.Throwable -> Lae
            X.C21704119q8.LIZIZ(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "ttwebview.json has error!"
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> Lae
            throw r1     // Catch: java.lang.Throwable -> Lae
        Lae:
            r2 = move-exception
            goto Lb2
        Lb0:
            r2 = move-exception
            r10 = r12
        Lb2:
            if (r10 == 0) goto Lc7
            r10.close()     // Catch: java.io.IOException -> Lb8
            throw r2
        Lb8:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r8, r9, r4)
            java.lang.String[] r1 = new java.lang.String[r6]
            java.lang.String r0 = r0.toString()
            r1[r11] = r0
            X.C21704119q8.LIZIZ(r1)
        Lc7:
            throw r2
        Lc8:
            r1 = move-exception
            java.lang.String r0 = "getDebugJsonObject"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r7, r4)
            java.lang.String r0 = "[Settings] Get config from assets. "
            X.C21704019q7.LIZJ(r0, r1)
        Ld3:
            org.json.JSONObject r0 = X.C21699719pQ.LIZIZ
            return r0
        Ld6:
            java.lang.String r0 = "[DebugUtil] should never get here! erro get debug json object"
            X.C21704019q7.LIZIZ(r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21699719pQ.LIZ():org.json.JSONObject");
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x006f: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:17170543), block:B:28:0x006f */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(java.lang.String r11) {
        /*
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "1"
            java.lang.String r5 = "getJsonObjectFromFile"
            java.lang.String r4 = "c.b.ly.we.uti.DebugUtil"
            r10 = 0
            r3 = 1
            r9 = 0
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r0.<init>(r11)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
            r1.<init>()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
        L1a:
            java.lang.String r0 = r8.readLine()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
            if (r0 == 0) goto L24
            r1.append(r0)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
            goto L1a
        L24:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
            r2.<init>(r0)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L6e
            r8.close()     // Catch: java.io.IOException -> L31
            goto L41
        L31:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            java.lang.String[] r1 = new java.lang.String[r3]
            java.lang.String r0 = r0.toString()
            r1[r10] = r0
            X.C21704119q8.LIZIZ(r1)
            return r2
        L41:
            return r2
        L42:
            r2 = move-exception
            goto L48
        L44:
            r2 = move-exception
            goto L70
        L46:
            r2 = move-exception
            r8 = r9
        L48:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L6e
            java.lang.String[] r1 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L6e
            r1[r10] = r0     // Catch: java.lang.Throwable -> L6e
            X.C21704119q8.LIZIZ(r1)     // Catch: java.lang.Throwable -> L6e
            if (r8 == 0) goto L6d
            r8.close()     // Catch: java.io.IOException -> L5e
            return r9
        L5e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            java.lang.String[] r1 = new java.lang.String[r3]
            java.lang.String r0 = r0.toString()
            r1[r10] = r0
            X.C21704119q8.LIZIZ(r1)
        L6d:
            return r9
        L6e:
            r2 = move-exception
            r9 = r8
        L70:
            if (r9 == 0) goto L85
            r9.close()     // Catch: java.io.IOException -> L76
            throw r2
        L76:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            java.lang.String[] r1 = new java.lang.String[r3]
            java.lang.String r0 = r0.toString()
            r1[r10] = r0
            X.C21704119q8.LIZIZ(r1)
        L85:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21699719pQ.LIZIZ(java.lang.String):org.json.JSONObject");
    }
}
