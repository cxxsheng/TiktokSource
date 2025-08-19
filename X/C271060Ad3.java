package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ad3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271060Ad3 {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" start ---- ");
        sb.append(msg);
        ALogger.e("KtvMusicManager", StringBuilderCache.release(sb));
    }
}
