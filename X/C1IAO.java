package X;

import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IAO {
    public final Object LIZ = new Object();
    public final String LIZIZ = "SourceStage:RecordScene:EncodeProfile";

    public final AS_ENCODE_PROFILE LIZ() {
        final String str = this.LIZIZ;
        C1IAM c1iam = (C1IAM) new C1I2A(new C1I2B<C1IAM>(str) { // from class: X.1IAN
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                AS_ENCODE_PROFILE as_encode_profile;
                C1IAM c1iam2 = new C1IAM(this.LIZ, this.LIZIZ);
                int iLJFF = C704590Rde.LJFF();
                if (iLJFF != 1) {
                    if (iLJFF != 2) {
                        if (iLJFF != 8) {
                            as_encode_profile = AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_UNKNOWN;
                        } else {
                            as_encode_profile = AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_HIGH;
                        }
                    } else {
                        as_encode_profile = AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_MAIN;
                    }
                } else {
                    as_encode_profile = AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_BASELINE;
                }
                Intrinsics.checkNotNullExpressionValue(as_encode_profile, "getMappedHardwareASProfile(...)");
                c1iam2.LIZJ.setValue(c1iam2, C1IAM.LIZLLL[0], as_encode_profile);
                return c1iam2;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        }).LIZ();
        return c1iam.LIZJ.getValue(c1iam, C1IAM.LIZLLL[0]);
    }
}
