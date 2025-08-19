package X;

import android.text.TextUtils;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.util.AbstractMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4W, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4W {
    public static final void LIZ(InfoStickerModel infoStickerModel, AbstractMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            map.clear();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel != null && !TextUtils.isEmpty(stickerItemModel.uuid) && (stickerItemModel.isSubtitle() || stickerItemModel.isSubtitleRule())) {
                    map.put(stickerItemModel.uuid, stickerItemModel);
                }
            }
        }
    }
}
