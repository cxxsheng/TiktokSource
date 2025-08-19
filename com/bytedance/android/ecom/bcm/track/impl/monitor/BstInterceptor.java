package com.bytedance.android.ecom.bcm.track.impl.monitor;

import O.O;
import X.C155N;
import X.C20308514Rs;
import X.C2302131Ex6;
import X.C967430bAo;
import X.C967440bAp;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.gson.JsonElement;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS934S0100000_50;

/* loaded from: classes47.dex */
public final class BstInterceptor implements Interceptor {
    public final List<ContentParser> a;

    /* JADX WARN: Multi-variable type inference failed */
    public BstInterceptor(List<? extends ContentParser> list) {
        this.a = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r15) {
        /*
            r14 = this;
            com.bytedance.retrofit2.client.Request r6 = r15.request()
            r5 = 0
            r4 = 0
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r3 = r6.getPath()     // Catch: java.lang.Throwable -> L96
            r2 = 1
            if (r3 == 0) goto La2
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L96
            if (r0 <= 0) goto L24
            char r1 = kotlin.text.StringsKt.last(r3)     // Catch: java.lang.Throwable -> L96
            r0 = 47
            if (r1 != r0) goto L24
            java.lang.String r3 = kotlin.text.StringsKt.dropLast(r3, r2)     // Catch: java.lang.Throwable -> L96
        L24:
            com.bytedance.android.ecom.bcm.track.impl.monitor.RequestBstMonitor r0 = com.bytedance.android.ecom.bcm.track.impl.monitor.RequestBstMonitor.INSTANCE     // Catch: java.lang.Throwable -> L96
            java.util.List r11 = r0.getCheckPoint(r3)     // Catch: java.lang.Throwable -> L96
            if (r11 == 0) goto La2
            java.lang.String r1 = r6.getMethod()     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "POST"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L96
            r0 = r0 ^ 1
            if (r0 != 0) goto La2
            boolean r0 = r11.isEmpty()     // Catch: java.lang.Throwable -> L96
            if (r0 != 0) goto La2
            boolean r0 = r11.isEmpty()     // Catch: java.lang.Throwable -> L96
            if (r0 != 0) goto La2
            X.1Ex6 r7 = new X.1Ex6     // Catch: java.lang.Throwable -> L96
            java.lang.String r8 = r6.getPath()     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "request.path"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r9 = r6.getUrl()     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "request.url"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r9, r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r10 = r6.getMethod()     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "request.method"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r10, r0)     // Catch: java.lang.Throwable -> L96
            com.bytedance.retrofit2.mime.TypedOutput r2 = r6.getBody()     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "request.body"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "charset"
            com.bytedance.retrofit2.client.Header r0 = r6.getFirstHeader(r0)     // Catch: java.lang.Throwable -> L96
            if (r0 == 0) goto L93
            java.lang.String r1 = r0.getValue()     // Catch: java.lang.Throwable -> L96
            if (r1 == 0) goto L93
        L7a:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L96
            r0.<init>()     // Catch: java.lang.Throwable -> L96
            r2.writeTo(r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r13 = r0.toString(r1)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "output.toString(charsetName)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r13, r0)     // Catch: java.lang.Throwable -> L96
            java.util.List r12 = r6.getHeaders()     // Catch: java.lang.Throwable -> L96
            r7.<init>(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L96
            goto La3
        L93:
            java.lang.String r1 = "UTF-8"
            goto L7a
        L96:
            r7 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.eco.bc.tr.im.mon.BstInterceptor"
            java.lang.String r0 = "int"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r3, r2)
        La2:
            r7 = r4
        La3:
            com.bytedance.retrofit2.SsResponse r3 = r15.proceed(r6)
            if (r7 == 0) goto Lb8
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.BtmThreadExecutor r2 = r0.getThreadExecutor()
            com.bytedance.android.ecom.bcm.track.impl.monitor.BstInterceptor$monitor$1 r1 = new com.bytedance.android.ecom.bcm.track.impl.monitor.BstInterceptor$monitor$1
            r1.<init>(r14, r7, r3)
            r0 = 2
            com.bytedance.android.btm.api.BtmThreadExecutor.DefaultImpls.submitCPUTask$default(r2, r1, r5, r0, r4)
        Lb8:
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.monitor.BstInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    public static List LIZ(C2302131Ex6 c2302131Ex6, List list) {
        JsonElement jsonElementLIZJ;
        try {
            jsonElementLIZJ = C155N.LIZIZ.LIZIZ(c2302131Ex6.LIZLLL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.mon.BstInterceptor", "request2JsonV2", "java/lang/Throwable", ProfileManager.VERSION);
            jsonElementLIZJ = null;
        }
        if (jsonElementLIZJ == null) {
            jsonElementLIZJ = ContentParser.Form.LIZJ(c2302131Ex6.LIZLLL);
        }
        String str = c2302131Ex6.LIZ;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C967430bAo.LIZ;
        Object requestChecker = concurrentHashMap.get(str);
        if (requestChecker == null) {
            requestChecker = new RequestChecker(list);
            concurrentHashMap.put(str, requestChecker);
        }
        return ((RequestChecker) requestChecker).LIZ(jsonElementLIZJ);
    }

    public static void LIZIZ(C2302131Ex6 c2302131Ex6, List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((C967440bAp) it.next()).LIZ) {
                    IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 3022, O.C("加购或提单请求缺少bcm_chain!\npath:", c2302131Ex6.LIZ), null, C20308514Rs.LIZ(), null, false, new ALambdaS934S0100000_50(c2302131Ex6, 36), 52, null);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0151 A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #1 {all -> 0x0156, blocks: (B:45:0x00e6, B:47:0x00ef, B:49:0x00f3, B:51:0x00fb, B:53:0x0101, B:55:0x0107, B:56:0x010b, B:58:0x0111, B:59:0x012c, B:61:0x0132, B:63:0x013f, B:66:0x0144, B:69:0x0151), top: B:101:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d4  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.HashMap, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final java.lang.String r26, java.util.List<X.C967440bAp> r27, final com.bytedance.retrofit2.SsResponse<?> r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.monitor.BstInterceptor.LIZJ(java.lang.String, java.util.List, com.bytedance.retrofit2.SsResponse):void");
    }
}
