package X;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YFB extends SearchCommonCommodityBar {
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFN LIZJ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d3155, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        final ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return new C0YFE(constraintLayout) { // from class: X.0YFD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(constraintLayout);
                Intrinsics.checkNotNullParameter(constraintLayout, "view");
            }

            @Override // X.C0YFE, X.C0YFN
            public final void LIZ(Aweme aweme, List<SearchCommodityAwemeExtra> list, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                Intrinsics.checkNotNullParameter(onBind, "onBind");
                super.LIZ(aweme, list, c874810YDk, itemMobParam, onClick, onBind);
                this.LIZIZ.setBackgroundResource(R.color.__res_0x7f0600f2);
                this.LIZJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.TextPrimary));
                this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f060198));
                this.LJFF.setImageResource(R.drawable.__res_0x7f08293a);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFM LIZLLL() throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d3151, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new C875210YEy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0YEz
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }

            @Override // X.C875210YEy, X.C0YFM
            public final void LIZ(Aweme aweme, SearchCommodityAwemeExtra searchCommodityAwemeExtra, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                Intrinsics.checkNotNullParameter(onBind, "onBind");
                super.LIZ(aweme, searchCommodityAwemeExtra, c874810YDk, itemMobParam, onClick, onBind);
                this.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.TextPrimary));
                this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f060198));
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YFB(FrameLayout container, View itemView) {
        super(container, itemView);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
