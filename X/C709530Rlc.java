package X;

import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Rlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709530Rlc {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(VideoPublishEditModel videoPublishEditModel) {
        ChallengeCenter challengeCenter;
        List<AVChallenge> mutableList;
        ArrayList arrayList = new ArrayList();
        if (videoPublishEditModel != null && (challengeCenter = videoPublishEditModel.getChallengeCenter()) != null) {
            Iterator<AVChallenge> it = challengeCenter.getChallenges(IChallengeCenter.Type.AUDIO_EFFECT).iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (challengeCenter.removeChallenge(next)) {
                    List<AVChallenge> challenges = videoPublishEditModel.getChallenges();
                    if (challenges != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) challenges)) != null) {
                        mutableList.remove(next);
                    } else {
                        mutableList = null;
                    }
                    videoPublishEditModel.setChallenges(mutableList);
                    videoPublishEditModel.removeTitleAndChallenge(next);
                    arrayList.add(next);
                }
            }
        }
    }
}
