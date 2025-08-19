package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.AICreationCustomizedPropUploadExtKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadAICreationCustomizedProp;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTH extends AbstractC753930Tb2 {
    public static void LIZLLL(CreationData creationData) {
        boolean zAreEqual;
        String customizedPropPath;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String[] strArr;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        AICreationEditModel aiCreationEditModel;
        InfiniEditEffectData editPageEffectData2 = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
        if (editPageEffectData2 != null && (editPageSlideEffectMobModel3 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
            zAreEqual = Intrinsics.areEqual(aiCreationEditModel.isNewMultipleStyles(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        String[] strArr2 = null;
        if ((packData instanceof Collection) && packData.isEmpty()) {
            return;
        }
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            InfiniEditEffectData editPageEffectData3 = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData3 != null && (editPageSlideEffectMobModel2 = editPageEffectData3.getEditPageSlideEffectMobModel()) != null) {
                customizedPropPath = editPageSlideEffectMobModel2.getCustomizedPropPath();
            } else {
                customizedPropPath = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(customizedPropPath)) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null) {
                    return;
                }
                String customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
                String effectListString = editPageSlideEffectMobModel.getEffectListString();
                String customizedPropPath2 = editPageSlideEffectMobModel.getCustomizedPropPath();
                String customizedPropIconPath = editPageSlideEffectMobModel.getCustomizedPropIconPath();
                String customizedPropCoverPath = editPageSlideEffectMobModel.getCustomizedPropCoverPath();
                List<String> customizedKeywords = editPageSlideEffectMobModel.getCustomizedKeywords();
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UploadCustomizedProp.upload customizedPropId:");
                sb.append(customizedPropId);
                sb.append(";templatePropId:");
                sb.append(effectListString);
                sb.append(";effectZipPath:");
                sb.append(customizedPropPath2);
                C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                if (customizedPropId != null && customizedPropId.length() != 0 && effectListString != null && effectListString.length() != 0 && customizedPropPath2 != null && customizedPropPath2.length() != 0) {
                    if (customizedPropCoverPath != null) {
                        strArr = new String[]{customizedPropCoverPath};
                    } else {
                        strArr = null;
                    }
                    if (customizedKeywords != null) {
                        strArr2 = (String[]) customizedKeywords.toArray(new String[0]);
                    }
                    UploadAICreationCustomizedProp.LIZ(creationData, customizedPropId, effectListString, customizedPropPath2, zAreEqual, customizedPropIconPath, strArr, strArr2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cus_type", 1)));
                    return;
                }
                if (customizedKeywords != null) {
                    strArr2 = (String[]) customizedKeywords.toArray(new String[0]);
                }
                AICreationCustomizedPropUploadExtKt.LIZ(0, 1, 0L, effectListString, -1000, customizedPropId, strArr2, zAreEqual);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r12, X.C0R93 r13) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GTH.LIZJ(X.0T42, X.0R93):void");
    }

    public static final void LJ(int i, long j, CreationData creationData) {
        String templateId;
        boolean zAreEqual;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        InfiniEditEffectData editPageEffectData = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel2 = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            templateId = editPageSlideEffectMobModel2.getTemplateId();
        } else {
            templateId = null;
        }
        Integer numValueOf = Integer.valueOf(i);
        InfiniEditEffectData editPageEffectData2 = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
        if (editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            zAreEqual = Intrinsics.areEqual(aiCreationEditModel.isNewMultipleStyles(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        InfiniAIStickerMobExtKt.LJFF(1, jCurrentTimeMillis, templateId, numValueOf, null, zAreEqual);
    }
}
