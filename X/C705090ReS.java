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

@SettingsKey("high_quality_ve_synthesis_settings")
/* renamed from: X.0ReS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705090ReS {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final String LIZ() {
        String strHighQualityVeSynthesisSettings;
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            String stringValue = SettingsManager.getInstance().getStringValue("high_quality_ve_synthesis_settings", "");
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                strHighQualityVeSynthesisSettings = videoQualityStrategyLIZ.highQualityVeSynthesisSettings();
            } else {
                strHighQualityVeSynthesisSettings = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBench.LIZ();
            if (zLIZ && strHighQualityVeSynthesisSettings != null) {
                t2 = strHighQualityVeSynthesisSettings;
            } else {
                t2 = stringValue;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: ");
            sb.append("high_quality_ve_synthesis_settings");
            sb.append(" \n libraValue: ");
            sb.append((Object) stringValue);
            sb.append(" \n byteBenchValue: ");
            if (strHighQualityVeSynthesisSettings == null) {
                strHighQualityVeSynthesisSettings = "null";
            }
            sb.append((Object) strHighQualityVeSynthesisSettings);
            sb.append(" \n FinalValue: ");
            sb.append(t2);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }
}
