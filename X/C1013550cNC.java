package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.ab.LocalLifeBcmChainConfig;

/* renamed from: X.0cNC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013550cNC implements IInterceptor {
    public final String[] a = {"channel", "bundle", "enter_from", "biz_code", "poi_id"};

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "SaleChannelInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Intent extra;
        Bundle extras;
        if (LocalLifeBcmChainConfig.LIZ().LJIIIIZZ() != 1 || routeIntent == null || (extra = routeIntent.getExtra()) == null || (extras = extra.getExtras()) == null) {
            return false;
        }
        return extras.containsKey("sale_channel");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x0011, B:10:0x0019, B:12:0x001f, B:14:0x002e, B:16:0x0034, B:32:0x007c, B:18:0x003b, B:20:0x0041, B:21:0x0045, B:27:0x0060, B:29:0x0066, B:30:0x006a, B:31:0x006e), top: B:37:0x0005 }] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r16, com.bytedance.router.RouteIntent r17) {
        /*
            r15 = this;
            r8 = 0
            r2 = 0
            r5 = r15
            if (r17 == 0) goto L5c
            android.content.Intent r0 = r17.getExtra()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L60
            android.os.Bundle r1 = r0.getExtras()     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L60
            java.lang.String r0 = "sale_channel"
            java.lang.String r6 = r1.getString(r0)     // Catch: java.lang.Throwable -> L82
            if (r6 == 0) goto L59
            int r0 = r6.length()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L59
            java.lang.String r0 = "."
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L82
            r10 = 6
            r9 = r8
            r11 = r2
            java.util.List r1 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L3b
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L3b
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L82
            r0 = 3
            if (r1 == r0) goto L7c
        L3b:
            android.content.Intent r0 = r17.getExtra()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L45
            android.net.Uri r2 = r0.getData()     // Catch: java.lang.Throwable -> L82
        L45:
            java.lang.String r10 = r17.getOriginUrl()     // Catch: java.lang.Throwable -> L82
            java.lang.String r11 = "format_error"
            X.0aJn r9 = new X.0aJn     // Catch: java.lang.Throwable -> L82
            r12 = r6
            r13 = r5
            r14 = r2
            r9.<init>()     // Catch: java.lang.Throwable -> L82
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR     // Catch: java.lang.Throwable -> L82
            bolts.Task.call(r9, r0)     // Catch: java.lang.Throwable -> L82
            goto L7c
        L59:
            if (r17 == 0) goto L5c
            goto L60
        L5c:
            r6 = r2
            if (r17 == 0) goto L6e
            goto L6a
        L60:
            android.content.Intent r0 = r17.getExtra()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L5c
            android.net.Uri r6 = r0.getData()     // Catch: java.lang.Throwable -> L82
        L6a:
            java.lang.String r2 = r17.getOriginUrl()     // Catch: java.lang.Throwable -> L82
        L6e:
            java.lang.String r3 = "null"
            java.lang.String r4 = "空值！"
            X.0aJn r1 = new X.0aJn     // Catch: java.lang.Throwable -> L82
            r1.<init>()     // Catch: java.lang.Throwable -> L82
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR     // Catch: java.lang.Throwable -> L82
            bolts.Task.call(r1, r0)     // Catch: java.lang.Throwable -> L82
        L7c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L82
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L82
            goto L95
        L82:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.int2.sal3"
            java.lang.String r2 = "ointrou"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L95:
            kotlin.Result.m1869exceptionOrNullimpl(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1013550cNC.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
