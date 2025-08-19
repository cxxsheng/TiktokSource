package com.bytedance.android.live.room.util;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AudienceInflateUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(422));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(421));

    @JvmStatic
    public static final View LIZ(AudienceViewInfo nitaViewInfo, Activity activity, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(nitaViewInfo, "nitaViewInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LIZIZ("AudienceView", nitaViewInfo.getResId(), nitaViewInfo.getTag(), activity, viewGroup, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b5  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.view.View LIZIZ(java.lang.String r15, int r16, java.lang.String r17, android.app.Activity r18, android.view.ViewGroup r19, boolean r20, android.view.LayoutInflater r21) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "logTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "nitaTag"
            r9 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "activity"
            r10 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            long r5 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r4 = com.bytedance.android.live.room.util.AudienceInflateUtil.LIZIZ
            java.lang.Object r0 = r4.getValue()
            java.lang.String r2 = "getValue(...)"
            r14 = r21
            r3 = r20
            r11 = r19
            r8 = r16
            if (r0 == 0) goto Lb5
            kotlin.Lazy r0 = com.bytedance.android.live.room.util.AudienceInflateUtil.LIZ
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb5
            java.lang.Class r0 = r10.getClass()
            java.lang.String r1 = r0.getCanonicalName()
            java.lang.String r0 = "com.ss.android.ugc.aweme.live.LivePlayActivity"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6a
            java.lang.Class r0 = r10.getClass()
            java.lang.String r1 = r0.getCanonicalName()
            java.lang.String r0 = "com.ss.android.ugc.aweme.live.LivePlayActivityV2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6a
            java.lang.Class r0 = r10.getClass()
            java.lang.String r1 = r0.getCanonicalName()
            java.lang.String r0 = "com.ss.android.ugc.aweme.live.multitask.LivePlayShadowActivity"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb5
        L6a:
            java.lang.Object r7 = r4.getValue()
            com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness r7 = (com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness) r7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            android.view.View r0 = r7.tryGetPreLoadLiveLayouts(r8, r9, r10, r11, r12, r13, r14)
        L7d:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "NitaInflate: enabled: "
            r3.append(r1)
            kotlin.Lazy r1 = com.bytedance.android.live.room.util.AudienceInflateUtil.LIZ
            java.lang.Object r1 = r1.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r3.append(r1)
            java.lang.String r1 = ", duration: "
            r3.append(r1)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r5
            r3.append(r1)
            java.lang.String r1 = "ms"
            r3.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.android.live.core.log.ALogger.i(r15, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        Lb5:
            java.lang.String r0 = "hostBusiness is null or nitaInflaterEnabled is closed or activity is not LivePlayActivity"
            com.bytedance.android.live.core.log.ALogger.w(r15, r0)
            if (r14 == 0) goto Lc2
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r14, r8, r11, r3)
            if (r0 != 0) goto L7d
        Lc2:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r10)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r8, r11, r3)
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.util.AudienceInflateUtil.LIZIZ(java.lang.String, int, java.lang.String, android.app.Activity, android.view.ViewGroup, boolean, android.view.LayoutInflater):android.view.View");
    }
}
