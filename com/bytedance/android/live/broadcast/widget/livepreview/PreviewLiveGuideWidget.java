package com.bytedance.android.live.broadcast.widget.livepreview;

import X.C1437970nPk;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.uikit.rtl.AutoRTLTextView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;

/* loaded from: classes25.dex */
public final class PreviewLiveGuideWidget extends AbsPreviewWidget {
    public final String p = "swipe_left/images";
    public final String q = "swipe_left/swipeLeft.json";
    public final String r = "swipe_right/images";
    public final String s = "swipe_right/swipeRight.json";

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLiveGuideWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4096;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LottieAnimationView lottieAnimationView;
        Disposable disposableSubscribe;
        super.onCreate();
        View view = this.contentView;
        AutoRTLTextView autoRTLTextView = null;
        if (view != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kd__res_0x7f0a46c0);
        } else {
            lottieAnimationView = null;
        }
        View view2 = this.contentView;
        if (view2 != null) {
            autoRTLTextView = (AutoRTLTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_desc);
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1437970nPk.class);
        if (observableLIZIZ != null && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, lottieAnimationView, autoRTLTextView, 14), 220))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(this, lottieAnimationView, 66));
        }
    }
}
