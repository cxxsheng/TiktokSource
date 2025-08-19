package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.CartCountChangeEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.03zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC1066603zZ extends FrameLayout {
    public ImageView a;
    public TextView b;

    private final int getProperImage() {
        return R.drawable.__res_0x7f081a8f;
    }

    public int getProductCountLimit() {
        return 99;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public FrameLayout.LayoutParams LIZIZ() {
        return new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(32), C357840Dtj.LIZIZ(32), 3);
    }

    public TextView getAndAddDotTextView() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d34f2, this, false);
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final String LIZ(int i) {
        if (i > getProductCountLimit()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getProductCountLimit());
            sb.append('+');
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    @Subscribe
    public final void onAddToShopCartSuccess(AddShopCartSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getCount() > 0) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setText(LIZ(event.getCount()));
                return;
            }
            return;
        }
        TextView textView3 = this.b;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    @Subscribe
    public final void onCartCountChanged(CartCountChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int count = event.getCount();
        if (count > 0) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setText(LIZ(count));
                return;
            }
            return;
        }
        TextView textView3 = this.b;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.w.ECWindowAddShopCartView", "com_bytedance_android_window_shop_innerflow_widget_ECWindowAddShopCartView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i) {
        setVisibility(0);
        if (getChildCount() == 2) {
            View childAt = getChildAt(0);
            View childAt2 = getChildAt(1);
            if (childAt != null && Intrinsics.areEqual(childAt, this.a) && childAt2 != null && Intrinsics.areEqual(childAt2, this.b)) {
                TextView textView = this.b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.a;
                if (imageView != null) {
                    imageView.setBackgroundResource(getProperImage());
                    return;
                }
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setBackgroundResource(getProperImage());
        addView(imageView2, LIZIZ());
        this.a = imageView2;
        TextView andAddDotTextView = getAndAddDotTextView();
        if (i > 0) {
            andAddDotTextView.setVisibility(0);
            andAddDotTextView.setText(LIZ(i));
        } else {
            andAddDotTextView.setVisibility(8);
        }
        this.b = andAddDotTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1066603zZ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1066603zZ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
