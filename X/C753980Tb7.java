package X;

import com.ss.android.ugc.aweme.publish.MixedMaterialsNewUploadSdkSupportImageCountExperiments;
import com.ss.android.ugc.aweme.publish.MixedMaterialsNewUploadSdkSupportVideoCountExperiments;

/* renamed from: X.0Tb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753980Tb7 {
    public static AbstractC753970Tb6 LIZ(boolean z) {
        if (z) {
            return new AbstractC753970Tb6() { // from class: X.0Tb8
                public static final int LIZJ = ((Number) MixedMaterialsNewUploadSdkSupportImageCountExperiments.LIZ.getValue()).intValue();
                public static final int LIZLLL = ((Number) MixedMaterialsNewUploadSdkSupportVideoCountExperiments.LIZ.getValue()).intValue();

                @Override // X.AbstractC753970Tb6
                public final int LIZ() {
                    return LIZJ;
                }

                @Override // X.AbstractC753970Tb6
                public final int LIZIZ() {
                    return LIZLLL;
                }
            };
        }
        return new AbstractC753970Tb6() { // from class: X.0Tb9
            public static final int LIZJ = 10;
            public static final int LIZLLL = 1;

            @Override // X.AbstractC753970Tb6
            public final int LIZ() {
                return LIZJ;
            }

            @Override // X.AbstractC753970Tb6
            public final int LIZIZ() {
                return LIZLLL;
            }
        };
    }
}
