package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726890SWm {
    public static final boolean LIZ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        if (stickerItemModel.type != 15 && stickerItemModel.type != 16 && stickerItemModel.type != -1) {
            return false;
        }
        return true;
    }
}
