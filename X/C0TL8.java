package X;

import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TL8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TL8 {
    public static final boolean[] LIZ(InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(infoStickerModel, "<this>");
        boolean[] zArr = {false, false};
        if (C410370FwG.LIZ(infoStickerModel.stickers)) {
            return zArr;
        }
        for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
            if (stickerItemModel.isImageSticker()) {
                zArr[0] = true;
                if (stickerItemModel.cutout) {
                    zArr[1] = true;
                }
            }
        }
        return zArr;
    }
}
