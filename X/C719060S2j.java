package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;

/* renamed from: X.0S2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719060S2j<F, T> implements Function {
    public static final C719060S2j<F, T> a = new C719060S2j<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null) {
            return stickerItemModel.getText();
        }
        return null;
    }
}
