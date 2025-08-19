package X;

import android.animation.Animator;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2279621E4n implements InterfaceC1713160uZb {
    public final View LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public Animator LIZLLL;
    public InterfaceC2279671E4s LJ;

    public abstract String LIZJ();

    public abstract void LIZLLL();

    public abstract void LJ();

    @Override // X.InterfaceC1713160uZb
    public final void LJLJJI() {
        Animator animator = this.LIZLLL;
        if (animator == null) {
            return;
        }
        if (animator.isRunning()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ());
            sb.append(" cancel old, new isShowing:");
            sb.append(this.LIZJ);
            IMLog.LIZ(StringBuilderCache.release(sb));
            animator.end();
        }
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC1713160uZb
    public final void LIZIZ(InterfaceC2279671E4s listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ = listener;
    }

    @Override // X.InterfaceC1713160uZb
    public final void hide(boolean z) {
        if (!this.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ());
            sb.append(" ignore for not showing");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append(" hide useAnim:");
        sb2.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        this.LIZJ = false;
        LJLJJI();
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LIZJ());
            sb3.append(" hide with anim");
            IMLog.LIZ(StringBuilderCache.release(sb3));
            LIZLLL();
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LIZJ());
        sb4.append(" hide directly");
        IMLog.LIZ(StringBuilderCache.release(sb4));
        this.LIZ.setVisibility(8);
        InterfaceC2279671E4s interfaceC2279671E4s = this.LJ;
        if (interfaceC2279671E4s == null) {
            return;
        }
        interfaceC2279671E4s.onHideDone();
    }

    @Override // X.InterfaceC1713160uZb
    public final void LIZ(boolean z) {
        if (this.LIZJ && (!z || this.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ());
            sb.append(" ignore for already showing");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append(" show useAnim:");
        sb2.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        this.LIZJ = true;
        LJLJJI();
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LIZJ());
            sb3.append(" show with anim");
            IMLog.LIZ(StringBuilderCache.release(sb3));
            LJ();
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LIZJ());
        sb4.append(" show directly");
        IMLog.LIZ(StringBuilderCache.release(sb4));
        this.LIZ.setVisibility(0);
        InterfaceC2279671E4s interfaceC2279671E4s = this.LJ;
        if (interfaceC2279671E4s == null) {
            return;
        }
        interfaceC2279671E4s.onShowDone();
    }

    public AbstractC2279621E4n(View targetView, boolean z) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = targetView;
        this.LIZIZ = z;
    }
}
