package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GH5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GH5 {
    public static final C416620GFd LIZ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        Integer numValueOf;
        String strLJJL;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        Effect effect = editPageSlideEffectMobModel.getEffect();
        String effectListString = editPageSlideEffectMobModel.getEffectListString();
        String aigcGenerateResourceType = null;
        if (effectListString == null) {
            Effect effect2 = editPageSlideEffectMobModel.getEffect();
            if (effect2 != null) {
                effectListString = effect2.getEffectId();
            } else {
                effectListString = null;
            }
        }
        Effect effect3 = editPageSlideEffectMobModel.getEffect();
        if (effect3 == null || (strLJJL = C418540GMn.LJIIJ(effect3)) == null) {
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                numValueOf = Integer.valueOf(aiCreationEditModel.getAigcType());
            } else {
                numValueOf = null;
            }
            strLJJL = C418540GMn.LJJL(numValueOf);
            if (strLJJL == null) {
                strLJJL = "";
            }
        }
        List<String> customizedKeywords = editPageSlideEffectMobModel.getCustomizedKeywords();
        AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel2 != null) {
            aigcGenerateResourceType = aiCreationEditModel2.getAigcGenerateResourceType();
        }
        return new C416620GFd(effect, effectListString, strLJJL, customizedKeywords, aigcGenerateResourceType);
    }
}
