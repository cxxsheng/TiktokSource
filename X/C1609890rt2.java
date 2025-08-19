package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609890rt2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1609910rt4 degradeRequest) {
        Intrinsics.checkNotNullParameter(degradeRequest, "degradeRequest");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive request. Type: ");
        sb.append(degradeRequest.LIZ.name());
        sb.append(", Level: ");
        sb.append(degradeRequest.LIZIZ.logName());
        sb.append(", Dimension: ");
        sb.append(degradeRequest.LIZJ.name());
        sb.append(' ');
        ALogger.i("InteractivityDegradeLogger", StringBuilderCache.release(sb));
    }
}
