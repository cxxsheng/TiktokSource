package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755040Tcp {
    public final StickerItemModel LIZ;
    public final InteractStickerStruct LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final NormalTrackTimeStamp LJ;

    public C755040Tcp(StickerItemModel item, InteractStickerStruct struct, String selectedStickerId, List<String> panelEffects) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(selectedStickerId, "selectedStickerId");
        Intrinsics.checkNotNullParameter(panelEffects, "panelEffects");
        this.LIZ = item;
        this.LIZIZ = struct;
        this.LIZJ = selectedStickerId;
        this.LIZLLL = panelEffects;
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(struct);
        this.LJ = normalTrackTimeStampLJ;
        if (normalTrackTimeStampLJ != null) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
