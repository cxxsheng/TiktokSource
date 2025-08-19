package X;

/* renamed from: X.0GIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417460GIj {
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e A[PHI: r4
      0x008e: PHI (r4v1 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo) = 
      (r4v0 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo)
      (r4v3 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo)
      (r4v3 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo)
      (r4v3 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo)
      (r4v3 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo)
      (r4v3 com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo)
     binds: [B:45:0x008b, B:31:0x0063, B:33:0x006b, B:35:0x0071, B:37:0x0077, B:39:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r7) {
        /*
            java.lang.String r0 = "draft"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.LJJIJIIJIL()
            r0 = -2
            r6 = 0
            if (r1 != r0) goto Le
            return r6
        Le:
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r3 = r7.LJJLIIIIJ()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
            r1 = 0
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r3 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r3
            if (r3 == 0) goto L91
            java.util.List r0 = r3.getPackData()
            if (r0 == 0) goto L91
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r5 = r0.getAiCreationQueueInfo()
        L3f:
            if (r3 == 0) goto L8a
            java.util.List r0 = r3.getPackData()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r0.getAigcInfoModel()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r4 = r0.getAigcLivePhotoInfo()
        L5f:
            java.util.List r0 = r3.getPackData()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r0.getAigcInfoModel()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r0 = r0.getAigcAsyncTemplateInfo()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getTaskId()
        L83:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L93
            return r6
        L8a:
            r4 = r1
            if (r3 == 0) goto L8e
            goto L5f
        L8e:
            r0 = r1
            goto L83
        L90:
            r3 = r1
        L91:
            r5 = r1
            goto L3f
        L93:
            if (r5 == 0) goto L9d
            int r0 = r5.getStatus()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L9d:
            int r2 = X.C0GO5.LJFF(r4, r1)
            r1 = 1
            if (r5 == 0) goto Lb2
            boolean r0 = r5.getUseQueue()
            if (r0 != r1) goto Lb2
            if (r4 == 0) goto Lb3
            boolean r0 = r4.taskIsCompleteButNotUpdate()
            if (r0 != r1) goto Lb3
        Lb2:
            return r6
        Lb3:
            if (r2 == r1) goto Ld6
            r0 = -1
            if (r2 == r0) goto Ld6
            r0 = 3
            if (r2 == r0) goto Ld6
            r0 = 4
            if (r2 != r0) goto Lb2
            java.util.List r0 = r3.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto Ld6
            java.lang.String r0 = r0.getNleString()
            if (r0 == 0) goto Ld6
            int r0 = r0.length()
            if (r0 != 0) goto Lb2
        Ld6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C417460GIj.LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):boolean");
    }
}
