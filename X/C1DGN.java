package X;

import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGN, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGN {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("LiveMessageTracer", info);
    }

    @JvmStatic
    public static final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch message failed with http, reason: ");
        sb.append(reason);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host ws packet received, payload type is ");
        sb.append(payloadItem.getPayloadType());
        sb.append(", logId: ");
        sb.append(payloadItem.getLogId());
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(long j, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decode message: ");
        sb.append(j);
        sb.append(", method: ");
        sb.append(method);
        sb.append(" but base message is null");
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(long j, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try decode message: ");
        sb.append(j);
        sb.append(", method: ");
        sb.append(method);
        sb.append(" but payload is null");
        LIZ(StringBuilderCache.release(sb));
    }
}
