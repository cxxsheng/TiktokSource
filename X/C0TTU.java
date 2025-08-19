package X;

import com.ss.android.ugc.aweme.publish.PublishFailForceRetryErrorCodeSetting;
import com.ss.android.ugc.aweme.scheduler.ForceRetryException;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TTU {
    public static final boolean LIZ(C520050KKy result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C0LC6 c0lc6 = result.LIZ;
        if (!(c0lc6.LIZLLL instanceof ForceRetryException)) {
            ArrayList<String> arrayList = PublishFailForceRetryErrorCodeSetting.LIZ;
            String errorCode = c0lc6.LIZ;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            if (errorCode.length() == 0 || !((HashSet) PublishFailForceRetryErrorCodeSetting.LIZIZ.getValue()).contains(errorCode)) {
                return false;
            }
        }
        return true;
    }
}
