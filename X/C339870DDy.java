package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339870DDy extends JediSimpleViewHolder<Object> implements InterfaceC340530DGm {
    public final FrameLayout a;
    public final LottieAnimationView b;
    public final View c;
    public final TextView d;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339870DDy(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.py2);
        this.b = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.loading_view);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hte);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object item) {
        C339860DDx c339860DDx;
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof C0DCT) {
            T t2 = ((C0DCT) item).LIZIZ;
            if (t2 instanceof C339860DDx) {
                c339860DDx = (C339860DDx) t2;
            } else {
                return;
            }
        } else if (item instanceof C339860DDx) {
            c339860DDx = (C339860DDx) item;
        } else {
            return;
        }
        if (c339860DDx != null) {
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null && iECHostService.getRecommendStatus()) {
                TextView textView = this.d;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(PluginResourcesKt.pluginContext(context, true).getString(R.string.__res_0x7f1127d1));
            }
            if (c339860DDx.LIZ) {
                ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.height = ScreenUtils.getScreenHeight(this.itemView.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                }
                ViewGroup.LayoutParams layoutParams3 = this.b.getLayoutParams();
                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.topMargin = (ScreenUtils.getScreenHeight(this.itemView.getContext()) / 2) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
                }
                this.a.setVisibility(0);
                this.b.setAnimation("commodity_redblueballs_loading.json");
                this.b.loop(true);
                this.b.playAnimation();
                this.b.bringToFront();
                return;
            }
            this.b.cancelAnimation();
            this.a.setVisibility(8);
        }
    }

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
        View view = this.itemView;
        if ((view instanceof ViewGroup) && view != null) {
            float f2 = 0.0f;
            if (f > 0.0f) {
                f2 = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            view.setTranslationY(f2);
        }
    }
}
