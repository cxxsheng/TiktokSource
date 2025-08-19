package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0edD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100360edD {
    public static C1100350edC LIZ(String bizConversationId, String bizType) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) bizConversationId, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 4) {
                bizType = (String) listSplit$default.get(3);
            }
            objCreateFailure = new C1100350edC((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), bizType);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.ba.sha28.PigeonConversationUniqueIdentifier$Companion", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C1100350edC) objCreateFailure;
    }
}
