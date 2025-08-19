package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0XNL;
import Y.AConsumerS91S0100000_3;
import Y.AOSubscribeS358S0200000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class BlurBackgroundImageView extends ImageView {
    public static final /* synthetic */ int c = 0;
    public int a;
    public Disposable b;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        ImageStopLossLanect.clearImage(this);
    }

    public final void setBlurRadius(int i) {
        this.a = i;
    }

    public final void setBlurBackground(final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.bytedance.android.live.profit.format.voicechat.view.BlurBackgroundImageView.setBlurBackground.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Disposable disposableSubscribe;
                Observable observableSubscribeOn;
                Observable observableObserveOn;
                Disposable disposable = this.b;
                if (disposable != null) {
                    disposable.dispose();
                }
                BlurBackgroundImageView blurBackgroundImageView = this;
                Bitmap bitmap2 = bitmap;
                blurBackgroundImageView.getClass();
                Observable observableCreate = Observable.create(new AOSubscribeS358S0200000_3(bitmap2, blurBackgroundImageView, 0));
                if (observableCreate != null && (observableSubscribeOn = observableCreate.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 98), 46), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(45), 46));
                } else {
                    disposableSubscribe = null;
                }
                blurBackgroundImageView.b = disposableSubscribe;
            }
        });
    }

    public final void setBlurBackgroundRes(int i) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), i);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        setBlurBackground(bitmapDecodeResource);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.BlurBackgroundImageView", "com_bytedance_android_live_profit_format_voicechat_view_BlurBackgroundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurBackgroundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 10;
    }
}
