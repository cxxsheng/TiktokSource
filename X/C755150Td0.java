package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Td0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755150Td0 {
    public final StickerItemModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C755150Td0(StickerItemModel item, String draftDir, String stickerDir) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(stickerDir, "stickerDir");
        this.LIZ = item;
        this.LIZIZ = draftDir;
        this.LIZJ = stickerDir;
        if (stickerDir.length() > 0) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
