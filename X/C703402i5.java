package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C703402i5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openplatform_ofg_");
        sb.append("OpenForGoodH5Settings");
        ALog.w(StringBuilderCache.release(sb), "load local domains success, but data is empty");
    }

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openplatform_ofg_");
        sb.append(tag);
        ALog.d(StringBuilderCache.release(sb), msg);
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openplatform_ofg_");
        sb.append(tag);
        ALog.i(StringBuilderCache.release(sb), msg);
    }

    public static void LIZIZ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openplatform_ofg_");
        sb.append(tag);
        ALog.e(StringBuilderCache.release(sb), msg, th);
    }
}
