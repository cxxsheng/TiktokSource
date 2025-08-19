package X;

import Y.AUListenerS211S0100000_26;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0h3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193370h3E {
    public static final int LJIIJJI;
    public static final int LJIIL;
    public final InterfaceC1193390h3G LIZ;
    public final C0ZKC LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final InterfaceC1177480gdb LJ;
    public final View LJFF;
    public final View LJI;
    public final int LJII;
    public ValueAnimator LJIIIIZZ;
    public boolean LJIIIZ;
    public final AUListenerS211S0100000_26 LJIIJ;

    public final void LIZ() {
        View view = this.LJI;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        View view2 = this.LJFF;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator = this.LJIIIIZZ;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        this.LJIIIIZZ = null;
        View view = this.LJFF;
        if (view != null) {
            view.setVisibility(8);
        }
        this.LJIIIZ = false;
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LJIIJJI = appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0e);
        LJIIL = appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0d);
    }

    public /* synthetic */ C1193370h3E(InterfaceC1193390h3G interfaceC1193390h3G, C0ZKC c0zkc, View view, View view2, C0ZIF c0zif, int i) {
        this(interfaceC1193390h3G, c0zkc, view, view2, c0zif, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1193370h3E(X.InterfaceC1193390h3G r6, X.C0ZKC r7, android.view.View r8, android.view.View r9, X.C0ZIT r10, boolean r11, java.lang.Integer r12) {
        /*
            r5 = this;
            java.lang.String r0 = "host"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "mobDelegate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "listContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "scrollViewController"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5.<init>()
            r5.LIZ = r6
            r5.LIZIZ = r7
            r5.LIZJ = r8
            r5.LIZLLL = r9
            r5.LJ = r10
            r3 = 0
            if (r9 == 0) goto L9f
            r0 = 2131364417(0x7f0a0a41, float:1.834867E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
        L2b:
            r5.LJFF = r2
            if (r9 == 0) goto L9d
            r0 = 2131365535(0x7f0a0e9f, float:1.8350938E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
        L36:
            r5.LJI = r4
            if (r9 == 0) goto L43
            r0 = 2131365536(0x7f0a0ea0, float:1.835094E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
        L43:
            int r1 = X.C1193370h3E.LJIIJJI
            int r0 = X.C1193370h3E.LJIIL
            int r1 = r1 + r0
            r5.LJII = r1
            Y.AUListenerS211S0100000_26 r1 = new Y.AUListenerS211S0100000_26
            r0 = 8
            r1.<init>(r5, r0)
            r5.LJIIJ = r1
            if (r11 != 0) goto L82
            if (r12 == 0) goto L94
            int r1 = r12.intValue()
            r0 = 16
            if (r1 != r0) goto L83
            if (r4 == 0) goto L67
            r0 = 2131252366(0x7f08548e, float:1.8121404E38)
            r4.setBackgroundResource(r0)
        L67:
            if (r3 == 0) goto L6f
            r0 = 2131252151(0x7f0853b7, float:1.8120968E38)
            r3.setImageResource(r0)
        L6f:
            X.0h3F r0 = new X.0h3F
            r0.<init>()
            r10.ng(r0)
            if (r2 == 0) goto L82
            Y.ACListenerS63S0100000_26 r1 = new Y.ACListenerS63S0100000_26
            r0 = 5
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L82:
            return
        L83:
            int r1 = r12.intValue()
            r0 = 32
            if (r1 != r0) goto L94
            if (r4 == 0) goto L67
            r0 = 2131252365(0x7f08548d, float:1.8121402E38)
            r4.setBackgroundResource(r0)
            goto L67
        L94:
            if (r4 == 0) goto L67
            r0 = 2131252363(0x7f08548b, float:1.8121398E38)
            r4.setBackgroundResource(r0)
            goto L67
        L9d:
            r4 = r3
            goto L36
        L9f:
            r2 = r3
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1193370h3E.<init>(X.0h3G, X.0ZKC, android.view.View, android.view.View, X.0ZIT, boolean, java.lang.Integer):void");
    }
}
