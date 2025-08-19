package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SBV {
    public static final void LIZ(VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        List<InteractStickerStruct> list;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(videoPublishEditModel.getMainBusinessContext(), 19, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null) {
            for (InteractStickerStruct interactStickerStruct : listLJIIJJI) {
                int iLJI = C0G0D.LJI(interactStickerStruct.imageIndex);
                int i3 = i + 1;
                if (iLJI < i2 + 1 && i3 <= iLJI) {
                    interactStickerStruct.imageIndex = Integer.valueOf(iLJI - 1);
                } else if (i2 <= iLJI && iLJI < i) {
                    interactStickerStruct.imageIndex = Integer.valueOf(iLJI + 1);
                } else if (iLJI == i) {
                    interactStickerStruct.imageIndex = Integer.valueOf(i2);
                }
            }
            list = listLJIIJJI;
        } else {
            list = null;
        }
        videoPublishEditModel.setMainBusinessData(C0TMS.LJIJI(videoPublishEditModel.getMainBusinessContext(), list, InteractTrackPage.TRACK_PAGE_EDIT));
    }
}
