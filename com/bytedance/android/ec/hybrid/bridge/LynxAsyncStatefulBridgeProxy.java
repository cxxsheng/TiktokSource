package com.bytedance.android.ec.hybrid.bridge;

import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "USE ECHybridAsyncStatefulBridge")
/* loaded from: classes7.dex */
public final class LynxAsyncStatefulBridgeProxy implements IDLXBridgeMethod, StatefulMethod {
    public final Function2<Map<String, ? extends Object>, IDLXBridgeMethod.Callback, Unit> a;
    public final String b;
    public final IDLXBridgeMethod.Access c;
    public final IDLXBridgeMethod.Compatibility d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return this.d;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LynxAsyncStatefulBridgeProxy(Function2<? super Map<String, ? extends Object>, ? super IDLXBridgeMethod.Callback, Unit> realHandler, String name) {
        Intrinsics.checkNotNullParameter(realHandler, "realHandler");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = realHandler;
        this.b = name;
        this.c = IDLXBridgeMethod.Access.PUBLIC;
        this.d = IDLXBridgeMethod.Compatibility.Compatible;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r16, final java.util.Map r17, final com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r18) {
        /*
            r15 = this;
            java.lang.String r10 = ""
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r16.getBridgeCall()
            java.lang.String r13 = r0.getMethodName()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r16.getBridgeCall()
            java.lang.String r1 = r0.LIZLLL()
            r0 = 0
            r2.setCurrentJsbUrl(r13, r1, r0)
            com.bytedance.timon.douyin.IUITrackerService r8 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = r8.enableJsbHook()
            java.lang.String r9 = "callback"
            java.lang.String r7 = "params"
            r12 = r18
            r11 = r17
            if (r0 != 0) goto L3d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r9)
            X.0MzV r1 = new X.0MzV
            r1.<init>()
            kotlin.jvm.functions.Function2<java.util.Map<java.lang.String, ? extends java.lang.Object>, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback, kotlin.Unit> r0 = r15.a
            r0.invoke(r11, r1)
        L3c:
            return
        L3d:
            java.lang.Class<com.bytedance.android.ec.hybrid.bridge.LynxAsyncStatefulBridgeProxy> r0 = com.bytedance.android.ec.hybrid.bridge.LynxAsyncStatefulBridgeProxy.class
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r16.getEngineView()     // Catch: java.lang.Exception -> L75
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L75
            if (r0 == 0) goto L5b
            android.view.View r0 = r16.getEngineView()     // Catch: java.lang.Exception -> L75
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L75
            java.lang.String r14 = r0.getUrl()     // Catch: java.lang.Exception -> L75
            if (r14 != 0) goto L58
            r14 = r10
        L58:
            java.lang.String r1 = "webview"
            goto L87
        L5b:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r16.getPlatformType()     // Catch: java.lang.Exception -> L75
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L75
            if (r1 != r0) goto L73
            android.view.View r0 = r16.getEngineView()     // Catch: java.lang.Exception -> L75
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L75
            java.lang.String r14 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L75
            if (r14 != 0) goto L70
            r14 = r10
        L70:
            java.lang.String r1 = "lynx"
            goto L87
        L73:
            r1 = r10
            goto L88
        L75:
            r5 = move-exception
            r14 = r10
            goto L79
        L78:
            r5 = move-exception
        L79:
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r2 = "c.b.a.e.hy.br.LynxAsyncStatefulBridgeProxy"
            r1 = r10
            java.lang.String r0 = "com_bytedance_android_ec_hybrid_bridge_LynxAsyncStatefulBridgeProxy_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r0, r4, r3)
            r10 = r14
            goto L88
        L87:
            r10 = r14
        L88:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L91
            r8.collectJSBInfo(r10, r1, r13, r6)
        L91:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r7)     // Catch: java.lang.Throwable -> Lab
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r9)     // Catch: java.lang.Throwable -> Lab
            X.0MzV r1 = new X.0MzV     // Catch: java.lang.Throwable -> Lab
            r1.<init>()     // Catch: java.lang.Throwable -> Lab
            kotlin.jvm.functions.Function2<java.util.Map<java.lang.String, ? extends java.lang.Object>, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback, kotlin.Unit> r0 = r15.a     // Catch: java.lang.Throwable -> Lab
            r0.invoke(r11, r1)     // Catch: java.lang.Throwable -> Lab
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L3c
            r8.removeJSBInfo()
            return
        Lab:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto Lb5
            r8.removeJSBInfo()
        Lb5:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.bridge.LynxAsyncStatefulBridgeProxy.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
