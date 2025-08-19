package X;

import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751950TUw extends AbstractC753800Tap {
    public final String a = "PaymentVideoCoverUploadTask";

    @Override // X.AbstractC753800Tap
    public final void LJIIJ(BDImageUploader uploader, UploadImageConfig imageConfig) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
    }

    @Override // X.AbstractC753800Tap
    public final String LIZLLL() {
        return this.a;
    }

    @Override // X.AbstractC753800Tap
    public final String LJ(CoverPublishModel coverPublishModel, InterfaceC744940T3x dataProvider) {
        String coverLocalPath;
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        ChargeContentModel chargeInfo = dataProvider.getPublishModel().getChargeInfo();
        if (chargeInfo == null || (coverLocalPath = chargeInfo.getCoverLocalPath()) == null) {
            return "";
        }
        return coverLocalPath;
    }

    @Override // X.AbstractC753800Tap
    public final void LJII(C0R93 nodeCallback, BDImageInfo info) {
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Intrinsics.checkNotNullParameter(info, "info");
        String mImageTosKey = info.mImageTosKey;
        Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
        nodeCallback.LIZIZ(new C748110TGc(mImageTosKey), false);
    }

    @Override // X.AbstractC753800Tap
    public final boolean LJFF(CoverPublishModel coverPublishModel, InterfaceC744940T3x dataProvider) {
        boolean z;
        String coverLocalPath;
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        ChargeContentModel chargeInfo = dataProvider.getPublishModel().getChargeInfo();
        if (chargeInfo != null && (coverLocalPath = chargeInfo.getCoverLocalPath()) != null && coverLocalPath.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }
}
