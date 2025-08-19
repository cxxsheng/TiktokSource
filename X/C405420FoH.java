package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0FoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405420FoH {
    public static final JSONObject LIZ(InterfaceC405430FoI interfaceC405430FoI) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(interfaceC405430FoI, "<this>");
        try {
            String renderData = interfaceC405430FoI.getRenderData();
            if (renderData == null) {
                renderData = "";
            }
            objCreateFailure = new JSONObject(renderData);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv4.dep.mo.IRenderDataInfoKt", "getRenderData", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }
}
