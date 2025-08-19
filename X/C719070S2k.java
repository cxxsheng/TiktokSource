package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;

/* renamed from: X.0S2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719070S2k<F, T> implements Function {
    public static final C719070S2k<F, T> a = new C719070S2k<>();

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) obj;
        if (stickerItemModel != null && stickerItemModel.isTextSticker()) {
            return C744300T1l.LJIIIIZZ(((TextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, TextStickerData.class)).getTextWrapList());
        }
        return "";
    }
}
