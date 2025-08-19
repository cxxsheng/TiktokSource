package X;

import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct;
import com.ss.android.ugc.aweme.discover.model.SubChallenge;
import java.util.List;

/* renamed from: X.0kbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330020kbd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(ChallengeDetailParam challengeDetailParam) {
        if (!LIZIZ(challengeDetailParam) && !LJ(challengeDetailParam)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(ChallengeDetailParam challengeDetailParam) {
        if (challengeDetailParam == null || !challengeDetailParam.isInDialog()) {
            return false;
        }
        if (C015M.LIZ()) {
            return true;
        }
        return challengeDetailParam.isFormat();
    }

    public static boolean LJ(ChallengeDetailParam challengeDetailParam) {
        if (challengeDetailParam == null || !challengeDetailParam.isInDialog() || C015M.LIZ()) {
            return false;
        }
        return !challengeDetailParam.isFormat();
    }

    public static boolean LJFF(Challenge challenge) {
        if (challenge != null) {
            if (challenge.getMediaSource() != null || (challenge != null && challenge.isVsChallenge())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(Challenge challenge) {
        ChallengeExtraAttrStruct challengeExtraAttrStruct;
        if (challenge == null || CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge) || LJFF(challenge) || challenge.getVerticalType() == 2 || challenge.isVsChallenge()) {
            return false;
        }
        List<SubChallenge> subChallenges = challenge.getSubChallenges();
        if ((subChallenges != null && !subChallenges.isEmpty()) || (challengeExtraAttrStruct = challenge.extraAttrStruct) == null || !challengeExtraAttrStruct.getSortAvailable()) {
            return false;
        }
        ChallengeExtraAttrStruct challengeExtraAttrStruct2 = challenge.extraAttrStruct;
        if (challengeExtraAttrStruct2 != null && challengeExtraAttrStruct2.isLive()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if (!C1330030kbe.LIZJ(challenge, challengeDetailParam)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if (LIZ(challenge, challengeDetailParam) && !C1330030kbe.LIZIZ(challenge, challengeDetailParam)) {
            return true;
        }
        return false;
    }

    public static boolean LJII(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if ((LJIIIZ(challenge, challengeDetailParam) || (challenge != null && !challenge.isCommerceAndValid())) && !LJ(challengeDetailParam) && !LIZIZ(challengeDetailParam)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if (LIZJ(challengeDetailParam) || challenge == null || !challenge.isCommerceAndValid()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIZ(com.ss.android.ugc.aweme.discover.model.Challenge r4, com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam r5) {
        /*
            boolean r0 = LIZJ(r5)
            r3 = 0
            if (r0 == 0) goto L8
            return r3
        L8:
            boolean r0 = LJFF(r4)
            r2 = 1
            if (r0 == 0) goto L10
            return r2
        L10:
            boolean r0 = LIZJ(r5)
            if (r0 == 0) goto L1f
            if (r4 == 0) goto L2f
        L18:
            boolean r0 = r4.isVsChallenge()
            if (r0 != r2) goto L2f
            return r2
        L1f:
            if (r4 == 0) goto L2f
            int r1 = r4.getVerticalType()
            r0 = 2
            if (r1 == r0) goto L2e
            boolean r0 = r4.isVsChallenge()
            if (r0 == 0) goto L18
        L2e:
            return r2
        L2f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1330020kbd.LJIIIZ(com.ss.android.ugc.aweme.discover.model.Challenge, com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam):boolean");
    }
}
