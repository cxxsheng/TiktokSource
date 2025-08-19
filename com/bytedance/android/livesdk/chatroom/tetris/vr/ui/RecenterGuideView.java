package com.bytedance.android.livesdk.chatroom.tetris.vr.ui;

import X.C0XNL;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecenterGuideView extends FrameLayout {
    public final LottieAnimationView a;
    public final String b;
    public Disposable c;

    public RecenterGuideView() {
        this(null, null, 7);
    }

    public RecenterGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    public final void LIZIZ() {
        Disposable disposable = this.c;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
            lottieAnimationView.cancelAnimation();
        }
        UtilityKotlinExtentionsKt.LJIJI(this);
    }

    public final void LIZ() {
        UtilityKotlinExtentionsKt.LJIL(this);
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null && (!lottieAnimationView.isAnimating())) {
            OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/guideview/");
            sb.append(this.b);
            offlineImageUtils.loadLottieZipAndPlay(lottieAnimationView, StringBuilderCache.release(sb));
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 442), 236));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.ui.RecenterGuideView", "com_bytedance_android_livesdk_chatroom_tetris_vr_ui_RecenterGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RecenterGuideView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        context = (i & 1) != 0 ? null : context;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNull(context);
        super(context, attributeSet, 0);
        this.b = "ttlive_vr_recenter_guide.zip";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4348, this, true);
        this.a = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_n_res_0x7f0a5f3a);
    }
}
