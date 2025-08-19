package X;

import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0hcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215520hcx {
    @JvmStatic
    public static final boolean LIZ(Challenge challenge, TextExtraStruct textExtraStruct) {
        boolean zLJIILIIL;
        boolean zIsVsChallenge;
        if (textExtraStruct != null) {
            zLJIILIIL = textExtraStruct.isCommerce();
        } else {
            zLJIILIIL = false;
        }
        if (challenge != null) {
            zLJIILIIL = CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge);
            zIsVsChallenge = challenge.isVsChallenge();
        } else {
            zIsVsChallenge = false;
        }
        if (!C013J.LIZ || zLJIILIIL || zIsVsChallenge) {
            return false;
        }
        return true;
    }
}
