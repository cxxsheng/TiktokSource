package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXE, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXE extends AbstractC2261431DWo {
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_s_res_0x7f0ab801);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public final void LIZLLL(Aweme aweme) {
        DuxTextView duxTextView;
        if (this.LIZJ == null) {
            C1693150u3K c1693150u3K = this.LIZLLL;
            String outsideDesc = null;
            if (c1693150u3K != null) {
                duxTextView = (DuxTextView) c1693150u3K.LIZ(R.id._1_r_res_0x7f0ab800);
            } else {
                duxTextView = null;
            }
            this.LIZJ = duxTextView;
            if (duxTextView != null) {
                CreatorDiagnoseSturct creatorDiagnoseSturct = aweme.creatorDiagnose;
                if (creatorDiagnoseSturct != null) {
                    outsideDesc = creatorDiagnoseSturct.getOutsideDesc();
                }
                duxTextView.setText(outsideDesc);
            }
        }
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        if (ProfileAwemeExtKt.LIZIZ(aweme, true) == null && PhotosService.LIZIZ.LJJJJL(aweme) && (!z)) {
            LIZLLL(aweme);
            DuxTextView duxTextView = this.LIZJ;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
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
        if (ProfileAwemeExtKt.LIZIZ(aweme, true) == null && PhotosService.LIZIZ.LJJJJL(aweme) && (!z)) {
            LIZLLL(aweme);
            DuxTextView duxTextView = this.LIZJ;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
        }
        LIZJ(12, this.LIZJ);
        return isVisible();
    }
}
