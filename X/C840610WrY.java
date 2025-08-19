package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840610WrY extends C1EDE {
    public final BasicPanelDefaultHeader a;
    public final boolean b;
    public float c;
    public final int d;

    @Override // X.C1EDE
    public final void LIZLLL(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
    }

    public C840610WrY(BasicPanelDefaultHeader header, boolean z) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.a = header;
        this.b = z;
        this.c = -1.0f;
        this.d = header.LIZIZ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070512);
        AppCompatImageView appCompatImageView = header.LJII;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, marginLayoutParams);
            ViewExtensionsKt.LJIIIIZZ(header.LJIIJJI);
            header.LJIIL.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (z) {
                ViewExtensionsKt.makeGone(header.LJIIL);
                return;
            } else {
                ViewExtensionsKt.LJIIIIZZ(header.LJIIL);
                ViewExtensionsKt.makeGone(header.LJII);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @Override // X.C1EDE
    public final void LIZJ(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (this.c >= 0.0f) {
            if (this.b) {
                double d = f;
                if (d > 0.5d) {
                    if (ViewExtensionsKt.LJI(this.a.LJIIL)) {
                        ViewExtensionsKt.LJIIIIZZ(this.a.LJIIL);
                    }
                    View view = this.a.LJIIL;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        layoutParams2.constrainedHeight = true;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (((d - 0.5d) / 0.5f) * this.d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                }
                float f2 = 1.0f - f;
                this.a.LJIIL.setAlpha(1.0f - (f2 / 0.5f));
                this.a.LJIIL.setTranslationY((r1.getHeight() * f2) / 0.5f);
            } else {
                ViewExtensionsKt.LJIIIIZZ(this.a.LJII);
            }
            this.a.LJII.setAlpha(1.0f - ((1.0f - f) / 0.5f));
        }
        this.c = f;
    }
}
