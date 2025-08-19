package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyUnderTakeBubbleStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0bU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979370bU4 {
    public static C999050bzo LIZ(String str) {
        boolean z;
        Object objCreateFailure;
        NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            nearbyUnderTakeBubbleStruct = (NearbyUnderTakeBubbleStruct) C09E0.LIZ().fromJson(str, NearbyUnderTakeBubbleStruct.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.un.ha.nea113", "neins1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (nearbyUnderTakeBubbleStruct != null) {
            return new C999050bzo(nearbyUnderTakeBubbleStruct);
        }
        Result.m1866constructorimpl(null);
        objCreateFailure = null;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.log("NearbyEnterBubbleH", O.C("parse fail : ", thM1869exceptionOrNullimpl.getMessage()));
        }
        return null;
    }
}
