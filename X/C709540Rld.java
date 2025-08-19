package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709540Rld {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Intent intent, MultiEditVideoStatusRecordData recordData) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(recordData, "recordData");
        intent.putParcelableArrayListExtra("original_segments", recordData.originalSegments);
        intent.putExtra("original_music_start", recordData.originalMusicStart);
        intent.putExtra("retake_shoot_mode", 2);
    }

    public static void LIZIZ(VideoPublishEditModel videoPublishEditModel, ChallengeCenter challengeCenter, IChallengeCenter.Status status) {
        for (AVChallenge aVChallenge : challengeCenter.getChallenges(status)) {
            if (challengeCenter.removeChallenge(aVChallenge)) {
                videoPublishEditModel.removeTitleAndChallenge(aVChallenge);
                videoPublishEditModel.removeTitleAndChallenge(aVChallenge);
            }
        }
    }

    public static void LIZJ(CreationData creationData, ChallengeCenter challengeCenter, IChallengeCenter.Status status) {
        for (AVChallenge aVChallenge : challengeCenter.getChallenges(status)) {
            if (challengeCenter.removeChallenge(aVChallenge)) {
                CreationReviewerExtKt.a0(creationData, aVChallenge);
                CreationReviewerExtKt.a0(creationData, aVChallenge);
            }
        }
    }
}
