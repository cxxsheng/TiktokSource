package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911340zjF {
    public final Context LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final CustomBottomBehavior<View> LIZ() {
        if (!this.LIZJ && this.LIZLLL) {
            throw new IllegalArgumentException("canStopOnCollapsedWhenClose为false时, alwaysBackToCollapsedWhenClose不能为true");
        }
        if (this.LJII >= 0.0f) {
            CustomBottomBehavior<View> customBottomBehavior = new CustomBottomBehavior<>(this.LIZ, null);
            customBottomBehavior.C = this.LIZIZ;
            customBottomBehavior.E = this.LIZJ;
            customBottomBehavior.G = this.LIZLLL;
            customBottomBehavior.H = this.LJ;
            customBottomBehavior.K = this.LJFF;
            customBottomBehavior.M = this.LJI;
            customBottomBehavior.g = this.LJII;
            customBottomBehavior.R = this.LJIIIIZZ;
            customBottomBehavior.Q = this.LJIIIZ;
            return customBottomBehavior;
        }
        throw new IllegalArgumentException("flingHideFriction不能小于0");
    }

    public C1911340zjF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = true;
        this.LIZJ = true;
        this.LJ = true;
        this.LJI = 0.5f;
    }
}
