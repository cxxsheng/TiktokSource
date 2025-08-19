package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YGD extends C0Y6Z implements View.OnClickListener {
    public static final /* synthetic */ int f = 0;
    public final boolean d;
    public AwemeRawAd e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            i2(this, view);
        } else {
            OperateMonitor.onClick(view, C0YGD.class.getName());
            i2(this, view);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.e, "othershow", null);
        c19818112ZcLJ.LIZLLL("image", "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YGD(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
    }

    @Override // X.C0Y6Z
    public final void h2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.e = searchAggregateCommodity.getAwemeRawAd();
    }

    public static void i2(C0YGD c0ygd, View view) {
        String microAppUrl;
        String openUrl;
        String webUrl;
        c0ygd.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            AwemeRawAd awemeRawAd = c0ygd.e;
            if (awemeRawAd != null) {
                microAppUrl = awemeRawAd.getMicroAppUrl();
            } else {
                microAppUrl = null;
            }
            String strLIZ = C1678580tfp.LIZ(microAppUrl, c0ygd.d);
            C1554270qRK c1554270qRK = new C1554270qRK();
            AwemeRawAd awemeRawAd2 = c0ygd.e;
            if (awemeRawAd2 != null) {
                openUrl = awemeRawAd2.getOpenUrl();
            } else {
                openUrl = null;
            }
            c1554270qRK.LJIJ(openUrl);
            AwemeRawAd awemeRawAd3 = c0ygd.e;
            if (awemeRawAd3 != null) {
                webUrl = awemeRawAd3.getWebUrl();
            } else {
                webUrl = null;
            }
            c1554270qRK.LJJIFFI(webUrl);
            c1554270qRK.LJIILLIIL(strLIZ);
            C0YGE c0ygeLIZLLL = CommercialFlowFeedDependImpl.LIZ().LIZLLL(c1554270qRK.LIZ, c0ygd.getContext());
            if (c0ygeLIZLLL != null) {
                c0ygeLIZLLL.execute();
            }
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", c0ygd.e, "otherclick", null);
            c19818112ZcLJ.LIZLLL("image", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0ygd.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sup8.hol.SearchAdCommodityBrandBannerViewHolder", "com_ss_android_ugc_aweme_super_brand_holder_SearchAdCommodityBrandBannerViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
