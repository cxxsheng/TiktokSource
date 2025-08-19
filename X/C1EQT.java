package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponPriceView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1EQT, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQT {
    public final ImageView LIZ;
    public final Context LIZIZ;
    public final long LIZJ;
    public final View LIZLLL;
    public final TextView LJ;
    public final TextView LJFF;
    public final LiveCouponPriceView LJI;
    public final TextView LJII;

    public static String LIZ(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 2 && StringsKt__StringsKt.contains$default((CharSequence) str, '.', false, 2, (Object) null) && '0' == str.charAt(str.length() - 1)) {
            String strSubstring = str.substring(0, str.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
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
        textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a01c, c0opi.LIZIZ, c0opi.LIZJ));
    }

    public C1EQT(long j, FrameLayout parent) {
        LiveCouponPriceView liveCouponPriceView;
        LiveCouponPriceView liveCouponPriceView2;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZIZ = parent.getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(parent);
        long j2 = j % 10;
        if (j2 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d43c0, parent);
            this.LIZLLL = viewInflate;
            if (viewInflate != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e_z_res_0x7f0a2688);
            } else {
                textView2 = null;
            }
            this.LJII = textView2;
            this.LIZJ = 1L;
        } else if (j2 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d43c2, parent);
            this.LIZLLL = viewInflate2;
            if (viewInflate2 != null) {
                liveCouponPriceView2 = (LiveCouponPriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.e_y_res_0x7f0a2687);
            } else {
                liveCouponPriceView2 = null;
            }
            this.LJI = liveCouponPriceView2;
            this.LIZJ = 2L;
        } else if (j2 == 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d43c2, parent);
            this.LIZLLL = viewInflate3;
            if (viewInflate3 != null) {
                liveCouponPriceView = (LiveCouponPriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate3, R.id.e_y_res_0x7f0a2687);
            } else {
                liveCouponPriceView = null;
            }
            this.LJI = liveCouponPriceView;
            this.LIZJ = 3L;
        }
        View view = this.LIZLLL;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.image_view);
        } else {
            imageView = null;
        }
        this.LIZ = imageView;
        View view2 = this.LIZLLL;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e_b_res_0x7f0a2698);
        } else {
            textView = null;
        }
        this.LJ = textView;
        View view3 = this.LIZLLL;
        this.LJFF = view3 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3zb_res_0x7f0ac25b) : null;
    }
}
