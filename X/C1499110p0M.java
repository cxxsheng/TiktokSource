package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.ui.XConfigureStatusBarMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p0M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499110p0M {
    public static XConfigureStatusBarMethod.StatusBarStyle LIZ(String str) {
        try {
            String upperCase = str.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return XConfigureStatusBarMethod.StatusBarStyle.valueOf(upperCase);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ui.xco1", "gstybna", "java/lang/Throwable", ProfileManager.VERSION);
            return XConfigureStatusBarMethod.StatusBarStyle.UNKNOWN;
        }
    }
}
