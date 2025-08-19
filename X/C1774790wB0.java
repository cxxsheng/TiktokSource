package X;

import android.content.Context;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wB0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774790wB0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zCanOpen = SmartRouter.canOpen(str);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSecurityCallForPush, schema = ");
        sb.append(str);
        sb.append(", isIllegal = ");
        sb.append(zCanOpen);
        xrRtcLogger.LJI("XrSecurityCallManager", StringBuilderCache.release(sb));
        if (zCanOpen) {
            SmartRouter.buildRoute(context, str).open();
        }
    }
}
