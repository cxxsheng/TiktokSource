package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284991EPe {
    public final View LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public View LJI;
    public boolean LJII;
    public C1EPV LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public int LJIIJ;
    public final ViewTreeObserverOnScrollChangedListenerC2285031EPi LJIIJJI;
    public final ViewOnLayoutChangeListenerC2285021EPh LJIIL;
    public final boolean LJIILIIL;
    public final RunnableC2285011EPg LJIILJJIL;
    public final RunnableC2285001EPf LJIILL;
    public final C2284951EPa LJIILLIIL;

    public final void LIZ() {
        if (!this.LJII) {
            this.LJII = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(this.LIZ.getViewTreeObserver(), this.LJIIJJI);
            this.LIZ.addOnLayoutChangeListener(this.LJIIL);
        }
    }

    public final void LJIIIIZZ() {
        if (this.LJII) {
            this.LJII = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(this.LIZ.getViewTreeObserver(), this.LJIIJJI);
            this.LIZ.removeOnLayoutChangeListener(this.LJIIL);
        }
    }

    public final void LIZLLL() {
        C1EPV c1epv = this.LJIIIIZZ;
        if (c1epv == null) {
            return;
        }
        InterfaceC2285051EPk interfaceC2285051EPk = c1epv.LJIIJJI;
        if (interfaceC2285051EPk != null) {
            ((C2284951EPa) interfaceC2285051EPk).LIZ(true);
        }
        InterfaceC2284981EPd interfaceC2284981EPd = c1epv.LJIIJ;
        if (interfaceC2284981EPd != null) {
            interfaceC2284981EPd.LIZ(!c1epv.LJIIIZ);
        }
        c1epv.LJIIIZ = true;
        this.LJIILLIIL.LIZ(true);
        if (!c1epv.LJIIIIZZ && c1epv.LJIIJ == null && c1epv.LJIIJJI == null) {
            c1epv.LJII = false;
            this.LIZIZ = false;
        }
    }

    public final void LJI() {
        if (this.LIZLLL) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJIIIZ, this.LJIILL);
        if (this.LIZJ) {
            this.LJIIIZ.postDelayed(this.LJIILL, 300L);
            this.LIZJ = false;
            this.LIZLLL = true;
        } else if (this.LIZIZ) {
            this.LIZIZ = false;
            LJ(false);
        }
    }

    public final void LJII() {
        Activity activity;
        View viewFindViewById;
        View view = this.LIZ;
        if (view != null) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                while (context instanceof ContextWrapper) {
                    context = ((ContextWrapper) context).getBaseContext();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                }
            }
            if (activity != null && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                this.LJ = viewFindViewById.getWidth();
                this.LJFF = viewFindViewById.getHeight();
                return;
            }
        }
        this.LJ = this.LIZ.getResources().getDisplayMetrics().widthPixels;
        this.LJFF = this.LIZ.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r8 = this;
            android.view.View r0 = r8.LIZ
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Laa
            android.view.View r0 = r8.LIZ
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto Laa
            android.view.View r0 = r8.LIZ
            boolean r0 = r0.isShown()
            if (r0 == 0) goto Laa
            boolean r0 = r8.LJIILIIL
            if (r0 != 0) goto L1d
            return
        L1d:
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r5 = 0
            android.view.View r0 = r8.LIZ     // Catch: java.lang.Exception -> L2c
            boolean r0 = r0.getGlobalVisibleRect(r4)     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto La0
            goto L39
        L2c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.imp4.imp28"
            java.lang.String r2 = "com8whvis"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto La0
        L39:
            r0 = 0
            r8.LJI = r0
            android.view.View r0 = r8.LIZ
            android.view.View r7 = r0.getRootView()
            r8.LJI = r7
            if (r7 == 0) goto La9
            int r6 = r4.top
            int r3 = r4.bottom
            int r2 = r4.left
            int r1 = r4.right
            if (r3 <= 0) goto La0
            int r0 = r7.getTop()
            if (r3 <= r0) goto La0
            int r0 = r8.LJFF
            if (r6 >= r0) goto La0
            int r0 = r7.getBottom()
            if (r6 >= r0) goto La0
            if (r1 <= 0) goto La0
            int r0 = r7.getLeft()
            if (r1 <= r0) goto La0
            int r0 = r8.LJ
            if (r2 >= r0) goto La0
            int r0 = r7.getRight()
            if (r2 > r0) goto La0
            X.1EPV r1 = r8.LJIIIIZZ
            r0 = 0
            if (r1 == 0) goto L9f
            float r3 = r1.LJFF
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9f
            int r0 = r4.width()
            float r2 = (float) r0
            android.view.View r0 = r8.LIZ
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r2 = r2 / r0
            int r0 = r4.height()
            float r1 = (float) r0
            android.view.View r0 = r8.LIZ
            int r0 = r0.getHeight()
            float r0 = (float) r0
            float r1 = r1 / r0
            float r0 = java.lang.Math.min(r2, r1)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto La0
        L9f:
            r5 = 1
        La0:
            boolean r0 = r8.LIZIZ
            if (r0 == r5) goto La9
            r8.LIZIZ = r5
            r8.LJ(r5)
        La9:
            return
        Laa:
            r8.LJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2284991EPe.LIZJ():void");
    }

    public final void LIZIZ(C1EPV c1epv) {
        InterfaceC2285051EPk interfaceC2285051EPk;
        C1EPV c1epv2 = this.LJIIIIZZ;
        if (c1epv2 != c1epv) {
            if (this.LIZIZ) {
                if (c1epv2 != null && (interfaceC2285051EPk = c1epv2.LJIIJJI) != null) {
                    ((C2284951EPa) interfaceC2285051EPk).LIZ(false);
                }
                this.LJIILLIIL.LIZ(false);
                this.LIZIZ = false;
            }
            this.LJIIIIZZ = c1epv;
            this.LJIIJ = c1epv.LJI;
        }
        LIZJ();
    }

    public final void LJ(boolean z) {
        if (!this.LJIILIIL) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJIIIZ, this.LJIILJJIL);
        C1EPV c1epv = this.LJIIIIZZ;
        if (c1epv != null) {
            if (z) {
                long j = c1epv.LJ;
                if (j == 0) {
                    LIZLLL();
                    return;
                } else {
                    this.LJIIIZ.postDelayed(this.LJIILJJIL, j);
                    return;
                }
            }
            InterfaceC2285051EPk interfaceC2285051EPk = c1epv.LJIIJJI;
            if (interfaceC2285051EPk != null) {
                ((C2284951EPa) interfaceC2285051EPk).LIZ(z);
            }
        }
        this.LJIILLIIL.LIZ(z);
    }

    public final void LJFF(int i) {
        if (i == 0 && this.LIZ.isShown()) {
            LIZ();
            if (this.LJIIJ == 0 && !this.LIZIZ) {
                LIZJ();
                return;
            }
            return;
        }
        LJIIIIZZ();
        if (this.LJIIJ != 0 || !this.LIZIZ) {
            return;
        }
        this.LIZIZ = false;
        LJ(false);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EPi] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EPh] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EPg] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EPf] */
    public C2284991EPe(View mImpressionView) {
        boolean z;
        Intrinsics.checkNotNullParameter(mImpressionView, "mImpressionView");
        this.LIZ = mImpressionView;
        this.LJIIJJI = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1EPi
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LIZJ();
            }
        };
        this.LJIIL = new View.OnLayoutChangeListener() { // from class: X.1EPh
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i != i5 || i2 != i6 || i4 != i8 || i3 != i7) {
                    this.a.LIZJ();
                }
            }
        };
        C1EPV c1epv = this.LJIIIIZZ;
        if (c1epv != null) {
            z = c1epv.LJII;
        } else {
            z = true;
        }
        this.LJIILIIL = z;
        this.LJIILJJIL = new Runnable() { // from class: X.1EPg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL();
            }
        };
        this.LJIILL = new Runnable() { // from class: X.1EPf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2284991EPe c2284991EPe = this.a;
                c2284991EPe.LIZLLL = false;
                c2284991EPe.LJI();
            }
        };
        this.LJIILLIIL = new C2284951EPa(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImpressionHelper_<init>_mHandler");
        this.LJIIIZ = transmitHandler;
        LJII();
    }
}
