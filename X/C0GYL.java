package X;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;

/* renamed from: X.0GYL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GYL {
    public static String LIZ(int i) {
        if (i != DraftSaveFrom.IMAGE_CLICK_SAVE.getUniqueCode() && i != DraftSaveFrom.CLICK_SAVE.getUniqueCode() && i != DraftSaveFrom.CLICK_SAVE_IN_INFINI_PUBLISH.getUniqueCode() && i != DraftSaveFrom.XIGUA_CLICK_SAVE.getUniqueCode()) {
            if (i != DraftSaveFrom.IMAGE_EDIT_CLICK_SAVE.getUniqueCode() && i != DraftSaveFrom.INFINI_CLICK_SAVE_IN_SHARE_PANEL.getUniqueCode() && i != DraftSaveFrom.EDIT_CLICK_SAVE.getUniqueCode()) {
                if (i != DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT.getUniqueCode() && i != DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_RECORD.getUniqueCode() && i != DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_PUBLISH.getUniqueCode()) {
                    if (i != DraftSaveFrom.CHECKPOINT_TO_DRAFT_AUTO.getUniqueCode() && i != DraftSaveFrom.CHECK_POINT_TO_DRAFT.getUniqueCode()) {
                        if (i == DraftSaveFrom.SAVE_DRAFT_WHILE_SAVE_LOCAL.getUniqueCode()) {
                            return "save_with_download";
                        }
                        if (i == -2) {
                            return "not_applicable";
                        }
                        return "others";
                    }
                    return "continue_popup";
                }
                return "return_sheet";
            }
            return "video_edit_page_button";
        }
        return "video_post_page_button";
    }
}
