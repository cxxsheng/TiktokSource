package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508380pFJ implements C1GD2<JSONObject, Object> {
    public static final WebPlatformDataProcessor LIZLLL = new WebPlatformDataProcessor();
    public final String LIZ;
    public final String LIZIZ;
    public final IDLXBridgeMethod LIZJ;

    public C1508380pFJ(String bid, String methodName, IDLXBridgeMethod xBridgeMethod) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(xBridgeMethod, "xBridgeMethod");
        this.LIZ = bid;
        this.LIZIZ = methodName;
        this.LIZJ = xBridgeMethod;
    }

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) throws JSONException {
        String str;
        IDLXBridgeMethod.Callback callback;
        CommonConfig commonConfig;
        Boolean boolLLILIL;
        JSONObject jSONObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService == null || (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) == null || (boolLLILIL = commonConfig.LLILIL()) == null || boolLLILIL.booleanValue()) {
            String name = this.LIZJ.getName();
            if (Intrinsics.areEqual(name, "x.request")) {
                str = "header";
            } else if (Intrinsics.areEqual(name, "fetch")) {
                str = "headers";
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("Anniex-Prefetch", ProfileManager.VERSION);
            jSONObject.put(str, jSONObjectOptJSONObject);
        }
        Map<String, Object> mapTransformPlatformDataToMap = LIZLLL.transformPlatformDataToMap(this.LIZJ.getClass(), jSONObject);
        if (mapTransformPlatformDataToMap == null && (mapTransformPlatformDataToMap = ConvertUtils.INSTANCE.jsonToMap(jSONObject)) == null) {
            mapTransformPlatformDataToMap = MapsKt__MapsKt.emptyMap();
        }
        String str2 = "";
        WebBridgeCall webBridgeCall = new WebBridgeCall(this.LIZIZ, jSONObject, "");
        if (Intrinsics.areEqual(this.LIZ, "webcast")) {
            str2 = "webcast";
        }
        final C1508350pFG c1508350pFG = new C1508350pFG(bridge, webBridgeCall, str2);
        if (Intrinsics.areEqual(this.LIZ, "webcast")) {
            callback = new IDLXBridgeMethod.Callback() { // from class: X.0pFK
                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                public final void invoke(Map<String, ? extends Object> data) {
                    Object objCreateFailure;
                    JSONObject jSONObject2;
                    Intrinsics.checkNotNullParameter(data, "data");
                    InterfaceC1508420pFN<Object> interfaceC1508420pFN = resolve;
                    C1508380pFJ c1508380pFJ = this;
                    C1508350pFG c1508350pFG2 = c1508350pFG;
                    try {
                        Object obj2 = data.get("__jsb2__data__");
                        if (obj2 instanceof JSONObject) {
                            jSONObject2 = (JSONObject) obj2;
                        } else {
                            jSONObject2 = null;
                        }
                        if (jSONObject2 != null) {
                            if (jSONObject2.has("__data")) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("data", jSONObject2.get("__data"));
                                interfaceC1508420pFN.accept(jSONObject3);
                            } else {
                                interfaceC1508420pFN.accept(jSONObject2);
                            }
                        } else {
                            interfaceC1508420pFN.accept(C1506570pCO.LIZ(c1508380pFJ.LIZIZ, data, c1508350pFG2));
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.web.pi.PiaXBridge3Adapter$invoke$callback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN2 = reject;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        interfaceC1508420pFN2.accept(new PiaMethod.Error(thM1869exceptionOrNullimpl.getMessage()));
                    }
                }
            };
        } else {
            callback = new IDLXBridgeMethod.Callback() { // from class: X.0pFL
                /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
                /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
                    /*
                        r7 = this;
                        java.lang.String r6 = "data"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
                        X.0pFN<java.lang.Object> r3 = r1
                        X.0pFN<com.bytedance.pia.core.api.bridge.PiaMethod$Error> r5 = r2
                        java.lang.String r0 = "code"
                        java.lang.Object r2 = r8.get(r0)     // Catch: java.lang.Throwable -> L52
                        boolean r0 = r2 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L52
                        r4 = 0
                        if (r0 == 0) goto L33
                        java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L52
                        if (r2 == 0) goto L34
                        int r1 = r2.intValue()     // Catch: java.lang.Throwable -> L52
                        r0 = 1
                        if (r1 != r0) goto L34
                        java.lang.Object r1 = r8.get(r6)     // Catch: java.lang.Throwable -> L52
                        boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Throwable -> L52
                        if (r0 == 0) goto L2a
                        r4 = r1
                        java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L52
                    L2a:
                        r3.accept(r4)     // Catch: java.lang.Throwable -> L52
                    L2d:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L52
                        kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L52
                        goto L65
                    L33:
                        r2 = r4
                    L34:
                        com.bytedance.pia.core.api.bridge.PiaMethod$Error r3 = new com.bytedance.pia.core.api.bridge.PiaMethod$Error     // Catch: java.lang.Throwable -> L52
                        if (r2 == 0) goto L50
                        int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L52
                    L3c:
                        java.lang.String r0 = "msg"
                        java.lang.Object r1 = r8.get(r0)     // Catch: java.lang.Throwable -> L52
                        boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L52
                        if (r0 == 0) goto L49
                        r4 = r1
                        java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L52
                    L49:
                        r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L52
                        r5.accept(r3)     // Catch: java.lang.Throwable -> L52
                        goto L2d
                    L50:
                        r2 = 0
                        goto L3c
                    L52:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.ie.bul.web.pi.PiaXBridge3Adapter$invoke$callback$2"
                        java.lang.String r0 = "inv1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r0)
                    L65:
                        X.0pFN<com.bytedance.pia.core.api.bridge.PiaMethod$Error> r2 = r2
                        java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                        if (r0 == 0) goto L79
                        com.bytedance.pia.core.api.bridge.PiaMethod$Error r1 = new com.bytedance.pia.core.api.bridge.PiaMethod$Error
                        java.lang.String r0 = r0.getMessage()
                        r1.<init>(r0)
                        r2.accept(r1)
                    L79:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1508400pFL.invoke(java.util.Map):void");
                }
            };
        }
        this.LIZJ.realHandle(c1508350pFG, mapTransformPlatformDataToMap, callback);
        if (this.LIZJ instanceof StatefulMethod) {
            bridge.LIZIZ.LIZJ(new C1FSC() { // from class: X.0pFM
                @Override // X.C1FSC
                public final void release() {
                    ((StatefulMethod) this.LIZIZ.LIZJ).release();
                }
            });
        }
    }
}
