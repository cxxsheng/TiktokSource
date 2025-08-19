package X;

/* renamed from: X.0DhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350060DhB {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics LIZ() {
        /*
            r6 = this;
            boolean r0 = r6.LIZ
            if (r0 == 0) goto L70
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getBUY_NOW_ENABLE_FOLDABLE_SCREEN_OPT()
            r5 = 1066611507(0x3f933333, float:1.15)
            if (r0 == 0) goto L6c
            int r0 = com.bytedance.android.ec.core.utils.ScreenUtils.getScreenWidth2Dp()
            float r4 = (float) r0
            r0 = 1138204672(0x43d7a000, float:431.25)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6c
            float r4 = r4 / r5
        L1a:
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics$Companion r3 = com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics.Companion
            boolean r0 = r6.LIZIZ
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L69
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            java.lang.Float r0 = r0.getCurrentFontScale()
            if (r0 == 0) goto L69
            float r1 = r0.floatValue()
        L2e:
            boolean r0 = r6.LIZIZ
            if (r0 == 0) goto L66
            com.bytedance.android.ec.core.abtest.ECSettingKeys r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.INSTANCE
            boolean r0 = r0.getIEC_BUYNOW_ENABLE_BIG_FONT()
            if (r0 == 0) goto L66
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            java.lang.Float r0 = r0.getCurrentFontScale()
            float r0 = X.C337620D5h.LJ(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L66
        L48:
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r2 = r3.getSlcDisplayMetricsOnWidthAndScale(r4, r5, r1)
        L4c:
            kotlin.Lazy r0 = com.bytedance.android.shopping.buynow.tracker.BuyNowLog.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enableUiAdapt:"
            r1.append(r0)
            boolean r0 = r6.LIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BuyNowPageConfig"
            com.bytedance.android.shopping.buynow.tracker.BuyNowLog.LIZLLL(r0, r1)
            return r2
        L66:
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L48
        L69:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L2e
        L6c:
            r4 = 1136361472(0x43bb8000, float:375.0)
            goto L1a
        L70:
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics$Companion r1 = com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics.Companion
            boolean r0 = r6.LIZIZ
            r1.getClass()
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r2 = com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics.Companion.LIZ(r0)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C350060DhB.LIZ():com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics");
    }

    public C350060DhB(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    public /* synthetic */ C350060DhB(boolean z, int i) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0);
    }
}
