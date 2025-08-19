package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0FWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395590FWg {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(LightenHelper.isImageDownloaded(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.log1.lig16", "isimdow3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
