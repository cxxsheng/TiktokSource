package X;

import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B2 implements C172O {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final ViewTreeObserverOnGlobalLayoutListenerC21029217Ax LJIIJ;

    @Override // X.C172O
    public final boolean LIZ() {
        Boolean bool = LIZIZ().LIZJ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final C21029117Aw LIZIZ() {
        return (C21029117Aw) this.LJIIIZ.getValue();
    }

    public final C21034017Ct LIZJ() {
        return (C21034017Ct) this.LIZJ.getValue();
    }

    public final void LIZLLL(View view) {
        C17E1 c17e1 = (C17E1) this.LJ.getValue();
        c17e1.getClass();
        if (AnonymousClass1703.LIZ.LIZIZ() && !PadConfigUtils.LIZ() && !FoldScreenUtils.LJFF()) {
            if (view == null) {
                FrameLayout frameLayout = c17e1.LIZ;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                FrameLayout frameLayout2 = c17e1.LIZ;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = c17e1.LIZ;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
            }
            FrameLayout frameLayout4 = c17e1.LIZ;
            if (frameLayout4 != null) {
                frameLayout4.addView(view);
            }
            FrameLayout frameLayout5 = c17e1.LIZ;
            if (frameLayout5 == null) {
                return;
            }
            frameLayout5.setVisibility(0);
        }
    }

    public C17B2(FrameLayout container, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(container, 213));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 214));
        this.LJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 210));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 211));
        this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 212));
        this.LJIIIIZZ = true;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS345S0200000_43(container, this, 37));
        this.LJIIJ = new ViewTreeObserverOnGlobalLayoutListenerC21029217Ax(LIZIZ(), z3);
    }
}
