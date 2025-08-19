package X;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261601DXf extends AbstractC2261431DWo {
    public FrameLayout LIZJ;
    public C19PN LIZLLL;
    public C1693150u3K LJ;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final String LJJL() {
        String strLJJL;
        C19PN c19pn = this.LIZLLL;
        if (c19pn == null || (strLJJL = c19pn.LJJL()) == null) {
            return "";
        }
        return strLJJL;
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        if (!isVisible()) {
            return null;
        }
        return "热点";
    }

    public final void LIZLLL() {
        if (this.LIZJ == null) {
            C1693150u3K c1693150u3K = this.LJ;
            Intrinsics.checkNotNull(c1693150u3K);
            FrameLayout frameLayout = (FrameLayout) c1693150u3K.LIZ(R.id._4oo_res_0x7f0ac6f7);
            this.LIZJ = frameLayout;
            if (frameLayout != null) {
                IHotSpotFeedService.Companion.getClass();
                IHotSpotFeedService iHotSpotFeedService = C1331610keC.LIZIZ;
                FrameLayout frameLayout2 = this.LIZJ;
                Intrinsics.checkNotNull(frameLayout2);
                this.LIZLLL = iHotSpotFeedService.createHotSpotTopWidget(frameLayout2);
            }
        }
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4op_res_0x7f0ac6f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZJ.LIZ(aweme) && !z) {
            LIZLLL();
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null && this.LIZLLL != null) {
                ViewUtils.LJIILIIL(frameLayout, 0);
                C19PN c19pn = this.LIZLLL;
                Intrinsics.checkNotNull(c19pn);
                c19pn.bind(aweme);
            }
        }
        return isVisible();
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        ViewUtils.LJIILIIL(this.LIZJ, 8);
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZJ.LIZ(aweme) && i == 0 && !z) {
            LIZLLL();
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null && this.LIZLLL != null) {
                ViewUtils.LJIILIIL(frameLayout, 0);
                C19PN c19pn = this.LIZLLL;
                Intrinsics.checkNotNull(c19pn);
                c19pn.bind(aweme);
            }
        }
        return isVisible();
    }
}
