package X;

/* renamed from: X.0WKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825820WKz {
    public static final C0WL8 LIZ = new InterfaceC825660WKj() { // from class: X.0WL8
        /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        @Override // X.InterfaceC825660WKj
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(int r7, long r8, java.lang.String r10) throws org.json.JSONException {
            /*
                r6 = this;
                r5 = 1
                r2 = 0
                r3 = 0
                java.lang.String r4 = "1"
                r0 = 200(0xc8, float:2.8E-43)
                if (r7 != r0) goto L33
                X.0WKk r0 = X.C0WBQ.LIZ     // Catch: java.lang.Exception -> L28
                com.bytedance.bdturing.BdTuringConfig r0 = r0.LIZ     // Catch: java.lang.Exception -> L28
                if (r0 == 0) goto L35
                android.content.Context r1 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L28
                if (r1 == 0) goto L35
                java.lang.String r0 = "bd_turning_settings_init"
                android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r2)     // Catch: java.lang.Exception -> L28
                android.content.SharedPreferences$Editor r1 = r0.edit()     // Catch: java.lang.Exception -> L28
                java.lang.String r0 = "inited"
                r1.putBoolean(r0, r5)     // Catch: java.lang.Exception -> L28
                r1.commit()     // Catch: java.lang.Exception -> L28
                goto L35
            L28:
                r5 = move-exception
                java.lang.String r2 = "recordSettingsInited"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "c.b.bdt.dom.SettingsManager"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r0, r2, r1, r4)
                goto L35
            L33:
                if (r7 != r0) goto L36
            L35:
                r5 = 0
            L36:
                java.lang.String r0 = "turing_setting_request_date"
                boolean r0 = com.bytedance.bdturing.EventReport.LJIIL(r0)
                if (r0 == 0) goto L67
                org.json.JSONObject r2 = new org.json.JSONObject
                r2.<init>()
                java.lang.String r0 = "duration"
                r2.put(r0, r8)     // Catch: org.json.JSONException -> L5a
                java.lang.String r0 = "result"
                r2.put(r0, r5)     // Catch: org.json.JSONException -> L5a
                java.lang.String r1 = "key"
                java.lang.String r0 = "setting"
                r2.put(r1, r0)     // Catch: org.json.JSONException -> L5a
                java.lang.String r0 = "turing_verify_sdk"
                com.bytedance.bdturing.EventReport.onEvent(r0, r2, r3)
                return
            L5a:
                r3 = move-exception
                java.lang.String r2 = "statisticSetting"
                java.lang.String r1 = "org/json/JSONException"
                java.lang.String r0 = "c.b.bdt.EventReport"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r4)
                X.C0WBP.LIZIZ(r3)
            L67:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0WL8.LIZ(int, long, java.lang.String):void");
        }
    };
}
