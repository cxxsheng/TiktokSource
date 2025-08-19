package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.entity.ShopValueInfoItem;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.view.ECShopMarqueeTextView;
import com.bytedance.android.shopping.store.home.view.ECStoreXzgLevelView;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC600600NaJ extends ECShopBasePresenter implements View.OnClickListener {
    public ECShopMarqueeTextView r;
    public ECStoreXzgLevelView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f1863t;
    public ViewGroup u;
    public int v;
    public int w;
    public boolean x;
    public View y;
    public boolean z;

    public final int Q0() {
        if (this.z) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF");
    }

    public ViewOnClickListenerC600600NaJ(Fragment fragment) {
        super(fragment);
        this.v = -1;
        this.w = -1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            M0(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC600600NaJ.class.getName());
            M0(this, view);
        }
    }

    public final void R0(View view) {
        String str;
        String str2;
        if (view.getAlpha() < 0.5d || Intrinsics.areEqual(d0().f.getStoreV3UIParam().getHideDetailEntry(), Boolean.TRUE)) {
            return;
        }
        String storeDetailUrl = d0().f.getStoreDetailUrl();
        if (storeDetailUrl != null) {
            C598120NRf c598120NRf = d0().W;
            if (c598120NRf != null && c598120NRf.LJIIIZ()) {
                str2 = "a1.b0715.c722556";
            } else {
                str2 = "a1.b6269.c5887.d3193";
            }
            PageFinder pageFinderVia = PageFinder.via(this.a);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strLIZ = C605970Niy.LIZ(null, pageFinderVia, storeDetailUrl, str2);
            if (strLIZ == null) {
                return;
            } else {
                F0(strLIZ);
            }
        }
        if (view.getId() == R.id.g39) {
            str = "105";
        } else {
            str = "";
        }
        S0(str);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.s = (ECStoreXzgLevelView) getQuery().find(R.id.g9_).view();
        ViewParent parent = getView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.u = (ViewGroup) parent;
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 122), false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 123), false);
        d0().T1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 124), false);
    }

    public final void S0(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        Map<String, ShopValueInfoItem> map;
        String strRelease;
        String strRelease2;
        String strRelease3;
        Double score;
        C600620NaL c600620NaL;
        C600780Nab c600780Nab;
        C600620NaL c600620NaL2;
        AuthorReputationVO authorReputationVO;
        ShopValueInfoItem shopValueInfoItem;
        ShopValueInfoItem shopValueInfoItem2;
        ShopValueInfoItem shopValueInfoItem3;
        C600620NaL c600620NaL3;
        Map<String, String> map2;
        C599710NXi c599710NXi;
        C0NXQ value = d0().f7288m.getValue();
        if (value != null && (c599710NXi = value.LIZJ) != null && !c599710NXi.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        C0NXQ value2 = d0().f7288m.getValue();
        Integer numLJ = null;
        if (value2 != null && value2.LIZLLL != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0NXQ value3 = d0().f7288m.getValue();
        if (value3 != null && (map2 = value3.LJIIL) != null && map2.get("is_flagship") != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0NXQ value4 = d0().f7288m.getValue();
        if (value4 != null && (c600620NaL3 = value4.LIZIZ) != null) {
            map = c600620NaL3.LJI;
        } else {
            map = null;
        }
        ECStoreViewModel eCStoreViewModelD0 = d0();
        Pair<String, String>[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("enter_from", "store_page");
        pairArr[1] = TuplesKt.to("page_name", "store_page");
        pairArr[2] = TuplesKt.to("is_shop_bind_author", String.valueOf(z));
        String str2 = "";
        if (map != null && (shopValueInfoItem3 = map.get("fans")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(shopValueInfoItem3.getNumberText());
            String suffix = shopValueInfoItem3.getSuffix();
            if (suffix == null) {
                suffix = "";
            }
            sb.append(suffix);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        pairArr[3] = TuplesKt.to("fans_cnt", strRelease);
        if (map != null && (shopValueInfoItem2 = map.get("sales")) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(shopValueInfoItem2.getNumberText());
            String suffix2 = shopValueInfoItem2.getSuffix();
            if (suffix2 == null) {
                suffix2 = "";
            }
            sb2.append(suffix2);
            strRelease2 = StringBuilderCache.release(sb2);
        } else {
            strRelease2 = null;
        }
        pairArr[4] = TuplesKt.to("sale_cnt", strRelease2);
        if (map != null && (shopValueInfoItem = map.get("works")) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(shopValueInfoItem.getNumberText());
            String suffix3 = shopValueInfoItem.getSuffix();
            if (suffix3 != null) {
                str2 = suffix3;
            }
            sb3.append(str2);
            strRelease3 = StringBuilderCache.release(sb3);
        } else {
            strRelease3 = null;
        }
        pairArr[5] = TuplesKt.to("works_cnt", strRelease3);
        pairArr[6] = TuplesKt.to("is_flagship", String.valueOf(z3));
        C0NXQ value5 = d0().f7288m.getValue();
        if (value5 != null && (c600620NaL2 = value5.LIZIZ) != null && (authorReputationVO = c600620NaL2.LJ) != null) {
            score = authorReputationVO.getScore();
        } else {
            score = null;
        }
        pairArr[7] = TuplesKt.to("experience_score", String.valueOf(score));
        C0NXQ value6 = d0().f7288m.getValue();
        if (value6 != null && (c600620NaL = value6.LIZIZ) != null && (c600780Nab = c600620NaL.LJIIJ) != null) {
            numLJ = c600780Nab.LJ();
        }
        pairArr[8] = TuplesKt.to("shop_level", String.valueOf(numLJ));
        pairArr[9] = TuplesKt.to("is_shop_list", String.valueOf(z2));
        pairArr[10] = TuplesKt.to("click_area", str);
        eCStoreViewModelD0.doEventAction("store_experience_score_click", pairArr);
    }

    public static void M0(ViewOnClickListenerC600600NaJ viewOnClickListenerC600600NaJ, View v) {
        C600620NaL c600620NaL;
        Map<String, ShopValueInfoItem> map;
        ShopValueInfoItem shopValueInfoItem;
        C599710NXi c599710NXi;
        viewOnClickListenerC600600NaJ.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId()) && !viewOnClickListenerC600600NaJ.d0().f.isPreview()) {
            int id = v.getId();
            if (id == R.id.g39) {
                viewOnClickListenerC600600NaJ.R0(v);
            } else if (id == R.id.g3z && viewOnClickListenerC600600NaJ.getView().getAlpha() >= 0.5d) {
                C0NXQ value = viewOnClickListenerC600600NaJ.d0().f7288m.getValue();
                if (value != null && (c599710NXi = value.LIZJ) != null && c599710NXi.LIZLLL) {
                    viewOnClickListenerC600600NaJ.R0(v);
                } else {
                    String storeHomePageUrl = viewOnClickListenerC600600NaJ.d0().f.getStoreHomePageUrl();
                    String strRelease = null;
                    if (storeHomePageUrl != null) {
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        QContext qContext = viewOnClickListenerC600600NaJ.getQContext();
                        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                            fragmentActivityFindFragmentActivity = qContext.activity();
                        }
                        eCRouterService.openSchema(fragmentActivityFindFragmentActivity, storeHomePageUrl);
                    }
                    ECStoreViewModel eCStoreViewModelD0 = viewOnClickListenerC600600NaJ.d0();
                    Pair<String, String>[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("shop_id", viewOnClickListenerC600600NaJ.d0().f.getShopId());
                    pairArr[1] = TuplesKt.to("author_id", viewOnClickListenerC600600NaJ.d0().f.getStoreAccountParam().getUserId());
                    pairArr[2] = TuplesKt.to("store_source_method", viewOnClickListenerC600600NaJ.d0().f.getStoreSourceMethod());
                    pairArr[3] = TuplesKt.to("store_group_type", viewOnClickListenerC600600NaJ.d0().f.getStoreGroupType());
                    pairArr[4] = TuplesKt.to("store_source_page", viewOnClickListenerC600600NaJ.d0().f.getStoreSourcePage());
                    pairArr[5] = TuplesKt.to("follow_status", String.valueOf(viewOnClickListenerC600600NaJ.d0().f.getFollowStatus()));
                    C0NXQ value2 = viewOnClickListenerC600600NaJ.d0().f7288m.getValue();
                    if (value2 != null && (c600620NaL = value2.LIZIZ) != null && (map = c600620NaL.LJI) != null && (shopValueInfoItem = map.get("fans")) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(shopValueInfoItem.getNumberText());
                        sb.append(shopValueInfoItem.getSuffix());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    pairArr[6] = TuplesKt.to("fans_text", strRelease);
                    eCStoreViewModelD0.doEventAction("store_bind_author_click", pairArr);
                    viewOnClickListenerC600600NaJ.S0("103");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC600600NaJ.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.kol.ECShopMiddleInfoPresenter", "com_bytedance_android_shopping_store_home_presenter_kol_ECShopMiddleInfoPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
