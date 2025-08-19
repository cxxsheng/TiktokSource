package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kTJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324860kTJ extends PopupWindow {
    public final Context LIZ;
    public View LIZIZ;
    public final LayoutInflater LIZJ;
    public final int[] LIZLLL;
    public final Lazy LJ;
    public final InterpolatorC699100RNp LJFF;
    public final InterpolatorC699100RNp LJI;
    public List<C1324830kTG> LJII;
    public Function1<? super C1324830kTG, Unit> LJIIIIZZ;
    public boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public int LJIILIIL;
    public C1324820kTF LJIILJJIL;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        ViewGroup viewGroup;
        LIZIZ(false);
        Activity activityLIZ = C0WV9.LIZ(this.LIZ);
        if (activityLIZ != null && (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) != null) {
            View view = this.LIZIZ;
            if (view != null && viewGroup.indexOfChild(view) != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            this.LIZIZ = null;
        }
    }

    public static void LIZ(C1324860kTJ c1324860kTJ) {
        super.dismiss();
    }

    public final void LIZIZ(final boolean z) {
        float f;
        float f2;
        long j;
        InterpolatorC699100RNp interpolatorC699100RNp;
        if (this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, this.LIZLLL[0] + FunctoolsKt.LIZJ(this.LJIILJJIL.LJ), f2 + FunctoolsKt.LIZJ(this.LJIILJJIL.LJFF));
        if (z) {
            interpolatorC699100RNp = this.LJFF;
        } else {
            interpolatorC699100RNp = this.LJI;
        }
        TimonTransmit.android_view_View_postDelayed(getContentView(), new Runnable() { // from class: X.0kTK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1324860kTJ c1324860kTJ = this.a;
                c1324860kTJ.LJIIIZ = false;
                c1324860kTJ.getContentView().clearAnimation();
                if (!z) {
                    C1324860kTJ c1324860kTJ2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        C1324860kTJ.LIZ(c1324860kTJ2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(c1324860kTJ2);
                    }
                    C1324860kTJ.LIZ(c1324860kTJ2);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC699100RNp);
        getContentView().startAnimation(animationSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1324860kTJ(MaterialDetailActivity context) {
        super(LayoutInflater.from(context).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d355c, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = LayoutInflater.from(context);
        this.LIZLLL = new int[2];
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 388));
        this.LJFF = new InterpolatorC699100RNp(0.3f, 1.0f, 0.7f, 1.0f);
        this.LJI = new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f);
        this.LJIIJ = true;
        this.LJIIJJI = UnitUtils.dp2px(6);
        UnitUtils.dp2px(12);
        this.LJIIL = UnitUtils.dp2px(BalanceExecutionNormalLow.ID);
        this.LJIILIIL = UnitUtils.dp2px(10);
        this.LJIILJJIL = new C1324820kTF(0);
        setOutsideTouchable(true);
        setFocusable(true);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C0M4G.LIZ(context);
    }
}
