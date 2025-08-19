package X;

import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.InteractionStickerInfo;
import com.ss.ugc.aweme.creative.InteractionViewStickerModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TR5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TR5 {
    public static InteractionViewStickerModel LIZ(AwemeDraft draft) {
        boolean z;
        List<InteractStickerStruct> listLJIILJJIL;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLJJLIIJ = draft.LJJLIIJ();
        if (strLJJLIIJ != null && strLJJLIIJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (listLJIILJJIL = C0TMS.LJIILJJIL(draft.LJJLIIJ(), InteractTrackPage.TRACK_PAGE_EDIT)) == null || listLJIILJJIL.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (InteractStickerStruct interactStickerStruct : listLJIILJJIL) {
            int type = interactStickerStruct.getType();
            if (type != 3) {
                if (type != 11) {
                    if (type != 21) {
                        if (type != 16) {
                            if (type == 17) {
                                InteractionStickerInfo interactionStickerInfo = new InteractionStickerInfo(0, null);
                                interactionStickerInfo.setType(StandardizedStickerType.COMMENT_REPLY_NEW.ordinal());
                                interactionStickerInfo.setStruct(interactStickerStruct);
                                arrayList.add(interactionStickerInfo);
                            }
                        } else {
                            InteractionStickerInfo interactionStickerInfo2 = new InteractionStickerInfo(0, null);
                            interactionStickerInfo2.setType(StandardizedStickerType.VIDEO_REPLY.ordinal());
                            interactionStickerInfo2.setStruct(interactStickerStruct);
                            arrayList.add(interactionStickerInfo2);
                        }
                    } else {
                        InteractionStickerInfo interactionStickerInfo3 = new InteractionStickerInfo(0, null);
                        interactionStickerInfo3.setType(StandardizedStickerType.SCAN_OBJECT.ordinal());
                        interactionStickerInfo3.setStruct(interactStickerStruct);
                        arrayList.add(interactionStickerInfo3);
                    }
                } else {
                    InteractionStickerInfo interactionStickerInfo4 = new InteractionStickerInfo(0, null);
                    interactionStickerInfo4.setType(StandardizedStickerType.LIVE_NOTICE.ordinal());
                    interactionStickerInfo4.setStruct(interactStickerStruct);
                    arrayList.add(interactionStickerInfo4);
                }
            } else {
                InteractionStickerInfo interactionStickerInfo5 = new InteractionStickerInfo(0, null);
                interactionStickerInfo5.setType(StandardizedStickerType.VOTE.ordinal());
                interactionStickerInfo5.setStruct(interactStickerStruct);
                arrayList.add(interactionStickerInfo5);
            }
        }
        if (listLJIILJJIL.isEmpty()) {
            return null;
        }
        InteractionViewStickerModel interactionViewStickerModel = new InteractionViewStickerModel(new ArrayList(), null);
        interactionViewStickerModel.setStickerList(arrayList);
        return interactionViewStickerModel;
    }
}
