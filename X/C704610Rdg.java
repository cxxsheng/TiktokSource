package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBenchV3;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

@ABKey("video_bitrate_category_index")
/* renamed from: X.0Rdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704610Rdg {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    @JvmStatic
    public static final int LIZ() {
        Integer numValueOf;
        Integer num;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            Integer numValueOf2 = Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_bitrate_category_index", 31744, 0));
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                numValueOf = Integer.valueOf(videoQualityStrategyLIZ.videoBitrateCategoryIndex());
            } else {
                numValueOf = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBenchV3.LIZ();
            if (zLIZ && numValueOf != null) {
                num = numValueOf;
            } else {
                num = numValueOf2;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = new StringBuilder(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: video_bitrate_category_index \n libraValue: ");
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
            C1G59.LJIILIIL(c0ghi, sb.toString());
            callResult.value = Integer.valueOf(num.intValue());
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }
}
