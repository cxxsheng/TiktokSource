package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H19, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H19 implements IGestureViewManager {
    public final View LIZ;
    public final ViewGroup LIZIZ;
    public final C1H18 LIZJ;
    public final C1H1B LIZLLL;
    public final C1H1A LJ;
    public final C1H1C LJFF;
    public boolean LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;

    public void LIZ(boolean z) {
        throw null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public final void setFullGroup(boolean z) {
        this.LIZJ.e = z;
        this.LJ.s = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.LIZ.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0kQD
            /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onPreDraw() {
                /*
                    r8 = this;
                    X.1H19 r0 = r8.a
                    android.view.View r0 = r0.LIZ
                    android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(r0, r8)
                    X.1H19 r0 = r8.a
                    android.view.View r0 = r0.LIZ
                    int r0 = r0.getWidth()
                    float r6 = (float) r0
                    X.1H19 r0 = r8.a
                    android.view.View r0 = r0.LIZ
                    int r0 = r0.getHeight()
                    float r7 = (float) r0
                    X.1H19 r0 = r8.a
                    android.view.ViewGroup r0 = r0.LIZIZ
                    int r0 = r0.getWidth()
                    float r5 = (float) r0
                    X.1H19 r0 = r8.a
                    android.view.ViewGroup r0 = r0.LIZIZ
                    int r0 = r0.getHeight()
                    float r4 = (float) r0
                    X.1H19 r0 = r8.a
                    android.view.View r0 = r0.LIZ
                    android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
                    float r2 = r5 / r6
                    float r1 = r4 / r7
                    int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                    if (r0 >= 0) goto L56
                    float r2 = r2 * r7
                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r0 > 0) goto L56
                    int r0 = (int) r5
                    r3.width = r0
                    int r0 = (int) r2
                    r3.height = r0
                L4a:
                    X.1H19 r0 = r8.a
                    android.view.View r0 = r0.LIZ
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
                    r0 = 0
                    com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r0
                    r0 = 1
                    return r0
                L56:
                    int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L4a
                    float r1 = r1 * r6
                    int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                    if (r0 > 0) goto L4a
                    int r0 = (int) r4
                    r3.height = r0
                    int r0 = (int) r1
                    r3.width = r0
                    goto L4a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC1322940kQD.onPreDraw():boolean");
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    public boolean resetPlayerView(String resetType) {
        Intrinsics.checkNotNullParameter(resetType, "resetType");
        if (this.LIZ.getScaleX() == 1.0f && this.LIZ.getScaleY() == 1.0f) {
            return false;
        }
        this.LIZ.setScaleX(1.0f);
        this.LIZ.setScaleY(1.0f);
        this.LIZ.setX(this.LJIIIZ);
        this.LIZ.setY(this.LJIIJ);
        this.LIZ.setPivotX(this.LJII);
        this.LIZ.setPivotY(this.LJIIIIZZ);
        C1H18 c1h18 = this.LIZJ;
        c1h18.c = 1.0f;
        c1h18.d = 1.0f;
        c1h18.h = false;
        c1h18.i = true;
        C1H1A c1h1a = this.LJ;
        c1h1a.c = 1.0f;
        c1h1a.f4959t = 1.0f;
        c1h1a.u = 1.0f;
        c1h1a.d = 0.0f;
        c1h1a.e = 0.0f;
        c1h1a.f = 0.0f;
        c1h1a.g = 0.0f;
        c1h1a.h = 0.0f;
        c1h1a.i = 0.0f;
        c1h1a.j = false;
        c1h1a.k = 0;
        c1h1a.l = 0;
        c1h1a.f4958m = 0;
        c1h1a.n = 0;
        c1h1a.o = 0.0f;
        c1h1a.p = 0.0f;
        c1h1a.q = 0.0f;
        c1h1a.r = 0.0f;
        LIZ(false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[PHI: r1
      0x0079: PHI (r1v1 float) = (r1v0 float), (r1v52 float) binds: [B:29:0x006f, B:31:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleOnTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H19.handleOnTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1H1C] */
    public C1H19(final Context context, ViewGroup viewGroup, View targetView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = targetView;
        this.LIZIZ = viewGroup;
        C1H18 c1h18 = new C1H18(targetView, viewGroup);
        this.LIZJ = c1h18;
        this.LIZLLL = new C1H1B(context, c1h18);
        final C1H1A c1h1a = new C1H1A(targetView, viewGroup);
        this.LJ = c1h1a;
        this.LJFF = new GestureDetector(context, c1h1a) { // from class: X.1H1C
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, c1h1a);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c1h1a, "scrollGestureListener");
                new GestureDetector(context, c1h1a);
            }
        };
        this.LJI = true;
        targetView.setClickable(false);
        this.LJIIIZ = targetView.getX();
        this.LJIIJ = targetView.getY();
        this.LJII = targetView.getPivotX();
        this.LJIIIIZZ = targetView.getPivotY();
    }
}
