package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC486290IvQ implements Runnable {
    public CallbackRunnable _d_p;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r12 = this;
            android.content.SharedPreferences r11 = X.C486310IvS.LIZ()
            r8 = 1
            r4 = 0
            java.lang.String r3 = "InnerEventHandler"
            if (r11 != 0) goto L14
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.String r0 = "host_check: no prefs"
            r1[r4] = r0
            com.tt.miniapphost.AppBrandLogger.d(r3, r1)
            return
        L14:
            java.util.Map r9 = r11.getAll()
            if (r9 == 0) goto Lc9
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto Lc9
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Set r0 = r9.keySet()
            java.util.Iterator r10 = r0.iterator()
        L2d:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r2 = r10.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r9.get(r2)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L2d
            java.lang.String r6 = r1.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L2d
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L2d
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L64
            java.lang.String r0 = "@"
            java.lang.String[] r2 = r2.split(r0)
            int r1 = r2.length
            r0 = 2
            if (r1 != r0) goto L64
            r2 = r2[r4]
            goto L66
        L64:
            java.lang.String r2 = ""
        L66:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L74
            r1.<init>(r6)     // Catch: org.json.JSONException -> L74
            X.0IvR r0 = new X.0IvR     // Catch: org.json.JSONException -> L74
            r0.<init>(r2, r1, r4)     // Catch: org.json.JSONException -> L74
            r5.add(r0)
            goto L2d
        L74:
            r7 = move-exception
            java.lang.String r6 = "c.mi.me.m.ev.rem3.inn14"
            java.lang.String r2 = "buent4"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)
            java.lang.String r0 = "host_check"
            com.tt.miniapphost.AppBrandLogger.eWithThrowable(r3, r0, r7)
            goto L2d
        L86:
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.String r0 = "checkAndReportSavedEvents: clear"
            r1[r4] = r0
            com.tt.miniapphost.AppBrandLogger.d(r3, r1)
            android.content.SharedPreferences$Editor r0 = r11.edit()
            android.content.SharedPreferences$Editor r0 = r0.clear()
            r0.apply()
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto Laa
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.String r0 = "host_check: empty events"
            r1[r4] = r0
            com.tt.miniapphost.AppBrandLogger.d(r3, r1)
            return
        Laa:
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkAndReportSavedEvents: report="
            r1.append(r0)
            int r0 = r5.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r4] = r0
            com.tt.miniapphost.AppBrandLogger.d(r3, r2)
            X.C486310IvS.LIZJ(r5)
            return
        Lc9:
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.String r0 = "host_check: prefs empty events"
            r1[r4] = r0
            com.tt.miniapphost.AppBrandLogger.d(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC486290IvQ.run():void");
    }
}
