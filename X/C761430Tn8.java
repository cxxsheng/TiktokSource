package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.effect.EnableEditSlideComponentRefactor;
import com.ss.android.ugc.aweme.experiment.EnableSlideSingleLivePhotoTemplate;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.FollowPixelSupportChangeTemplate;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.effect.EditorEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761430Tn8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return !CreationReviewerExtKt.LLLIZZ(creationData);
    }

    public static boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (EnableEditSlideComponentRefactor.LIZ() && !CreationReviewerExtKt.z(creationData) && !CreationReviewerExtKt.LLLLLJLJLL(creationData) && !CreationReviewerExtKt.LLLZ(creationData) && !CreationReviewerExtKt.LLLLZLLIL(creationData)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(CreationData creationData) {
        String aigcGenerateResourceType;
        EditorComposer infiniEditor;
        EditorEffect effect;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!CreationReviewerExtKt.LLZLL(creationData) && !CreationReviewerExtKt.LLLLZLLIL(creationData) && !C0TWZ.LIZJ(creationData.getLivePhotoModel()) && (!CreationReviewerExtKt.LLIFFJFJJ(creationData) || C0TMU.LIZ(creationData))) {
            AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(creationData);
            String effectId = null;
            if (aICreationEditModelLJJIFFI != null) {
                aigcGenerateResourceType = aICreationEditModelLJJIFFI.getAigcGenerateResourceType();
            } else {
                aigcGenerateResourceType = null;
            }
            if ((!Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.LivePhoto.getValue()) || (((Boolean) EnableSlideSingleLivePhotoTemplate.LIZ.getValue()).booleanValue() && CreationReviewerExtKt.LLZZLLIL(creationData))) && !CreationReviewerExtKt.LLJL(creationData) && !CreationReviewerExtKt.LLLFF(creationData)) {
                Creation creation = creationData.getCreation();
                if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (effect = infiniEditor.getEffect()) != null) {
                    effectId = effect.getEffectId();
                }
                if (TextUtils.isEmpty(effectId) && !CreationReviewerExtKt.LLLLJI(creationData) && !CreationReviewerExtKt.z(creationData) && (!CreationReviewerExtKt.LLII(creationData) || FollowPixelSupportChangeTemplate.getEnable() || CreationReviewerExtKt.LLLLIIL(creationData) || CreationReviewerExtKt.N(creationData))) {
                    return false;
                }
            }
        }
        return true;
    }
}
