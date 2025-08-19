package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0egD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102220egD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UG_PENDANT_");
        sb.append("PlayerStateAtomService");
        ALog.w(StringBuilderCache.release(sb), msg);
    }

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UG_PENDANT_");
        sb.append(tag);
        ALog.d(StringBuilderCache.release(sb), msg);
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UG_PENDANT_");
        sb.append(tag);
        ALog.e(StringBuilderCache.release(sb), msg);
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UG_PENDANT_");
        sb.append(tag);
        ALog.i(StringBuilderCache.release(sb), msg);
    }
}
