package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293700BWj {
    public static void LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logBeforeInvite: source = ");
        sb.append(source);
        ALogger.i("InvitePageLogger", StringBuilderCache.release(sb));
    }
}
