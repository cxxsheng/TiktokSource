package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738060SqX {
    public final Keva LIZ;

    public final int LIZ() {
        return this.LIZ.getInt("last_cover_edit_last_style", TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag());
    }

    public final int LIZIZ() {
        return this.LIZ.getInt("last_selected_font_align_edit", 2);
    }

    public final int LIZJ() {
        return this.LIZ.getInt("last_selected_font_shade_edit", TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag());
    }

    public final int LIZLLL() {
        return this.LIZ.getInt("last_keyboard_height", -1);
    }

    public final void LJ() {
        this.LIZ.storeBoolean("info_sticker_hint_set", true);
    }

    public C738060SqX() {
        Keva repo = Keva.getRepo("text_sticker_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public final void LJFF(int i) {
        this.LIZ.storeInt("last_keyboard_height", i);
    }
}
