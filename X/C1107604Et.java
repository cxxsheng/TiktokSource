package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1107604Et extends LinearLayout {
    public final C1108004Ex a;
    public final ProductTextView b;
    public final ProductTextView c;
    public final ProductTextView d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.com.ProductPriceView", "com_bytedance_android_shopping_deepfeed_weights_common_ProductPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1107604Et(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1108004Ex.LIZJ;
        ProductTextView productTextView = new ProductTextView(context, null, 6, 0);
        productTextView.setText("¥");
        productTextView.setMaxLines(1);
        productTextView.setTextSize(1, 14.0f);
        productTextView.setWeight(Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        productTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF3344"));
        productTextView.setIncludeFontPadding(false);
        ProductTextView productTextView2 = new ProductTextView(context, null, 6, 0);
        productTextView2.setMaxLines(1);
        productTextView2.setTextSize(1, 24.0f);
        productTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF3344"));
        productTextView2.setIncludeFontPadding(false);
        this.b = productTextView2;
        ProductTextView productTextView3 = new ProductTextView(context, null, 6, 0);
        productTextView3.setMaxLines(1);
        productTextView3.setTextSize(1, 16.0f);
        productTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF3344"));
        productTextView3.setIncludeFontPadding(false);
        this.c = productTextView3;
        ProductTextView productTextView4 = new ProductTextView(context, null, 6, 0);
        productTextView4.setMaxLines(1);
        productTextView4.setTextSize(1, 12.0f);
        productTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFF3344"));
        productTextView4.setIncludeFontPadding(false);
        this.d = productTextView4;
        addView(productTextView, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(C357840Dtj.LIZIZ(1));
        addView(productTextView2, layoutParams);
        addView(productTextView3, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = C357840Dtj.LIZIZ(2);
        addView(productTextView4, layoutParams2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair<Integer, Integer> pairLIZJ;
        C1108004Ex c1108004Ex = this.a;
        if (c1108004Ex != null && (pairLIZJ = c1108004Ex.LIZJ(i, i2)) != null) {
            super.onMeasure(pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue());
        } else {
            super.onMeasure(i, i2);
        }
    }
}
