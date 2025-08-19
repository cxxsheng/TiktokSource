package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBench;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

@SettingsKey("high_quality_compile_video_size_index")
/* renamed from: X.0ReP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705060ReP {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Integer] */
    @JvmStatic
    public static final int LIZ() {
        Integer numValueOf;
        Integer num;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            Integer numValueOf2 = Integer.valueOf(SettingsManager.getInstance().getIntValue("high_quality_compile_video_size_index", -1));
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                numValueOf = Integer.valueOf(videoQualityStrategyLIZ.highQualityCompileVideoSizeIndex());
            } else {
                numValueOf = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBench.LIZ();
            if (zLIZ && numValueOf != null) {
                num = numValueOf;
            } else {
                num = numValueOf2;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: ");
            sb.append("high_quality_compile_video_size_index");
            sb.append(" \n libraValue: ");
            sb.append(numValueOf2);
            sb.append(" \n byteBenchValue: ");
            Comparable comparable = numValueOf;
            if (numValueOf == null) {
                comparable = "null";
            }
            sb.append(comparable);
            sb.append(" \n FinalValue: ");
            sb.append(num);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            callResult.value = Integer.valueOf(num.intValue());
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }
}
