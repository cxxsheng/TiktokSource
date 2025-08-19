package X;

import Y.ASListenerS35S0100000_49;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EU4, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EU4 implements InterfaceC991760bo3, Runnable {
    public CallbackRunnable _d_p;
    public final GuessLikeRecyclerView a;
    public final UIList b;
    public final Method c;
    public InterfaceC985200bdT d;
    public final Object e;
    public final int f;
    public float g;
    public float h;
    public int i;
    public int j;

    @Override // X.InterfaceC991760bo3
    public final boolean LIZIZ() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            com.lynx.tasm.behavior.ui.list.UIList r0 = r11.b
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            int r1 = r0.getScrollState()
            r0 = 1
            if (r1 != r0) goto Le
            return
        Le:
            java.lang.Object r0 = r11.e
            android.widget.OverScroller r10 = X.C828700WWb.LIZ(r0)
            if (r10 != 0) goto L17
            return
        L17:
            int r2 = r10.getCurrX()
            int r1 = r10.getCurrY()
            int r0 = r11.i
            int r9 = r2 - r0
            int r0 = r11.j
            int r8 = r1 - r0
            r11.i = r2
            r11.j = r1
            int r1 = r10.getCurrX()
            int r0 = r10.getFinalX()
            r5 = 0
            if (r1 != r0) goto L5f
            r2 = 1
        L37:
            int r1 = r10.getCurrY()
            int r0 = r10.getFinalY()
            if (r1 != r0) goto L5d
            r1 = 1
        L42:
            boolean r0 = r10.isFinished()
            if (r0 != 0) goto L4c
            if (r2 == 0) goto L5b
            if (r1 == 0) goto L5b
        L4c:
            r7 = 1
        L4d:
            com.lynx.tasm.behavior.ui.list.UIList r0 = r11.b
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            r6 = 0
            if (r1 == 0) goto L61
            goto L63
        L5b:
            r7 = 0
            goto L4d
        L5d:
            r1 = 0
            goto L42
        L5f:
            r2 = 0
            goto L37
        L61:
            r1 = r6
            goto L71
        L63:
            java.lang.reflect.Field r0 = X.C828700WWb.LIZLLL     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L75
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> L77
        L6b:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView.SmoothScroller     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L61
            androidx.recyclerview.widget.RecyclerView$SmoothScroller r1 = (androidx.recyclerview.widget.RecyclerView.SmoothScroller) r1     // Catch: java.lang.Throwable -> L77
        L71:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L77
            goto L8a
        L75:
            r1 = r6
            goto L6b
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.gue.con12.ref9"
            java.lang.String r2 = "getSmoothScroller"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L8a:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L94
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            r1 = r6
        L94:
            androidx.recyclerview.widget.RecyclerView$SmoothScroller r1 = (androidx.recyclerview.widget.RecyclerView.SmoothScroller) r1
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView.SmoothScroller
            if (r0 == 0) goto Lb8
            if (r1 == 0) goto Lb8
            boolean r0 = r1.isPendingInitialRun()
            if (r0 == 0) goto Lb8
        La2:
            com.lynx.tasm.behavior.ui.list.UIList r0 = r11.b
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            int r0 = r0.getScrollState()
            if (r0 == 0) goto Lb7
            com.lynx.tasm.behavior.ui.list.UIList r0 = r11.b
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            androidx.core.view.ViewCompat.postOnAnimation(r0, r11)
        Lb7:
            return
        Lb8:
            if (r7 == 0) goto La2
            float r0 = r10.getCurrVelocity()
            int r0 = (int) r0
            if (r9 <= 0) goto Lcf
            r1 = r0
        Lc2:
            if (r8 <= 0) goto Lcb
            r5 = r0
        Lc5:
            com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView r0 = r11.a
            r0.fling(r1, r5)
            return
        Lcb:
            if (r8 >= 0) goto Lc5
            int r5 = -r0
            goto Lc5
        Lcf:
            if (r9 >= 0) goto Ld3
            int r1 = -r0
            goto Lc2
        Ld3:
            r1 = 0
            goto Lc2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EU4.run():void");
    }

    @Override // X.InterfaceC991760bo3
    public final void LIZ(C991630bnq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean dispatchTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        int actionMasked = e.getActionMasked();
        float rawX = e.getRawX();
        float rawY = e.getRawY();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2 && Math.abs(rawX - this.g) > this.f && Math.abs(rawX - this.g) > Math.abs(rawY - this.h)) {
                    this.a.getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.a.getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            this.g = e.getRawX();
            this.h = e.getRawY();
            this.a.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return this.a.LJJI(e);
    }

    @Override // X.InterfaceC991760bo3
    public final boolean LIZJ(int i, int i2) {
        int memberScrollY = i - this.b.getMemberScrollY();
        Method method = this.c;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, new Object[]{0, Integer.valueOf(memberScrollY), null, Integer.valueOf(i2), Boolean.TRUE});
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.nes.lyn41", "trnesscr1ttop", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.1EUA, androidx.core.view.NestedScrollingChildHelper] */
    public C1EU4(final GuessLikeRecyclerView recyclerView, UIList parent) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = recyclerView;
        this.b = parent;
        ?? r8 = new NestedScrollingChildHelper(this, recyclerView) { // from class: X.1EUA
            public final RecyclerView LIZ;
            public final /* synthetic */ C1EU4 LIZIZ;

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean startNestedScroll(int i, int i2) {
                return (i & 2) != 0;
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final void stopNestedScroll() {
                ViewParent viewParent = (ViewParent) this.LIZIZ.b.getView();
                GuessLikeRecyclerView guessLikeRecyclerView = this.LIZIZ.a;
                if (viewParent instanceof NestedScrollingParent2) {
                    ((NestedScrollingParent2) viewParent).onStopNestedScroll(guessLikeRecyclerView, 0);
                } else {
                    try {
                        C1EUB.LJI(viewParent, guessLikeRecyclerView);
                    } catch (AbstractMethodError unused) {
                    }
                }
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean dispatchNestedPreFling(float f, float f2) {
                return super.dispatchNestedPreFling(f, f2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(recyclerView);
                Intrinsics.checkNotNullParameter(recyclerView, "view");
                this.LIZIZ = this;
                this.LIZ = recyclerView;
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean dispatchNestedFling(float f, float f2, boolean z) {
                return super.dispatchNestedFling(f, f2, z);
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
                return LIZ(i, i2, i3, i4, iArr, null);
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
                int i4;
                int i5;
                if (i2 < 0) {
                    if (iArr2 != null) {
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                    }
                } else if (i == 0 && i2 == 0) {
                    if (iArr2 != null) {
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                        return false;
                    }
                } else {
                    if (iArr2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr2);
                        i4 = iArr2[0];
                        i5 = iArr2[1];
                    } else {
                        i4 = 0;
                        i5 = 0;
                    }
                    if (iArr == null) {
                        iArr = new int[2];
                    }
                    iArr[0] = 0;
                    iArr[1] = 0;
                    float[] fArrScrollBy = this.LIZIZ.b.scrollBy(i, i2);
                    float f = fArrScrollBy[0];
                    float f2 = fArrScrollBy[1];
                    iArr[0] = (int) f;
                    iArr[1] = (int) f2;
                    if (iArr2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr2);
                        iArr2[0] = iArr2[0] - i4;
                        iArr2[1] = iArr2[1] - i5;
                    }
                    if (iArr[0] != 0 || iArr[1] != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
                return LIZ(i, i2, i3, i4, iArr, null);
            }

            public final boolean LIZ(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) {
                int i5;
                int i6;
                Number numberValueOf;
                if (i4 > 0) {
                    if (iArr != null) {
                        iArr[0] = 0;
                        iArr[1] = 0;
                    }
                    return false;
                }
                if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
                    if (iArr != null) {
                        iArr[0] = 0;
                        iArr[1] = 0;
                    }
                    return false;
                }
                if (iArr != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr);
                    i5 = iArr[0];
                    i6 = iArr[1];
                } else {
                    i5 = 0;
                    i6 = 0;
                }
                float[] fArrScrollBy = this.LIZIZ.b.scrollBy(i3, i4);
                if (i4 == 0) {
                    numberValueOf = 0;
                } else {
                    numberValueOf = Float.valueOf(fArrScrollBy[1]);
                }
                if (iArr2 != null) {
                    iArr2[0] = (int) fArrScrollBy[0];
                    iArr2[1] = numberValueOf.intValue();
                }
                if (iArr != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr);
                    iArr[0] = iArr[0] - i5;
                    iArr[1] = iArr[1] - i6;
                }
                return true;
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
                LIZ(i, i2, i3, i4, iArr, iArr2);
            }
        };
        r8.setNestedScrollingEnabled(true);
        RecyclerView recyclerView2 = parent.getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "getRecyclerView(...)");
        this.e = C828700WWb.LIZIZ(recyclerView2);
        this.f = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
        parent.getRecyclerView().addOnScrollListener(new ASListenerS35S0100000_49(this, 6));
        recyclerView.setDetachedFlingCallback(new ALambdaS933S0100000_49(this, 132));
        try {
            C828700WWb.LIZJ(recyclerView, r8);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.nes.lyn41", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = RecyclerView.class.getDeclaredMethod("smoothScrollBy", cls, cls, Interpolator.class, cls, Boolean.TYPE);
            this.c = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.con12.nes.lyn41", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
