package X;

import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408130mdc implements ILogger {
    public final String a;

    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final boolean supportDebugInfo() {
        Boolean boolLIZ = C1409200mfL.LIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public C1408130mdc(String actualLogTag) {
        Intrinsics.checkNotNullParameter(actualLogTag, "actualLogTag");
        this.a = actualLogTag;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final void log(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMessageTracer_");
        sb.append(this.a);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(strRelease, str2);
    }
}
