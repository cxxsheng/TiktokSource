package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261381DWj extends AbstractC2261431DWo {
    public DmtTextView LIZJ;
    public C1693150u3K LIZLLL;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DmtTextView dmtTextView;
        CharSequence text;
        if (!isVisible() || (dmtTextView = this.LIZJ) == null || (text = dmtTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    public final void LIZLLL() {
        if (this.LIZJ == null) {
            C1693150u3K c1693150u3K = this.LIZLLL;
            DmtTextView dmtTextView = null;
            if (c1693150u3K != null) {
                dmtTextView = (DmtTextView) c1693150u3K.LIZ(R.id._23r_res_0x7f0abcbb);
            }
            this.LIZJ = dmtTextView;
            if ((dmtTextView instanceof View) && dmtTextView != null) {
                dmtTextView.setBackgroundDrawable(PandaViewUtils.LJIIJJI(2.0f, 1462315305));
            }
        }
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._23s_res_0x7f0abcbc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (aweme.isRecentCollect() && !z) {
            LIZLLL();
            DmtTextView dmtTextView = this.LIZJ;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (aweme.isRecentCollect() && i == 16 && C19283610Pn.LIZIZ && !z) {
            LIZLLL();
            DmtTextView dmtTextView = this.LIZJ;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }
}
