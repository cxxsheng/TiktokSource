package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;

/* renamed from: X.0SFZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFZ<F, T> implements Function {
    public static final C0SFZ<F, T> a = new C0SFZ<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null) {
            return Boolean.valueOf(stickerItemModel.isSubtitle());
        }
        return null;
    }
}
