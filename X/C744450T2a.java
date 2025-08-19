package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744450T2a {
    public static final TextStickerEditText.FillMode[] LIZ = {TextStickerEditText.FillMode.MODE_TEXT_COLOR, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR, TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR};
    public static final Integer[] LIZIZ = {1, 2, 3, 4, 5};

    public static void LIZ(int i, LinearLayout alignGroup, Drawable drawable) {
        Intrinsics.checkNotNullParameter(alignGroup, "alignGroup");
        int childCount = alignGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(alignGroup, i2);
            if (i == LIZIZ[i2].intValue()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(drawable);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
            }
        }
    }

    public static void LIZIZ(TextStickerEditText.FillMode model, LinearLayout shadeGroup, Drawable drawable) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shadeGroup, "shadeGroup");
        int childCount = shadeGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(shadeGroup, i);
            if (model == LIZ[i]) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(drawable);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
            }
        }
    }
}
