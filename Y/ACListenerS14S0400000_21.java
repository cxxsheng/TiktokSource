package Y;

import X.C0XNL;
import X.C0YGE;
import X.C1178580gfN;
import X.C1184410gom;
import X.C1554270qRK;
import X.C1972707hK;
import X.C8398039t;
import X.C877410YNk;
import X.C878480YRn;
import X.C930390aD4;
import X.InterfaceC1992507kW;
import X.ViewOnClickListenerC878510YRq;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.commercialize.model.UrlConfig;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.metrics.ShootEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACListenerS14S0400000_21 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS14S0400000_21 aCListenerS14S0400000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS14S0400000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0400000_21.class.getName());
            LIZ$0(aCListenerS14S0400000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS14S0400000_21 aCListenerS14S0400000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS14S0400000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0400000_21.class.getName());
            LIZ$1(aCListenerS14S0400000_21, view);
        }
    }

    public static final void onClick$2(ACListenerS14S0400000_21 aCListenerS14S0400000_21, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS14S0400000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0400000_21.class.getName());
            LIZ$2(aCListenerS14S0400000_21, view);
        }
    }

    public static final void onClick$3(ACListenerS14S0400000_21 aCListenerS14S0400000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS14S0400000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0400000_21.class.getName());
            LIZ$3(aCListenerS14S0400000_21, view);
        }
    }

    public static void LIZ$2(ACListenerS14S0400000_21 aCListenerS14S0400000_21, View view) throws Resources.NotFoundException {
        String simpleName;
        C878480YRn c878480YRn = (C878480YRn) aCListenerS14S0400000_21.l0;
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq = c878480YRn.b;
        if (viewOnClickListenerC878510YRq == null || !viewOnClickListenerC878510YRq.e.i) {
            if (viewOnClickListenerC878510YRq != null) {
                FragmentActivity context = c878480YRn.a;
                Music music = (Music) aCListenerS14S0400000_21.l1;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCListenerS14S0400000_21.l2);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(music, "music");
                viewOnClickListenerC878510YRq.e.bl1(context, music, viewOnClickListenerC878510YRq.g, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            MusicAladdinMobHelper musicAladdinMobHelperH2 = ((C878480YRn) aCListenerS14S0400000_21.l0).h2();
            Music music2 = (Music) aCListenerS14S0400000_21.l1;
            View itemView = ((C878480YRn) aCListenerS14S0400000_21.l0).itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            musicAladdinMobHelperH2.Yk1(music2, C1184410gom.LIZ(itemView), "click_use_music");
            MusicAladdinMobHelper musicAladdinMobHelperH22 = ((C878480YRn) aCListenerS14S0400000_21.l0).h2();
            Music music3 = (Music) aCListenerS14S0400000_21.l1;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCListenerS14S0400000_21.l2);
            SearchEnterParam searchEnterParam = (SearchEnterParam) aCListenerS14S0400000_21.l3;
            musicAladdinMobHelperH22.getClass();
            Intrinsics.checkNotNullParameter(music3, "music");
            ShootEvent shootEvent = new ShootEvent();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            shootEvent.LJIJJLI = music3.getMid();
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 != null) {
                shootEvent.LIZLLL("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            }
            if (searchEnterParam != null) {
                shootEvent.LIZLLL("last_group_id", searchEnterParam.getGroupId());
            }
            shootEvent.LIZLLL("music_selected_from", "search_add");
            shootEvent.LJJIJIIJIL = "click_search_result";
            shootEvent.LJJIJIIJI = "general_search";
            shootEvent.LJIJJ = "search_music";
            shootEvent.LJJIIJZLJL = string;
            shootEvent.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0400000_21.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMusicListViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMusicListViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS14S0400000_21 r22, android.view.View r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS14S0400000_21.LIZ$0(Y.ACListenerS14S0400000_21, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS14S0400000_21 r22, android.view.View r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS14S0400000_21.LIZ$1(Y.ACListenerS14S0400000_21, android.view.View):void");
    }

    public static void LIZ$3(ACListenerS14S0400000_21 aCListenerS14S0400000_21, View view) {
        String mpUrl;
        String openUrl;
        String webUrl;
        String logExtra;
        Long lValueOf;
        String str;
        String strLJ;
        String strLJFF;
        String logExtra2;
        String strLJ2;
        UrlModel clickTrackUrlList;
        List<String> urlList;
        Long lValueOf2;
        String logExtra3;
        String logExtra4;
        String strLJFF2;
        String logExtra5;
        String logExtra6;
        String logExtra7;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str2;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        String logExtra8;
        aCListenerS14S0400000_21.getClass();
        C1554270qRK c1554270qRK = new C1554270qRK();
        UrlConfig url = ((AdPopConfig) aCListenerS14S0400000_21.l0).getUrl();
        String simpleName = null;
        if (url != null) {
            mpUrl = url.getMpUrl();
        } else {
            mpUrl = null;
        }
        c1554270qRK.LJIILLIIL(mpUrl);
        UrlConfig url2 = ((AdPopConfig) aCListenerS14S0400000_21.l0).getUrl();
        if (url2 != null) {
            openUrl = url2.getOpenUrl();
        } else {
            openUrl = null;
        }
        c1554270qRK.LJIJ(openUrl);
        UrlConfig url3 = ((AdPopConfig) aCListenerS14S0400000_21.l0).getUrl();
        if (url3 != null) {
            webUrl = url3.getWebUrl();
        } else {
            webUrl = null;
        }
        c1554270qRK.LJJIFFI(webUrl);
        AdPopConfig adPopConfig = (AdPopConfig) aCListenerS14S0400000_21.l1;
        if (adPopConfig != null) {
            logExtra = adPopConfig.getLogExtra();
        } else {
            logExtra = null;
        }
        c1554270qRK.LJIILL(logExtra);
        AdPopConfig adPopConfig2 = (AdPopConfig) aCListenerS14S0400000_21.l1;
        if (adPopConfig2 != null && (logExtra8 = adPopConfig2.getLogExtra()) != null) {
            lValueOf = Long.valueOf(C877410YNk.LIZLLL(logExtra8));
        } else {
            lValueOf = null;
        }
        c1554270qRK.LJI(NullableExtensionsKt.LIZIZ(lValueOf));
        C0YGE c0ygeLIZLLL = CommercialFlowFeedDependImpl.LIZ().LIZLLL(c1554270qRK.LIZ, (Context) aCListenerS14S0400000_21.l2);
        if (c0ygeLIZLLL != null) {
            c0ygeLIZLLL.execute();
        }
        String str3 = "";
        ((SearchAdPopHelper) aCListenerS14S0400000_21.l3).al1("click", "");
        SearchAdPopHelper searchAdPopHelper = (SearchAdPopHelper) aCListenerS14S0400000_21.l3;
        searchAdPopHelper.getClass();
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ2.LIZ) == null) {
            str = "";
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
        if (iSearchCommonMobParamProviderLIZ2 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ2.LIZ()) != null && (str2 = searchCommonMobParamLIZ.LIZIZ) != null) {
            str3 = str2;
        }
        String strLJFF3 = C1972707hK.LIZ.LJFF(str);
        ItemMobParam.LJLIL.getClass();
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(new ItemMobParam());
        searchResultClickMobEvent.LJLLI("0");
        searchResultClickMobEvent.LJZ("brand_ad_ecom");
        searchResultClickMobEvent.LJJLIIIJL(strLJFF3);
        searchResultClickMobEvent.LJJLIIIJ(str);
        searchResultClickMobEvent.LJJLL(str);
        searchResultClickMobEvent.LJJZ(str3);
        searchResultClickMobEvent.LJJLIIJ(0);
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        searchResultClickMobEvent.LJJI("button_type", "click_piece");
        AdPopConfig adPopConfig3 = searchAdPopHelper.b;
        if (adPopConfig3 != null && (logExtra7 = adPopConfig3.getLogExtra()) != null) {
            strLJ = C877410YNk.LJ(logExtra7);
        } else {
            strLJ = null;
        }
        searchResultClickMobEvent.LJLI(strLJ);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultClickMobEvent.LJ("result_source", "ad", c8398039t);
        AdPopConfig adPopConfig4 = searchAdPopHelper.b;
        if (adPopConfig4 != null && (logExtra6 = adPopConfig4.getLogExtra()) != null) {
            strLJFF = C877410YNk.LJFF(logExtra6);
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            AdPopConfig adPopConfig5 = searchAdPopHelper.b;
            if (adPopConfig5 != null && (logExtra5 = adPopConfig5.getLogExtra()) != null) {
                strLJFF2 = C877410YNk.LJFF(logExtra5);
            } else {
                strLJFF2 = null;
            }
            searchResultClickMobEvent.LIZLLL("live_id", strLJFF2);
        }
        AdPopConfig adPopConfig6 = searchAdPopHelper.b;
        if (adPopConfig6 != null) {
            logExtra2 = adPopConfig6.getLogExtra();
        } else {
            logExtra2 = null;
        }
        searchResultClickMobEvent.LJ("log_extra", logExtra2, c8398039t);
        AdPopConfig adPopConfig7 = searchAdPopHelper.b;
        if (adPopConfig7 != null && (logExtra4 = adPopConfig7.getLogExtra()) != null) {
            strLJ2 = C877410YNk.LJ(logExtra4);
        } else {
            strLJ2 = null;
        }
        searchResultClickMobEvent.LJ("value", strLJ2, c8398039t);
        searchResultClickMobEvent.post();
        if (((AdPopConfig) aCListenerS14S0400000_21.l0).getClickTrackUrlList() != null && (clickTrackUrlList = ((AdPopConfig) aCListenerS14S0400000_21.l0).getClickTrackUrlList()) != null && (urlList = clickTrackUrlList.getUrlList()) != null && !urlList.isEmpty()) {
            ISendTrackService.LIZ.getClass();
            ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
            UrlModel clickTrackUrlList2 = ((AdPopConfig) aCListenerS14S0400000_21.l0).getClickTrackUrlList();
            AdPopConfig adPopConfig8 = (AdPopConfig) aCListenerS14S0400000_21.l1;
            if (adPopConfig8 != null && (logExtra3 = adPopConfig8.getLogExtra()) != null) {
                lValueOf2 = Long.valueOf(C877410YNk.LIZLLL(logExtra3));
            } else {
                lValueOf2 = null;
            }
            iSendTrackServiceLIZ.LIZ("click", clickTrackUrlList2, lValueOf2, ((AdPopConfig) aCListenerS14S0400000_21.l0).getLogExtra());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0400000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.adpop.SearchAdPopHelper$bind$1$2", "com_ss_android_ugc_aweme_helper_adpop_SearchAdPopHelper$bind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS14S0400000_21(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
