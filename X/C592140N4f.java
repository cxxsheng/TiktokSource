package X;

import O.O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.opt.session.ECPerfSessionManager;
import com.bytedance.android.ec.opt.session.model.StageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0N4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592140N4f extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ec.writePerfSession";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LIZ(ECBaseBridgeMethod.IReturn iReturn, String str) {
        try {
            iReturn.onFailed(0, str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ECPerfSessionWriteMethod", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Object objCreateFailure;
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            strOptString = params.optString("session_id");
            strOptString2 = params.optString("stage");
            Intrinsics.checkNotNull(strOptString);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ECPerfSessionWriteMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!StringsKt__StringsKt.isBlank(strOptString)) {
            Intrinsics.checkNotNull(strOptString2);
            if (!StringsKt__StringsKt.isBlank(strOptString2)) {
                String strOptString3 = params.optString("timestamp", "0");
                String strOptString4 = params.optString("stage_type");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("stage_data");
                Intrinsics.checkNotNull(strOptString3);
                C592120N4d c592120N4d = new C592120N4d(strOptString2, strOptString3);
                C592130N4e c592130N4e = StageType.Companion;
                StageType stageTypeLIZ = C592130N4e.LIZ(strOptString4);
                if (stageTypeLIZ == null) {
                    stageTypeLIZ = StageType.NORMAL;
                }
                Intrinsics.checkNotNullParameter(stageTypeLIZ, "<set-?>");
                c592120N4d.LIZJ = stageTypeLIZ;
                if (jSONObjectOptJSONObject != null) {
                    c592120N4d.LIZJ(StringExtensionsKt.LJFF(jSONObjectOptJSONObject));
                }
                ECPerfSessionManager.LIZ.LIZLLL(strOptString, strOptString2, c592120N4d);
                try {
                    iReturn.onRawSuccess(new JSONObject());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.e.co.hy.bri.ECPerfSessionWriteMethod", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    LIZ(iReturn, O.C("write session fail: ", thM1869exceptionOrNullimpl.getMessage()));
                    return;
                }
                return;
            }
        }
        LIZ(iReturn, "invalid id or stage");
    }
}
