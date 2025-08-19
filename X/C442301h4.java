package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.01h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C442301h4 {
    public static final boolean LIZ() {
        Object objCreateFailure;
        boolean z;
        try {
            if ((System.currentTimeMillis() / 86400000) - (AccountProxyService.userService().getCurUser().getRegisterTime() / 86400) > 3.0f) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ui.v.ope121", "isusimatcon18", "java/lang/Throwable", ProfileManager.VERSION);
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
