package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08O3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08O3 extends LinearLayout {
    public TextView a;
    public TextView b;
    public ImageView c;
    public View d;
    public View e;
    public View f;
    public ImageView g;

    public final void setTextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
    }

    public final void setPaddingVertical(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setPadding(textView.getPaddingLeft(), i, textView.getPaddingRight(), i);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setPadding(textView2.getPaddingLeft(), i, textView2.getPaddingRight(), i);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowCouponView", "com_bytedance_android_ec_window_base_view_ECWindowCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPrefixBackgroundColor(int i) {
        float fDip2Px = UIUtils.dip2Px(getContext(), 2.0f);
        TextView textView = this.b;
        if (textView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i);
            gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px});
            textView.setBackground(gradientDrawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08O3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ef0, this, true);
        this.f = view;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drm);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drc);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dql);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drj);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dpu);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_4);
    }

    private final void setCouponUIStyle(Integer num) {
        if (num != null) {
            if (num.intValue() != 0 && num.intValue() != 1) {
                if (num.intValue() == 2 || num.intValue() == 3) {
                    TextView textView = this.b;
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060acb));
                    }
                    TextView textView2 = this.b;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f08198a);
                    }
                    View view = this.d;
                    if (view != null) {
                        view.setBackgroundResource(R.drawable.__res_0x7f08198b);
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060156));
            }
            TextView textView4 = this.b;
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.__res_0x7f081b8e);
            }
            View view2 = this.d;
            if (view2 == null) {
                return;
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f081b8b);
        }
    }

    public static void LIZ(C08O3 c08o3, String str, String str2, boolean z, boolean z2, int i) {
        Integer num;
        boolean z3;
        ImageView imageView;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            num = 0;
        } else {
            num = null;
        }
        View view = c08o3.e;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = c08o3.b;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView2 = c08o3.c;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView2 = c08o3.a;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (z && (imageView = c08o3.g) != null) {
            imageView.setVisibility(0);
        }
        c08o3.getContext();
        TextView textView3 = c08o3.a;
        if (textView3 != null) {
            textView3.setText(str);
        }
        if (str2 != null && str2.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            TextView textView4 = c08o3.b;
            if (textView4 != null) {
                textView4.setText(str2);
            }
            View view2 = c08o3.d;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f081b8b);
            }
        } else {
            TextView textView5 = c08o3.b;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            ImageView imageView3 = c08o3.c;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            View view3 = c08o3.d;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.__res_0x7f081b8b);
            }
        }
        c08o3.setCouponUIStyle(num);
        if (z2) {
            View view4 = c08o3.d;
            if (view4 != null) {
                view4.setBackgroundResource(R.drawable.__res_0x7f081b8c);
            }
            ImageView imageView4 = c08o3.c;
            if (imageView4 != null && imageView4.getVisibility() == 0) {
                ImageView imageView5 = c08o3.c;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                View view5 = c08o3.e;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
            }
            TextView textView6 = c08o3.b;
            if (textView6 != null) {
                Context context = c08o3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f060b46));
            }
            TextView textView7 = c08o3.a;
            if (textView7 != null) {
                Context context2 = c08o3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), R.color.__res_0x7f060b46));
            }
        }
        c08o3.requestLayout();
        View view6 = c08o3.f;
        if (view6 != null) {
            view6.requestLayout();
        }
        View view7 = c08o3.d;
        if (view7 != null) {
            view7.requestLayout();
        }
    }
}
