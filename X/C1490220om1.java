package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0om1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490220om1 {
    public static final int LIZ(InterfaceC1841240xuB interfaceC1841240xuB) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(interfaceC1841240xuB, "<this>");
        Object obj = null;
        try {
            Map<String, String> extraInfo = interfaceC1841240xuB.LJI().getExtraInfo();
            if (extraInfo != null && (str = extraInfo.get("min_lucky_user_count")) != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.cre44.incentivepicker.IncentiveRecGroupPickerKt", "getIncentiveThreshold", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return 2;
    }
}
