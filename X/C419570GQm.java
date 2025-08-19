package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;

/* renamed from: X.0GQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419570GQm {
    public static InspirationRecommendRequest.Gender LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return InspirationRecommendRequest.Gender.MALE;
            }
            if (num.intValue() == 2) {
                return InspirationRecommendRequest.Gender.FEMALE;
            }
            return null;
        }
        return null;
    }

    public static InspirationRecommendRequest.Gender LIZIZ(AiPortraitModelStruct aiPortraitModelStruct) {
        Integer numValueOf;
        if (aiPortraitModelStruct == null || (numValueOf = Integer.valueOf(aiPortraitModelStruct.getModelUserTypeImpl())) == null) {
            return null;
        }
        if (numValueOf.intValue() == 0) {
            return InspirationRecommendRequest.Gender.FEMALE;
        }
        if (numValueOf.intValue() != 1) {
            return null;
        }
        return InspirationRecommendRequest.Gender.MALE;
    }
}
