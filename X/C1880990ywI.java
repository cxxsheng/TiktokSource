package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880990ywI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LIGO");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("strategy");
        sb.append("] ");
        sb.append((String) message.invoke());
        eCLoggerTag.d(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LIGO");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("strategy");
        sb.append("] ");
        sb.append(message);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LIGO");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("strategy");
        sb.append("] ");
        sb.append(message);
        ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
    }
}
