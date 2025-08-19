package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V36, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V36 {
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenGateway-");
        sb.append(tag);
        ALog.i(StringBuilderCache.release(sb), msg);
    }
}
