package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Gfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425720Gfv {
    public static final String LJ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !TextUtils.equals(str, "0")) {
            return str;
        }
        return "";
    }

    public static final boolean LJFF(InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String genericTemplateStr;
        Boolean boolValueOf = null;
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (genericTemplateStr = slideGenericTemplateModel.getGenericTemplateStr()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) genericTemplateStr, (CharSequence) "TEMPLATE_PRE_AIGC", false, 2, (Object) null));
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public static final String LIZLLL(AwemeDraft awemeDraft) {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null) {
            infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData);
        } else {
            infiniPackData = null;
        }
        if ((!InfiniPackDataReviewerExtKt.LJJIIJ(infiniPackData) && !InfiniPackDataReviewerExtKt.LJJIJIL(infiniPackData) && !LJFF(infiniPackData)) || infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null) {
            return null;
        }
        return slideGenericTemplateModel.getTemplateId();
    }

    public static final C425730Gfw LIZIZ(AwemeDraft awemeDraft) {
        InfiniPackData infiniPackData;
        Integer numValueOf;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        InfiniEditEffectData editPageEffectData2;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AigcInfoModel aIGCModelInfo;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        C425730Gfw c425730Gfw = new C425730Gfw(0);
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        String templateId = null;
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null) {
            infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData);
        } else {
            infiniPackData = null;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (aIGCModelInfo = iAICreationQueueServiceAiCreationQueueService.getAIGCModelInfo(awemeDraft)) != null && (aigcAsyncTemplateInfo = aIGCModelInfo.getAigcAsyncTemplateInfo()) != null && StringExtKt.isNotNullOrEmpty(aigcAsyncTemplateInfo.getTaskId())) {
            numValueOf = Integer.valueOf(aigcAsyncTemplateInfo.getTaskStatus());
        } else {
            numValueOf = null;
        }
        boolean zLJFF = LJFF(infiniPackData);
        if (numValueOf != null) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 4, 5}).contains(numValueOf)) {
                if (zLJFF) {
                    if (infiniPackData != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) != null) {
                        templateId = slideGenericTemplateModel2.getTemplateId();
                    }
                    c425730Gfw.LIZIZ = templateId;
                    c425730Gfw.LJ = StringExtKt.isNotNullOrEmpty(templateId);
                }
            } else {
                c425730Gfw.LJI = true;
                return c425730Gfw;
            }
        } else if (zLJFF) {
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                templateId = slideGenericTemplateModel.getTemplateId();
            }
            c425730Gfw.LIZIZ = templateId;
            c425730Gfw.LJ = StringExtKt.isNotNullOrEmpty(templateId);
            return c425730Gfw;
        }
        return c425730Gfw;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae A[PHI: r0
      0x00ae: PHI (r0v20 java.lang.String) = (r0v19 java.lang.String), (r0v24 java.lang.String) binds: [B:39:0x00a1, B:27:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r5) {
        /*
            java.lang.String r0 = "awemeDraft"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r2 = r5.LJJLIIIIJ()
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
            r0 = 0
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r2
            if (r2 == 0) goto L46
            java.util.List r4 = r2.getPackData()
        L16:
            java.lang.String r1 = r5.LLFFF()
            java.lang.String r2 = LJ(r1)
            int r1 = r2.length()
            if (r1 != 0) goto Le5
            if (r4 == 0) goto Le4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r4.iterator()
        L2f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIILIIL(r0)
            if (r0 == 0) goto L2f
            r3.add(r1)
            goto L2f
        L46:
            r4 = r0
            goto L16
        L48:
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L57:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIL(r2)
            java.lang.String r1 = ""
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getCustomizedPropId()
            if (r0 != 0) goto Lae
        L7d:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L87
            java.lang.String r1 = r0.getMStickerID()
        L87:
            r4.add(r1)
            goto L57
        L8b:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIIZILJ(r2)
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getTemplateId()
            if (r0 != 0) goto Lae
        La3:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L87
            java.lang.String r1 = r0.getMStickerID()
            goto L87
        Lae:
            r1 = r0
            goto L87
        Lb0:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L87
            java.lang.String r0 = r0.getMStickerID()
            if (r0 == 0) goto L87
            r1 = r0
            goto L87
        Lbe:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r4.iterator()
        Lc7:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lde
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto Lc7
            r3.add(r1)
            goto Lc7
        Lde:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            java.lang.String r0 = (java.lang.String) r0
        Le4:
            return r0
        Le5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C425720Gfv.LIZJ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C425730Gfw LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r11) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C425720Gfv.LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):X.0Gfw");
    }
}
