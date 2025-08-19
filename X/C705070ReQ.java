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

@SettingsKey("avtools_enable_hd_record_resolution")
/* renamed from: X.0ReQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705070ReQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        Boolean boolValueOf;
        Boolean bool;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            Boolean boolValueOf2 = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("avtools_enable_hd_record_resolution", false));
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                boolValueOf = Boolean.valueOf(videoQualityStrategyLIZ.enableHdRecordResolution());
            } else {
                boolValueOf = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBench.LIZ();
            if (zLIZ && boolValueOf != null) {
                bool = boolValueOf;
            } else {
                bool = boolValueOf2;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: ");
            sb.append("avtools_enable_hd_record_resolution");
            sb.append(" \n libraValue: ");
            sb.append(boolValueOf2);
            sb.append(" \n byteBenchValue: ");
            Comparable comparable = boolValueOf;
            if (boolValueOf == null) {
                comparable = "null";
            }
            sb.append(comparable);
            sb.append(" \n FinalValue: ");
            sb.append(bool);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            callResult.value = Boolean.valueOf(bool.booleanValue());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
