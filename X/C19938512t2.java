package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.12t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19938512t2 extends SmartService {
    public static final /* synthetic */ int f = 0;
    public final SmartOutputData e;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.e;
    }

    public C19938512t2() {
        super("smart_app_exit_predict_v2");
        this.e = new SmartOutputData((Object) null);
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "smart_app_exit_predict_v2", 31744, false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.app66.sma50", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
