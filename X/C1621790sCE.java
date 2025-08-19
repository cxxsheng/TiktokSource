package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621790sCE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            ALogger.e("TTLIVE_IM_INDUSTRY", msg);
        } else {
            ALogger.e("TTLIVE_IM_INDUSTRY", msg, th);
        }
    }
}
