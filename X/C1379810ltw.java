package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;

/* renamed from: X.0ltw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379810ltw {
    public static StickerMobParams LIZIZ() {
        StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
        stickerMobParams.setSelectFrom("search_tab");
        stickerMobParams.setTabName("search_tab");
        return stickerMobParams;
    }

    public static StickerMobParams LIZ(boolean z) {
        String str;
        String str2;
        StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
        if (z) {
            str = "custom_add";
        } else {
            str = "recent_use";
        }
        stickerMobParams.setTabName(str);
        if (z) {
            str2 = "custom";
        } else {
            str2 = "other";
        }
        stickerMobParams.setSelectFrom(str2);
        return stickerMobParams;
    }
}
