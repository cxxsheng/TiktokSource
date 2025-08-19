package X;

import com.monitor.cloudmessage.callback.ITemplateConsumer;
import com.monitor.cloudmessage.entity.ConsumerResult;

/* renamed from: X.0HSK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HSK implements ITemplateConsumer {
    public final C0HSM LIZ = new C0HSM();
    public ConsumerResult LIZIZ;

    @Override // com.monitor.cloudmessage.callback.IConsumerResultCallback
    public final ConsumerResult getConsumerResult() {
        return this.LIZIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        r1 = r1.LIZ(r3);
     */
    @Override // com.monitor.cloudmessage.callback.ITemplateConsumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String handleTemplateMessage(org.json.JSONObject r7) {
        /*
            r6 = this;
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r7)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r5 = 0
            if (r0 != 0) goto L69
            X.0HSM r2 = r6.LIZ
            if (r2 == 0) goto L69
            com.google.gson.Gson r1 = r2.LIZ     // Catch: java.lang.Exception -> L3a
            java.lang.Class<com.ss.android.ugc.aweme.cloudcontrol.model.TemplateModel> r0 = com.ss.android.ugc.aweme.cloudcontrol.model.TemplateModel.class
            java.lang.Object r3 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L3a
            com.ss.android.ugc.aweme.cloudcontrol.model.TemplateModel r3 = (com.ss.android.ugc.aweme.cloudcontrol.model.TemplateModel) r3     // Catch: java.lang.Exception -> L3a
            java.util.List<X.0HSO> r0 = r2.LIZIZ     // Catch: java.lang.Exception -> L3a
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Exception -> L3a
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L3a
        L21:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L3a
            X.0HSO r1 = (X.C0HSO) r1     // Catch: java.lang.Exception -> L3a
            boolean r0 = r1.LIZIZ(r3)     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.cloudcontrol.model.TemplateResponse r1 = r1.LIZ(r3)     // Catch: java.lang.Exception -> L3a
            goto L54
        L38:
            r1 = r5
            goto L54
        L3a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.clo13.tem4.clo67"
            java.lang.String r0 = "htempay2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.ugc.aweme.cloudcontrol.model.TemplateResponse r1 = new com.ss.android.ugc.aweme.cloudcontrol.model.TemplateResponse
            r1.<init>()
            java.lang.String r0 = r4.getMessage()
            r1.message = r0
        L54:
            if (r1 != 0) goto L5f
            com.ss.android.ugc.aweme.cloudcontrol.model.TemplateResponse r1 = new com.ss.android.ugc.aweme.cloudcontrol.model.TemplateResponse
            r1.<init>()
            java.lang.String r0 = "No Handler"
            r1.message = r0
        L5f:
            r0 = 1
            com.monitor.cloudmessage.entity.ConsumerResult r0 = com.monitor.cloudmessage.entity.ConsumerResult.build(r0, r5, r5)
            r6.LIZIZ = r0
            java.lang.String r0 = r1.message
            return r0
        L69:
            r0 = 0
            com.monitor.cloudmessage.entity.ConsumerResult r0 = com.monitor.cloudmessage.entity.ConsumerResult.build(r0, r5, r5)
            r6.LIZIZ = r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HSK.handleTemplateMessage(org.json.JSONObject):java.lang.String");
    }
}
