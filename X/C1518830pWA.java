package X;

import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.entity.JsbInfoData;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBridgeContext;
import com.bytedance.sdk.xbridge.cn.platform.lynx.PiperDataProxy;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.PiperData;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518830pWA extends BridgeResultCallback<Object> {
    public final Callback LIZJ;
    public final BaseBridgeCall<Object> LIZLLL;
    public final LynxBridgeContext LJ;
    public Object LJFF;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
    public final JSONObject convertDataToJSONObject() {
        PiperDataProxy piperDataProxy;
        JSONObject jsonObject;
        JavaOnlyMap javaOnlyMap;
        JSONObject jSONObject;
        Object obj = this.LJFF;
        if (obj != null) {
            if (obj instanceof JavaOnlyMap) {
                if (!(obj instanceof JavaOnlyMap) || (javaOnlyMap = (JavaOnlyMap) obj) == null || (jSONObject = javaOnlyMap.toJSONObject()) == null) {
                    return super.convertDataToJSONObject();
                }
                return jSONObject;
            }
            if (obj instanceof PiperDataProxy) {
                if (!(obj instanceof PiperDataProxy) || (piperDataProxy = (PiperDataProxy) obj) == null || (jsonObject = piperDataProxy.toJsonObject()) == null) {
                    return super.convertDataToJSONObject();
                }
                return jsonObject;
            }
        }
        return super.convertDataToJSONObject();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
    public final void dispatchPlatformInvoke(Object data) throws InterruptedException {
        LynxView lynxView;
        ReadableMap readableMap;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJFF = data;
        if (data instanceof PiperDataProxy) {
            Callback callback = this.LIZJ;
            if (callback != null) {
                Object[] objArr = new Object[1];
                PiperData piperData = ((PiperDataProxy) data).LIZ;
                if (piperData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("piperData");
                    piperData = null;
                }
                objArr[0] = piperData;
                callback.invoke(objArr);
            }
        } else {
            Callback callback2 = this.LIZJ;
            if (callback2 != null) {
                callback2.invoke(data);
            }
        }
        if (!Intrinsics.areEqual(this.LIZLLL.LIZIZ(), "Loki") && (lynxView = this.LJ.getLynxView()) != null) {
            if (this.LIZLLL.getCode() == 1) {
                LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                JsbInfoData jsbInfoData = new JsbInfoData();
                jsbInfoData.setBridgeName(this.LIZLLL.getMethodName());
                jsbInfoData.setStatusCode(0);
                jsbInfoData.setCostTime(System.currentTimeMillis() - this.LIZLLL.getNativeCallStartTime());
                instance.reportJsbInfo(lynxView, jsbInfoData);
                SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(this.LJ.getContainerID());
                C1518850pWC c1518850pWC = new C1518850pWC();
                C1518860pWD c1518860pWD = new C1518860pWD();
                String methodName = this.LIZLLL.getMethodName();
                Intrinsics.checkNotNullParameter(methodName, "<set-?>");
                c1518860pWD.LIZ = methodName;
                c1518850pWC.LIZ = c1518860pWD;
                C1518880pWF c1518880pWF = new C1518880pWF();
                c1518880pWF.LIZ = System.currentTimeMillis() - this.LIZLLL.getNativeCallStartTime();
                c1518850pWC.LIZIZ = c1518880pWF;
                sLAnnieXMonitorLIZ.LJIILL(c1518850pWC);
                return;
            }
            if (IConditionCallKt.enableAnnieXIgnoreJSB2Failure() && getCall().LJJIJ) {
                C1518950pWM.LIZ(lynxView, this.LIZLLL.getMethodName(), this.LIZLLL.LIZLLL(), this.LIZLLL.getMessage());
                return;
            }
            LynxViewMonitor instance2 = LynxViewMonitor.Companion.getINSTANCE();
            JsbErrorData jsbErrorData = new JsbErrorData();
            jsbErrorData.setBridgeName(this.LIZLLL.getMethodName());
            jsbErrorData.setErrorCode(this.LIZLLL.getCode());
            String message = this.LIZLLL.getMessage();
            try {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("message", message).putOpt("code", Integer.valueOf(this.LIZLLL.getCode())));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject()\n           …              .toString()");
                message = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.ly.lyn79", "com9erme", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            jsbErrorData.setErrorMessage(message);
            instance2.reportJsbError(lynxView, jsbErrorData);
            SLAnnieXMonitor sLAnnieXMonitorLIZ2 = C1547190qFu.LIZ.LIZ(this.LJ.getContainerID());
            C1518840pWB c1518840pWB = new C1518840pWB();
            c1518840pWB.LIZIZ = System.currentTimeMillis();
            String methodName2 = this.LIZLLL.getMethodName();
            Intrinsics.checkNotNullParameter(methodName2, "<set-?>");
            c1518840pWB.LIZJ = methodName2;
            c1518840pWB.LIZLLL = this.LIZLLL.getCode();
            String message2 = this.LIZLLL.getMessage();
            Intrinsics.checkNotNullParameter(message2, "<set-?>");
            c1518840pWB.LIZ = message2;
            try {
                if (IConditionCallKt.enableSLMonitorJSBErrorParams()) {
                    Object params = this.LIZLLL.getParams();
                    if ((params instanceof ReadableMap) && (readableMap = (ReadableMap) params) != null) {
                        c1518840pWB.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(readableMap.asHashMap()));
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.pla.ly.lyn79", "reportToMonitor", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            sLAnnieXMonitorLIZ2.LJIILJJIL(c1518840pWB);
            SLAnnieXMonitor sLAnnieXMonitorLIZ3 = C1547190qFu.LIZ.LIZ(this.LJ.getContainerID());
            C1518850pWC c1518850pWC2 = new C1518850pWC();
            C1518860pWD c1518860pWD2 = new C1518860pWD();
            String methodName3 = this.LIZLLL.getMethodName();
            Intrinsics.checkNotNullParameter(methodName3, "<set-?>");
            c1518860pWD2.LIZ = methodName3;
            c1518850pWC2.LIZ = c1518860pWD2;
            C1518880pWF c1518880pWF2 = new C1518880pWF();
            c1518880pWF2.LIZ = -1L;
            c1518850pWC2.LIZIZ = c1518880pWF2;
            sLAnnieXMonitorLIZ3.LJIILL(c1518850pWC2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1518830pWA(Callback callback, C1508310pFC bridgeCall, LynxBridgeContext lynxBridgeContext) {
        super(bridgeCall);
        Intrinsics.checkNotNullParameter(bridgeCall, "bridgeCall");
        Intrinsics.checkNotNullParameter(lynxBridgeContext, "lynxBridgeContext");
        this.LIZJ = callback;
        this.LIZLLL = bridgeCall;
        this.LJ = lynxBridgeContext;
    }
}
