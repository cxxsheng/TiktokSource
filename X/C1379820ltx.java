package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;

/* renamed from: X.0ltx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379820ltx {
    public static final StickerMobParams LIZ(C1379050lsi c1379050lsi) {
        String str;
        StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
        if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            str = "emoji";
        }
        stickerMobParams.setTabName(str);
        stickerMobParams.setSelectFrom("other");
        return stickerMobParams;
    }
}
