package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBenchV3;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

@SettingsKey("video_bitrate")
/* renamed from: X.0ReO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705050ReO {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final float LIZ() {
        Float f;
        T tValueOf;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                tValueOf = Float.valueOf(videoQualityStrategyLIZ.videoBitrate());
            } else {
                tValueOf = 0;
            }
            callResult.value = tValueOf;
        }
        Float f2 = (Float) callScope.getCallResult().value;
        Lazy lazy = VideoQualitySetting.LIZ;
        Float fValueOf = Float.valueOf(SettingsManager.getInstance().getFloatValue("video_bitrate", 1.0f));
        boolean zLIZ = EnableVideoQualityMigrateByteBenchV3.LIZ();
        if (zLIZ && f2 != null) {
            f = f2;
        } else {
            f = fValueOf;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" \nbyteBench enable: ");
        sb.append(zLIZ);
        sb.append(" \n key: ");
        sb.append("video_bitrate");
        sb.append(" \n libraValue: ");
        sb.append(fValueOf);
        sb.append(" \n byteBenchValue: ");
        Comparable comparable = f2;
        if (f2 == null) {
            comparable = "null";
        }
        sb.append(comparable);
        sb.append(" \n FinalValue: ");
        sb.append(f);
        sb.append(' ');
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return f.floatValue();
    }
}
