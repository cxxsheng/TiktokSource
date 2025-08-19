package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313071FZe {
    public static final boolean LIZLLL(AwemeDraft awemeDraft) {
        AIGCStickerModel aigcStickerModel;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        if (awemeDraftModelLJJIJ == null || (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) == null || aigcStickerModel.getTaskStatus() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(AIGCStickerModel aIGCStickerModel) {
        Intrinsics.checkNotNullParameter(aIGCStickerModel, "<this>");
        return CollectionsKt__CollectionsKt.arrayListOf(3, 4).contains(Integer.valueOf(aIGCStickerModel.getTaskStatus()));
    }

    public static final AIGCStickerModel LIZ(AIGCStickerModel aIGCStickerModel) {
        Intrinsics.checkNotNullParameter(aIGCStickerModel, "<this>");
        AIGCStickerModel aIGCStickerModel2 = new AIGCStickerModel("", 0, "", null, null, null, null, null, null, null, null, null);
        aIGCStickerModel2.setTaskId(aIGCStickerModel.getTaskId());
        aIGCStickerModel2.setTaskStatus(aIGCStickerModel.getTaskStatus());
        aIGCStickerModel2.setDraftId(aIGCStickerModel.getDraftId());
        aIGCStickerModel2.setSrcPath(aIGCStickerModel.getSrcPath());
        aIGCStickerModel2.setCoverPath(aIGCStickerModel.getCoverPath());
        aIGCStickerModel2.setErrorCode(aIGCStickerModel.getErrorCode());
        aIGCStickerModel2.setErrorMsg(aIGCStickerModel.getErrorMsg());
        aIGCStickerModel2.setFinalGenerator(aIGCStickerModel.getFinalGenerator());
        aIGCStickerModel2.setPropSelectedFrom(aIGCStickerModel.getPropSelectedFrom());
        aIGCStickerModel2.setCreatedTime(aIGCStickerModel.getCreatedTime());
        aIGCStickerModel2.setStickerId(aIGCStickerModel.getStickerId());
        aIGCStickerModel2.setEffectName(aIGCStickerModel.getEffectName());
        return aIGCStickerModel2;
    }

    public static final void LIZIZ(AIGCStickerModel aIGCStickerModel, AIGCStickerModel aIGCStickerModel2) {
        String propSelectedFrom;
        Long createdTime;
        String stickerId;
        Intrinsics.checkNotNullParameter(aIGCStickerModel, "<this>");
        String effectName = null;
        if (aIGCStickerModel2 != null) {
            propSelectedFrom = aIGCStickerModel2.getPropSelectedFrom();
        } else {
            propSelectedFrom = null;
        }
        aIGCStickerModel.setPropSelectedFrom(propSelectedFrom);
        if (aIGCStickerModel2 != null) {
            createdTime = aIGCStickerModel2.getCreatedTime();
        } else {
            createdTime = null;
        }
        aIGCStickerModel.setCreatedTime(createdTime);
        if (aIGCStickerModel2 != null) {
            stickerId = aIGCStickerModel2.getStickerId();
        } else {
            stickerId = null;
        }
        aIGCStickerModel.setStickerId(stickerId);
        if (aIGCStickerModel2 != null) {
            effectName = aIGCStickerModel2.getEffectName();
        }
        aIGCStickerModel.setEffectName(effectName);
    }

    public static final void LIZJ(AIGCStickerModel aIGCStickerModel, AIGCStickerModel origin) {
        Intrinsics.checkNotNullParameter(aIGCStickerModel, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        aIGCStickerModel.setTaskId(origin.getTaskId());
        aIGCStickerModel.setTaskStatus(origin.getTaskStatus());
        aIGCStickerModel.setDraftId(origin.getDraftId());
        aIGCStickerModel.setSrcPath(origin.getSrcPath());
        aIGCStickerModel.setCoverPath(origin.getCoverPath());
        aIGCStickerModel.setErrorCode(origin.getErrorCode());
        aIGCStickerModel.setErrorMsg(origin.getErrorMsg());
        aIGCStickerModel.setFinalGenerator(origin.getFinalGenerator());
        aIGCStickerModel.setPropSelectedFrom(origin.getPropSelectedFrom());
        aIGCStickerModel.setCreatedTime(origin.getCreatedTime());
        aIGCStickerModel.setStickerId(origin.getStickerId());
        aIGCStickerModel.setEffectName(origin.getEffectName());
    }
}
