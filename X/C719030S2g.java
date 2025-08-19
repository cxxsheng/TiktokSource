package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;

/* renamed from: X.0S2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719030S2g<F, T> implements Function {
    public static final C719030S2g<F, T> a = new C719030S2g<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null) {
            return Boolean.valueOf(stickerItemModel.isSubtitle());
        }
        return null;
    }
}
