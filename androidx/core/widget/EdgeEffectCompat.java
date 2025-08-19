package androidx.core.widget;

import X.C0F02;
import X.C2286321EUh;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* loaded from: classes46.dex */
public final class EdgeEffectCompat {
    public final EdgeEffect mEdgeEffect;

    public void finish() {
        this.mEdgeEffect.finish();
    }

    public boolean isFinished() {
        return this.mEdgeEffect.isFinished();
    }

    public boolean onRelease() {
        this.mEdgeEffect.onRelease();
        return this.mEdgeEffect.isFinished();
    }

    public boolean draw(Canvas canvas) {
        return this.mEdgeEffect.draw(canvas);
    }

    public boolean onAbsorb(int i) {
        this.mEdgeEffect.onAbsorb(i);
        return true;
    }

    public boolean onPull(float f) {
        this.mEdgeEffect.onPull(f);
        return true;
    }

    public EdgeEffectCompat(Context context) {
        this.mEdgeEffect = new EdgeEffect(context);
    }

    public static float getDistance(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0F02.LIZIZ(edgeEffect);
        }
        return 0.0f;
    }

    public void setSize(int i, int i2) {
        this.mEdgeEffect.setSize(i, i2);
    }

    public boolean onPull(float f, float f2) {
        onPull(this.mEdgeEffect, f, f2);
        return true;
    }

    public static EdgeEffect create(Context context, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0F02.LIZ(context, attributeSet);
        }
        return new EdgeEffect(context);
    }

    public static void onPull(EdgeEffect edgeEffect, float f, float f2) {
        C2286321EUh.LIZ(edgeEffect, f, f2);
    }

    public static float onPullDistance(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0F02.LIZJ(edgeEffect, f, f2);
        }
        onPull(edgeEffect, f, f2);
        return f;
    }
}
