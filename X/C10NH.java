package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10NH, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10NH {
    public final DmtStatusView LIZ;
    public final DmtStatusView LIZIZ;
    public final View LIZJ;
    public final InterfaceC2263341Dbd LIZLLL;
    public DmtStatusView.Builder LJ;
    public DmtStatusView.Builder LJFF;
    public boolean LJI;
    public int LJII;
    public final C1CHU LJIIIIZZ = new Runnable() { // from class: X.1CHU
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            DmtStatusView dmtStatusView = this.a.LIZ;
            if (dmtStatusView != null && dmtStatusView.getVisibility() == 0) {
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.setOrdering(0);
                transitionSet.setDuration(100L);
                transitionSet.addTransition(new ChangeBounds());
                ViewParent parent = this.a.LIZ.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionManager.beginDelayedTransition((ViewGroup) parent, transitionSet);
                this.a.LIZJ();
            }
        }
    };

    public static int LIZ(boolean z, boolean z2, boolean z3) {
        if (!z && !z2) {
            return !z3 ? R.string.__res_0x7f11b610 : R.string.__res_0x7f112b53;
        }
        if (z3) {
            return R.string.__res_0x7f112b53;
        }
        return z ? R.string.__res_0x7f110e14 : z2 ? R.string.__res_0x7f110e25 : 0;
    }

    public final void LIZIZ() {
        DmtStatusView dmtStatusView = this.LIZIZ;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.LIZIZ;
        if (dmtStatusView2 != null) {
            C931360aEd.LIZJ(dmtStatusView2);
        }
        LIZJ();
    }

    public final void LIZJ() {
        DmtStatusView dmtStatusView = this.LIZ;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.LIZ;
        if (dmtStatusView2 != null) {
            C931360aEd.LIZJ(dmtStatusView2);
        }
        View view = this.LIZJ;
        if (view != null) {
            C931360aEd.LIZJ(view);
        }
    }

    public final void LJFF() {
        DmtStatusView dmtStatusView = this.LIZIZ;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
            this.LIZIZ.setBuilder(this.LJFF);
        }
        DmtStatusView dmtStatusView2 = this.LIZ;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
            this.LIZ.setBuilder(this.LJ);
        }
    }

    public final void LJ(boolean z) {
        String str;
        int iRoundToInt;
        LIZJ();
        DmtStatusView dmtStatusView = this.LIZIZ;
        if (dmtStatusView != null) {
            dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
        }
        DmtStatusView dmtStatusView2 = this.LIZIZ;
        if (dmtStatusView2 != null) {
            if (ProfileNetworkErrorUIOptExp.LIZ()) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.LJII;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            LayoutParamExtensionsKt.LJII(iRoundToInt, dmtStatusView2);
        }
        DmtStatusView dmtStatusView3 = this.LIZIZ;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showError();
        }
        if (z) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C566820M4v.LIZIZ("homepage_net_error_show", str, null, "output", null);
    }

    public static View LIZLLL(C10NH c10nh, Context context) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2bcb, c10nh.LIZ, false);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lgt)).setImageResource(R.drawable.__res_0x7f084fbe);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0o2_res_0x7f0aadc2)).setText(R.string.__res_0x7f115027);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e4n);
        textView.setText(R.string.__res_0x7f116d8a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_0);
        textView.setVisibility(0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CHU] */
    public C10NH(DmtStatusView dmtStatusView, DmtStatusView dmtStatusView2, View view, InterfaceC2263341Dbd interfaceC2263341Dbd) {
        this.LIZ = dmtStatusView;
        this.LIZIZ = dmtStatusView2;
        this.LIZJ = view;
        this.LIZLLL = interfaceC2263341Dbd;
    }
}
