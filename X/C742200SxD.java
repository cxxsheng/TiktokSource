package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742200SxD {
    public static void LIZ(AwemeDraft draft, PublishModel publishModel) {
        ArrayList arrayList;
        List<String> hashtagTextList;
        Intrinsics.checkNotNullParameter(draft, "draft");
        ArrayList arrayList2 = null;
        if (publishModel != null) {
            List<String> mentionTextList = publishModel.getMentionTextList();
            if (mentionTextList == null || mentionTextList.isEmpty()) {
                if (publishModel != null && (hashtagTextList = publishModel.getHashtagTextList()) != null && !hashtagTextList.isEmpty()) {
                    return;
                }
            } else {
                return;
            }
        }
        String strLJJLIIJ = draft.LJJLIIJ();
        if (strLJJLIIJ != null && strLJJLIIJ.length() != 0) {
            List<InteractStickerStruct> listLJIILJJIL = C0TMS.LJIILJJIL(draft.LJJLIIJ(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (listLJIILJJIL != null) {
                arrayList = new ArrayList();
                for (Object obj : listLJIILJJIL) {
                    if (((InteractStickerStruct) obj).getType() == 9) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList3 = new ArrayList();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    HashtagStruct hashtagInfo = ((InteractStickerStruct) it.next()).getHashtagInfo();
                    Intrinsics.checkNotNull(hashtagInfo);
                    arrayList3.add(hashtagInfo.getHashtagName());
                }
            }
            List<InteractStickerStruct> listLJIILJJIL2 = C0TMS.LJIILJJIL(draft.LJJLIIJ(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (listLJIILJJIL2 != null) {
                arrayList2 = new ArrayList();
                for (Object obj2 : listLJIILJJIL2) {
                    if (((InteractStickerStruct) obj2).getType() == 8) {
                        arrayList2.add(obj2);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    MentionStruct mentionInfo = ((InteractStickerStruct) it2.next()).getMentionInfo();
                    Intrinsics.checkNotNull(mentionInfo);
                    arrayList4.add(mentionInfo.getTextContent());
                }
            }
            if (publishModel != null) {
                publishModel.setMentionTextList(arrayList4);
                publishModel.setHashtagTextList(arrayList3);
            }
        }
    }
}
