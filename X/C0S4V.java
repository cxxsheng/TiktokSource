package X;

import android.text.TextUtils;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.util.AbstractMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4V, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4V {
    public static final void LIZ(InfoStickerModel infoStickerModel, AbstractMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            map.clear();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel != null && !TextUtils.isEmpty(stickerItemModel.uuid) && (stickerItemModel.isSubtitle() || stickerItemModel.isSubtitleRule())) {
                    map.put(stickerItemModel.uuid, stickerItemModel);
                }
            }
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("after change map:");
            sb.append(map);
            c743850Szs.LJIILLIIL("subtitle", "createNLESubtitleMap", StringBuilderCache.release(sb));
        }
    }
}
