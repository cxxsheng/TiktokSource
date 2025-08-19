package X;

import com.bytedance.bpea.cert.token.ApiContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;

/* renamed from: X.0iXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250470iXK {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.bpea.cert.token.PageContext LIZIZ(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r7) {
        /*
            android.view.View r0 = r7.getEngineView()
            boolean r0 = r0 instanceof android.webkit.WebView
            java.lang.String r5 = ""
            if (r0 == 0) goto L60
            android.view.View r0 = r7.getEngineView()
            if (r0 == 0) goto Lac
            android.webkit.WebView r0 = (android.webkit.WebView) r0
            java.lang.String r6 = r0.getUrl()
            if (r6 == 0) goto L9d
        L18:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L5e
            com.bytedance.bpea.cert.token.session.SessionChecker r2 = com.bytedance.bpea.cert.token.session.SessionChecker.INSTANCE
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = r7.getPlatformType()
            int[] r1 = X.C1152830fzq.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r3) goto L5b
            if (r0 != r4) goto La6
            com.bytedance.bpea.cert.token.PageContext$Type r1 = com.bytedance.bpea.cert.token.PageContext.Type.WebView
        L34:
            android.view.View r0 = r7.getEngineView()
            java.lang.String r0 = r2.getLatestUrl(r1, r0)
            if (r0 == 0) goto L3f
            r5 = r0
        L3f:
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = r7.getPlatformType()
            int[] r1 = X.C1152830fzq.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r3) goto L58
            if (r0 != r4) goto La0
            com.bytedance.bpea.cert.token.PageContext$Type r2 = com.bytedance.bpea.cert.token.PageContext.Type.WebView
        L51:
            r1 = 0
            com.bytedance.bpea.cert.token.PageContext r0 = new com.bytedance.bpea.cert.token.PageContext
            r0.<init>(r5, r2, r1)
            return r0
        L58:
            com.bytedance.bpea.cert.token.PageContext$Type r2 = com.bytedance.bpea.cert.token.PageContext.Type.Lynx
            goto L51
        L5b:
            com.bytedance.bpea.cert.token.PageContext$Type r1 = com.bytedance.bpea.cert.token.PageContext.Type.Lynx
            goto L34
        L5e:
            r5 = r6
            goto L3f
        L60:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r7.getPlatformType()
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX
            if (r1 != r0) goto L9d
            android.view.View r0 = r7.getEngineView()     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L7d
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Throwable -> L85
            java.lang.String r6 = r0.getTemplateUrl()     // Catch: java.lang.Throwable -> L85
            if (r6 != 0) goto L77
            r6 = r5
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L88
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L88
            goto L18
        L7d:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = "null cannot be cast to non-null type com.lynx.tasm.LynxView"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L85
            throw r1     // Catch: java.lang.Throwable -> L85
        L85:
            r4 = move-exception
            r6 = r5
            goto L89
        L88:
            r4 = move-exception
        L89:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bp.ext2.XBridge3ExtensionKt"
            java.lang.String r0 = "getPageContext"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            goto L18
        L9d:
            r6 = r5
            goto L18
        La0:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        La6:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Lac:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type android.webkit.WebView"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1250470iXK.LIZIZ(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext):com.bytedance.bpea.cert.token.PageContext");
    }

    public static final ApiContext LIZ(IBDXBridgeContext iBDXBridgeContext, String str) {
        return new ApiContext(str, iBDXBridgeContext.getNamespace(), null, null, "piper");
    }
}
