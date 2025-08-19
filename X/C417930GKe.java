package X;

import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417930GKe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CreationData creationData, InfiniPackData packNum) {
        InfiniEditEffectData editPageEffectData;
        String effectListString;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Effect effect;
        Intrinsics.checkNotNullParameter(packNum, "packNum");
        if (creationData != null) {
            InfiniEditEffectData editPageEffectData2 = packNum.getEditPageEffectData();
            if ((editPageEffectData2 == null || (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) == null || (effect = editPageSlideEffectMobModel2.getEffect()) == null || (effectListString = effect.getEffectId()) == null) && ((editPageEffectData = packNum.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effectListString = editPageSlideEffectMobModel.getEffectListString()) == null)) {
                effectListString = "";
            }
            if (effectListString.length() > 0 && creationData.realFromDraft() && CreationReviewerExtKt.LLJJJJ(creationData)) {
                String creationId = creationData.getEditContextModel().getCreationId();
                Intrinsics.checkNotNull(creationId);
                String strLIZIZ = C0GHL.LIZIZ(creationId, effectListString);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("before restore operateGlobalAllowedPaths add path=");
                sb.append(strLIZIZ);
                C1G59.LJII(c1776250wDM, "aigc_unify", StringBuilderCache.release(sb));
                ArrayList arrayList = new ArrayList();
                arrayList.add(strLIZIZ);
                NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_ADD);
            }
        }
    }
}
