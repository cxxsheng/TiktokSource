package X;

import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ymT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874900ymT {
    public static final boolean LIZ(FeatureExtractorConfig featureExtractorConfig) {
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "<this>");
        if (!featureExtractorConfig.getIlaClip128ExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaClip12830MExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaC3300ExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaFaceExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaVidaAESExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaAfterEffectExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaC3300ExtExtractorConfig().getNeedExtract() && !featureExtractorConfig.getIlaC1500ExtractorConfig().getNeedExtract()) {
            return false;
        }
        return true;
    }
}
