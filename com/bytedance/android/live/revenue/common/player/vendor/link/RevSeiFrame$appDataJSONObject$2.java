package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$appDataJSONObject$2 extends FunctionReferenceImpl implements Function0<JSONObject> {
    public RevSeiFrame$appDataJSONObject$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseAppDataJson", "parseAppDataJson()Lorg/json/JSONObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject invoke() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.receiver
            com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame r0 = (com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame) r0
            r0.getClass()
            r5 = 0
            kotlin.Lazy r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L41
            java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Throwable -> L41
            org.json.JSONObject r3 = (org.json.JSONObject) r3     // Catch: java.lang.Throwable -> L41
            java.lang.String r2 = "app_data"
            if (r3 == 0) goto L1c
            boolean r1 = r3.has(r2)     // Catch: java.lang.Throwable -> L41
            r0 = 1
            if (r1 != r0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            if (r0 == 0) goto L20
            goto L22
        L20:
            r1 = r5
            goto L3d
        L22:
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r3, r2)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L41
            kotlin.text.Regex r1 = new kotlin.text.Regex     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "\\\\"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = ""
            java.lang.String r0 = r1.replace(r2, r0)     // Catch: java.lang.Throwable -> L41
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L41
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L41
        L3d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L41
            goto L54
        L41:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.rev1.com.pl.ven.lin.rev2"
            java.lang.String r0 = "paappdj"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L54:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L5b
            r5 = r1
        L5b:
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame$appDataJSONObject$2.invoke():org.json.JSONObject");
    }
}
