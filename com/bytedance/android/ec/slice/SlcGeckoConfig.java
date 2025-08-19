package com.bytedance.android.ec.slice;

import X.C0D7S;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug;
import com.bytedance.forest.Forest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SlcGeckoConfig implements ISlcGeckoConfig {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(172));

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig
    public final Forest createForestInstance(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        return null;
    }

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig
    public final ISlcGeckoDebug getSlcGeckoDebug() {
        if (SliceInitService.INSTANCE.getIS_LOCAL_TEST$ec_sdk_release()) {
            return (C0D7S) this.LIZ.getValue();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject getGeckoSwitch() {
        /*
            r5 = this;
            com.bytedance.android.ec.slice.SliceInitService r4 = com.bytedance.android.ec.slice.SliceInitService.INSTANCE     // Catch: java.lang.Throwable -> L46
            boolean r0 = r4.getIS_LOCAL_TEST$ec_sdk_release()     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = "{}"
            if (r0 == 0) goto L3b
            com.bytedance.android.ec.sdk.helper.ECLocalService r0 = com.bytedance.android.ec.sdk.helper.ECLocalService.INSTANCE     // Catch: java.lang.Throwable -> L46
            com.bytedance.android.ec.local.api.IECLocalService r0 = r0.getInstance()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L1d
            com.bytedance.android.ec.local.api.buynow.IDebugShoppingService r0 = r0.debugShopping()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L1d
            com.bytedance.android.ec.local.api.buynow.SliceDebugOptSwitch r2 = r0.getSliceDebugOptSwitch()     // Catch: java.lang.Throwable -> L46
            goto L1e
        L1d:
            r2 = 0
        L1e:
            if (r2 == 0) goto L28
            boolean r1 = r2.getEnableUse()     // Catch: java.lang.Throwable -> L46
            r0 = 1
            if (r1 != r0) goto L28
            goto L29
        L28:
            r0 = 0
        L29:
            if (r0 == 0) goto L30
            org.json.JSONObject r0 = r2.getOptSwitchJSONObject()     // Catch: java.lang.Throwable -> L46
            return r0
        L30:
            org.json.JSONObject r0 = r4.getSliceOptSwitch()     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L45
            org.json.JSONObject r0 = X.C842603Av.LIZ(r3)     // Catch: java.lang.Throwable -> L46
            return r0
        L3b:
            org.json.JSONObject r0 = r4.getSliceOptSwitch()     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L45
            org.json.JSONObject r0 = X.C842603Av.LIZ(r3)     // Catch: java.lang.Throwable -> L46
        L45:
            return r0
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.sl.slc5"
            java.lang.String r2 = "ggecsw"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.ec.slice.SliceInitService r1 = com.bytedance.android.ec.slice.SliceInitService.INSTANCE
            java.lang.String r0 = "SlcGeckoConfig getGeckoSwitch error"
            r1.slcEnsureNotReachHere(r4, r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.slice.SlcGeckoConfig.getGeckoSwitch():org.json.JSONObject");
    }
}
