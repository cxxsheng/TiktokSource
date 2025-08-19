package X;

import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751960TUx extends AbstractC753800Tap {
    @Override // X.AbstractC753800Tap
    public final String LIZLLL() {
        return "upload_cover_clip_image_suc_rate";
    }

    @Override // X.AbstractC753800Tap
    public final void LJIIJ(BDImageUploader uploader, UploadImageConfig imageConfig) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
    }

    @Override // X.AbstractC753800Tap
    public final String LJ(CoverPublishModel coverPublishModel, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        String videoCropCoverPath = coverPublishModel.getVideoCropCoverPath();
        if (videoCropCoverPath == null) {
            return "";
        }
        return videoCropCoverPath;
    }

    @Override // X.AbstractC753800Tap
    public final boolean LJFF(CoverPublishModel coverPublishModel, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (C0TV0.LIZ(coverPublishModel)) {
            if (dataProvider.Qn() || dataProvider.Kq()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC753800Tap
    public final void LJII(C0R93 nodeCallback, BDImageInfo info) {
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Intrinsics.checkNotNullParameter(info, "info");
        String mImageTosKey = info.mImageTosKey;
        Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
        nodeCallback.LIZIZ(new C748090TGa(mImageTosKey), false);
    }
}
