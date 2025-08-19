package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0LcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550900LcL {
    public static C550890LcK LIZ(Context context) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C550890LcK) CommonUtilsKt.LJJIJ(context, C550890LcK.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.sli.vie1.sli25", "c", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C550890LcK) objCreateFailure;
    }
}
