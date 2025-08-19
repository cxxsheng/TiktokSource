package X;

import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426180Ggf {
    public static final AICreationQueueInfo LIZIZ(AwemeDraft awemeDraft) {
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        if (!(infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) || (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) == null || (packData = infiniProjectData.getPackData()) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null) {
            return null;
        }
        return aiCreationEditModel.getAiCreationQueueInfo();
    }

    public static final int LIZ(AwemeDraft awemeDraft) {
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        String aIType;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        Integer numValueOf = null;
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && (aIType = EditReportModelKt.getAIType(effect)) != null) {
            numValueOf = Integer.valueOf(EditReportModelKt.aigcType(aIType));
        }
        return IAICreationQueueServiceKt.getAITypeScene(numValueOf);
    }

    public static final boolean LIZJ(AwemeDraft awemeDraft, AwemeDraft draft) {
        String liveId;
        String liveId2;
        Intrinsics.checkNotNullParameter(draft, "draft");
        LiveModel liveModelLJJLIIIJLLLLLLLZ = awemeDraft.LJJLIIIJLLLLLLLZ();
        if (liveModelLJJLIIIJLLLLLLLZ != null && (liveId = liveModelLJJLIIIJLLLLLLLZ.getLiveId()) != null) {
            LiveModel liveModelLJJLIIIJLLLLLLLZ2 = draft.LJJLIIIJLLLLLLLZ();
            if (liveModelLJJLIIIJLLLLLLLZ2 != null) {
                liveId2 = liveModelLJJLIIIJLLLLLLLZ2.getLiveId();
            } else {
                liveId2 = null;
            }
            return Intrinsics.areEqual(liveId, liveId2);
        }
        return false;
    }

    public static final boolean LIZLLL(C426230Ggk c426230Ggk, AwemeDraft draft) {
        ArrayList<AwemeDraft> arrayList;
        AwemeDraft awemeDraft;
        LiveModel liveModelLJJLIIIJLLLLLLLZ;
        String liveId;
        String liveId2;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (c426230Ggk != null && (arrayList = c426230Ggk.LIZ) != null && (awemeDraft = (AwemeDraft) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null && (liveModelLJJLIIIJLLLLLLLZ = awemeDraft.LJJLIIIJLLLLLLLZ()) != null && (liveId = liveModelLJJLIIIJLLLLLLLZ.getLiveId()) != null) {
            LiveModel liveModelLJJLIIIJLLLLLLLZ2 = draft.LJJLIIIJLLLLLLLZ();
            if (liveModelLJJLIIIJLLLLLLLZ2 != null) {
                liveId2 = liveModelLJJLIIIJLLLLLLLZ2.getLiveId();
            } else {
                liveId2 = null;
            }
            return Intrinsics.areEqual(liveId, liveId2);
        }
        return false;
    }

    public static final boolean LJ(AwemeDraft awemeDraft, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        AVMusic aVMusicLJJZ = awemeDraft.LJJZ();
        if (aVMusicLJJZ != null) {
            long id = aVMusicLJJZ.getId();
            AVMusic aVMusicLJJZ2 = draft.LJJZ();
            if (aVMusicLJJZ2 != null && id == aVMusicLJJZ2.getId()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
