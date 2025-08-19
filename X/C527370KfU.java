package X;

import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuLoggerKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527370KfU {
    public final String LIZ;

    public C527370KfU(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
    }

    public static void LIZ(C527370KfU c527370KfU, String message) {
        c527370KfU.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        c527370KfU.LIZIZ(4, message, null);
    }

    public final void LIZIZ(int i, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i >= 4) {
            CrashlyticsWrapper.log(Math.max(4, i), this.LIZ, message);
            if ((th instanceof Exception) && th != null) {
                CrashlyticsWrapper.logException(th);
                return;
            }
            return;
        }
        ((Boolean) DanmakuLoggerKt.LIZ.getValue()).booleanValue();
    }
}
