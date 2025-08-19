package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.Surface;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202494144z {
    public final AnonymousClass1450 LIZ;
    public final C145C LIZIZ;
    public final C145K LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public View LJFF;
    public Surface LJI;
    public Animator LJII;
    public View LJIIIIZZ;

    public final void LIZIZ(String str) {
        String str2 = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAdView, source: ");
        sb.append(str);
        ALog.i(str2, StringBuilderCache.release(sb));
        this.LJI = null;
        VideoSurfaceHolder videoSurfaceHolder = this.LIZ.LJIIIIZZ;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJJII();
        }
        this.LIZIZ.LIZIZ(null);
        this.LJFF = null;
    }

    public final void LIZ(View view) {
        if (view == null) {
            return;
        }
        Animator animator = this.LJII;
        if (animator != null) {
            animator.cancel();
        }
        this.LJII = null;
        View view2 = this.LJIIIIZZ;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        this.LJIIIIZZ = view;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(540L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f));
        this.LJII = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public C202494144z(AnonymousClass1450 midAdParam, AnonymousClass1452 renderListener, C145B interceptor) {
        Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
        Intrinsics.checkNotNullParameter(renderListener, "renderListener");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ = midAdParam;
        this.LIZIZ = renderListener;
        this.LIZJ = interceptor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLVideoMidAdRenderAbility_");
        sb.append(midAdParam.LJ);
        this.LIZLLL = StringBuilderCache.release(sb);
    }
}
