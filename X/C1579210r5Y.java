package X;

import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579210r5Y implements ILogger {
    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final boolean supportDebugInfo() {
        Boolean boolLIZ = C1409200mfL.LIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public final void LIZ(String str) {
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a314.a999");
        spmLIZ.addArg("info", str);
        C928320a9j.LIZ(spmLIZ, "RoomChannelMessageTracer");
    }

    public final void LIZIZ(Set channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel changed, channels is ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(channels, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final void log(String str, String str2) {
        if (str != null && str2 != null && LiveInitSettingKeys.get_LIVE_LOGSDK_CONFIG().LIZIZ()) {
            Spm.Companion.getClass();
            Spm spmLIZ = C1614140rzt.LIZ("a100.b3000");
            spmLIZ.addArg("info", str2);
            C928320a9j.LIZ(spmLIZ, "RoomChannelMessageTracer");
        }
    }
}
