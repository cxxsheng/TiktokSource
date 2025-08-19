package X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DXF, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXF extends AbstractC19264310Ic {
    public ViewGroup LJII;
    public int LJIIIIZZ = -1;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
        if (c19264210Ib != null) {
            LJIILL(c19264210Ib);
        }
    }

    public final void LJJ() {
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null && c1dxtLIZ.LJJIFFI()) {
            return;
        }
        Drawable drawable = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f084ec2);
        ViewGroup viewGroup = this.LJII;
        if (viewGroup != null) {
            viewGroup.setBackground(drawable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C19264210Ib r8) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXF.LJIILL(X.10Ib):void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fo_res_0x7f0ac58d);
        this.LJII = viewGroup2;
        int i = this.LJIIIIZZ;
        if (i > 0 && viewGroup2 != null) {
            UtilsKt.LJI(i, viewGroup2);
        }
        if (ProfileLargeFontRefineExp.LIZ() && (viewGroup = this.LJII) != null) {
            C1072340du1.LIZ(viewGroup, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
