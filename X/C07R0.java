package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07R0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07R0 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C1903807Qz args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Throwable th = args.LIZIZ;
        if (th != null) {
            ALogger.e("RotateALog", args.LIZ, th);
        } else {
            ALogger.i("RotateALog", args.LIZ);
        }
    }
}
