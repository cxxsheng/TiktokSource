package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAM, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAM {
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag , ");
        sb.append(tag);
        sb.append(" ; msg, ");
        sb.append(msg);
        ALogger.i("ttlive_ktv_karaoke_dynamic_log", StringBuilderCache.release(sb));
    }
}
