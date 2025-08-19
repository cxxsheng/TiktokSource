package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.OneShotPreDrawListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1E9V, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E9V extends AnimationSet implements Runnable {
    public CallbackRunnable _d_p;
    public final ViewGroup a;
    public final View b;
    public boolean c;
    public boolean d;
    public boolean e;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.c && this.e) {
            this.e = false;
            TimonTransmit.android_view_View_post(this.a, this);
        } else {
            this.a.endViewTransition(this.b);
            this.d = true;
        }
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.e = true;
        if (this.c) {
            return !this.d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.c = true;
            OneShotPreDrawListener.add(this.a, this);
        }
        return true;
    }

    public C1E9V(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.e = true;
        this.a = viewGroup;
        this.b = view;
        addAnimation(animation);
        TimonTransmit.android_view_View_post(viewGroup, this);
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.e = true;
        if (this.c) {
            return !this.d;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.c = true;
            OneShotPreDrawListener.add(this.a, this);
        }
        return true;
    }
}
