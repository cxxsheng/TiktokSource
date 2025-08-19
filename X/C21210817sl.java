package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.17sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21210817sl implements InterfaceC21211717su {
    public final View LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public C1478970oTs LIZLLL;
    public C21211117so LJ;

    @Override // X.InterfaceC21211717su
    public final C1478970oTs getPos() {
        return this.LIZLLL;
    }

    public C21210817sl(ScoreboardBannerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = C1641050shI.LIZ(25);
        this.LIZJ = 200L;
        this.LIZLLL = C21210517si.LIZ(view);
    }

    @Override // X.InterfaceC21211717su
    public final void LIZIZ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(this.LIZLLL.LIZIZ().floatValue());
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(this.LIZLLL.LIZJ().floatValue());
        C17YG.LIZIZ(rect, this.LIZ);
        rect.offsetTo(iRoundToInt, iRoundToInt2);
    }

    @Override // X.InterfaceC21211717su
    public final void LIZ(C1478970oTs value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL = value;
        float fLIZ = C21210417sh.LIZ(C21210517si.LIZ(this.LIZ), value);
        C21211117so c21211117so = this.LJ;
        if (c21211117so != null) {
            c21211117so.c = value;
            return;
        }
        if (fLIZ > this.LIZIZ) {
            View view = this.LIZ;
            C21211117so c21211117so2 = new C21211117so(view, C21210517si.LIZ(view), this.LIZJ);
            c21211117so2.c = value;
            C15OF.LIZIZ(c21211117so2, new ALambdaS516S0200000_43(this, c21211117so2, 45));
            c21211117so2.start();
            this.LJ = c21211117so2;
            return;
        }
        C21210517si.LJ(this.LIZ, value);
    }
}
