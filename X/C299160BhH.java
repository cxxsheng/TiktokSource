package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0BhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299160BhH {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0BhI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue()) {
            return;
        }
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        if (!StringsKt__StringsJVMKt.startsWith$default(eventName, "ttlive_logger_", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_logger_");
            sb.append(eventName);
            eventName = StringBuilderCache.release(sb);
        }
        liveTraceLoggerInst.LJIIL(eventName, jSONObject);
    }
}
