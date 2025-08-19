package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339880DDz extends JediSimpleViewHolder<C0DCT<C339810DDs>> implements InterfaceC340530DGm {
    public final ProductFeedAdapter a;
    public final LottieAnimationView b;
    public FrameLayout c;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<C339810DDs> item) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (C0DCA.LJIIIZ()) {
            View view = this.itemView;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                this.b.setAnimation("commodity_redblueballs_loading.json");
                this.b.loop(true);
                this.b.playAnimation();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = C357840Dtj.LIZ(20);
                layoutParams.gravity = 17;
                LottieAnimationView lottieAnimationView = this.b;
                if (lottieAnimationView != null) {
                    ViewParent parent = lottieAnimationView.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, lottieAnimationView);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(this.b, layoutParams);
                this.b.bringToFront();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339880DDz(Context context, ProductFeedAdapter adapter) {
        super(new FrameLayout(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = new LottieAnimationView(context);
    }

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
        View view = this.itemView;
        if ((view instanceof ViewGroup) && view != null) {
            view.setAlpha(f);
            view.setTranslationY(-MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
