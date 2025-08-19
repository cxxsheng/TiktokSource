package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.commerce.coupon.LiveAlignTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1EQS, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQS {
    public final ImageView LIZ;
    public final long LIZIZ;
    public final View LIZJ;
    public final TextView LIZLLL;
    public final TextView LJ;
    public final LiveAlignTextView LJFF;
    public final Typeface LJI;

    public static String LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(value) && value.length() > 2 && StringsKt__StringsKt.contains$default((CharSequence) value, '.', false, 2, (Object) null) && '0' == value.charAt(value.length() - 1)) {
            String strSubstring = value.substring(0, value.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return value;
    }

    public final void LIZIZ(C0OPI c0opi) {
        Long lValueOf = Long.valueOf(c0opi.LIZLLL);
        if (lValueOf != null) {
            if (lValueOf.longValue() == 1) {
                TextView textView = this.LJ;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a09f, c0opi.LIZJ));
                    return;
                }
                return;
            }
            if (lValueOf.longValue() == 2) {
                TextView textView2 = this.LJ;
                if (textView2 == null) {
                    return;
                }
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a09d, Long.valueOf(c0opi.LJ)));
                return;
            }
        }
        TextView textView3 = this.LJ;
        if (textView3 == null) {
            return;
        }
        textView3.setText(c0opi.LJIJI);
    }

    public C1EQS(long j, FrameLayout parent) {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(parent);
        long j2 = j % 10;
        if (j2 == 1) {
            this.LIZJ = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d43bf, parent);
            this.LIZIZ = 1L;
        } else if (j2 == 2) {
            this.LIZJ = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d43c1, parent);
            this.LIZIZ = 2L;
        } else if (j2 == 3) {
            this.LIZJ = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d43c3, parent);
            this.LIZIZ = 3L;
        }
        View view = this.LIZJ;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.image_view);
        } else {
            imageView = null;
        }
        this.LIZ = imageView;
        View view2 = this.LIZJ;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e_3_res_0x7f0a268c);
        } else {
            textView = null;
        }
        this.LIZLLL = textView;
        View view3 = this.LIZJ;
        if (view3 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.e_b_res_0x7f0a2698);
        } else {
            textView2 = null;
        }
        this.LJ = textView2;
        View view4 = this.LIZJ;
        this.LJFF = view4 != null ? (LiveAlignTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.e_q) : null;
        this.LJI = Typeface.DEFAULT_BOLD;
    }
}
