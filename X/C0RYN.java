package X;

import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYN {
    public static final ShareContext LIZ(Intent intent, ShortVideoContext shortVideoContext) {
        Boolean boolValueOf;
        Serializable serializableExtra = null;
        if (shortVideoContext != null && shortVideoContext.f12355O != null) {
            return shortVideoContext.f12355O;
        }
        if (intent != null) {
            boolValueOf = Boolean.valueOf(intent.hasExtra("extra_share_context"));
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            return null;
        }
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("extra_share_context");
        }
        return (ShareContext) serializableExtra;
    }

    public static final void LIZIZ(ShortVideoContext shortVideoContext, Intent intent, EditChallengeModel model) {
        StickerChallenge stickerChallenge;
        ChallengeCenter challengeCenter;
        AVChallenge aVChallenge;
        AVChallenge aVChallenge2;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(model, "model");
        Parcelable parcelableExtra = intent.getParcelableExtra("challenge");
        if ((parcelableExtra instanceof AVChallenge) && (aVChallenge2 = (AVChallenge) parcelableExtra) != null) {
            model.setChallengeFromChallengePage(aVChallenge2);
        }
        Parcelable parcelableExtra2 = intent.getParcelableExtra("extra_open_record_challenge");
        if ((parcelableExtra2 instanceof AVChallenge) && (aVChallenge = (AVChallenge) parcelableExtra2) != null) {
            model.setChallengeFromChallengePage(aVChallenge);
        }
        Parcelable parcelableExtra3 = intent.getParcelableExtra("challenge_center");
        if ((parcelableExtra3 instanceof ChallengeCenter) && (challengeCenter = (ChallengeCenter) parcelableExtra3) != null) {
            model.setChallengeCenter(challengeCenter);
        }
        Parcelable parcelableExtra4 = intent.getParcelableExtra("sticker_challenge");
        if ((parcelableExtra4 instanceof StickerChallenge) && (stickerChallenge = (StickerChallenge) parcelableExtra4) != null) {
            model.setStickerChallenge(stickerChallenge);
        }
        AVChallenge aVChallenge3 = (AVChallenge) intent.getParcelableExtra("extra_open_record_challenge");
        if (aVChallenge3 != null && CollectionUtils.isEmpty(model.getChallengeList()) && aVChallenge3.isCommerce) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVChallenge3);
            model.setChallengeList(arrayList);
            ChallengeCenter challengeCenter2 = model.getChallengeCenter();
            if (challengeCenter2 != null) {
                challengeCenter2.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge3);
            }
        }
        ShareContext shareContextLIZ = LIZ(intent, shortVideoContext);
        if (shareContextLIZ != null && shareContextLIZ.getHashTags() != null && shareContextLIZ.getHashTags().size() > 0) {
            ArrayList arrayList2 = new ArrayList(model.getChallengeList());
            int size = shareContextLIZ.getHashTags().size();
            for (int i = 0; i < size; i++) {
                AVChallenge aVChallenge4 = new AVChallenge();
                aVChallenge4.challengeName = shareContextLIZ.getHashTags().get(i);
                arrayList2.add(aVChallenge4);
            }
            model.setChallengeList(arrayList2);
        }
        if (!model.getChallengeList().isEmpty()) {
            if (model.getChallengeCenter() == null) {
                model.setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
            }
            for (AVChallenge aVChallenge5 : model.getChallengeList()) {
                ChallengeCenter challengeCenter3 = model.getChallengeCenter();
                Intrinsics.checkNotNull(challengeCenter3);
                if (!challengeCenter3.hasChallenge(aVChallenge5)) {
                    ChallengeCenter challengeCenter4 = model.getChallengeCenter();
                    Intrinsics.checkNotNull(challengeCenter4);
                    challengeCenter4.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge5);
                }
            }
        }
    }
}
