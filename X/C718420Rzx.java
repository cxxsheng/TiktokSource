package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Rzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718420Rzx {
    public static String LIZ(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        if (videoPublishEditModel.getRecordChallenge() != null && !TextUtils.isEmpty(videoPublishEditModel.getRecordChallenge().cid)) {
            arrayList.add(videoPublishEditModel.getRecordChallenge().cid);
        }
        StickerChallenge stickerChallenge = videoPublishEditModel.getStickerChallenge();
        if (stickerChallenge != null) {
            if (!CollectionUtils.isEmpty(stickerChallenge.getRecordStickerChallengeList())) {
                for (AVChallenge aVChallenge : stickerChallenge.getRecordStickerChallengeList()) {
                    if (!TextUtils.isEmpty(aVChallenge.cid) && !arrayList.contains(aVChallenge.cid)) {
                        arrayList.add(aVChallenge.cid);
                    }
                }
            }
            if (!stickerChallenge.getStickerToChallenge().isEmpty()) {
                for (Map.Entry<String, AVChallenge> entry : stickerChallenge.getStickerToChallenge().entrySet()) {
                    if (!TextUtils.isEmpty(entry.getValue().cid) && !arrayList.contains(entry.getValue().cid)) {
                        arrayList.add(entry.getValue().cid);
                    }
                }
            }
        }
        if (!CollectionUtils.isEmpty(videoPublishEditModel.getChallenges())) {
            for (AVChallenge aVChallenge2 : videoPublishEditModel.getChallenges()) {
                if (!TextUtils.isEmpty(aVChallenge2.cid) && !arrayList.contains(aVChallenge2.cid)) {
                    arrayList.add(aVChallenge2.cid);
                }
            }
        }
        int size = arrayList.size();
        if (size <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int i2 = size - 1;
            if (i < i2) {
                sb.append((String) arrayList.get(i));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                i++;
            } else {
                sb.append((String) arrayList.get(i2));
                return sb.toString();
            }
        }
    }

    public static String LIZIZ(CreationData creationData) {
        if (creationData == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        AVChallenge challengeFromChallengePage = creationData.getEditChallengeModel().getChallengeFromChallengePage();
        if (challengeFromChallengePage != null && !TextUtils.isEmpty(challengeFromChallengePage.cid)) {
            arrayList.add(challengeFromChallengePage.cid);
        }
        StickerChallenge stickerChallenge = creationData.getEditChallengeModel().getStickerChallenge();
        if (stickerChallenge != null) {
            if (!CollectionUtils.isEmpty(stickerChallenge.getRecordStickerChallengeList())) {
                for (AVChallenge aVChallenge : stickerChallenge.getRecordStickerChallengeList()) {
                    if (!TextUtils.isEmpty(aVChallenge.cid) && !arrayList.contains(aVChallenge.cid)) {
                        arrayList.add(aVChallenge.cid);
                    }
                }
            }
            if (!stickerChallenge.getStickerToChallenge().isEmpty()) {
                for (Map.Entry<String, AVChallenge> entry : stickerChallenge.getStickerToChallenge().entrySet()) {
                    if (!TextUtils.isEmpty(entry.getValue().cid) && !arrayList.contains(entry.getValue().cid)) {
                        arrayList.add(entry.getValue().cid);
                    }
                }
            }
        }
        List<AVChallenge> challengeList = creationData.getEditChallengeModel().getChallengeList();
        if (!CollectionUtils.isEmpty(challengeList)) {
            for (AVChallenge aVChallenge2 : challengeList) {
                if (!TextUtils.isEmpty(aVChallenge2.cid) && !arrayList.contains(aVChallenge2.cid)) {
                    arrayList.add(aVChallenge2.cid);
                }
            }
        }
        int size = arrayList.size();
        if (size <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int i2 = size - 1;
            if (i < i2) {
                sb.append((String) arrayList.get(i));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                i++;
            } else {
                sb.append((String) arrayList.get(i2));
                return sb.toString();
            }
        }
    }
}
