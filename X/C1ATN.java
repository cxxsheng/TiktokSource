package X;

import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1ATN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATN {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public FrameLayout LIZLLL;
    public View LJ;
    public final C1ATO LJFF = new Runnable() { // from class: X.1ATO
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r9 = this;
                X.1ATN r2 = r9.a
                android.widget.FrameLayout r0 = r2.LIZLLL
                if (r0 == 0) goto L4f
                int r5 = r0.getWidth()
                int r4 = r0.getHeight()
                android.view.View r3 = r2.LJ
                if (r3 == 0) goto L4f
                int r7 = r2.LIZJ
                int r1 = r2.LIZ
                int r0 = r2.LIZIZ
                if (r1 <= 0) goto L4f
                if (r0 <= 0) goto L4f
                float r8 = (float) r1
                float r0 = (float) r0
                float r8 = r8 / r0
                float r6 = (float) r5
                float r2 = (float) r4
                float r1 = r6 / r2
                if (r7 == 0) goto L37
                r0 = 1
                if (r7 == r0) goto L54
                r0 = 2
                if (r7 == r0) goto L35
                r0 = 3
                if (r7 == r0) goto L50
                r0 = 4
                if (r7 != r0) goto L57
                int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r0 < 0) goto L54
            L35:
                float r2 = r2 * r8
                int r5 = (int) r2
            L37:
                android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
                java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                int r0 = r1.height
                if (r0 != r4) goto L48
                int r0 = r1.width
                if (r0 == r5) goto L4f
            L48:
                r1.width = r5
                r1.height = r4
                r3.requestLayout()
            L4f:
                return
            L50:
                int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r0 < 0) goto L35
            L54:
                float r6 = r6 / r8
                int r4 = (int) r6
                goto L37
            L57:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "unknown displayMode = "
                r1.append(r0)
                r1.append(r7)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1ATO.run():void");
        }
    };

    public final void LIZ() {
        View view = this.LJ;
        if (view == null) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(view, this.LJFF);
        View view2 = this.LJ;
        if (view2 != null) {
            TimonTransmit.android_view_View_postOnAnimation(view2, this.LJFF);
        }
    }
}
