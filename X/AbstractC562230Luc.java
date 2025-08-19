package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.livesdk.livecommerce.view.ECPriceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Luc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC562230Luc extends FrameLayout {
    public Map<Integer, View> a;

    public View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.cou.ECNewBaseCouponLayout", "com_bytedance_android_livesdk_livecommerce_view_coupon_ECNewBaseCouponLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZIZ(C562240Lud ecuiCoupon) {
        String string;
        Intrinsics.checkNotNullParameter(ecuiCoupon, "ecuiCoupon");
        boolean z = true;
        ((TextView) LIZ(R.id.g1s)).setText(getContext().getResources().getString(R.string.__res_0x7f112790, Integer.valueOf(ecuiCoupon.LJIIIZ)));
        ((TextView) LIZ(R.id.g1q)).setText(ecuiCoupon.LJIIIIZZ);
        TextView textView = (TextView) LIZ(R.id.g1u);
        if (ecuiCoupon.LJI == 1) {
            string = ecuiCoupon.LJFF;
        } else {
            string = getContext().getResources().getString(R.string.__res_0x7f112991, Integer.valueOf(ecuiCoupon.LJII));
        }
        textView.setText(string);
        float f = 11.0f;
        if (ecuiCoupon.LIZ == 1) {
            LIZ(R.id.g1o).setVisibility(8);
            LIZ(R.id.g1r).setVisibility(8);
            LIZ(R.id.g1n).setVisibility(0);
            String strLJIIIIZZ = C0OP7.LJIIIIZZ(MathKt__MathJVMKt.roundToLong(ecuiCoupon.LIZIZ * 100));
            TextView textView2 = (TextView) LIZ(R.id.g1m);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIIIZZ);
            sb.append(getContext().getString(R.string.__res_0x7f1129a4));
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C1800306uc.LIZ(30.0f)), 0, strLJIIIIZZ.length(), 17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, strLJIIIIZZ.length(), 17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C1800306uc.LIZ(11.0f)), strLJIIIIZZ.length(), strLJIIIIZZ.length() + 1, 17);
            textView2.setText(spannableString);
        } else {
            LIZ(R.id.g1r).setVisibility(0);
            LIZ(R.id.g1o).setVisibility(0);
            LIZ(R.id.g1n).setVisibility(8);
            String strValueOf = String.valueOf(ecuiCoupon.LIZJ);
            ECPriceView eCPriceView = (ECPriceView) LIZ(R.id.g1t);
            int length = strValueOf.length();
            float f2 = 18.0f;
            if (length != 1 && length != 2) {
                if (length != 3) {
                    if (length != 4) {
                        if (length == 5) {
                            f = 16.0f;
                        }
                    } else {
                        f = 18.0f;
                    }
                } else {
                    f = 24.0f;
                }
            } else {
                f = 30.0f;
            }
            eCPriceView.setPriceTextSize(C1800306uc.LIZ(f));
            ECPriceView eCPriceView2 = (ECPriceView) LIZ(R.id.g1t);
            int length2 = strValueOf.length();
            if (length2 != 1 && length2 != 2) {
                f2 = length2 != 3 ? (length2 == 4 || length2 == 5) ? 12.0f : 10.0f : 14.0f;
            }
            eCPriceView2.setYangTextSize(C1800306uc.LIZ(f2));
            ((ECPriceView) LIZ(R.id.g1t)).setPriceText(strValueOf);
            if (ecuiCoupon.LIZ == 2) {
                ((TextView) LIZ(R.id.g1o)).setText(getContext().getResources().getString(R.string.__res_0x7f112796));
            } else {
                ((TextView) LIZ(R.id.g1o)).setText(getContext().getResources().getString(R.string.__res_0x7f112795, Integer.valueOf(ecuiCoupon.LIZLLL)));
            }
        }
        String str = ecuiCoupon.LJIILL;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            ViewGroup.LayoutParams layoutParams = LIZ(R.id.gx__res_0x7f0a30ce).getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = C1800306uc.LIZ(26.0f);
                layoutParams.height = C1800306uc.LIZ(28.0f);
            }
            ((ImageView) LIZ(R.id.gx__res_0x7f0a30ce)).setVisibility(0);
            ((SimpleDraweeView) LIZ(R.id.gx__res_0x7f0a30ce)).setImageResource(R.drawable.__res_0x7f081a43);
            return;
        }
        ((ImageView) LIZ(R.id.gx__res_0x7f0a30ce)).setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = LIZ(R.id.gx__res_0x7f0a30ce).getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = C1800306uc.LIZ(ecuiCoupon.LJIILLIIL);
            layoutParams2.height = C1800306uc.LIZ(ecuiCoupon.LJIIZILJ);
        }
        ECLiveImageUtils.loadImage((SimpleDraweeView) LIZ(R.id.gx__res_0x7f0a30ce), ecuiCoupon.LJIILL, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC562230Luc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC562230Luc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d0e18, this);
        ((ImageView) LIZ(R.id.gya)).setVisibility(0);
        ViewGroup.LayoutParams layoutParams = LIZ(R.id._264_res_0x7f0abd41).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = C1800306uc.LIZ(5.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id._264_res_0x7f0abd41), marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = LIZ(R.id._2kl_res_0x7f0ab9b7).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = C1800306uc.LIZ(5.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id._2kl_res_0x7f0ab9b7), marginLayoutParams2);
    }
}
