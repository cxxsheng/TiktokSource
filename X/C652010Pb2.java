package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652010Pb2 {
    public static final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ALogger.i("ttlive_ktv", String.valueOf(str));
    }

    public static final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ALogger.i("ktv-opus", str);
    }

    public static final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_ktv_");
        sb.append("openDialog");
        ALogger.d(StringBuilderCache.release(sb), str);
    }

    public static final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logTemp: ");
        sb.append(str);
        ALogger.e(strLIZIZ, StringBuilderCache.release(sb));
    }

    public static final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ktv-mv: ");
        sb.append(str);
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
    }

    public static final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ktv-mv: ");
        sb.append(str);
        ALogger.e(strLIZIZ, StringBuilderCache.release(sb));
    }

    public static final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logTemp: ");
        sb.append(str);
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
    }
}
