package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.MonitorDelegate;
import com.bytedance.ilasdk.jni.ValudeWrapperVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808670x3e extends MonitorDelegate implements InterfaceC1808700x3h {
    public final InterfaceC1808700x3h LIZ = null;

    public final void LIZ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        InterfaceC1808700x3h interfaceC1808700x3h = this.LIZ;
        if (interfaceC1808700x3h != null) {
            ((C1808670x3e) interfaceC1808700x3h).LIZ(serviceName, jSONObject, jSONObject2, jSONObject3);
        } else {
            ApmAgent.monitorStatusAndEvent(serviceName, 0, jSONObject, jSONObject2, jSONObject3);
        }
        ILASDKImpl.LIZIZ.getClass();
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            int iSwigValue = LogSeverity.kLogDebug.swigValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceName: ");
            sb.append(serviceName);
            sb.append(", status: ");
            sb.append(0);
            sb.append("，category: ");
            sb.append(jSONObject);
            sb.append(", metric: ");
            sb.append(jSONObject2);
            sb.append(", extra: ");
            sb.append(jSONObject3);
            c1775490wC8.print(iSwigValue, "MonitorHelper", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.ilasdk.jni.MonitorDelegate
    public final void Monitor(String service_name, ValudeWrapperVector valudeWrapperVector, ValudeWrapperVector valudeWrapperVector2, ValudeWrapperVector valudeWrapperVector3) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(service_name, "service_name");
        try {
            LIZ(service_name, C1775970wCu.LIZIZ(valudeWrapperVector2), C1775970wCu.LIZIZ(valudeWrapperVector), C1775970wCu.LIZIZ(valudeWrapperVector3));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.mon25", "Monitor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                c1775490wC8.print(LogSeverity.kLogError.swigValue(), "MonitorHelper", Intrinsics.stringPlus("message: ", thM1869exceptionOrNullimpl.getMessage()));
            }
        }
    }
}
