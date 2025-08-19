package X;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DM0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DM0 implements C0DMB {
    public int LIZ;
    public final int LIZIZ = C357840Dtj.LIZIZ(10);
    public final /* synthetic */ C341890DLs LIZJ;

    @Override // X.C0DMB
    public final void LIZIZ() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.LIZ, 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        this.LIZJ.d.clearAnimation();
        this.LIZJ.h.clearAnimation();
        this.LIZJ.d.startAnimation(translateAnimation);
        this.LIZJ.h.startAnimation(translateAnimation);
        final C341890DLs c341890DLs = this.LIZJ;
        c341890DLs.q.postDelayed(new Runnable() { // from class: X.0DM5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C341890DLs c341890DLs2 = c341890DLs;
                if (c341890DLs2.j instanceof C0DM1) {
                    ExtensionsKt.gone(c341890DLs2.d);
                }
            }
        }, 500L);
    }

    @Override // X.C0DMB
    public final void LIZJ() throws Resources.NotFoundException {
        final C341890DLs c341890DLs = this.LIZJ;
        C0DMB c0dmb = c341890DLs.j;
        if (c0dmb instanceof C0DM1) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.LIZJ.c);
            constraintSet.connect(R.id.c_x_res_0x7f0a19ab, 7, R.id.bv4, 7);
            constraintSet.connect(R.id.c_x_res_0x7f0a19ab, 3, 0, 3);
            constraintSet.applyTo(this.LIZJ.c);
            ExtensionsKt.visible(this.LIZJ.d);
            C0DU9.LJ(this.LIZJ.h, false, C357840Dtj.LIZIZ(3) + this.LIZ, 0, 0, 0);
            TranslateAnimation translateAnimation = new TranslateAnimation(-this.LIZ, 0.0f, 0.0f, 0.0f);
            translateAnimation.setDuration(500L);
            this.LIZJ.d.clearAnimation();
            this.LIZJ.h.clearAnimation();
            this.LIZJ.d.startAnimation(translateAnimation);
            this.LIZJ.h.startAnimation(translateAnimation);
            return;
        }
        if (c0dmb instanceof C0DM9) {
            this.LIZ = c341890DLs.d.getMeasuredWidth() + this.LIZIZ;
            return;
        }
        c341890DLs.q.post(new Runnable() { // from class: X.0DM6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0DM0 c0dm0 = this.a;
                c0dm0.LIZ = c0dm0.LIZIZ + c341890DLs.d.getMeasuredWidth();
            }
        });
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZJ.getContext(), R.anim.__res_0x7f010443);
        this.LIZJ.d.clearAnimation();
        this.LIZJ.d.startAnimation(animationLoadAnimation);
    }

    public C0DM0(C341890DLs c341890DLs) {
        this.LIZJ = c341890DLs;
    }

    @Override // X.C0DMB
    public final void LIZ(UICountDown uiCountDown) {
        Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
        TextView textView = this.LIZJ.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uiCountDown.getHourString());
        sb.append(':');
        sb.append(uiCountDown.getMinuteString());
        sb.append(':');
        sb.append(uiCountDown.getSecondString());
        textView.setText(StringBuilderCache.release(sb));
    }
}
