package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.effect.panel.view.XRStickerClearView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818700xJp implements InterfaceC1826480xWN {
    public XRStickerClearView LIZ;
    public C1818740xJt LIZIZ;

    @Override // X.InterfaceC1826480xWN
    public final int LJ() {
        return R.layout.__res_0x7f0d212f;
    }

    @Override // X.InterfaceC1826480xWN
    public final StyleView LIZ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zvs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (StyleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1826480xWN
    public final StyleTabLayout LIZJ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zvt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (StyleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1826480xWN
    public final ConstraintLayout LIZLLL(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zvr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1826480xWN
    public final InterfaceC1826330xW8 LIZIZ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        XRStickerClearView xRStickerClearView = this.LIZ;
        if (xRStickerClearView == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.lj0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            xRStickerClearView = new XRStickerClearView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            this.LIZ = xRStickerClearView;
            C1818740xJt c1818740xJt = this.LIZIZ;
            if (c1818740xJt != null) {
                xRStickerClearView.LIZIZ = c1818740xJt.LIZ;
                xRStickerClearView.LIZLLL = c1818740xJt.LIZLLL;
                c1818740xJt.LIZJ.getClass();
                xRStickerClearView.LIZJ = C1823090xQu.LIZ;
            }
        }
        return xRStickerClearView;
    }
}
