package X;

import com.bytedance.android.ec.hybrid.monitor.ECHybridLogUtil;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4T, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4T implements IDLXBridgeMethod, StatefulMethod {
    public final Function1<Map<String, ? extends Object>, Map<String, Object>> a;
    public final String b;
    public final boolean c;
    public final IDLXBridgeMethod.Access d;
    public final IDLXBridgeMethod.Compatibility e;
    public final /* synthetic */ C610230Npq f;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.d;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return this.e;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.b;
    }

    public final void LIZ(IBDXBridgeContext bridgeContext, final Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.c) {
            ECWindowViewModel eCWindowViewModel = this.f.LIZ;
            Disposable disposableScheduleDirect = Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0N4U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0N4T c0n4t = this.a;
                    Map<String, ? extends Object> map = params;
                    IDLXBridgeMethod.Callback callback2 = callback;
                    Map<String, ? extends Object> map2 = (Map) c0n4t.a.invoke(map);
                    ECHybridLogUtil.INSTANCE.logNaJsbCall("ECLynxCard", map, map2, c0n4t.b);
                    callback2.invoke(map2);
                }
            });
            Intrinsics.checkNotNullExpressionValue(disposableScheduleDirect, "scheduleDirect(...)");
            eCWindowViewModel.add(disposableScheduleDirect);
            return;
        }
        Map<String, ? extends Object> map = (Map) this.a.invoke(params);
        ECHybridLogUtil.INSTANCE.logNaJsbCall("ECLynxCard", params, map, this.b);
        callback.invoke(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
        /*
            r10 = this;
            java.lang.String r7 = ""
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r8 = r0.getMethodName()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r1 = r0.LIZLLL()
            r0 = 0
            r2.setCurrentJsbUrl(r8, r1, r0)
            com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = r5.enableJsbHook()
            if (r0 != 0) goto L28
            r10.LIZ(r11, r12, r13)
        L27:
            return
        L28:
            java.lang.Class<X.0N4T> r0 = X.C0N4T.class
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L46
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
            if (r9 != 0) goto L43
            r9 = r7
        L43:
            java.lang.String r7 = "webview"
            goto L6f
        L46:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
            if (r1 != r0) goto L5e
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
            if (r9 != 0) goto L5b
            r9 = r7
        L5b:
            java.lang.String r7 = "lynx"
            goto L6f
        L5e:
            r1 = r7
            goto L71
        L60:
            r4 = move-exception
            r9 = r7
            goto L64
        L63:
            r4 = move-exception
        L64:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.wi.sho1.eve18.WindowPageCardBridge$AsyncableMethod"
            java.lang.String r0 = "com_bytedance_android_window_shop_eventcard_WindowPageCardBridge$AsyncableMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6f:
            r1 = r7
            r7 = r9
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7a
            r5.collectJSBInfo(r7, r1, r8, r6)
        L7a:
            r10.LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L27
            r5.removeJSBInfo()
            return
        L87:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L91
            r5.removeJSBInfo()
        L91:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N4T.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0N4T(C610230Npq c610230Npq, Function1<? super Map<String, ? extends Object>, ? extends Map<String, ? extends Object>> realHandler, String name, boolean z) {
        Intrinsics.checkNotNullParameter(realHandler, "realHandler");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f = c610230Npq;
        this.a = realHandler;
        this.b = name;
        this.c = z;
        this.d = IDLXBridgeMethod.Access.PUBLIC;
        this.e = IDLXBridgeMethod.Compatibility.Compatible;
    }
}
