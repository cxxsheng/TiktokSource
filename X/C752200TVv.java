package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752200TVv extends EffectTextConfigRestoreHandler {
    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler
    public final String LJI() {
        return "localhashtag-font";
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler
    public final boolean LJFF(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (((TextStickerData) GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), item.extra, TextStickerData.class)).getEffectTextLayoutConfig() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler
    public final List<StickerItemModel> LJII(AwemeDraft draft) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(draft, "draft");
        InfoStickerModel infoStickerModelLJJLIIIJ = draft.LJJLIIIJ();
        if (infoStickerModelLJJLIIIJ != null && (list = infoStickerModelLJJLIIIJ.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((StickerItemModel) obj).isLocalHashTagSticker()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
