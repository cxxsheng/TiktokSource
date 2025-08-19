package X;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03r3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1013803r3 {
    @JvmStatic
    public static final void LIZ(boolean z, DuxImageView duxImageView) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (duxImageView == null) {
            return;
        }
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = -1;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView.getContext(), R.color.TextReverse);
        }
        Drawable drawable = duxImageView.getDrawable();
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        duxImageView.setImageDrawable(drawableMutate);
    }
}
