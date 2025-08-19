package X;

import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758360TiB {
    public static final String LIZ(InfiniCoverEditData infiniCoverEditData) {
        Object next;
        C758570TiW c758570TiW;
        InfiniPackData infiniPackData;
        C758240Thz c758240Thz;
        C758230Thy<Pair<Boolean, String>> c758230Thy;
        Pair<Boolean, String> pairLIZ;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String customizedPropCoverPath;
        String coverUrl;
        Intrinsics.checkNotNullParameter(infiniCoverEditData, "<this>");
        String coverImagePath = infiniCoverEditData.getPublishModel().getCoverImagePath();
        if (coverImagePath == null || !FileUtils.LIZ(coverImagePath)) {
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniCoverEditData.getCreationData().getEditorData().getPackData());
            if (infiniPackData3 != null && (coverUrl = infiniPackData3.getCoverUrl()) != null && FileUtils.LIZ(coverUrl)) {
                return coverUrl;
            }
            CreationData creationData = infiniCoverEditData.getCreationData();
            if (CreationReviewerExtKt.LLJJI(creationData) && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (customizedPropCoverPath = editPageSlideEffectMobModel.getCustomizedPropCoverPath()) != null && FileUtils.LIZ(customizedPropCoverPath) && customizedPropCoverPath.length() > 0) {
                return customizedPropCoverPath;
            }
            CreationData creationData2 = infiniCoverEditData.getCreationData();
            if (EditorNextStepOpt.LIZ().getPublishBackupCoverOpt()) {
                Iterator<T> it = C758540TiT.LIZ.LIZJ(creationData2).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C758570TiW) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof C758570TiW) || (c758570TiW = (C758570TiW) next) == null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData())) == null || (c758240Thz = c758570TiW.LIZ.get(infiniPackData.getUuid())) == null || (c758230Thy = c758240Thz.LIZ) == null || (pairLIZ = c758230Thy.LIZ()) == null || (coverImagePath = pairLIZ.getSecond()) == null) {
                    return "";
                }
            } else {
                return "";
            }
        }
        return coverImagePath;
    }
}
