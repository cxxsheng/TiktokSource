package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGF, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YGF extends C0YJO implements InterfaceC872890Y6a, View.OnClickListener {
    public static final /* synthetic */ int z = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> w;
    public final InterfaceC872300Y3t x;
    public AwemeRawAd y;

    public InterfaceC872300Y3t J2() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.y, "othershow", null);
        c19818112ZcLJ.LIZLLL("image", "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String microAppUrl;
        String openUrl;
        String webUrl;
        ViewEventTracker.onViewClick(view);
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        AwemeRawAd awemeRawAd = this.y;
        if (awemeRawAd != null) {
            microAppUrl = awemeRawAd.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        String strLIZ = C1678580tfp.LIZ(microAppUrl, C1178790gfi.LIZ(J2().getContext()));
        C1554270qRK c1554270qRK = new C1554270qRK();
        AwemeRawAd awemeRawAd2 = this.y;
        if (awemeRawAd2 != null) {
            openUrl = awemeRawAd2.getOpenUrl();
        } else {
            openUrl = null;
        }
        c1554270qRK.LJIJ(openUrl);
        AwemeRawAd awemeRawAd3 = this.y;
        if (awemeRawAd3 != null) {
            webUrl = awemeRawAd3.getWebUrl();
        } else {
            webUrl = null;
        }
        c1554270qRK.LJJIFFI(webUrl);
        c1554270qRK.LJIILLIIL(strLIZ);
        C0YGE c0ygeLIZLLL = CommercialFlowFeedDependImpl.LIZ().LIZLLL(c1554270qRK.LIZ, getContext());
        if (c0ygeLIZLLL != null) {
            c0ygeLIZLLL.execute();
        }
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.y, "otherclick", null);
        c19818112ZcLJ.LIZLLL("image", "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        AwemeRawAd awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
        this.y = awemeRawAd;
        C0YG4.LJI(awemeRawAd, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wsh));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YGF(View itemView, Function2 function2, InterfaceC872300Y3t provider, String searchEnterFrom) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        this.w = function2;
        this.x = provider;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
    }
}
