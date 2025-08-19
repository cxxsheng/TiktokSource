package androidx.core.view;

import X.C1INP;
import X.C1INV;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import androidx.core.graphics.Insets;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes49.dex */
public final class WindowInsetsAnimationCompat {
    public final C1INV LIZ;

    public static final class BoundsCompat {
        public final Insets LIZ;
        public final Insets LIZIZ;

        public Insets getLowerBound() {
            return this.LIZ;
        }

        public Insets getUpperBound() {
            return this.LIZIZ;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bounds{lower=");
            sb.append(this.LIZ);
            sb.append(" upper=");
            sb.append(this.LIZIZ);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public BoundsCompat(WindowInsetsAnimation.Bounds bounds) {
            this.LIZ = Insets.LIZJ(bounds.getLowerBound());
            this.LIZIZ = Insets.LIZJ(bounds.getUpperBound());
        }

        public BoundsCompat(Insets insets, Insets insets2) {
            this.LIZ = insets;
            this.LIZIZ = insets2;
        }
    }

    public static abstract class Callback {
        public WindowInsets mDispachedInsets;
        public final int mDispatchMode;

        public void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public abstract WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list);

        public BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            return boundsCompat;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }

        public Callback(int i) {
            this.mDispatchMode = i;
        }
    }

    public WindowInsetsAnimationCompat(final WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.LIZ = new C1INV(windowInsetsAnimation) { // from class: X.1INT
                public final WindowInsetsAnimation LIZLLL;

                @Override // X.C1INV
                public final long LIZ() {
                    return this.LIZLLL.getDurationMillis();
                }

                @Override // X.C1INV
                public final float LIZIZ() {
                    return this.LIZLLL.getFraction();
                }

                @Override // X.C1INV
                public final float LIZJ() {
                    return this.LIZLLL.getInterpolatedFraction();
                }

                @Override // X.C1INV
                public final void LIZLLL(float f) {
                    this.LIZLLL.setFraction(f);
                }

                {
                    super(null, 0L);
                    this.LIZLLL = windowInsetsAnimation;
                }
            };
        }
    }

    public WindowInsetsAnimationCompat(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            final WindowInsetsAnimation windowInsetsAnimation = new WindowInsetsAnimation(i, interpolator, j);
            this.LIZ = new C1INV(windowInsetsAnimation) { // from class: X.1INT
                public final WindowInsetsAnimation LIZLLL;

                @Override // X.C1INV
                public final long LIZ() {
                    return this.LIZLLL.getDurationMillis();
                }

                @Override // X.C1INV
                public final float LIZIZ() {
                    return this.LIZLLL.getFraction();
                }

                @Override // X.C1INV
                public final float LIZJ() {
                    return this.LIZLLL.getInterpolatedFraction();
                }

                @Override // X.C1INV
                public final void LIZLLL(float f) {
                    this.LIZLLL.setFraction(f);
                }

                {
                    super(null, 0L);
                    this.LIZLLL = windowInsetsAnimation;
                }
            };
        } else {
            this.LIZ = new C1INP(i, interpolator, j);
        }
    }
}
