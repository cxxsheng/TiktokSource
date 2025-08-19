package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.IndicatorInfo;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.084t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21008084t {
    public static final /* synthetic */ int LIZ = 0;

    public static IndicatorInfo LIZ(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = (IndicatorInfo) new Gson().fromJson(str, IndicatorInfo.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.db.IndicatorInfoConverter", "string2IndicatorInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (IndicatorInfo) obj;
    }
}
