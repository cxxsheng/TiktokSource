package X;

import com.bytedance.android.xr.common.notification.XrCommonNotificationChecker;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819860xLh {
    public final AbstractC1820110xM6 LIZ;
    public final InterfaceC1820180xMD LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag = ");
        sb.append(this.LIZ.LJIILL());
        sb.append(", showPriority = ");
        sb.append(this.LIZ.h);
        sb.append(", blockPolicy = ");
        sb.append(this.LIZ.LJIILJJIL());
        return StringBuilderCache.release(sb);
    }

    public C1819860xLh(AbstractC1820110xM6 notificationWidget, XrCommonNotificationChecker callBackChecker) {
        Intrinsics.checkNotNullParameter(notificationWidget, "notificationWidget");
        Intrinsics.checkNotNullParameter(callBackChecker, "callBackChecker");
        this.LIZ = notificationWidget;
        this.LIZIZ = callBackChecker;
    }
}
