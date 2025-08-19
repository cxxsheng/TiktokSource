package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ECCouponView extends LinearLayout {
    public ImageView mCouponArrow;
    public ImageView mCouponDivider;
    public View mCouponStroke;
    public TextView mCouponTagTextView;
    public TextView mPrefixText;

    public boolean com_bytedance_android_ec_core_widget_ECCouponView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_ECCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void hideDivider() {
        ImageView imageView = this.mCouponDivider;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void setPaddingHorizontal(int i) {
        TextView textView = this.mPrefixText;
        if (textView != null) {
            textView.setPadding(i, textView.getPaddingTop(), i, textView.getPaddingBottom());
        }
        TextView textView2 = this.mCouponTagTextView;
        if (textView2 != null) {
            textView2.setPadding(i, textView2.getPaddingTop(), i, textView2.getPaddingBottom());
        }
    }

    public final void setPaddingVertical(int i) {
        TextView textView = this.mPrefixText;
        if (textView != null) {
            textView.setPadding(textView.getPaddingLeft(), i, textView.getPaddingRight(), i);
        }
        TextView textView2 = this.mCouponTagTextView;
        if (textView2 != null) {
            textView2.setPadding(textView2.getPaddingLeft(), i, textView2.getPaddingRight(), i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECCouponView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setPrefixBackgroundColor(int i) {
        float fDip2Px = UIUtils.dip2Px(getContext(), 2.0f);
        TextView textView = this.mPrefixText;
        if (textView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i);
            gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px});
            textView.setBackground(gradientDrawable);
        }
    }

    private final void init(Context context) {
        View view = ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0f31, this, true);
        this.mCouponTagTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drm);
        this.mPrefixText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drc);
        this.mCouponDivider = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dql);
        this.mCouponStroke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drj);
        this.mCouponArrow = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dpu);
    }

    public final void setCouponUIStyle(Integer num) {
        if (num != null) {
            if (num.intValue() != 0 && num.intValue() != 1) {
                if (num.intValue() == 2 || num.intValue() == 3) {
                    TextView textView = this.mPrefixText;
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060acb));
                    }
                    TextView textView2 = this.mPrefixText;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f08198a);
                    }
                    View view = this.mCouponStroke;
                    if (view != null) {
                        view.setBackgroundResource(R.drawable.__res_0x7f08198b);
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView3 = this.mPrefixText;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060a6d));
            }
            TextView textView4 = this.mPrefixText;
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.__res_0x7f081b8e);
            }
            View view2 = this.mCouponStroke;
            if (view2 == null) {
                return;
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f081b8b);
        }
    }

    public final void setTextSize(int i, float f) {
        TextView textView = this.mPrefixText;
        if (textView != null) {
            textView.setTextSize(i, f);
        }
        TextView textView2 = this.mCouponTagTextView;
        if (textView2 != null) {
            textView2.setTextSize(i, f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECCouponView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setCouponText(String couponTag, String str) {
        Intrinsics.checkNotNullParameter(couponTag, "couponTag");
        setCouponText(couponTag, str, false, false, 0);
    }

    public static boolean com_bytedance_android_ec_core_widget_ECCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECCouponView eCCouponView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCCouponView.com_bytedance_android_ec_core_widget_ECCouponView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCCouponView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECCouponView", "com_bytedance_android_ec_core_widget_ECCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCouponView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public final void setCouponText(String str, String str2, boolean z, boolean z2, Integer num) {
        ImageView imageView;
        TextView textView = this.mPrefixText;
        boolean z3 = false;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView2 = this.mCouponDivider;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView2 = this.mCouponTagTextView;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (z2 && (imageView = this.mCouponArrow) != null) {
            imageView.setVisibility(0);
        }
        Context context = getContext();
        if (context != null && z) {
            TextView textView3 = this.mCouponTagTextView;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.__res_0x7f081b90);
            }
            TextView textView4 = this.mCouponTagTextView;
            if (textView4 != null) {
                textView4.setPadding((int) UIUtils.dip2Px(context, 8.0f), 0, (int) UIUtils.dip2Px(context, 8.0f), 0);
            }
        }
        TextView textView5 = this.mCouponTagTextView;
        if (textView5 != null) {
            textView5.setText(str);
        }
        if (str2 == null || str2.length() == 0) {
            z3 = true;
        }
        if (!z3) {
            TextView textView6 = this.mPrefixText;
            if (textView6 != null) {
                textView6.setText(str2);
            }
            View view = this.mCouponStroke;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f081b8b);
            }
        } else {
            TextView textView7 = this.mPrefixText;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            ImageView imageView3 = this.mCouponDivider;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (z) {
                View view2 = this.mCouponStroke;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.__res_0x7f081b8d);
                }
            } else {
                View view3 = this.mCouponStroke;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.__res_0x7f081b8b);
                }
            }
        }
        setCouponUIStyle(num);
        requestLayout();
    }
}
