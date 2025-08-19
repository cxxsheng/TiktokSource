package X;

import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;

/* renamed from: X.0NMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596910NMo {
    public static GradientDrawable LIZ(int i) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F5F6F9");
        GradientDrawable gradientDrawable = new GradientDrawable();
        C363000E4x.LJI(gradientDrawable, GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadii(new float[]{ExtensionsKt.LIZIZ(Integer.valueOf(i)), ExtensionsKt.LIZIZ(Integer.valueOf(i)), ExtensionsKt.LIZIZ(Integer.valueOf(i)), ExtensionsKt.LIZIZ(Integer.valueOf(i)), 0.0f, 0.0f, 0.0f, 0.0f});
        C363000E4x.LJFF(gradientDrawable, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
        return gradientDrawable;
    }
}
