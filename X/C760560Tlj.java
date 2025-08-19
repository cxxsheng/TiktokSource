package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760560Tlj {
    public static final boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!CreationReviewerExtKt.LLZLL(creationData) && !CreationReviewerExtKt.LLLLJI(creationData) && !CreationReviewerExtKt.LLLFF(creationData)) {
            return true;
        }
        return false;
    }

    public static AIImageRecoveryData LIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        InfiniAIEditConflictData infiniAIEditConflictData = (InfiniAIEditConflictData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getAiCommonData().getConflictStack());
        if (infiniAIEditConflictData != null) {
            int i = C760570Tlk.LIZ[infiniAIEditConflictData.getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return infiniPackData.getAiEnhanceData().getRecoveryData();
                    }
                    return null;
                }
                return infiniPackData.getEraseData().getRecoveryData();
            }
            return infiniPackData.getAiImageExpandData().getRecoveryData();
        }
        return null;
    }

    public static final boolean LIZIZ(InfiniAiCommonData infiniAiCommonData) {
        Intrinsics.checkNotNullParameter(infiniAiCommonData, "<this>");
        if (!infiniAiCommonData.getConflictStack().isEmpty()) {
            LinkedList<InfiniAIEditConflictData> conflictStack = infiniAiCommonData.getConflictStack();
            if (!(conflictStack instanceof Collection) || !conflictStack.isEmpty()) {
                Iterator<InfiniAIEditConflictData> it = conflictStack.iterator();
                while (it.hasNext()) {
                    InfiniAIEditConflictData next = it.next();
                    if (next.getType() == InfiniAIEditConflictType.AI_ENHANCE || next.getType() == InfiniAIEditConflictType.AI_EXPAND || next.getType() == InfiniAIEditConflictType.AI_ERASE) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LJFF(InterfaceC741680SwN interfaceC741680SwN) {
        GenericTemplateSubType templateSubType;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        if (InfiniPackDataReviewerExtKt.LJJLJLI(interfaceC741680SwN.getData())) {
            return false;
        }
        InfiniPackData data = interfaceC741680SwN.getData();
        if (InfiniPackDataReviewerExtKt.LJJIJIL(data)) {
            if (data != null && (editPageEffectData = data.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                templateSubType = slideGenericTemplateModel.getTemplateSubType();
            } else {
                templateSubType = null;
            }
            if (templateSubType == GenericTemplateSubType.AiMatting) {
                return false;
            }
        }
        if (InfiniPackDataReviewerExtKt.LJJLIIIJ(interfaceC741680SwN.getData()) || C760580Tll.LJ(interfaceC741680SwN) || InfiniPackDataReviewerExtKt.LJJIJ(interfaceC741680SwN.getData())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(CreationData creationData, InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (interfaceC741680SwN.getMode() == InfiniPackMode.SINGLE_IMAGE) {
            return true;
        }
        if ((InfiniPackDataReviewerExtKt.LJJLIIIIJ(interfaceC741680SwN.getData()) && interfaceC741680SwN.getData().getOriginDataList().size() == 1) || C0TWZ.LIZJ(creationData.getLivePhotoModel()) || C760580Tll.LJI(interfaceC741680SwN)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(CreationData creationData, InterfaceC741680SwN interfaceC741680SwN) {
        LivePhotoDraftModel livePhotoModel;
        LivePhotoDraftModel livePhotoModel2;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if ((!C0TWZ.LIZJ(creationData.getLivePhotoModel()) || (((livePhotoModel = creationData.getLivePhotoModel()) == null || livePhotoModel.getMode() != 1) && ((livePhotoModel2 = creationData.getLivePhotoModel()) == null || livePhotoModel2.getMode() != 2))) && (!C760580Tll.LJI(interfaceC741680SwN) || C760580Tll.LJIIIIZZ(interfaceC741680SwN))) {
            return true;
        }
        return false;
    }
}
