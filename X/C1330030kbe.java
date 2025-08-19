package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;

/* renamed from: X.0kbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330030kbe {
    public static final int LIZ = 1;
    public static final int LIZIZ = 2;

    public static int LIZ(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if (!LIZJ(challenge, challengeDetailParam)) {
            return 0;
        }
        return ABManager.getInstance().getIntValue(true, "challenge_detail_layout_v2_tab_style", 31744, 2);
    }

    public static boolean LIZJ(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if (C1330020kbd.LIZJ(challengeDetailParam) || !C1330020kbd.LJI(challenge)) {
            return false;
        }
        return ABManager.getInstance().getBooleanValue(true, "challenge_detail_layout_v2", 31744, true);
    }

    public static boolean LIZIZ(Challenge challenge, ChallengeDetailParam challengeDetailParam) {
        if (!LIZJ(challenge, challengeDetailParam) || !ABManager.getInstance().getBooleanValue(true, "challenge_detail_layout_v2", 31744, true) || !ABManager.getInstance().getBooleanValue(true, "challenge_detail_layout_v2_enhance_favorite_button", 31744, true)) {
            return false;
        }
        return true;
    }
}
