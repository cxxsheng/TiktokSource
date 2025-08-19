package X;

import com.bytedance.classroom.hostapi.platform.IHostALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Wx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844080Wx9 {
    public static IHostALog LIZLLL() {
        return (IHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
    }

    @JvmStatic
    public static final void LIZJ(String tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IHostALog iHostALogLIZLLL = LIZLLL();
        if (iHostALogLIZLLL != null) {
            iHostALogLIZLLL.e(tag, th);
        }
    }

    @JvmStatic
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IHostALog iHostALogLIZLLL = LIZLLL();
        if (iHostALogLIZLLL != null) {
            iHostALogLIZLLL.d(tag, msg);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IHostALog iHostALogLIZLLL = LIZLLL();
        if (iHostALogLIZLLL != null) {
            iHostALogLIZLLL.e(tag, msg);
        }
    }

    @JvmStatic
    public static final void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IHostALog iHostALogLIZLLL = LIZLLL();
        if (iHostALogLIZLLL != null) {
            iHostALogLIZLLL.i(tag, msg);
        }
    }
}
