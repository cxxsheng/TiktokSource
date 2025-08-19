package Y;

import X.C08VT;
import X.C0RQX;
import X.C689040Qtf;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AObjectS357S0200000_50 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS357S0200000_50 aObjectS357S0200000_50, Object obj) {
        ((UploadPicStickerARPresenter) aObjectS357S0200000_50.l0).LJIIL(null, (List) aObjectS357S0200000_50.l1);
        ((UploadPicStickerARPresenter) aObjectS357S0200000_50.l0).n.LIZ(aObjectS357S0200000_50);
    }

    public static final void onChanged$3(AObjectS357S0200000_50 aObjectS357S0200000_50, Object obj) {
        ((DiyPropUploadPicHandler) aObjectS357S0200000_50.l0).LJIIL((List) aObjectS357S0200000_50.l1);
        ((DiyPropUploadPicHandler) aObjectS357S0200000_50.l0).k.LIZ(aObjectS357S0200000_50);
    }

    public static final void onChanged$0(AObjectS357S0200000_50 aObjectS357S0200000_50, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DiyPropUploadPicHandler diyPropUploadPicHandler = (DiyPropUploadPicHandler) aObjectS357S0200000_50.l0;
            List<MediaData> list = (List) aObjectS357S0200000_50.l1;
            C689040Qtf<Boolean> c689040Qtf = diyPropUploadPicHandler.k;
            if (c689040Qtf != null && Intrinsics.areEqual(c689040Qtf.getValue(), Boolean.FALSE)) {
                diyPropUploadPicHandler.k.observe(diyPropUploadPicHandler.LJIJJ(), new AObjectS357S0200000_50(diyPropUploadPicHandler, list, 3));
            } else {
                diyPropUploadPicHandler.LJIIL(list);
            }
            ((DiyPropUploadPicHandler) aObjectS357S0200000_50.l0).z.LIZ(aObjectS357S0200000_50);
        }
    }

    public static final void onChanged$2(AObjectS357S0200000_50 aObjectS357S0200000_50, Object obj) {
        String str;
        UploadPicStickerARPresenter uploadPicStickerARPresenter = (UploadPicStickerARPresenter) aObjectS357S0200000_50.l0;
        List list = (List) aObjectS357S0200000_50.l1;
        if (C0RQX.LJIL(uploadPicStickerARPresenter.T)) {
            str = "pitaya_use_sticker";
        } else {
            str = null;
        }
        uploadPicStickerARPresenter.LJIIL(str, list);
        UploadPicStickerARPresenter uploadPicStickerARPresenter2 = (UploadPicStickerARPresenter) aObjectS357S0200000_50.l0;
        List list2 = (List) aObjectS357S0200000_50.l1;
        EffectSdkInfo effectSdkInfo = uploadPicStickerARPresenter2.P0;
        if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
            ThreadExtensionKt.LIZLLL(2000L, new ALambdaS575S0200000_50(uploadPicStickerARPresenter2, (UploadPicStickerARPresenter) list2, (List<MediaData>) 66));
        }
        ((UploadPicStickerARPresenter) aObjectS357S0200000_50.l0).n.LIZ(aObjectS357S0200000_50);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS357S0200000_50(Object obj, DiyPropUploadPicHandler diyPropUploadPicHandler, List<MediaData> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = diyPropUploadPicHandler;
    }
}
