package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282400jMp {
    public static boolean LIZ;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            CrashlyticsWrapper.log(6, "POWER_Monitor", msg);
        }
    }
}
