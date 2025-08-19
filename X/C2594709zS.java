package X;

import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594709zS {
    public static final long LIZ(ITrayEffectMessage iTrayEffectMessage) {
        long j;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(iTrayEffectMessage, "<this>");
        ITrayEffectMessage.DynamicConfig dynamicConfig = iTrayEffectMessage.getDynamicConfig();
        if (dynamicConfig == null) {
            return 5000L;
        }
        if (dynamicConfig.endTimestamp > 0) {
            if (iTrayEffectMessage.getShowTimestamp() > 0) {
                j = dynamicConfig.endTimestamp;
                jCurrentTimeMillis = iTrayEffectMessage.getShowTimestamp();
            } else {
                j = dynamicConfig.endTimestamp;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return j - jCurrentTimeMillis;
        }
        int i = dynamicConfig.duration;
        if (i <= 0) {
            return 5000L;
        }
        return i * 1000;
    }
}
