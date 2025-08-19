package X;

import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAAfterEffectExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC1500ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip12830MExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip128ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAFaceExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAVidaAESExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.VEExtractorConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875260yn3 {
    public final FeatureExtractorConfig LIZ;
    public final C1875270yn4 LIZIZ;

    public C1875260yn3() {
        this((FeatureExtractorConfig) null, 3);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1875260yn3) {
            return CheckNpe.checkEqual(((C1875260yn3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendTemplateRequestModel:%s,%s", LIZIZ());
    }

    public C1875260yn3(FeatureExtractorConfig featureExtractorConfig, C1875270yn4 netRecommendConfig) {
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        Intrinsics.checkNotNullParameter(netRecommendConfig, "netRecommendConfig");
        this.LIZ = featureExtractorConfig;
        this.LIZIZ = netRecommendConfig;
    }

    public static C1875260yn3 LIZ(C1875260yn3 c1875260yn3, C1875270yn4 netRecommendConfig) {
        FeatureExtractorConfig featureExtractorConfig = c1875260yn3.LIZ;
        c1875260yn3.getClass();
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        Intrinsics.checkNotNullParameter(netRecommendConfig, "netRecommendConfig");
        return new C1875260yn3(featureExtractorConfig, netRecommendConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1875260yn3(FeatureExtractorConfig featureExtractorConfig, int i) {
        C1875270yn4 c1875270yn4;
        FeatureExtractorConfig featureExtractorConfig2 = (i & 1) != 0 ? new FeatureExtractorConfig(new VEExtractorConfig(true, 50, TuplesKt.to(540, 960), false, false, false), new ILAClip128ExtractorConfig(false, true), new ILAC3300ExtractorConfig(false, true), new ILAClip12830MExtractorConfig(false, true), MapsKt__MapsKt.emptyMap(), false, new ILAFaceExtractorConfig(false, true), new ILAVidaAESExtractorConfig(false, true), new ILAAfterEffectExtractorConfig(false, true), new ILAC3300ExtExtractorConfig(false, true), new ILAC1500ExtractorConfig(false, true)) : featureExtractorConfig;
        if ((i & 2) != 0) {
            c1875270yn4 = new C1875270yn4(null, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, 63);
        } else {
            c1875270yn4 = null;
        }
        this(featureExtractorConfig2, c1875270yn4);
    }
}
