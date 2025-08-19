package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;

/* renamed from: X.0S2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719050S2i<F, T> implements Function {
    public static final C719050S2i<F, T> a = new C719050S2i<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null) {
            return stickerItemModel.getText();
        }
        return null;
    }
}
