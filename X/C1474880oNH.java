package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474880oNH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subTag);
        sb.append(" -> ");
        sb.append(msg);
        ALogger.i("LiveCloudGame", StringBuilderCache.release(sb));
    }
}
