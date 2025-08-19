package X;

import com.ss.android.ugc.aweme.ml.infra.FeatureTimeSeriesTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19951412v7 extends C19948612uf {
    public static final C19951412v7 b = new C19951412v7();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureTimeSeriesTypeConfig fTypeTimeSeries;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeTimeSeries = features.getFTypeTimeSeries()) != null && fTypeTimeSeries.getEnable()) {
            C19951612v9.LIZ = true;
            C19951612v9.LIZIZ = Math.max(C19951612v9.LIZIZ, fTypeTimeSeries.getRange());
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0137 -> B:28:0x0095). Please report as a decompilation issue!!! */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r16, com.ss.ugc.clientai.core.api.SmartInputData r17) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19951412v7.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }
}
