package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0li8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372490li8 {
    public final TextStickerEditText LIZ;
    public final C1371600lgh LIZIZ;
    public ImageView LIZJ;
    public InterfaceC1372640liN LIZLLL;
    public boolean LJ;

    public C1372490li8(MomentTextStickerEditText momentTextStickerEditText, C1371600lgh c1371600lgh) {
        this.LIZ = momentTextStickerEditText;
        this.LIZIZ = c1371600lgh;
    }

    public final void LIZ(int i, String text) {
        boolean z;
        ImageView imageView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && i == 2) {
            TextStickerEditText textStickerEditText = this.LIZ;
            if (textStickerEditText != null && (layoutParams2 = textStickerEditText.getLayoutParams()) != null) {
                Context context = this.LIZ.getContext();
                if (context != null) {
                    layoutParams2.width = (((int) UIUtils.sp2px(context, 28.0f)) * 4) + this.LIZ.getPaddingLeft();
                    this.LIZ.getPaddingRight();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams2);
            }
            TextStickerEditText textStickerEditText2 = this.LIZ;
            if (textStickerEditText2 != null) {
                textStickerEditText2.setAligin(1);
            }
        } else {
            TextStickerEditText textStickerEditText3 = this.LIZ;
            if (textStickerEditText3 != null && (layoutParams = textStickerEditText3.getLayoutParams()) != null) {
                layoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
            }
            TextStickerEditText textStickerEditText4 = this.LIZ;
            if (textStickerEditText4 != null) {
                textStickerEditText4.setAligin(i);
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 || (imageView = this.LIZJ) == null) {
                        return;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f081cab);
                    return;
                }
            } else {
                ImageView imageView2 = this.LIZJ;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setImageResource(R.drawable.__res_0x7f081ca5);
                return;
            }
        }
        ImageView imageView3 = this.LIZJ;
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.__res_0x7f081c9e);
        }
    }
}
