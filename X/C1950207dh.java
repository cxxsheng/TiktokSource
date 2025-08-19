package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1950207dh {
    @JvmStatic
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.e("AnchorAsr", info);
    }

    @JvmStatic
    public static final void LIZJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("AnchorAsr", info);
    }

    @JvmStatic
    public static final void LIZIZ(String info, Throwable t2) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(t2, "t");
        ALogger.e("AnchorAsr", info, t2);
    }
}
