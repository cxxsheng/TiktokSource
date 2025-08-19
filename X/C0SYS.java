package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYS {
    public final C0SYV LIZ;
    public C0SYR LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public final long LJ;
    public long LJFF;
    public boolean LJI;
    public final C0SYU LJII;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0SYU] */
    public C0SYS(AbstractC735750Smo popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.LIZ = popupWindow;
        this.LIZLLL = 800L;
        this.LJ = 200L;
        this.LJFF = 7000L;
        this.LJII = new Runnable() { // from class: X.0SYU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0SYS c0sys = this.a;
                c0sys.LIZ(c0sys.LIZ.LIZ().getGravity(), false);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0SYQ] */
    public final void LIZ(int i, boolean z) {
        if (!z) {
            this.LIZJ = true;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new C0SYT(this.LJI, this.LIZLLL, this.LJ, this.LIZ);
        }
        if (z) {
            C0SYR c0syr = this.LIZIZ;
            Intrinsics.checkNotNull(c0syr);
            FixBubbleLayout fixBubbleLayoutLIZJ = this.LIZ.LIZIZ().LIZJ();
            Intrinsics.checkNotNullExpressionValue(fixBubbleLayoutLIZJ, "getBubbleView(...)");
            c0syr.LIZ(fixBubbleLayoutLIZJ, i, null);
            return;
        }
        C0SYR c0syr2 = this.LIZIZ;
        Intrinsics.checkNotNull(c0syr2);
        FixBubbleLayout fixBubbleLayoutLIZJ2 = this.LIZ.LIZIZ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(fixBubbleLayoutLIZJ2, "getBubbleView(...)");
        c0syr2.LIZIZ(fixBubbleLayoutLIZJ2, i, new C0SYO() { // from class: X.0SYQ
            @Override // X.C0SYO
            public final void onAnimStart() {
            }

            @Override // X.C0SYO
            public final void onAnimEnd() {
                C0SYR c0syr3 = this.LIZ.LIZIZ;
                if (c0syr3 != null) {
                    c0syr3.onDestroy();
                }
            }
        });
    }
}
