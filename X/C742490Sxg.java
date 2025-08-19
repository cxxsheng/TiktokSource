package X;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper;
import com.ss.android.ugc.tools.sticker.model.TextReadModel;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742490Sxg {
    public static final void LIZ(IEditDataDelegate editData, String title, String flashMobTitleFrom, boolean z) {
        FlashMobInfoStruct flashMobInfoStruct;
        int i;
        TextReadModel textReadModel;
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(flashMobTitleFrom, "flashMobTitleFrom");
        InteractStickerStruct interactStickerStructLJ = editData.LJZ().LJ();
        if (interactStickerStructLJ != null) {
            flashMobInfoStruct = interactStickerStructLJ.flashMobInfo;
        } else {
            flashMobInfoStruct = null;
        }
        boolean hasReadTextAudio = false;
        if (flashMobInfoStruct != null) {
            i = 1;
        } else {
            i = 0;
        }
        C738780Srh c738780Srh = C738770Srg.LIZ;
        if (c738780Srh != null && (textReadModel = c738780Srh.a) != null) {
            hasReadTextAudio = textReadModel.getHasReadTextAudio();
        }
        FlashMobRecListMobHelper.LJ(title, flashMobTitleFrom, z, i, editData, hasReadTextAudio);
    }
}
