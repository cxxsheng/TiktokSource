package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.ui.RoundCornerSmartImageView;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191010gzQ extends FrameLayout implements InterfaceC1191300gzt {
    public ViewGroup a;
    public RoundCornerSmartImageView b;
    public TextView c;
    public TextView d;
    public ViewGroup e;
    public LottieAnimationView f;
    public View g;
    public ViewGroup h;
    public View i;
    public View j;
    public ImageView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f3032m;
    public int n;
    public final String o;

    public View getView() {
        return this;
    }

    public View getArrowView() {
        return this.i;
    }

    public View getBackgroundView() {
        return this.g;
    }

    public String getDefaultTextAfterWaitTime() {
        return this.o;
    }

    public ViewGroup getFinishRootView() {
        return this.e;
    }

    public View getFinishTextView() {
        return this.d;
    }

    public View getLoadingAiImageView() {
        return this.j;
    }

    public View getLoadingImageView() {
        return this.k;
    }

    public View getLoadingView() {
        return this.h;
    }

    public View getQueryImageView() {
        return this.b;
    }

    public View getQueryTextView() {
        return this.c;
    }

    @Override // android.view.View
    public View getRootView() {
        return this.a;
    }

    public int getArrowVisibility() {
        View view = this.i;
        if (view != null) {
            return view.getVisibility();
        }
        return 8;
    }

    public String getFinishText() {
        CharSequence text;
        String string;
        TextView textView = this.d;
        if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    public String getQuery() {
        CharSequence text;
        String string;
        TextView textView = this.c;
        if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191010gzQ(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = true;
        this.o = "正在思考中";
    }

    public void setQuery(String str) {
        TextView textView = this.c;
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    public void setQueryImage(Bitmap bitmap) {
        RoundCornerSmartImageView roundCornerSmartImageView = this.b;
        if (roundCornerSmartImageView != null) {
            roundCornerSmartImageView.setImageBitmap(bitmap);
        }
        RoundCornerSmartImageView roundCornerSmartImageView2 = this.b;
        if (roundCornerSmartImageView2 != null) {
            roundCornerSmartImageView2.setVisibility(0);
        }
    }

    public final void LIZIZ(int i) {
        ViewGroup viewGroup;
        View view = this.i;
        if (view != null) {
            view.setVisibility(i);
        }
        View view2 = this.g;
        if (view2 != null && (viewGroup = this.h) != null) {
            int width = view2.getWidth();
            viewGroup.measure(0, 0);
            LIZJ(width, viewGroup.getMeasuredWidth(), view2);
        }
    }

    public void setQueryImage(String str) {
        RoundCornerSmartImageView roundCornerSmartImageView = this.b;
        if (roundCornerSmartImageView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.intoImageView(roundCornerSmartImageView);
            lightenImageRequestBuilderLoad.display();
            roundCornerSmartImageView.setVisibility(0);
        }
    }

    public void setQueryTextViewLineHeight(int i) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.n = (int) UIUtils.dip2Px(context, i);
    }

    public final void LIZ(String finishText) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(finishText, "finishText");
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(finishText);
        }
        ThreadUtils.LIZ(null);
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        View view = this.g;
        if (view != null && (viewGroup = this.h) != null) {
            int left = view.getLeft();
            viewGroup.measure(0, 0);
            view.setRight(left + viewGroup.getMeasuredWidth());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.newhubble.mod.loa5.HubbleLoadingView", "com_ss_android_ugc_aweme_newhubble_module_loading_HubbleLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setQueryImage(UrlModel urlModel) {
        RoundCornerSmartImageView roundCornerSmartImageView;
        if (urlModel != null && (roundCornerSmartImageView = this.b) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.intoImageView(roundCornerSmartImageView);
            lightenImageRequestBuilderLoad.display();
            roundCornerSmartImageView.setVisibility(0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        super.onMeasure(i, i2);
        if (this.l) {
            this.l = false;
            View view = this.g;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ViewGroup viewGroup = this.h;
            if (viewGroup != null) {
                int measuredWidth = viewGroup.getMeasuredWidth();
                if (layoutParams != null) {
                    layoutParams.width = measuredWidth;
                }
            }
            View view2 = this.g;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        if (this.n != 0 && (textView = this.c) != null) {
            int lineCount = textView.getLineCount() * this.n;
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = lineCount;
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            }
        }
    }

    public final void LIZJ(int i, int i2, View view) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.f3032m;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.f3032m) != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 385));
        this.f3032m = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }
}
