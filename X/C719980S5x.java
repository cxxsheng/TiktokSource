package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719980S5x {
    public static final List<InteractStickerStruct> LIZ(MainBusinessContext mainBusinessContext, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 19, interactTrackPage);
        if (listLJIIJJI == null || !(!listLJIIJJI.isEmpty())) {
            return null;
        }
        model.setMainBusinessData(C0TMS.LJIJI(model.getMainBusinessContext(), listLJIIJJI, interactTrackPage));
        return listLJIIJJI;
    }
}
