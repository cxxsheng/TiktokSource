package X;

import android.animation.Animator;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.ModuleTypeEnum;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.StrategyTypeEnum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21640019fn {
    public C21641119fy LIZ;
    public Runnable LIZIZ;
    public Animator LIZJ;
    public List<Animator.AnimatorListener> LIZLLL;

    public abstract long LIZIZ();

    public abstract ModuleTypeEnum LIZJ();

    public abstract void LIZLLL(View view, View... viewArr);

    public abstract void LJ(View view, View view2, long j, View... viewArr);

    public void LJI() {
        LIZ();
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LIZ = null;
    }

    public final void LIZ() {
        try {
            Animator animator = this.LIZJ;
            if (animator != null) {
                animator.cancel();
            }
            this.LIZIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.uti.ani1.AbsAnchorAnimation", "can1ani", "java/lang/Exception", ProfileManager.VERSION);
            C21641219fz.LIZJ("AbsAnchorAnimation", e);
        }
    }

    public final void LJII(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        List<Animator.AnimatorListener> list = this.LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationEnd(animation);
            }
        }
    }

    public final void LJIIIIZZ(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        List<Animator.AnimatorListener> list = this.LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationStart(animation);
            }
        }
    }

    public final void LJFF(StrategyTypeEnum strategyType, View view, View view2, View... views) {
        long j;
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        Intrinsics.checkNotNullParameter(views, "views");
        C21641119fy c21641119fy = this.LIZ;
        if (c21641119fy != null && c21641119fy.LIZJ == strategyType && this.LIZIZ == null) {
            Animator animator = this.LIZJ;
            if (animator != null && animator.isStarted()) {
                return;
            }
            int i = C21641319g0.LIZ[strategyType.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                } else {
                    j = 0;
                }
            } else {
                C21641119fy c21641119fy2 = this.LIZ;
                if (c21641119fy2 != null) {
                    j = c21641119fy2.LIZLLL;
                    if (j == 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbsAnimation=");
            sb.append(LIZJ().getValue());
            sb.append(",startAnimationOnStrategyType=");
            sb.append(strategyType.getValue());
            sb.append(",delay=");
            sb.append(j);
            C21641219fz.LJ(StringBuilderCache.release(sb));
            LJ(view, view2, j, (View[]) Arrays.copyOf(views, views.length));
        }
    }
}
