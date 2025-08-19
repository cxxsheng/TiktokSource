package X;

import android.transition.Transition;
import androidx.fragment.app.SpecialEffectsController;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1E9S, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E9S extends C1E9T {
    public final Object LIZJ;
    public final boolean LIZLLL;
    public final Object LJ;

    public final C1E9R LIZJ(Object obj) {
        if (obj == null) {
            return null;
        }
        C2280811E9c c2280811E9c = C1E9P.LIZIZ;
        if (c2280811E9c != null && (obj instanceof Transition)) {
            return c2280811E9c;
        }
        C1E9R c1e9r = C1E9P.LIZJ;
        if (c1e9r != null && c1e9r.canHandle(obj)) {
            return c1e9r;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Transition ");
        sb.append(obj);
        sb.append(" for fragment ");
        sb.append(this.LIZ.LIZJ);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C1E9S(SpecialEffectsController.Operation operation, C567980M9h c567980M9h, boolean z, boolean z2) {
        Object exitTransition;
        Object enterTransition;
        boolean allowEnterTransitionOverlap;
        super(operation, c567980M9h);
        if (operation.LIZ == SpecialEffectsController.Operation.State.VISIBLE) {
            if (z) {
                enterTransition = operation.LIZJ.getReenterTransition();
            } else {
                enterTransition = operation.LIZJ.getEnterTransition();
            }
            this.LIZJ = enterTransition;
            if (z) {
                allowEnterTransitionOverlap = operation.LIZJ.getAllowReturnTransitionOverlap();
            } else {
                allowEnterTransitionOverlap = operation.LIZJ.getAllowEnterTransitionOverlap();
            }
            this.LIZLLL = allowEnterTransitionOverlap;
        } else {
            if (z) {
                exitTransition = operation.LIZJ.getReturnTransition();
            } else {
                exitTransition = operation.LIZJ.getExitTransition();
            }
            this.LIZJ = exitTransition;
            this.LIZLLL = true;
        }
        if (z2) {
            if (z) {
                this.LJ = operation.LIZJ.getSharedElementReturnTransition();
                return;
            } else {
                this.LJ = operation.LIZJ.getSharedElementEnterTransition();
                return;
            }
        }
        this.LJ = null;
    }
}
