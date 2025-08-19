package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.partshow.widget.ScrollOrientation;
import com.ss.android.ugc.aweme.partshow.widget.ScrollState;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0geo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1178230geo implements InterfaceC1178030geU {
    public final View LIZ;
    public final InterfaceC1178260ger LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final int LJI;
    public final int LJII;
    public ScrollOrientation LJIIIIZZ;
    public boolean LJIIIZ;

    public abstract boolean LIZ(View view, int i, int i2, int i3, int i4);

    public abstract boolean LIZIZ(View view, int i, int i2, int i3);

    @Override // X.InterfaceC1178030geU
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        LIZLLL(motionEvent);
        if (this.LJIIIZ && this.LIZIZ.LJII() == ScrollState.DRAG) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(motionEvent.getRawX());
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(motionEvent.getRawY());
                int i = iRoundToInt - this.LJ;
                int i2 = iRoundToInt2 - this.LJFF;
                if (this.LJIIIZ) {
                    ScrollState scrollStateLJII = this.LIZIZ.LJII();
                    ScrollState scrollState = ScrollState.DRAG;
                    if (scrollStateLJII != scrollState) {
                        int i3 = iRoundToInt - this.LIZJ;
                        if (Math.abs(iRoundToInt2 - this.LIZLLL) > this.LJI) {
                            if (LIZIZ(this.LIZ, i2, MathKt__MathJVMKt.roundToInt(motionEvent.getX()), MathKt__MathJVMKt.roundToInt(motionEvent.getY()))) {
                                this.LJIIIIZZ = ScrollOrientation.VERTICAL;
                                this.LIZIZ.LIZ(scrollState);
                            } else {
                                this.LJIIIZ = false;
                            }
                        }
                        if (Math.abs(i3) > this.LJII) {
                            if (LIZ(this.LIZ, i, MathKt__MathJVMKt.roundToInt(motionEvent.getX()), MathKt__MathJVMKt.roundToInt(motionEvent.getY()), i3)) {
                                this.LJIIIIZZ = ScrollOrientation.HORIZONTAL;
                                this.LIZIZ.LIZ(scrollState);
                            } else {
                                this.LJIIIZ = false;
                            }
                        }
                    }
                }
                this.LJ = iRoundToInt;
                this.LJFF = iRoundToInt2;
                return;
            }
            return;
        }
        this.LIZJ = MathKt__MathJVMKt.roundToInt(motionEvent.getRawX());
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(motionEvent.getRawY());
        this.LIZLLL = iRoundToInt3;
        this.LJ = this.LIZJ;
        this.LJFF = iRoundToInt3;
        this.LJIIIIZZ = ScrollOrientation.VERTICAL;
        this.LIZIZ.LIZ(ScrollState.IDLE);
        this.LJIIIZ = true;
    }

    @Override // X.InterfaceC1178030geU
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(motionEvent.getRawX()) - this.LJ;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(motionEvent.getRawY()) - this.LJFF;
        LIZLLL(motionEvent);
        if (!this.LJIIIZ) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2 && this.LIZIZ.LJII() == ScrollState.DRAG) {
                this.LIZIZ.cancelAnimation();
                if (this.LJIIIIZZ == ScrollOrientation.HORIZONTAL) {
                    LIZJ(iRoundToInt, iRoundToInt2);
                } else {
                    this.LIZIZ.LIZIZ(ScrollOrientation.VERTICAL, iRoundToInt, iRoundToInt2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("axes: ");
                sb.append(this.LJIIIIZZ);
                sb.append(", dx: ");
                sb.append(iRoundToInt);
                sb.append(", dy: ");
                sb.append(iRoundToInt2);
                sb.append(", translationY: ");
                sb.append(this.LIZ.getTranslationY());
                sb.append(", measuredHeight: ");
                sb.append(this.LIZ.getMeasuredHeight());
                Log.d("BaseGestureHandleDelegate", StringBuilderCache.release(sb));
            }
            return true;
        }
        this.LIZIZ.LIZJ();
        return true;
    }

    public void LIZJ(int i, int i2) {
        this.LIZIZ.LIZIZ(ScrollOrientation.HORIZONTAL, i, i2);
    }

    public AbstractC1178230geo(View view, SearchPartShowScrollHelper searchPartShowScroller) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(searchPartShowScroller, "searchPartShowScroller");
        this.LIZ = view;
        this.LIZIZ = searchPartShowScroller;
        this.LJI = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.LJII = ViewConfiguration.get(view.getContext()).getScaledPagingTouchSlop();
        this.LJIIIIZZ = ScrollOrientation.VERTICAL;
        this.LJIIIZ = true;
    }
}
