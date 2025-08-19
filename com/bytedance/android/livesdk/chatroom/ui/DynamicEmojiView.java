package com.bytedance.android.livesdk.chatroom.ui;

import X.AbstractC667710Q0w;
import X.C0Q18;
import X.C0Q19;
import X.C0XNL;
import X.C667700Q0v;
import X.C667720Q0x;
import X.C667740Q0z;
import X.InterfaceC663270PtC;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DynamicEmojiView extends FrameLayout {
    public Map<Integer, View> a;
    public final C667700Q0v b;
    public final CompositeDisposable c;
    public Disposable d;
    public Disposable e;
    public InterfaceC663270PtC f;
    public Animatable g;
    public Function0<Unit> h;
    public final HSImageView i;

    private final int getResourceLayout() {
        return R.layout.__res_0x7f0d4229;
    }

    @Deprecated(message = "监听动画进度方式替换，为了扩展监听多个动画节点", replaceWith = @ReplaceWith(expression = "DynamicEmoji.setEmojiAnimCallback()", imports = {}))
    public final void setOnEmojiAnimationListener(C0Q19 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final HSImageView getRandomEmojiView() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZJ();
        this.c.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.add(RxUtilKt.LIZLLL(this.b.LIZIZ).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 384), 166)));
    }

    public final void LIZJ() {
        this.b.LIZIZ(new AbstractC667710Q0w() { // from class: X.0Q17
        });
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        if (LIZ(R.id.hli).getVisibility() == 0) {
            ((ImageView) LIZ(R.id.hli)).setVisibility(8);
        }
        if (LIZ(R.id.hmd).getVisibility() == 0) {
            ((ImageView) LIZ(R.id.hmd)).setVisibility(8);
        }
    }

    public final void setEmojiAnimCallback(InterfaceC663270PtC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.DynamicEmojiView", "com_bytedance_android_livesdk_chatroom_ui_DynamicEmojiView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicEmojiView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new C667700Q0v();
        this.c = new CompositeDisposable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getResourceLayout(), this, true);
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vcq);
        this.i = hSImageView;
        if (hSImageView != null) {
            hSImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
    }

    public final void LIZIZ(DynamicEmojiCoreInfo emojiMessage, Function0<Unit> taskEnd) {
        DynamicEmojiCoreInfo dynamicEmojiCoreInfoLIZ;
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        Intrinsics.checkNotNullParameter(taskEnd, "taskEnd");
        C667700Q0v c667700Q0v = this.b;
        if (!(c667700Q0v.LIZ instanceof C0Q18) && (dynamicEmojiCoreInfoLIZ = c667700Q0v.LIZ()) != null) {
            this.b.LIZIZ(new C667720Q0x(dynamicEmojiCoreInfoLIZ));
        }
        this.b.LIZIZ(new C667740Q0z(emojiMessage));
        this.h = taskEnd;
    }
}
