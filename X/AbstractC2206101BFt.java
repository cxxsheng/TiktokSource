package X;

import Y.ARunnableS45S1200000_46;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2206101BFt {
    public final View LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public C1BGL LIZLLL;
    public View LJ;

    public abstract void LIZJ(ARunnableS45S1200000_46 aRunnableS45S1200000_46);

    public void LIZLLL(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public abstract void LJ();

    public void LJFF() {
    }

    public final C1BGL LIZ() {
        C1BGL c1bgl = this.LIZLLL;
        if (c1bgl != null) {
            return c1bgl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sightManager");
        return null;
    }

    public final View LIZIZ() {
        View view = this.LJ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sightView");
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) getClass().getSimpleName());
        sb.append("(view: ");
        sb.append((Object) this.LIZ.getClass().getSimpleName());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AbstractC2206101BFt(View ancestor) {
        Intrinsics.checkNotNullParameter(ancestor, "ancestor");
        this.LIZ = ancestor;
    }
}
