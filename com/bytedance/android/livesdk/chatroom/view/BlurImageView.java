package com.bytedance.android.livesdk.chatroom.view;

import X.C0XNL;
import Y.AConsumerS91S0100000_3;
import Y.AOSubscribeS358S0200000_3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BlurImageView extends ConstraintLayout {
    public int a;
    public Disposable b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }

    public final void setBlurRadius(int i) {
        this.a = i;
    }

    public final void setBackground(Bitmap bitmap) {
        if (bitmap != null) {
            setBlurBackground(bitmap);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            setBlurBackground(bitmap);
        } else {
            super.setBackground(drawable);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.v.BlurImageView", "com_bytedance_android_livesdk_chatroom_view_BlurImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBlurBackground(Bitmap bitmap) {
        Disposable disposableSubscribe;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableCreate = Observable.create(new AOSubscribeS358S0200000_3(bitmap, this, 2));
        if (observableCreate != null && (observableSubscribeOn = observableCreate.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 543), 349), new AConsumerS91S0100000_3(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.view.BlurImageView.setBlurBackground.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    ALogger.i("BlurImageView", String.valueOf(th.getMessage()));
                    return Unit.INSTANCE;
                }
            }, 349));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurImageView(Context context, AttributeSet attributeSet, int i) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e4d}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        Drawable background = getBackground();
        if ((background instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) background) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            setBlurBackground(bitmap);
        }
    }
}
