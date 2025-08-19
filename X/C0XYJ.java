package X;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0XYJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XYJ {
    public static Dialog LJ;
    public static final int LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
    public static final int LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823");
    public static final int LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
    public static final int LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56FE2C55");
    public static final C0XYH LJFF = new InterfaceC1234520i7b() { // from class: X.0XYH
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            Dialog dialog = C0XYJ.LJ;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    };

    public static void LIZIZ(DuxButton duxButton, boolean z) {
        if (z) {
            duxButton.setText(duxButton.getResources().getText(R.string.__res_0x7f1165ea));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            gradientDrawable.setColor(ColorStateList.valueOf(LIZJ));
            duxButton.setBackground(gradientDrawable);
            duxButton.setEnabled(true);
            return;
        }
        duxButton.setEnabled(false);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable2.setColor(ColorStateList.valueOf(LIZLLL));
        duxButton.setBackground(gradientDrawable2);
    }

    public static void LIZ(C19250310Cs c19250310Cs, int i, int i2, DuxTextView ageResult) {
        Intrinsics.checkNotNullParameter(c19250310Cs, "<this>");
        Intrinsics.checkNotNullParameter(ageResult, "ageResult");
        c19250310Cs.LIZJ(true);
        Pair pairLIZIZ = C19250310Cs.LIZIZ(i, i2);
        C19250310Cs.LJIIJJI = ((Number) pairLIZIZ.getFirst()).intValue();
        String str = (String) pairLIZIZ.getSecond();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C19250310Cs.LJIIL = str;
        ageResult.setText(str);
        String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.CANADA).format(new Date(i - 1900, i2 - 1, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        C19250310Cs.LJIILL = str2;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append('-');
        sb.append((String) listSplit$default.get(1));
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        C19250310Cs.LJIILLIIL = strRelease;
        C19250310Cs.LJIILIIL = i;
        C19250310Cs.LJIILJJIL = i2;
    }

    public static void LIZJ(int i, DuxImageView duxImageView, DuxImageView duxImageView2, DuxTextView duxTextView, DuxTextView duxTextView2) {
        if (i != 1) {
            if (i != 2) {
                if (duxImageView != null) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f0815fd);
                }
                if (duxImageView2 != null) {
                    duxImageView2.setImageResource(R.drawable.__res_0x7f0815ff);
                }
                if (duxTextView != null) {
                    duxTextView.setTextColor(LIZIZ);
                }
                if (duxTextView2 != null) {
                    duxTextView2.setTextColor(LIZIZ);
                    return;
                }
                return;
            }
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f0815fd);
            }
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f081600);
            }
            if (duxTextView != null) {
                duxTextView.setTextColor(LIZIZ);
            }
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setTextColor(LIZ);
            return;
        }
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f0815fe);
        }
        if (duxImageView2 != null) {
            duxImageView2.setImageResource(R.drawable.__res_0x7f0815ff);
        }
        if (duxTextView != null) {
            duxTextView.setTextColor(LIZ);
        }
        if (duxTextView2 == null) {
            return;
        }
        duxTextView2.setTextColor(LIZIZ);
    }
}
