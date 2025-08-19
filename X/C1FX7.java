package X;

import com.ss.android.ugc.aweme.editSticker.bubble.FixBubbleLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FX7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FX7 {
    public final C1FXA LIZ;
    public C1FX5 LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public final long LJ;
    public long LJFF;
    public boolean LJI;
    public final C1FX9 LJII;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FX9] */
    public C1FX7(C1FXG popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.LIZ = popupWindow;
        this.LIZLLL = 800L;
        this.LJ = 200L;
        this.LJFF = 7000L;
        this.LJII = new Runnable() { // from class: X.1FX9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1FX7 c1fx7 = this.a;
                c1fx7.LIZ(c1fx7.LIZ.LIZ().getGravity(), false);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1FX6] */
    public final void LIZ(int i, boolean z) {
        if (!z) {
            this.LIZJ = true;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new C1FX0(this.LJI, this.LIZLLL, this.LJ, this.LIZ);
        }
        if (z) {
            C1FX5 c1fx5 = this.LIZIZ;
            Intrinsics.checkNotNull(c1fx5);
            FixBubbleLayout fixBubbleLayoutLIZJ = this.LIZ.LIZIZ().LIZJ();
            Intrinsics.checkNotNullExpressionValue(fixBubbleLayoutLIZJ, "getBubbleView(...)");
            c1fx5.LIZ(fixBubbleLayoutLIZJ, i);
            return;
        }
        C1FX5 c1fx52 = this.LIZIZ;
        Intrinsics.checkNotNull(c1fx52);
        FixBubbleLayout fixBubbleLayoutLIZJ2 = this.LIZ.LIZIZ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(fixBubbleLayoutLIZJ2, "getBubbleView(...)");
        c1fx52.LIZIZ(fixBubbleLayoutLIZJ2, i, new C1FX2() { // from class: X.1FX6
            @Override // X.C1FX2
            public final void onAnimStart() {
            }

            @Override // X.C1FX2
            public final void onAnimEnd() {
                C1FX5 c1fx53 = this.LIZ.LIZIZ;
                if (c1fx53 != null) {
                    c1fx53.onDestroy();
                }
            }
        });
    }
}
