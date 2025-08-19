package X;

import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H18, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H18 implements ScaleGestureDetector.OnScaleGestureListener {
    public final View a;
    public final ViewGroup b;
    public float c;
    public float d;
    public boolean e;
    public final float f;
    public final float g;
    public boolean h;
    public boolean i;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.d = this.c;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector detector) {
        boolean z;
        Intrinsics.checkNotNullParameter(detector, "detector");
        boolean z2 = true;
        boolean z3 = false;
        if ((this.h && detector.getScaleFactor() > 1.0f) || (this.i && detector.getScaleFactor() < 1.0f)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScale called, return; max is ");
            if (this.h && detector.getScaleFactor() > 1.0f) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", min is ");
            if (this.i && detector.getScaleFactor() < 1.0f) {
                z3 = true;
            }
            sb.append(z3);
            StringBuilderCache.release(sb);
            return true;
        }
        float scaleFactor = this.d * detector.getScaleFactor();
        this.c = scaleFactor;
        float f = this.f * 1.0f;
        if (scaleFactor > f) {
            this.c = f;
            this.h = true;
            this.i = false;
        } else {
            float f2 = this.g * 1.0f;
            if (scaleFactor < f2) {
                this.c = f2;
                this.h = false;
                this.i = true;
            } else {
                this.h = false;
                this.i = false;
                z2 = false;
            }
        }
        Float fValueOf = Float.valueOf(this.c);
        Float fValueOf2 = Float.valueOf(this.c);
        if (fValueOf != null) {
            this.a.setScaleX(fValueOf.floatValue());
        }
        if (fValueOf2 != null) {
            this.a.setScaleY(fValueOf2.floatValue());
        }
        return z2;
    }

    public C1H18(View targetView, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = targetView;
        this.b = viewGroup;
        this.c = 1.0f;
        this.d = 1.0f;
        this.f = 5.0f;
        this.g = 1.0f;
        this.i = true;
    }
}
