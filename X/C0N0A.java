package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N0A, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0N0A extends C0N0E implements StatefulMethod {
    public final C584940Mq9 c;

    public abstract void LJ(IBDXBridgeContext iBDXBridgeContext, C584940Mq9 c584940Mq9, Map<String, ? extends Object> map, IDLXBridgeMethod.Callback callback);

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public C0N0A(C584940Mq9 mallJsbContext) {
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.c = mallJsbContext;
    }

    public final void LIZLLL(Map result, IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(result, "result");
        callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("data", result)));
    }

    public final void LJFF(Map result, IDLXBridgeMethod.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(result, "result");
        callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("data", result)));
    }

    public final void LIZJ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            LIZ(params, MapsKt__MapsKt.emptyMap());
            LJ(bridgeContext, this.c, params, callback);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.js.ecm30", "com_bytedance_android_shopping_mall_jsb_ECMallAsyncStatefulJsb__realHandle$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0N0E.LIZIZ(thM1869exceptionOrNullimpl.toString(), linkedHashMap);
            LIZLLL(linkedHashMap, callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085 A[DONT_GENERATE] */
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
            r10.LIZJ(r11, r12, r13)
        L27:
            return
        L28:
            java.lang.Class r0 = r10.getClass()
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L48
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L62
            java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L45
            r9 = r7
        L45:
            java.lang.String r7 = "webview"
            goto L71
        L48:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L62
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L62
            if (r1 != r0) goto L60
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L62
            java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L5d
            r9 = r7
        L5d:
            java.lang.String r7 = "lynx"
            goto L71
        L60:
            r1 = r7
            goto L73
        L62:
            r4 = move-exception
            r9 = r7
            goto L66
        L65:
            r4 = move-exception
        L66:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.js.ecm30"
            java.lang.String r0 = "com_bytedance_android_shopping_mall_jsb_ECMallAsyncStatefulJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L71:
            r1 = r7
            r7 = r9
        L73:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7c
            r5.collectJSBInfo(r7, r1, r8, r6)
        L7c:
            r10.LIZJ(r11, r12, r13)     // Catch: java.lang.Throwable -> L89
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L27
            r5.removeJSBInfo()
            return
        L89:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L93
            r5.removeJSBInfo()
        L93:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N0A.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
