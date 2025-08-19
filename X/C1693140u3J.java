package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693140u3J extends AbstractC2261431DWo {
    public DuxTextView LIZJ;
    public C1693150u3K LIZLLL;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DuxTextView duxTextView;
        CharSequence text;
        if (!isVisible() || (duxTextView = this.LIZJ) == null || (text = duxTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1yc_res_0x7f0ab597);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if ((!CoCreatorUtils.LIZJ(aweme).isEmpty()) && !z && SettingsManager.getInstance().getBooleanValue("cocreate_profile_anchor", true)) {
            if (this.LIZJ == null) {
                C1693150u3K c1693150u3K = this.LIZLLL;
                if (c1693150u3K != null) {
                    duxTextView = (DuxTextView) c1693150u3K.LIZ(R.id._1ya_res_0x7f0ab595);
                } else {
                    duxTextView = null;
                }
                this.LIZJ = duxTextView;
            }
            DuxTextView duxTextView2 = this.LIZJ;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZJ);
        } else {
            LIZJ(12, this.LIZJ);
        }
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if ((!CoCreatorUtils.LIZJ(aweme).isEmpty()) && !z && SettingsManager.getInstance().getBooleanValue("cocreate_profile_anchor", true)) {
            if (this.LIZJ == null) {
                C1693150u3K c1693150u3K = this.LIZLLL;
                if (c1693150u3K != null) {
                    duxTextView = (DuxTextView) c1693150u3K.LIZ(R.id._1ya_res_0x7f0ab595);
                } else {
                    duxTextView = null;
                }
                this.LIZJ = duxTextView;
            }
            DuxTextView duxTextView2 = this.LIZJ;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
        }
        if (LIZIZ()) {
            LIZJ(14, this.LIZJ);
        } else {
            LIZJ(12, this.LIZJ);
        }
        return isVisible();
    }
}
