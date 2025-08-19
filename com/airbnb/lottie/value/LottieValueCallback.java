package com.airbnb.lottie.value;

import X.AbstractC2367111Hec;

/* loaded from: classes43.dex */
public class LottieValueCallback<T> {
    public AbstractC2367111Hec<?, ?> animation;
    public final LottieFrameInfo<T> frameInfo;
    public T value;

    public LottieValueCallback() {
        this.frameInfo = new LottieFrameInfo<>();
        this.value = null;
    }

    public T getValue(LottieFrameInfo<T> lottieFrameInfo) {
        return this.value;
    }

    public final void setAnimation(AbstractC2367111Hec<?, ?> abstractC2367111Hec) {
        this.animation = abstractC2367111Hec;
    }

    public LottieValueCallback(T t2) {
        this.frameInfo = new LottieFrameInfo<>();
        this.value = t2;
    }

    public final void setValue(T t2) {
        this.value = t2;
        AbstractC2367111Hec<?, ?> abstractC2367111Hec = this.animation;
        if (abstractC2367111Hec != null) {
            abstractC2367111Hec.LJIIIIZZ();
        }
    }

    public final T getValueInternal(float f, float f2, T t2, T t3, float f3, float f4, float f5) {
        LottieFrameInfo<T> lottieFrameInfo = this.frameInfo;
        lottieFrameInfo.set(f, f2, t2, t3, f3, f4, f5);
        return getValue(lottieFrameInfo);
    }
}
