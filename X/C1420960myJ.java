package X;

import com.bytedance.android.annie.bridge.method.abs.PiaRenderingExecuteResultModel;

/* renamed from: X.0myJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420960myJ extends AbstractC1411180miX<C1412360mkR, PiaRenderingExecuteResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r11, com.bytedance.ies.web.jsbridge2.CallContext r12) {
        /*
            r10 = this;
            X.0mkR r11 = (X.C1412360mkR) r11
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r5 = r11.LIZIZ()
            if (r5 == 0) goto L82
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L82
            r7 = 0
            com.google.gson.JsonObject r2 = r11.LIZ()     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L31
            com.google.gson.Gson r1 = X.C1444660naX.LIZJ     // Catch: java.lang.Throwable -> L33
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L33
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L31
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L33
        L2d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L33
            goto L46
        L31:
            r1 = r7
            goto L2d
        L33:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ann.br.met.pia6"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L46:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4d
            r7 = r1
        L4d:
            java.util.Map r7 = (java.util.Map) r7
            X.1GBA r0 = X.C1538120q1H.LIZ
            X.0myI r8 = new X.0myI
            r8.<init>()
            X.0myK r9 = new X.0myK
            r9.<init>()
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Class<X.01vD> r0 = X.InterfaceC530001vD.class
            java.lang.Object r4 = X.C525001uP.LIZ(r0)
            X.01vD r4 = (X.InterfaceC530001vD) r4
            if (r4 != 0) goto L75
            com.bytedance.pia.core.api.bridge.PiaMethod$Error r1 = new com.bytedance.pia.core.api.bridge.PiaMethod$Error
            java.lang.String r0 = "not implemented!"
            r1.<init>(r0)
            r9.accept(r1)
            return
        L75:
            java.lang.String r6 = "annie"
            if (r7 != 0) goto L7e
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
        L7e:
            r4.LIZ(r5, r6, r7, r8, r9)
            return
        L82:
            com.bytedance.pia.core.api.bridge.PiaMethod$Error r1 = new com.bytedance.pia.core.api.bridge.PiaMethod$Error
            java.lang.String r0 = "'url' can not be null!"
            r1.<init>(r0)
            r10.finishWithFailure(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1420960myJ.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
