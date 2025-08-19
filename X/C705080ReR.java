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

@SettingsKey("import_compile_external_settings")
/* renamed from: X.0ReR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705080ReR {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final String LIZ() {
        String strImportCompileExternalSettings;
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            String stringValue = SettingsManager.getInstance().getStringValue("import_compile_external_settings", "");
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                strImportCompileExternalSettings = videoQualityStrategyLIZ.importCompileExternalSettings();
            } else {
                strImportCompileExternalSettings = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBench.LIZ();
            if (zLIZ && strImportCompileExternalSettings != null) {
                t2 = strImportCompileExternalSettings;
            } else {
                t2 = stringValue;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: ");
            sb.append("import_compile_external_settings");
            sb.append(" \n libraValue: ");
            sb.append((Object) stringValue);
            sb.append(" \n byteBenchValue: ");
            if (strImportCompileExternalSettings == null) {
                strImportCompileExternalSettings = "null";
            }
            sb.append((Object) strImportCompileExternalSettings);
            sb.append(" \n FinalValue: ");
            sb.append(t2);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }
}
