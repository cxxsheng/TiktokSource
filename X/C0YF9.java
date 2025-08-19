package X;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar;
import com.ss.android.ugc.aweme.discover.ui.live.commodity.SearchMultiCommodityStyle2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YF9, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YF9 extends SearchCommonCommodityBar {
    public final float LJI;

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFM LIZLLL() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d314f, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new C0YF1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFN LIZJ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d3154, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return new SearchMultiCommodityStyle2((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YF9(FrameLayout container, View itemView, float f) {
        super(container, itemView);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJI = f;
    }
}
