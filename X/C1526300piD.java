package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0piD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526300piD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String errMsg, Throwable th, boolean z) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (z) {
            if (th == null) {
                throw new RuntimeException(errMsg);
            }
            throw th;
        }
        BulletLogger.INSTANCE.printLog(errMsg, LogLevel.E, "XInit");
    }
}
