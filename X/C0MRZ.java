package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MRZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MRZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("]: ");
        sb.append(msg);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("]: ");
        sb.append(msg);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("]: ");
        sb.append(msg);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
