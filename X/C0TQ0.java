package X;

import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.creative.BindChallengeEntry;
import com.ss.ugc.aweme.creative.ChallengeModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0TQ0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQ0 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(ChallengeModel challengeModel) {
        List<BindChallengeEntry> currentBindChallengeInfos;
        if (challengeModel != null && (currentBindChallengeInfos = challengeModel.getCurrentBindChallengeInfos()) != null && !currentBindChallengeInfos.isEmpty()) {
            AVChallenge aVChallengeApply = null;
            ChallengeCenter challengeCenter = new ChallengeCenter(new ArrayList(), new HashMap());
            if (challengeModel.getRecordChallenge() != null) {
                IChallengeCenter.Type type = IChallengeCenter.Type.RECORD;
                IChallengeCenter.Status status = IChallengeCenter.Status.SHOOT;
                C1346840l2l c1346840l2l = C1346840l2l.a;
                Challenge recordChallenge = challengeModel.getRecordChallenge();
                if (recordChallenge != null) {
                    aVChallengeApply = c1346840l2l.apply(recordChallenge);
                }
                challengeCenter.offerChallenge(type, status, aVChallengeApply);
            }
            for (BindChallengeEntry bindChallengeEntry : challengeModel.getCurrentBindChallengeInfos()) {
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.cid = bindChallengeEntry.getItemid();
                aVChallenge.challengeName = bindChallengeEntry.getChallengename();
                String modulekey = bindChallengeEntry.getModulekey();
                if (modulekey != null) {
                    switch (modulekey.hashCode()) {
                        case -1304053846:
                            if (modulekey.equals("specialEffect")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case -1231575857:
                            if (modulekey.equals("infosticker")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.STICKER, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case -901325638:
                            if (modulekey.equals("mvChallenge")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case -431902085:
                            if (modulekey.equals("commerceDuet")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case -292449088:
                            if (modulekey.equals("stickerTextRead")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.READ_TEXT, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 104263205:
                            if (modulekey.equals("music")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.MUSIC, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 106940784:
                            if (modulekey.equals("props")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 556543053:
                            if (modulekey.equals("nearbyHashtag")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.UNKNOWN, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 784121136:
                            if (modulekey.equals("voiceChanger")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 1170319259:
                            if (modulekey.equals("cutsameChallenge")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 1512469218:
                            if (modulekey.equals("searchClueChallenge")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                        case 1649517694:
                            if (modulekey.equals("pollSticker")) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.STICKER, IChallengeCenter.Status.UNKNOWN, aVChallenge);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                challengeCenter.offerChallenge(IChallengeCenter.Type.UNKNOWN, IChallengeCenter.Status.UNKNOWN, aVChallenge);
            }
            challengeModel.setChallengeCenter(challengeCenter);
        }
    }
}
