package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914040Zmh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss window for reason: ");
        sb.append(reason);
        ALogger.i("InnerFloatWindowTracker", StringBuilderCache.release(sb));
    }
}
