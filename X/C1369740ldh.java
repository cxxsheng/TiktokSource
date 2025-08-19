package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import com.ss.android.ugc.tools.view.widget.MarqueeTextViewV2;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369740ldh {
    public static void LJFF(EffectResourceStickerView effectResourceStickerView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(effectResourceStickerView.getContext().getResources(), R.color.__res_0x7f061b9b);
        CircleDraweeView imageView = effectResourceStickerView.getImageView();
        C0QZ3 c0qz3 = new C0QZ3();
        c0qz3.LIZLLL(1);
        c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
        imageView.setBackground(c0qz3.LIZ());
    }

    public static final void LIZ(EffectResourceStickerView effectResourceStickerView, float f) {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        effectResourceStickerView.getImageView().setAlpha(f);
    }

    public static final void LIZJ(EffectResourceStickerView effectResourceStickerView, String str) {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        if (str != null && str.length() != 0) {
            AVFrescoHelper.bindImage(effectResourceStickerView.getImageView(), str);
        }
    }

    public static final void LJI(EffectResourceStickerView effectResourceStickerView, boolean z) {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        effectResourceStickerView.setCustomSelected(z);
        TextView textView = effectResourceStickerView.getTextView();
        if (textView instanceof MarqueeTextView) {
            ((MarqueeTextView) textView).setMarqueeEnable(z);
        } else {
            if (!(textView instanceof MarqueeTextViewV2)) {
                return;
            }
            ((MarqueeTextViewV2) textView).setMarqueeEnable$creativex_lib_runtime_release(z);
        }
    }

    public static final void LIZIZ(EffectResourceStickerView effectResourceStickerView, String url, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!TextUtils.isEmpty(url) && config != null) {
            CircleDraweeView imageView = effectResourceStickerView.getImageView();
            imageView.getClass();
            C677510Qb4.LIZIZ(imageView, url, config);
        }
    }

    public static final void LJ(EffectResourceStickerView effectResourceStickerView, String str, AbstractC1390720mBX abstractC1390720mBX) {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        if (str.length() == 0) {
            return;
        }
        AVFrescoHelper.bindImage(effectResourceStickerView.getImageView(), str, abstractC1390720mBX);
    }

    public static final void LIZLLL(EffectResourceStickerView effectResourceStickerView, String str, C779970Ubw c779970Ubw, C1826750xWo c1826750xWo, AbstractC1390720mBX abstractC1390720mBX) {
        Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
        if (str.length() == 0) {
            return;
        }
        AVFrescoHelper.bindImage(effectResourceStickerView.getImageView(), str, -1, -1, (Bitmap.Config) null, c779970Ubw, c1826750xWo, abstractC1390720mBX);
    }
}
