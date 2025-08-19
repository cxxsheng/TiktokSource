package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAB {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag , ");
        sb.append("ChorusJsbService");
        sb.append(" ; msg, ");
        sb.append(msg);
        ALogger.i("ttlive_ktv_chorus_dynamic_log", StringBuilderCache.release(sb));
    }
}
