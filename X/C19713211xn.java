package X;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19713211xn {
    public View LIZ;
    public Function2<? super Boolean, ? super Float, Unit> LIZIZ;
    public boolean LIZJ;
    public float LIZLLL;
    public long LJ;
    public boolean LJFF;
    public final ViewTreeObserverOnScrollChangedListenerC19713411xp LJI = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.11xp
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C19713211xn c19713211xn = this.a;
            if (jCurrentTimeMillis - c19713211xn.LJ < 200) {
                return;
            }
            c19713211xn.LJ = jCurrentTimeMillis;
            Pair<Boolean, Float> pairLIZJ = c19713211xn.LIZJ();
            if (this.a.LIZJ != pairLIZJ.getFirst().booleanValue()) {
                C19713211xn c19713211xn2 = this.a;
                boolean zBooleanValue = pairLIZJ.getFirst().booleanValue();
                float fFloatValue = pairLIZJ.getSecond().floatValue();
                Function2<? super Boolean, ? super Float, Unit> function2 = c19713211xn2.LIZIZ;
                if (function2 != null) {
                    function2.invoke(Boolean.valueOf(zBooleanValue), Float.valueOf(fFloatValue));
                }
                this.a.LIZJ = pairLIZJ.getFirst().booleanValue();
            }
        }
    };
    public final ViewTreeObserverOnDrawListenerC19713311xo LJII = new ViewTreeObserver.OnDrawListener() { // from class: X.11xo
        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            Handler handler;
            Pair<Boolean, Float> pairLIZJ = this.a.LIZJ();
            boolean zBooleanValue = pairLIZJ.getFirst().booleanValue();
            C19713211xn c19713211xn = this.a;
            if (zBooleanValue != c19713211xn.LIZJ) {
                boolean zBooleanValue2 = pairLIZJ.getFirst().booleanValue();
                float fFloatValue = pairLIZJ.getSecond().floatValue();
                Function2<? super Boolean, ? super Float, Unit> function2 = c19713211xn.LIZIZ;
                if (function2 != null) {
                    function2.invoke(Boolean.valueOf(zBooleanValue2), Float.valueOf(fFloatValue));
                }
                this.a.LIZJ = pairLIZJ.getFirst().booleanValue();
            }
            View view = this.a.LIZ;
            if (view != null && (handler = view.getHandler()) != null) {
                final C19713211xn c19713211xn2 = this.a;
                handler.post(new Runnable() { // from class: X.11xq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewTreeObserver viewTreeObserver;
                        View view2 = c19713211xn2.LIZ;
                        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, this);
                        }
                    }
                });
            }
        }
    };

    public final void LIZIZ() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View view = this.LIZ;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, this.LJII);
        }
        View view2 = this.LIZ;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.LJI);
        }
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LJ = 0L;
        this.LJFF = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.Float> LIZJ() {
        /*
            r8 = this;
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            android.view.View r0 = r8.LIZ
            if (r0 == 0) goto L52
            boolean r0 = r0.getGlobalVisibleRect(r5)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L11:
            r0 = 2
            int[] r4 = new int[r0]
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            r3 = 0
            if (r0 == 0) goto Lc2
            int r2 = r5.bottom
            int r0 = r5.top
            int r2 = r2 - r0
            android.view.View r0 = r8.LIZ
            if (r0 == 0) goto L50
            int r0 = r0.getHeight()
        L2a:
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 > 0) goto L47
            r5 = 1065353216(0x3f800000, float:1.0)
        L30:
            android.view.View r0 = r8.LIZ
            if (r0 == 0) goto L37
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r4)
        L37:
            r0 = 1
            r0 = r4[r0]
            if (r0 != 0) goto L54
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L47:
            float r5 = (float) r2
            float r5 = r5 * r1
            float r0 = (float) r0
            float r5 = r5 / r0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L54
            goto L30
        L50:
            r0 = 0
            goto L2a
        L52:
            r1 = 0
            goto L11
        L54:
            boolean r6 = r8.LIZJ
            if (r6 == 0) goto L8d
            float r0 = r8.LIZLLL
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 > 0) goto L69
            r8.LIZLLL = r5
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            return r0
        L69:
            r8.LIZLLL = r5
            double r3 = (double) r5
            r1 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L80
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L80:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L8d:
            float r0 = r8.LIZLLL
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto La0
            r8.LIZLLL = r5
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        La0:
            r8.LIZLLL = r5
            double r3 = (double) r5
            r1 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb5
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            return r0
        Lb5:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        Lc2:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19713211xn.LIZJ():kotlin.Pair");
    }

    public final void LIZ(View view, Function2<? super Boolean, ? super Float, Unit> observer) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.LJFF) {
            return;
        }
        this.LIZ = view;
        this.LIZIZ = observer;
        this.LJFF = true;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver2, this.LJII);
        }
        View view2 = this.LIZ;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, this.LJI);
        }
    }
}
