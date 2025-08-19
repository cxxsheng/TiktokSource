package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Iterator;

/* renamed from: X.0GUJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUJ {
    public static final String LIZ(CreationData creationData) {
        Object next;
        String effectListString;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        if (creationData == null) {
            return null;
        }
        String propId = creationData.getRecordPropModel().getPropId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("infoStickerIds propId ");
        sb.append(propId);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("infoStickerIds setAigcInfo ");
        sb2.append(CreationReviewerExtKt.LLIZLLLIL(creationData));
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb2));
        if (CreationReviewerExtKt.LLIZLLLIL(creationData)) {
            Iterator<T> it = creationData.getEditorData().getPackData().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InfiniEditEffectData editPageEffectData2 = ((InfiniPackData) next).getEditPageEffectData();
                    if (editPageEffectData2 != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && editPageSlideEffectMobModel2.isAICreationProp()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniPackData infiniPackData = (InfiniPackData) next;
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                effectListString = editPageSlideEffectMobModel.getEffectListString();
            } else {
                effectListString = null;
            }
            CreativeMonitorExperiment.LIZIZ(4, null, "infoStickerIds aigcStickerId " + effectListString);
            if (effectListString == null) {
                return "";
            }
            return effectListString;
        }
        return propId;
    }
}
