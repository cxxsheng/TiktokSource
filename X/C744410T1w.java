package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744410T1w {
    public static final void LIZ(int i, View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (i == TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag()) {
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f118ae8));
            return;
        }
        if (i == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()) {
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f118af9));
            return;
        }
        if (i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f118ae6));
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag()) {
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f118ae5));
        } else {
            if (i != TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag()) {
                return;
            }
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f118af6));
        }
    }
}
