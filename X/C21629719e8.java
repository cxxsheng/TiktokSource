package X;

import Y.AObjectS177S0300000_27;
import Y.AObjectS205S0200000_44;
import Y.AObjectS65S1200000_27;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.19e8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21629719e8 extends ViewPager.SimpleOnPageChangeListener {
    public final /* synthetic */ C0LMC a;

    public C21629719e8(C0LMC c0lmc) {
        this.a = c0lmc;
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(final int i) {
        String str;
        C0LML c0lml = this.a.s;
        if (c0lml != null) {
            c0lml.onPageSelected(i);
        }
        C0LMC c0lmc = this.a;
        if (c0lmc.mAdapter != null) {
            if (c0lmc.LLLLZLLLI()) {
                final String eventType = this.a.param.getEventType();
                final Aweme item = this.a.mAdapter.getItem(i);
                final int pageType = this.a.getPageType();
                final String tabName = this.a.param.getTabName();
                final String adExtraData = SearchAdDataService.LJI().getAdExtraData(item.getAid());
                MobClickHelper.getExecutorService().execute(new Runnable(item, eventType, pageType, tabName, i, adExtraData) { // from class: X.19e9
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Aweme a;
                    public final /* synthetic */ String b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ int d;
                    public final /* synthetic */ String e;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        if (this.a.getIsForcePlaced()) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
                        showVideoMetricsEvent.LIZJ = this.b;
                        showVideoMetricsEvent.LJIJJLI(this.c, this.a);
                        showVideoMetricsEvent.LJJIJLIJ = String.valueOf(this.d + 1);
                        showVideoMetricsEvent.LJJIIJ = "full";
                        showVideoMetricsEvent.LJJJJIZL = str2;
                        String str3 = this.e;
                        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                        showVideoMetricsEvent.LJ("ad_extra_data", str3, c8398039t);
                        showVideoMetricsEvent.LJ("sub_tab_type", this.f.a.param.getSubTabType(), c8398039t);
                        AwemePaasTargetUtilsKt.call(new AObjectS65S1200000_27(this.a, showVideoMetricsEvent, this.b, 1));
                        this.f.a.LLLLJ().LJJLIIIJ(showVideoMetricsEvent.LJIILIIL, "client_show");
                        C0LMC c0lmc2 = this.f.a;
                        Aweme aweme = this.a;
                        c0lmc2.getClass();
                        if (!aweme.isLive()) {
                            showVideoMetricsEvent.post();
                        } else {
                            AwemePaasTargetUtilsKt.call(new AObjectS205S0200000_44(c0lmc2, showVideoMetricsEvent, 3));
                        }
                    }

                    {
                        this.d = i;
                        this.e = adExtraData;
                    }
                });
                return;
            }
            Aweme item2 = this.a.mAdapter.getItem(i);
            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
            ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
            showVideoMetricsEvent.LIZJ = this.a.param.getEventType();
            showVideoMetricsEvent.LJIJJLI(this.a.getPageType(), this.a.mAdapter.getItem(i));
            this.a.param.getTabName();
            showVideoMetricsEvent.LJJIJLIJ = String.valueOf(i + 1);
            showVideoMetricsEvent.LJJIIJ = "full";
            if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(item2)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            showVideoMetricsEvent.LJJJJI = str;
            showVideoMetricsEvent.LJJJJ = iNearbyServiceLIZIZ.getCurrentCityCode();
            String adExtraData2 = SearchAdDataService.LJI().getAdExtraData(this.a.mAdapter.getItem(i).getAid());
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            showVideoMetricsEvent.LJ("ad_extra_data", adExtraData2, c8398039t);
            showVideoMetricsEvent.LJ("sub_tab_type", this.a.param.getSubTabType(), c8398039t);
            AwemePaasTargetUtilsKt.call(new AObjectS177S0300000_27(item2, showVideoMetricsEvent, this, 1));
            this.a.LLLLJ().LJJLIIIJ(showVideoMetricsEvent.LJIILIIL, "client_show");
            C0LMC c0lmc2 = this.a;
            c0lmc2.getClass();
            if (!item2.isLive()) {
                showVideoMetricsEvent.post();
            } else {
                AwemePaasTargetUtilsKt.call(new AObjectS205S0200000_44(c0lmc2, showVideoMetricsEvent, 3));
            }
        }
    }
}
