package X;

import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344830DXa {
    public final RecyclerView LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL;
    public int LJ;
    public final int LJFF;

    public C344830DXa(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:3:0x0006, B:29:0x0075, B:12:0x0017, B:15:0x001e, B:18:0x0027, B:20:0x002d, B:22:0x004f, B:24:0x0056, B:27:0x005e, B:28:0x0063), top: B:36:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LIZIZ(android.view.MotionEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8 = 0
            int r1 = r10.getActionMasked()     // Catch: java.lang.Throwable -> L7b
            r7 = 0
            if (r1 == 0) goto L63
            r0 = 1
            if (r1 == r0) goto L5e
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 == r0) goto L5e
            goto L75
        L17:
            int r1 = r9.LJ     // Catch: java.lang.Throwable -> L7b
            int r0 = r9.LIZLLL     // Catch: java.lang.Throwable -> L7b
            if (r1 != r0) goto L1e
            return r8
        L1e:
            int r1 = r10.findPointerIndex(r1)     // Catch: java.lang.Throwable -> L7b
            r0 = -1
            if (r1 == r0) goto L5d
            if (r1 < 0) goto L5d
            int r0 = r10.getPointerCount()     // Catch: java.lang.Throwable -> L7b
            if (r1 >= r0) goto L5d
            float r5 = r10.getX(r1)     // Catch: java.lang.Throwable -> L7b
            float r6 = r10.getY(r1)     // Catch: java.lang.Throwable -> L7b
            float r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L7b
            float r1 = r5 - r0
            float r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L7b
            float r0 = r6 - r0
            float r4 = java.lang.Math.abs(r1)     // Catch: java.lang.Throwable -> L7b
            java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L7b
            androidx.recyclerview.widget.RecyclerView r3 = r9.LIZ     // Catch: java.lang.Throwable -> L7b
            int r2 = (int) r1     // Catch: java.lang.Throwable -> L7b
            int r1 = (int) r5     // Catch: java.lang.Throwable -> L7b
            int r0 = (int) r6     // Catch: java.lang.Throwable -> L7b
            boolean r0 = LIZ(r3, r7, r2, r1, r0)     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L75
            int r0 = r9.LJFF     // Catch: java.lang.Throwable -> L7b
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L7b
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L75
            r9.LIZIZ = r5     // Catch: java.lang.Throwable -> L7b
            r9.LIZJ = r6     // Catch: java.lang.Throwable -> L7b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L7b
            return r0
        L5d:
            return r8
        L5e:
            int r0 = r9.LIZLLL     // Catch: java.lang.Throwable -> L7b
            r9.LJ = r0     // Catch: java.lang.Throwable -> L7b
            goto L75
        L63:
            float r0 = r10.getX()     // Catch: java.lang.Throwable -> L7b
            r9.LIZIZ = r0     // Catch: java.lang.Throwable -> L7b
            float r0 = r10.getY()     // Catch: java.lang.Throwable -> L7b
            r9.LIZJ = r0     // Catch: java.lang.Throwable -> L7b
            int r0 = r10.getPointerId(r7)     // Catch: java.lang.Throwable -> L7b
            r9.LJ = r0     // Catch: java.lang.Throwable -> L7b
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7b
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7b
            goto L8e
        L7b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.buy.con2.SKUBuyScrollConflictHelper"
            java.lang.String r2 = "ointtoe"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8e:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L97
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L97:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C344830DXa.LIZIZ(android.view.MotionEvent):java.lang.Boolean");
    }

    public static boolean LIZ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= childAt.getTop() && i4 < childAt.getBottom()) {
                    Intrinsics.checkNotNull(childAt);
                    if (LIZ(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }
}
