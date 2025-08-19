package X;

import com.bytedance.android.live.browser.jsbridge.base.GetCurrentDegradeInfoResultModel;
import com.google.gson.JsonObject;

/* renamed from: X.0mor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415100mor extends AbstractC1414810moO<JsonObject, GetCurrentDegradeInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0mos] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r9, com.bytedance.ies.web.jsbridge2.CallContext r10) {
        /*
            r8 = this;
            com.google.gson.JsonObject r9 = (com.google.gson.JsonObject) r9
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.live.browser.jsbridge.base.GetCurrentDegradeInfoResultModel r3 = new com.bytedance.android.live.browser.jsbridge.base.GetCurrentDegradeInfoResultModel
            r3.<init>()
            X.0mos r2 = new X.0mos
            r2.<init>()
            r6 = 0
            java.lang.String r0 = "scene"
            com.google.gson.JsonElement r0 = r9.get(r0)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.getAsString()     // Catch: java.lang.Throwable -> L29
        L23:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L29
            goto L3c
        L27:
            r1 = r6
            goto L23
        L29:
            r7 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r1 = "c.b.a.l.bro1.j.new.GetCurrentDegradeInfoMethod"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r5, r4)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r1)
        L3c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L43
            r6 = r1
        L43:
            kotlin.Lazy r0 = com.bytedance.android.live.browser.utils.DegradeUtils.LIZ
            X.0aLK r0 = X.C935510aLK.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L73
            java.lang.String r0 = "live_resource_hour_rank_anim"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L82
            int r0 = X.C1415770mpw.a
        L5e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LIZ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2.LIZIZ(r0)
            r3.LIZ(r2)
            r8.finishWithResult(r3)
            return
        L73:
            kotlin.Lazy r0 = com.bytedance.android.live.browser.utils.DegradeUtils.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager r0 = (com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager) r0
            if (r0 == 0) goto L82
            int r0 = r0.getCurrentPerformanceLevel()
            goto L5e
        L82:
            r0 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1415100mor.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
