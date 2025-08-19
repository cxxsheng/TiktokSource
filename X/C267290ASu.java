package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267290ASu {
    @JvmStatic
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("LiveHighlight", info);
    }

    @JvmStatic
    public static final void LIZIZ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("LiveHighlight", msg, th);
    }
}
