package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.TeaDelegate;
import com.bytedance.ilasdk.jni.ValudeWrapperVector;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776000wCx extends TeaDelegate implements InterfaceC1776010wCy {
    public final InterfaceC1776010wCy LIZ;

    public C1776000wCx(InterfaceC1776010wCy interfaceC1776010wCy) {
        this.LIZ = interfaceC1776010wCy;
    }

    @Override // X.InterfaceC1776010wCy
    public final void onEventV3(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1776010wCy interfaceC1776010wCy = this.LIZ;
        if (interfaceC1776010wCy != null) {
            interfaceC1776010wCy.onEventV3(event, jSONObject);
        } else {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(event, jSONObject, "com.bytedance.ilasdk.internal.TeaHelper", "com.bytedance.ilasdk.internal.TeaHelper", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        }
    }

    @Override // com.bytedance.ilasdk.jni.TeaDelegate
    public final void TeaEvent(String event_name, ValudeWrapperVector valudeWrapperVector) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        try {
            onEventV3(event_name, C1775970wCu.LIZIZ(valudeWrapperVector));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.TeaHelper", "TeaEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                c1775490wC8.print(LogSeverity.kLogError.swigValue(), "TeaHelper", Intrinsics.stringPlus("message: ", thM1869exceptionOrNullimpl.getMessage()));
            }
        }
    }
}
