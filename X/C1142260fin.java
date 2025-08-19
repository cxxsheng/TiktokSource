package X;

import Y.AUListenerS210S0100000_25;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ViewType;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.aweme.ui.FontType;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.viewbinder.RadPacketWithStepBinder$handler$2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142260fin extends AbstractC1141970fiK<C1141870fiA> {
    public final Activity LIZIZ;
    public final InterfaceC1142040fiR LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public View LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public View LJIILJJIL;
    public TextView LJIILL;
    public TextView LJIILLIIL;
    public FlipNumberView LJIIZILJ;
    public TextView LJIJ;
    public TextView LJIJI;
    public View LJIJJ;
    public int LJIJJLI;
    public C1141870fiA LJIL;
    public boolean LJJ;
    public final Lazy LJJI;

    public static boolean LJIIJ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie20.rad2", "isperpoo1", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("RadPacketWithStepBinder", "notLottie ");
        }
        if (!PerfServiceImpl.LIZ().getDeviceTypeInfo().isPerformancePoor()) {
            if (!GoldBoosterDowngradeImpl.LIZ().mockPoorDevice()) {
                return false;
            }
        }
        return true;
    }

    public final void LJIIIZ() {
        String strLJJI;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJJI.getValue(), null);
        if (this.LJIJJLI > 0) {
            TextView textView = this.LJIIJ;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIJJLI);
                sb.append(' ');
                C1141870fiA c1141870fiA = this.LJIL;
                if (c1141870fiA == null || (strLJJI = c1141870fiA.LJJI()) == null) {
                    strLJJI = "";
                }
                sb.append(strLJJI);
                textView.setText(StringBuilderCache.release(sb));
            }
            ((Handler) this.LJJI.getValue()).postDelayed(new Runnable() { // from class: X.0fio
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ();
                }
            }, 1000L);
        } else {
            LJIIJJI(false);
        }
        this.LJIJJLI--;
    }

    @Override // X.AbstractC1141970fiK
    public final void LJFF() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        FlipNumberView flipNumberView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ), R.layout.__res_0x7f0d14c0, null, false);
        this.LIZ.setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j40);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4s);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4m);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4l);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4o);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4n);
        } else {
            textView = null;
        }
        this.LJIIIZ = textView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4g);
        } else {
            textView2 = null;
        }
        this.LJIIJ = textView2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
        }
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
        }
        this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4q);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = null;
        }
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4r);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = null;
        }
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4k);
        } else {
            textView3 = null;
        }
        this.LJIILL = textView3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4v);
        } else {
            textView4 = null;
        }
        this.LJIILLIIL = textView4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4z);
        } else {
            textView5 = null;
        }
        this.LJIJ = textView5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4x);
        } else {
            textView6 = null;
        }
        this.LJIJI = textView6;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4y);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = null;
        }
        this.LJIJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            flipNumberView = (FlipNumberView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j4w);
        }
        this.LJIIZILJ = flipNumberView;
        View view = this.LJFF;
        if (view != null) {
            LJIIL(this, view, new ALambdaS909S0100000_25(this, 224));
        }
        View view2 = this.LJIIL;
        if (view2 != null) {
            LJIIL(this, view2, new ALambdaS909S0100000_25(this, 225));
        }
        TextView textView7 = this.LJIILL;
        if (textView7 != null) {
            LJIIL(this, textView7, new ALambdaS909S0100000_25(this, 226));
        }
        FlipNumberView flipNumberView2 = this.LJIIZILJ;
        if (flipNumberView2 != null) {
            flipNumberView2.setTextAttr(new C10882047h(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), UIExtKt.LIZLLL(FontType.DOUYIN_NUMBER_EXTRA_BOLD.getFontName())));
        }
        FlipNumberView flipNumberView3 = this.LJIIZILJ;
        if (flipNumberView3 != null) {
            flipNumberView3.setMaxNumberDuration(800L);
        }
    }

    @Override // X.AbstractC1141970fiK
    public final void LIZLLL(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJJI.getValue(), null);
    }

    @Override // X.AbstractC1141970fiK
    public final View LIZJ(ViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == C1142530fjE.LJ || type == C1142530fjE.LIZLLL || type == C1142530fjE.LIZ) {
            return null;
        }
        if (type == C1142530fjE.LJFF) {
            return this.LJ;
        }
        if (type == C1142530fjE.LIZJ) {
            return this.LJIIJJI;
        }
        ViewType viewType = C1142530fjE.LIZ;
        return null;
    }

    @Override // X.AbstractC1141970fiK
    public final void LJ(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LJIIIZ();
        if (!LJIIJ()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(167L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(this, 20));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3f, 1.01f);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS210S0100000_25(this, 21));
            valueAnimatorOfFloat2.setDuration(167L);
            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.14f, 0.0f, 1.0f));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.01f, 1.0f);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS210S0100000_25(this, 22));
            valueAnimatorOfFloat3.setDuration(167L);
            valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(animatorSet, valueAnimatorOfFloat);
            animatorSet2.start();
        }
    }

    @Override // X.AbstractC1141970fiK
    public final void LIZ(C1141870fiA c1141870fiA) {
        String string;
        int iIntValue;
        String strLIZJ;
        String strLIZIZ;
        String strLIZ;
        TextView textView;
        TextView textView2;
        String strLIZIZ2;
        TextView textView3;
        String strLIZJ2;
        TextView textView4;
        TextView textView5;
        C1141870fiA c1141870fiA2 = c1141870fiA;
        if (c1141870fiA2 == null) {
            C779860Ubl.LIZIZ("RadPacketWithStepBinder", "bind data null, return");
            return;
        }
        this.LJIL = c1141870fiA2;
        if (TextUtils.equals(c1141870fiA2.LIZIZ(), "gold")) {
            string = this.LIZ.getContext().getString(R.string.__res_0x7f113738);
        } else {
            string = this.LIZ.getContext().getString(R.string.__res_0x7f113754);
        }
        Intrinsics.checkNotNull(string);
        TextView textView6 = this.LJIILLIIL;
        if (textView6 != null) {
            textView6.setText(string);
        }
        if (!TextUtils.isEmpty(c1141870fiA2.LJJIFFI()) && (textView5 = this.LJIIIZ) != null) {
            textView5.setText(c1141870fiA2.LJJIFFI());
        }
        Integer numLJ = c1141870fiA2.LJ();
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJIJJLI = iIntValue;
        if (iIntValue > 0 && (textView4 = this.LJIIJ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIJJLI);
            sb.append(' ');
            String strLJJI = c1141870fiA2.LJJI();
            if (strLJJI == null) {
                strLJJI = "";
            }
            sb.append(strLJJI);
            textView4.setText(StringBuilderCache.release(sb));
        }
        C1120900fAL c1120900fALLJIILLIIL = c1141870fiA2.LJIILLIIL();
        String strLIZ2 = null;
        if (c1120900fALLJIILLIIL != null) {
            strLIZJ = c1120900fALLJIILLIIL.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ) && (textView3 = this.LJIJ) != null) {
            C1120900fAL c1120900fALLJIILLIIL2 = c1141870fiA2.LJIILLIIL();
            if (c1120900fALLJIILLIIL2 != null) {
                strLIZJ2 = c1120900fALLJIILLIIL2.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            textView3.setText(strLIZJ2);
        }
        C1120900fAL c1120900fALLJIILLIIL3 = c1141870fiA2.LJIILLIIL();
        if (c1120900fALLJIILLIIL3 != null) {
            strLIZIZ = c1120900fALLJIILLIIL3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ) && (textView2 = this.LJIJI) != null) {
            C1120900fAL c1120900fALLJIILLIIL4 = c1141870fiA2.LJIILLIIL();
            if (c1120900fALLJIILLIIL4 != null) {
                strLIZIZ2 = c1120900fALLJIILLIIL4.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            textView2.setText(strLIZIZ2);
        }
        C1120900fAL c1120900fALLJIILLIIL5 = c1141870fiA2.LJIILLIIL();
        if (c1120900fALLJIILLIIL5 != null) {
            strLIZ = c1120900fALLJIILLIIL5.LIZ();
        } else {
            strLIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZ) && (textView = this.LJIILL) != null) {
            C1120900fAL c1120900fALLJIILLIIL6 = c1141870fiA2.LJIILLIIL();
            if (c1120900fALLJIILLIIL6 != null) {
                strLIZ2 = c1120900fALLJIILLIIL6.LIZ();
            }
            textView.setText(strLIZ2);
        }
        if (c1141870fiA2.LIZ() > 0) {
            return;
        }
        UIUtils.setViewVisibility(this.LJIILLIIL, 8);
        UIUtils.setViewVisibility(this.LJIJJ, 8);
        UIUtils.setViewVisibility(this.LJIIZILJ, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(boolean r19) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1142260fin.LJIIJJI(boolean):void");
    }

    public static void LJIIL(C1142260fin c1142260fin, View view, final Function1 block) {
        c1142260fin.getClass();
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final long j = 500;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener(j, block) { // from class: X.04kw
            public final long a;
            public final Function1<? super View, Unit> b;
            public long c;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1230704kw.class.getName());
                    LIZ(this, view2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(block, "block");
                this.a = j;
                this.b = block;
            }

            public static void LIZ(ViewOnClickListenerC1230704kw viewOnClickListenerC1230704kw, View v) {
                viewOnClickListenerC1230704kw.getClass();
                Intrinsics.checkNotNullParameter(v, "v");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - viewOnClickListenerC1230704kw.c > viewOnClickListenerC1230704kw.a) {
                    viewOnClickListenerC1230704kw.c = jCurrentTimeMillis;
                    viewOnClickListenerC1230704kw.b.invoke(v);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1230704kw.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie20.RadPacketWithStepBinder$ThrottleClickListener", "com_ss_android_ugc_aweme_viewbinder_RadPacketWithStepBinder$ThrottleClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1142260fin(Dialog dialog, Activity activityRoot, C1141900fiD listener) {
        super(dialog);
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(activityRoot, "activityRoot");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = activityRoot;
        this.LIZJ = listener;
        this.LJJI = LazyKt__LazyJVMKt.lazy((RadPacketWithStepBinder$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.viewbinder.RadPacketWithStepBinder$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RadPacketWithStepBinder$handler$2_invoke");
                return transmitHandler;
            }
        });
    }
}
