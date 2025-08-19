package X;

/* renamed from: X.0p98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504550p98 extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "sendLogV3";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    @Override // X.InterfaceC1519340pWz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC21510018zv r15, org.json.JSONObject r16, X.InterfaceC1565110qio r17) throws org.json.JSONException {
        /*
            r14 = this;
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r1 = "params"
            r3 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r0 = "iReturn"
            r2 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "eventName"
            java.lang.String r7 = r3.optString(r0)
            org.json.JSONObject r4 = r3.optJSONObject(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Lad
            if (r4 == 0) goto Lad
            java.util.Iterator r3 = r4.keys()
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
        L2e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = r4.optString(r1)
            r3.remove()
            r13.put(r1, r0)
            goto L2e
        L45:
            java.lang.String r4 = "ad_extra_data"
            java.lang.Object r0 = r13.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7b
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L58
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L58
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L58
            goto L6b
        L58:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com1.f.lok.bri.lok13"
            java.lang.String r0 = "h"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r3)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r3)
        L6b:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 == 0) goto L77
            r3 = r1
        L77:
            org.json.JSONObject r3 = (org.json.JSONObject) r3
            if (r3 != 0) goto L80
        L7b:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L80:
            java.lang.String r1 = "is_loki"
            r0 = 1
            r3.put(r1, r0)
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r15.LJIIIZ()
            java.lang.String r1 = r0.getComponentId()
            java.lang.String r0 = "loki_component_id"
            r3.put(r0, r1)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            r13.put(r4, r0)
            java.lang.String r8 = "com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiSendLogV3BridgeMethod"
            java.lang.String r9 = "com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiSendLogV3BridgeMethod"
            java.lang.String r10 = "handle"
            java.lang.String r11 = "(Lcom/bytedance/ies/android/loki_api/component/ILokiComponent;Lorg/json/JSONObject;Lcom/bytedance/ies/android/loki_api/bridge/ILokiReturn;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.LIZJ(r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r0 = "success"
            r2.onSuccess(r0)
            return
        Lad:
            r1 = 0
            java.lang.String r0 = "eventName is null or params is null"
            r2.onFailed(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1504550p98.LIZIZ(X.18zv, org.json.JSONObject, X.0qio):void");
    }
}
