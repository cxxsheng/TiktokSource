package X;

import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751920TUt extends AbstractC753880Tax {
    public int a;
    public int b;

    @Override // X.AbstractC753880Tax
    public final String LIZLLL() {
        return "InfiniCoverEditUploadTask";
    }

    @Override // X.AbstractC753880Tax
    public final void LJIIIIZZ(BDImageUploader uploader, UploadImageConfig imageConfig) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
    }

    @Override // X.AbstractC753880Tax
    public final boolean LJFF(CoverPublishModel coverPublishModel, CreationData creationData) {
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        NleCoverEditDraftModel nleCoverEditDraftModel = creationData.getPublishModel().getNleCoverEditDraftModel();
        if (nleCoverEditDraftModel != null && C758310Ti6.LIZ(nleCoverEditDraftModel)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC753880Tax
    public final void LJI(C0R93 nodeCallback, BDImageInfo info) {
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Intrinsics.checkNotNullParameter(info, "info");
        String mImageTosKey = info.mImageTosKey;
        Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
        nodeCallback.LIZIZ(new C0TGW(mImageTosKey, this.b, this.a), false);
    }

    @Override // X.AbstractC753880Tax
    public final String LJ(CoverPublishModel coverPublishModel, CreationData creationData) {
        int draftCoverHeight;
        String editCoverPath;
        CoverClipParams coverClipParams;
        CoverClipParams coverClipParams2;
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        NleCoverEditDraftModel nleCoverEditDraftModel = creationData.getPublishModel().getNleCoverEditDraftModel();
        int draftCoverWidth = 0;
        if (nleCoverEditDraftModel != null && (coverClipParams2 = nleCoverEditDraftModel.getCoverClipParams()) != null) {
            draftCoverHeight = coverClipParams2.getDraftCoverHeight();
        } else {
            draftCoverHeight = 0;
        }
        this.a = draftCoverHeight;
        NleCoverEditDraftModel nleCoverEditDraftModel2 = creationData.getPublishModel().getNleCoverEditDraftModel();
        if (nleCoverEditDraftModel2 != null && (coverClipParams = nleCoverEditDraftModel2.getCoverClipParams()) != null) {
            draftCoverWidth = coverClipParams.getDraftCoverWidth();
        }
        this.b = draftCoverWidth;
        NleCoverEditDraftModel nleCoverEditDraftModel3 = creationData.getPublishModel().getNleCoverEditDraftModel();
        if (nleCoverEditDraftModel3 == null || (editCoverPath = nleCoverEditDraftModel3.getEditCoverPath()) == null) {
            return "";
        }
        return editCoverPath;
    }
}
