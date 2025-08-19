package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655100t3x implements InterfaceC1652780t0D {
    public final C1655150t42 LIZ;

    public C1655100t3x(C1655150t42 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZ = logger;
    }

    public final void LIZ(String str) {
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModulePreferenceLog[");
        sb.append(this.LIZ.LIZ.LIZ);
        sb.append(']');
        feedCommonLogger.i(StringBuilderCache.release(sb), str);
    }
}
