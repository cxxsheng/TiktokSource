package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;

/* renamed from: X.0S2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719040S2h<F, T> implements Function {
    public static final C719040S2h<F, T> a = new C719040S2h<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null) {
            return Boolean.valueOf(stickerItemModel.isSubtitle());
        }
        return null;
    }
}
