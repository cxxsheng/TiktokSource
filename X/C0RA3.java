package X;

import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeSessionRatioStrategyKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RA3, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RA3 {
    public static final Ratio LIZ(PreviewRatio previewRatio) {
        Intrinsics.checkNotNullParameter(previewRatio, "<this>");
        int i = C0RA4.LIZIZ[previewRatio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return Ratio.RATIO_9_TO_16;
                }
                throw new NoWhenBranchMatchedException();
            }
            return Ratio.RATIO_3_TO_4;
        }
        return Ratio.RATIO_1_TO_1;
    }

    public static final AwemeSessionRatioStrategyKey LIZIZ(Ratio ratio) {
        Intrinsics.checkNotNullParameter(ratio, "<this>");
        int i = C0RA4.LIZ[ratio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return AwemeSessionRatioStrategyKey.RATIO_9_TO_16;
                }
                throw new NoWhenBranchMatchedException();
            }
            return AwemeSessionRatioStrategyKey.RATIO_3_TO_4;
        }
        return AwemeSessionRatioStrategyKey.RATIO_1_TO_1;
    }
}
