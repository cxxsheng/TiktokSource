package X;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import com.bytedance.dux.skeleton.SkeletonDrawable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1CMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233401CMt {
    public final C2233411CMu LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public final ValueAnimator LIZLLL;
    public final Map<WeakReference<View>, Drawable> LJ;
    public final Map<InterfaceC2233381CMr, C2233371CMq> LJFF;

    public final void LIZJ() {
        if (this.LIZLLL.getValues() == null) {
            this.LIZIZ = true;
        } else {
            this.LIZLLL.start();
        }
    }

    public C2233401CMt(C2233411CMu properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.LIZ = properties;
        this.LIZJ = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[0]);
        valueAnimatorOfFloat.setDuration(properties.LIZIZ);
        valueAnimatorOfFloat.setInterpolator(properties.LIZJ);
        valueAnimatorOfFloat.setRepeatCount(properties.LIZLLL);
        valueAnimatorOfFloat.setRepeatMode(properties.LJ);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1CMs
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                C2233401CMt c2233401CMt = this.a;
                c2233401CMt.getClass();
                Object animatedValue = p0.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                for (Map.Entry entry : ((LinkedHashMap) c2233401CMt.LJFF).entrySet()) {
                    C2233371CMq c2233371CMq = (C2233371CMq) entry.getValue();
                    c2233371CMq.LIZJ.setTranslate(((c2233401CMt.LIZJ - c2233371CMq.LIZ) * c2233401CMt.LIZ.LJI[1]) + fFloatValue, 0.0f);
                    c2233371CMq.LIZIZ.setLocalMatrix(c2233371CMq.LIZJ);
                    ((InterfaceC2233381CMr) entry.getKey()).LIZ(c2233371CMq);
                }
            }
        });
        this.LIZLLL = valueAnimatorOfFloat;
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
    }

    public final void LIZ(final List<? extends View> objects, final Function2<? super C2233371CMq, ? super View, Unit> function2) {
        Intrinsics.checkNotNullParameter(objects, "objects");
        if (objects.isEmpty()) {
            return;
        }
        C2233411CMu c2233411CMu = this.LIZ;
        int[] iArr = c2233411CMu.LJFF;
        if (iArr.length > 1 && iArr.length == c2233411CMu.LJI.length) {
            if (objects.get(0).getMeasuredWidth() == 0) {
                objects.get(0).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1CMv
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view.removeOnLayoutChangeListener(this);
                        this.a.LIZIZ(objects, function2);
                    }
                });
            } else {
                LIZIZ(objects, function2);
            }
        }
    }

    public final void LIZIZ(List<? extends View> list, Function2<? super C2233371CMq, ? super View, Unit> function2) {
        for (View view : list) {
            Drawable background = view.getBackground();
            SkeletonDrawable skeletonDrawable = new SkeletonDrawable();
            int measuredWidth = view.getMeasuredWidth();
            C2233411CMu c2233411CMu = this.LIZ;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, c2233411CMu.LJFF, c2233411CMu.LJI, Shader.TileMode.CLAMP);
            view.getX();
            view.getPaddingStart();
            view.getPaddingEnd();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
            }
            Map<InterfaceC2233381CMr, C2233371CMq> map = this.LJFF;
            C2233371CMq c2233371CMq = new C2233371CMq(measuredWidth, linearGradient, this.LIZ.LIZ);
            if (function2 != null) {
                function2.invoke(c2233371CMq, view);
            }
            map.put(skeletonDrawable, c2233371CMq);
            view.setBackground(skeletonDrawable);
            this.LIZJ = RangesKt___RangesKt.coerceAtLeast((view.getMeasuredWidth() - view.getPaddingStart()) - view.getPaddingEnd(), this.LIZJ);
            if (background != null) {
                this.LJ.put(new WeakReference<>(view), background);
            }
        }
        this.LIZLLL.setFloatValues((-this.LIZJ) * ArraysKt___ArraysKt.last(this.LIZ.LJI), this.LIZJ);
        if (this.LIZIZ) {
            LIZJ();
        }
    }
}
