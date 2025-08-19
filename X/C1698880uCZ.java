package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698880uCZ extends AbstractC2261431DWo {
    public DmtTextView LIZJ;
    public C1693150u3K LIZLLL;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        if (!isVisible()) {
            return null;
        }
        return ResUtilKt.getString(R.string.__res_0x7f116e50);
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ffi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getLiveAuthorLabelStyle() == 2 && !z) {
            if (this.LIZJ == null) {
                C1693150u3K c1693150u3K = this.LIZLLL;
                if (c1693150u3K != null) {
                    dmtTextView = (DmtTextView) c1693150u3K.LIZ(R.id._12t_res_0x7f0ab648);
                } else {
                    dmtTextView = null;
                }
                this.LIZJ = dmtTextView;
            }
            DmtTextView dmtTextView2 = this.LIZJ;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
        } else {
            ViewUtils.LJIILIIL(this.LIZJ, 8);
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        if (aweme.getLiveAuthorLabelStyle() == 2 && i == 0 && !z) {
            if (this.LIZJ == null) {
                C1693150u3K c1693150u3K = this.LIZLLL;
                if (c1693150u3K != null) {
                    dmtTextView = (DmtTextView) c1693150u3K.LIZ(R.id._12t_res_0x7f0ab648);
                } else {
                    dmtTextView = null;
                }
                this.LIZJ = dmtTextView;
            }
            DmtTextView dmtTextView2 = this.LIZJ;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
        } else {
            ViewUtils.LJIILIIL(this.LIZJ, 8);
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }
}
