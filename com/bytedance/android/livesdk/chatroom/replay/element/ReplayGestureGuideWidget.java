package com.bytedance.android.livesdk.chatroom.replay.element;

import X.C06JY;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;

/* loaded from: classes34.dex */
public final class ReplayGestureGuideWidget extends LiveWidget implements View.OnTouchListener {
    public Disposable a;
    public HSImageView b;
    public View c;
    public View d;
    public LottieAnimationView e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4110;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.a;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.a = null;
        }
    }

    public static boolean Ig() {
        if (LivePluginProperties.REPLAY_SHOW_ENLARGE_GESTURE_GUIDE.LIZ().booleanValue()) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            if (((C06JY) ReplayRoomFragmentScopeUtil.LIZ(C06JY.class)).LJIILL(4)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean Jg() {
        if (LivePluginProperties.REPLAY_SHOW_FAST_FORWARD_GESTURE_GUIDE.LIZ().booleanValue()) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            if (((C06JY) ReplayRoomFragmentScopeUtil.LIZ(C06JY.class)).LJIILL(5)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r4 = this;
            super.onCreate()
            android.view.View r1 = r4.contentView
            r0 = 2131379821(0x7f0a466d, float:1.8379913E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
            r4.b = r0
            android.view.View r1 = r4.contentView
            r0 = 2131375590(0x7f0a35e6, float:1.8371332E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r4.c = r0
            android.view.View r1 = r4.contentView
            r0 = 2131376552(0x7f0a39a8, float:1.8373283E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r4.d = r0
            android.view.View r1 = r4.contentView
            r0 = 2131376553(0x7f0a39a9, float:1.8373285E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.airbnb.lottie.LottieAnimationView r1 = (com.airbnb.lottie.LottieAnimationView) r1
            r4.e = r1
            if (r1 == 0) goto L3a
            java.lang.String r0 = "vs_gesture/images"
            r1.setImageAssetsFolder(r0)
        L3a:
            com.airbnb.lottie.LottieAnimationView r1 = r4.e
            if (r1 == 0) goto L42
            r0 = -1
            r1.setRepeatCount(r0)
        L42:
            com.airbnb.lottie.LottieAnimationView r1 = r4.e
            if (r1 == 0) goto L4b
            java.lang.String r0 = "vs_gesture/longPress.json"
            r1.setAnimation(r0)
        L4b:
            android.view.View r0 = r4.contentView
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r4)
            X.06Yx r1 = X.C1704906fE.LJ()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
            X.06YM r0 = r1.provideVSPlayerViewControlService(r0)
            if (r0 == 0) goto L95
            X.06YB r0 = r0.provideContext()
            if (r0 == 0) goto L95
            X.04Zt r0 = r0.cl1()
            if (r0 == 0) goto L95
            io.reactivex.Observable r2 = r0.onValueChanged()
            if (r2 == 0) goto L95
            kotlin.jvm.internal.ALambdaS887S0100000_3 r1 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 268(0x10c, float:3.76E-43)
            r1.<init>(r4, r0)
            X.06ZF r0 = new X.06ZF
            r0.<init>(r1)
            io.reactivex.Observable r3 = r2.filter(r0)
            if (r3 == 0) goto L95
            kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 269(0x10d, float:3.77E-43)
            r2.<init>(r4, r0)
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 155(0x9b, float:2.17E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L92:
            r4.a = r0
            return
        L95:
            r0 = 0
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.element.ReplayGestureGuideWidget.onCreate():void");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.contentView.getVisibility() == 0) {
            this.contentView.setVisibility(8);
            return false;
        }
        return false;
    }
}
