package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OTC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OTC {
    public static void LIZ(boolean z) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received dialog hover hide event, isFromHalf = ");
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(boolean z) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received dialog hover show event, isHalf = ");
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }
}
