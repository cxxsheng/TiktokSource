package X;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YFC extends SearchCommonCommodityBar {
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFN LIZJ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d3155, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return new C0YFE((ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFM LIZLLL() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d3151, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new C875210YEy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YFC(FrameLayout container, View itemView) {
        super(container, itemView);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
