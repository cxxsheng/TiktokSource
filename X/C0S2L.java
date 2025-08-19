package X;

import android.view.View;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S2L, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S2L {
    public final View LIZ;
    public final C0S1H LIZIZ;
    public final Function4<Float, Float, Float, Float, Unit> LIZJ;
    public final Function4<Integer, Integer, Integer, Integer, Unit> LIZLLL;
    public final View LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    public C0S2L(View view, C0S1H c0s1h, Function4 scaleAnimLayouts, Function4 scaleAnimFirstFrameView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleAnimLayouts, "scaleAnimLayouts");
        Intrinsics.checkNotNullParameter(scaleAnimFirstFrameView, "scaleAnimFirstFrameView");
        this.LIZ = view;
        this.LIZIZ = c0s1h;
        this.LIZJ = scaleAnimLayouts;
        this.LIZLLL = scaleAnimFirstFrameView;
        this.LJ = null;
        this.LJIIIZ = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LIZ(float f, float f2, int i, int i2) {
        if (this.LJIIIZ == Integer.MAX_VALUE && C696280RCt.LIZ(f, 1.0f, 1.0E-5f)) {
            this.LJIIIZ = i2;
        }
        this.LIZJ.invoke(Float.valueOf(f), Float.valueOf(i), Float.valueOf((i2 - this.LJIIIZ) + 0.0f), Float.valueOf(f2));
    }
}
