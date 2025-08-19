package X;

import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751890TUq extends AbstractC753800Tap {
    public int a;
    public int b;

    @Override // X.AbstractC753800Tap
    public final String LIZLLL() {
        return "CoverEditUploadTask";
    }

    @Override // X.AbstractC753800Tap
    public final void LJIIJ(BDImageUploader uploader, UploadImageConfig imageConfig) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2) {
        /*
            if (r2 == 0) goto Le
            com.ss.ugc.aweme.creative.PublishModel r0 = r2.getPublishModel()
            if (r0 == 0) goto Le
            java.lang.String r1 = r0.getCoverImagePath()
            if (r1 != 0) goto La5
        Le:
            r1 = 0
            if (r2 == 0) goto La5
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r2.getEditorData()
            if (r0 == 0) goto L2d
            java.util.List r0 = r0.getPackData()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.getCoverUrl()
            if (r0 != 0) goto La6
            if (r2 == 0) goto La5
        L2d:
            com.ss.ugc.aweme.creative.PublishModel r0 = r2.getPublishModel()
            if (r0 == 0) goto L47
            com.ss.ugc.aweme.creative.CoverImgModel r0 = r0.getCoverImgModel()
            if (r0 == 0) goto L47
            com.ss.ugc.aweme.creative.AigcLoraCoverImgModel r0 = r0.getAigcLoraCoverImgModel()
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.getAigcResultImg()
            if (r0 != 0) goto La6
            if (r2 == 0) goto La5
        L47:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r2.getEditorData()
            if (r0 == 0) goto L75
            java.util.List r0 = r0.getPackData()
            if (r0 == 0) goto L75
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.getCoverPath()
            if (r0 != 0) goto La6
            if (r2 == 0) goto La5
        L75:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r2.getEditorData()
            if (r0 == 0) goto La5
            java.util.List r0 = r0.getPackData()
            if (r0 == 0) goto La5
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto La5
            java.lang.String r1 = r0.getDraftCover()
        La5:
            return r1
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751890TUq.LJIIJJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.lang.String");
    }

    @Override // X.AbstractC753800Tap
    public final void LJII(C0R93 nodeCallback, BDImageInfo info) {
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Intrinsics.checkNotNullParameter(info, "info");
        String mImageTosKey = info.mImageTosKey;
        Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
        nodeCallback.LIZIZ(new C0TGI(mImageTosKey, this.b, this.a), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[PHI: r1
      0x0032: PHI (r1v7 com.ss.android.ugc.aweme.shortvideo.infini.CreationData) = 
      (r1v3 com.ss.android.ugc.aweme.shortvideo.infini.CreationData)
      (r1v8 com.ss.android.ugc.aweme.shortvideo.infini.CreationData)
     binds: [B:52:0x00ce, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011d  */
    @Override // X.AbstractC753800Tap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel r16, X.InterfaceC744940T3x r17) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751890TUq.LJFF(com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel, X.0T3x):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[PHI: r3
      0x0031: PHI (r3v13 com.ss.android.ugc.aweme.shortvideo.infini.CreationData) = 
      (r3v7 com.ss.android.ugc.aweme.shortvideo.infini.CreationData)
      (r3v14 com.ss.android.ugc.aweme.shortvideo.infini.CreationData)
     binds: [B:64:0x0123, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bf  */
    @Override // X.AbstractC753800Tap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ(com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel r16, X.InterfaceC744940T3x r17) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751890TUq.LJ(com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel, X.0T3x):java.lang.String");
    }
}
