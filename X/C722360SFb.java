package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;

/* renamed from: X.0SFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722360SFb<F, T> implements Function {
    public static final C722360SFb<F, T> a = new C722360SFb<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null) {
            return stickerItemModel.getText();
        }
        return null;
    }
}
