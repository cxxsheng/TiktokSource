package androidx.dynamicanimation.animation;

import X.C1CE4;
import X.C1CE5;
import X.C1CE6;

/* loaded from: classes43.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {
    public final C1CE5 mFlingForce;

    public float getFriction() {
        return this.mFlingForce.LIZ / (-4.2f);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMaxValue(float f) {
        super.setMaxValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMinValue(float f) {
        super.setMinValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setStartVelocity(float f) {
        super.setStartVelocity(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public /* bridge */ /* synthetic */ DynamicAnimation setMaxValue(float f) {
        setMaxValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public /* bridge */ /* synthetic */ DynamicAnimation setMinValue(float f) {
        setMinValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public /* bridge */ /* synthetic */ DynamicAnimation setStartVelocity(float f) {
        setStartVelocity(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public void setValueThreshold(float f) {
        this.mFlingForce.LIZIZ = f * 62.5f;
    }

    public FlingAnimation(C1CE6 c1ce6) {
        super(c1ce6);
        C1CE5 c1ce5 = new C1CE5();
        this.mFlingForce = c1ce5;
        c1ce5.LIZIZ = getValueThreshold() * 62.5f;
    }

    public FlingAnimation setFriction(float f) {
        if (f > 0.0f) {
            this.mFlingForce.LIZ = f * (-4.2f);
            return this;
        }
        throw new IllegalArgumentException("Friction must be positive");
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public boolean updateValueAndVelocity(long j) {
        C1CE5 c1ce5 = this.mFlingForce;
        float f = this.mValue;
        float f2 = this.mVelocity;
        float f3 = j;
        c1ce5.LIZJ.LIZIZ = (float) (f2 * Math.exp((f3 / 1000.0f) * c1ce5.LIZ));
        c1ce5.LIZJ.LIZ = (float) ((f - r5) + ((f2 / c1ce5.LIZ) * Math.exp((r0 * f3) / 1000.0f)));
        if (Math.abs(c1ce5.LIZJ.LIZIZ) < c1ce5.LIZIZ) {
            c1ce5.LIZJ.LIZIZ = 0.0f;
        }
        C1CE4 c1ce4 = c1ce5.LIZJ;
        float f4 = c1ce4.LIZ;
        this.mValue = f4;
        float f5 = c1ce4.LIZIZ;
        this.mVelocity = f5;
        float f6 = this.mMinValue;
        if (f4 < f6) {
            this.mValue = f6;
            return true;
        }
        float f7 = this.mMaxValue;
        if (f4 > f7) {
            this.mValue = f7;
            return true;
        }
        if (isAtEquilibrium(f4, f5)) {
            return true;
        }
        return false;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public float getAcceleration(float f, float f2) {
        return f2 * this.mFlingForce.LIZ;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public boolean isAtEquilibrium(float f, float f2) {
        if (f >= this.mMaxValue || f <= this.mMinValue) {
            return true;
        }
        C1CE5 c1ce5 = this.mFlingForce;
        c1ce5.getClass();
        if (Math.abs(f2) < c1ce5.LIZIZ) {
            return true;
        }
        return false;
    }

    public <K> FlingAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        super(k, floatPropertyCompat);
        C1CE5 c1ce5 = new C1CE5();
        this.mFlingForce = c1ce5;
        c1ce5.LIZIZ = getValueThreshold() * 62.5f;
    }
}
