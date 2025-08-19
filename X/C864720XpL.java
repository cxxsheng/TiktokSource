package X;

import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864720XpL extends C864710XpK {
    public static final int LJIJJ;
    public static final int LJIJJLI;
    public static final int LJIL;
    public static final int LJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    static {
        float f = 12;
        LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 16;
        LJIJJLI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C864710XpK
    public final void LJII() {
        super.LJII();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.rd1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            LJIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4cc_res_0x7f0ac508);
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f06001d));
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
                    C864730XpM.LJII(C864710XpK.LJIIJJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    C864730XpM.LJIIIIZZ(C864710XpK.LJIIL, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
            LJIILJJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jca));
            LJIILJJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jcb));
            LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.laf));
            C864710XpK.LJIIIIZZ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ikt));
            C864710XpK.LJIIIIZZ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iks));
        }
        LJIIZILJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4f1_res_0x7f0ac59a));
        LJIIZILJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.w6n));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C864720XpL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static void LJIJJLI(View view) {
        if (view == null) {
            return;
        }
        C0YN2.LJIIJ(view, 4, true, true, true, true);
    }

    public static void LJIILLIIL(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(R.drawable.__res_0x7f08304e);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        int i = LJIL;
        C864730XpM.LJ(i, i, imageView);
        C864730XpM.LJIIIZ(LJJ, imageView);
    }

    public static void LJIIZILJ(View view) {
        RelativeLayout.LayoutParams layoutParams;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.addRule(0, R.id.ruu);
        }
        C864730XpM.LJFF(-1, view);
        C864730XpM.LJIIIZ(C864710XpK.LJI, view);
    }

    public static void LJIILJJIL(View view) {
        if (view == null) {
            return;
        }
        LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pzt));
        LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g));
        LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_9));
    }

    public final void LJIILL(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        imageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060097));
        imageView.setImageDrawable(null);
        C864730XpM.LJ(C864710XpK.LJIIJ, C864710XpK.LJIIIZ, imageView);
        int i = C864710XpK.LJIIIIZZ;
        C864730XpM.LJIIIIZZ(i, imageView);
        C864730XpM.LJIIIZ(i, imageView);
    }

    public final void LJIJ(View view) {
        if (view == null) {
            return;
        }
        C864730XpM.LJIIIIZZ(LJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.req));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0o);
        int i = LJIJJLI;
        C864730XpM.LJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.LJ.LIZ(R.drawable.__res_0x7f082d1e, R.color.__res_0x7f060095, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0o));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rea);
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
        LJIILL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rf4));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rdj);
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT);
        }
        LJIILLIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rd0));
    }

    public final void LJIJI(View view) {
        if (view == null) {
            return;
        }
        C864730XpM.LJIIIIZZ(LJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vgz));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vg4);
        int i = LJIJJLI;
        C864730XpM.LJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vg6);
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
        LJIILL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vg0));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vg1);
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT);
        }
        LJIILLIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.vg2));
    }

    public final void LJIJJ(View view) {
        if (view == null) {
            return;
        }
        C864730XpM.LJIIIIZZ(LJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvm));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvi);
        int i = LJIJJLI;
        C864730XpM.LJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.LJ.LIZ(R.drawable.__res_0x7f082f0a, R.color.__res_0x7f060095, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvi));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvj);
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
        LJIILL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vwd));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvd);
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT);
        }
        LJIILLIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvf));
    }
}
