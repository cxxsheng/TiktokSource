package X;

import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751980TUz extends AbstractC753880Tax {
    @Override // X.AbstractC753880Tax
    public final String LIZLLL() {
        return "upload_cover_text_image_suc_rate";
    }

    @Override // X.AbstractC753880Tax
    public final void LJIIIIZZ(BDImageUploader uploader, UploadImageConfig imageConfig) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
    }

    @Override // X.AbstractC753880Tax
    public final String LJ(CoverPublishModel coverPublishModel, CreationData creationData) {
        String str;
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        StickerItemModel textSticker = coverPublishModel.getEffectTextModel().getTextSticker();
        if (textSticker == null || (str = textSticker.path) == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC753880Tax
    public final boolean LJFF(CoverPublishModel coverPublishModel, CreationData creationData) {
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return coverPublishModel.getEffectTextModel().isCoverTextValid();
    }

    @Override // X.AbstractC753880Tax
    public final void LJI(C0R93 nodeCallback, BDImageInfo info) {
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Intrinsics.checkNotNullParameter(info, "info");
        String mImageTosKey = info.mImageTosKey;
        Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
        nodeCallback.LIZIZ(new C0TGZ(mImageTosKey), false);
    }
}
