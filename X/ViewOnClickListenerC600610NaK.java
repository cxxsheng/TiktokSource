package X;

import Y.ACListenerS44S0100000_7;
import Y.ACListenerS51S0100000_14;
import Y.AObjectS152S0100000_14;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.entity.ECShopSellingPointDTO;
import com.bytedance.android.shopping.store.home.entity.ShopValueInfoItem;
import com.bytedance.android.shopping.store.home.entity.WelfareCorpLabelDTO;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.presenter.white.ShopInteraction;
import com.bytedance.android.shopping.store.home.view.ECShopMarqueeTextView;
import com.bytedance.android.shopping.store.home.view.ECStoreReputationViewNew;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC600610NaK extends ECShopBasePresenter implements View.OnClickListener {
    public ImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f1864t;
    public ECShopMarqueeTextView u;
    public boolean v;
    public ViewOnClickListenerC601260NbN w;
    public ECStoreReputationViewNew x;
    public boolean y;
    public final ArgbEvaluator z;

    public final void Q0() {
        boolean z;
        boolean z2;
        boolean z3;
        Map<String, ShopValueInfoItem> map;
        String str;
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
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        C598120NRf c598120NRf = d0().W;
        if (c598120NRf != null && c598120NRf.LJIIIZ()) {
            str = "a1.b0715.c722556";
        } else {
            str = "a1.b6269.c5887.d3193";
        }
        PageFinder pageFinderVia = PageFinder.via(getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str, pageFinderVia);
        ArrayList arrayList = new ArrayList(mapCreateReportParams.size());
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
        }
        Map<String, String> map3 = MapsKt__MapsKt.toMap(arrayList);
        Pair<String, String>[] pairArr = new Pair[10];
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
        eCStoreViewModelD0.doEventAction("store_experience_score_show", map3, pairArr);
    }

    public final void Z0() {
        boolean z;
        C0NXQ value;
        C600740NaX c600740NaXLIZJ;
        List<ECShopSellingPointDTO> listEmptyList;
        C600640NaN c600640NaN;
        C600640NaN c600640NaN2;
        boolean z2;
        boolean z3;
        Integer value2;
        Window window;
        ECStoreReputationViewNew eCStoreReputationViewNew;
        WelfareCorpLabelDTO welfareCorpLabelDTO;
        Integer value3 = d0().T1.getValue();
        if (value3 != null && value3.intValue() == 1 && !d0().i) {
            z = true;
        } else {
            z = false;
        }
        C0NXQ value4 = d0().f7288m.getValue();
        C600740NaX c600740NaXLIZLLL = null;
        if (value4 != null && (eCStoreReputationViewNew = this.x) != null) {
            C600620NaL c600620NaL = value4.LIZIZ;
            if (c600620NaL != null) {
                welfareCorpLabelDTO = c600620NaL.LJIIZILJ;
            } else {
                welfareCorpLabelDTO = null;
            }
            eCStoreReputationViewNew.LIZ(welfareCorpLabelDTO, z);
        }
        if ((!d0().Cl1() || !C0NV6.LIZ) && (value = d0().f7288m.getValue()) != null) {
            C600620NaL c600620NaL2 = value.LIZIZ;
            if (c600620NaL2 != null && (c600640NaN2 = c600620NaL2.LJIIL) != null) {
                c600740NaXLIZJ = c600640NaN2.LIZJ();
            } else {
                c600740NaXLIZJ = null;
            }
            C600620NaL c600620NaL3 = value.LIZIZ;
            if (c600620NaL3 != null && (c600640NaN = c600620NaL3.LJIIL) != null) {
                c600740NaXLIZLLL = c600640NaN.LIZLLL();
            }
            if (!z || c600740NaXLIZJ == null) {
                c600740NaXLIZJ = c600740NaXLIZLLL;
            }
            ECStoreReputationViewNew eCStoreReputationViewNew2 = this.x;
            if (eCStoreReputationViewNew2 != null) {
                C600620NaL c600620NaL4 = value.LIZIZ;
                if (c600620NaL4 == null || (listEmptyList = c600620NaL4.LJIILJJIL) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                eCStoreReputationViewNew2.LIZJ(listEmptyList, c600740NaXLIZJ);
            }
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("updateStatusBarColor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLiveExpanded:");
        sb.append(z);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (!z || (!d0().al1() && !d0().cl1())) {
            z2 = true;
        } else {
            z2 = false;
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity != null && (window = activityFindActivity.getWindow()) != null) {
            C346430DbK.LIZ.getClass();
            C346430DbK.LIZIZ(window, z2);
        }
        if (d0().al1() && (value2 = d0().T1.getValue()) != null && value2.intValue() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.g3x).view();
        if (z3) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("ec_shop_lottie_white_brand_live_inner.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        } else {
            lottieAnimationView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) getQuery().find(R.id.g3y).view();
        if (z3) {
            lottieAnimationView2.setVisibility(0);
            lottieAnimationView2.setAnimation("ec_shop_lottie_white_brand_live_outer.json");
            lottieAnimationView2.loop(true);
            lottieAnimationView2.playAnimation();
            return;
        }
        lottieAnimationView2.setVisibility(8);
    }

    public ViewOnClickListenerC600610NaK(Fragment fragment) {
        super(fragment);
        this.z = new ArgbEvaluator();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            M0(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC600610NaK.class.getName());
            M0(this, view);
        }
    }

    public final void Y0(int i) {
        TextView textView;
        ImageView imageView = this.r;
        if (imageView != null) {
            imageView.setColorFilter(i);
        }
        ImageView imageView2 = this.s;
        if (imageView2 != null) {
            imageView2.setColorFilter(i);
        }
        ImageView imageView3 = this.f1864t;
        if (imageView3 != null) {
            imageView3.setColorFilter(i);
        }
        ECShopMarqueeTextView eCShopMarqueeTextView = this.u;
        if (eCShopMarqueeTextView != null) {
            eCShopMarqueeTextView.setTextColor(i);
        }
        ECStoreReputationViewNew eCStoreReputationViewNew = this.x;
        if (eCStoreReputationViewNew != null && (textView = eCStoreReputationViewNew.d) != null) {
            textView.setTextColor(i);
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

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Window window;
        int i;
        ImageView imageView = (ImageView) getQuery().find(R.id.g4l).view();
        this.r = imageView;
        if (imageView != null) {
            if (e0()) {
                i = R.drawable.__res_0x7f085b28;
            } else {
                i = R.drawable.__res_0x7f085b27;
            }
            imageView.setImageResource(i);
        }
        ImageView imageView2 = this.r;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS51S0100000_14(this, 21));
        }
        ImageView imageView3 = (ImageView) getQuery().find(R.id.g4p).view();
        this.s = imageView3;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        d0().doEventAction("show_search", TuplesKt.to("enter_from", "search_store"));
        ImageView imageView4 = this.s;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS44S0100000_7(this, 70));
        }
        ImageView imageView5 = (ImageView) getQuery().find(R.id.g4o).view();
        this.f1864t = imageView5;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS51S0100000_14(this, 22));
        }
        this.x = (ECStoreReputationViewNew) getQuery().find(R.id.g4k).view();
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity != null && (window = activityFindActivity.getWindow()) != null) {
            C346430DbK.LIZ.getClass();
            C346430DbK.LIZIZ(window, true);
        }
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 185), false);
        d0().V1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 186), false);
        if (e0() && d0().Cl1()) {
            View view = getQuery().find(R.id.g30).view();
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = getQuery().find(R.id.g39).view();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = getQuery().find(R.id.g4g).view();
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = getQuery().find(R.id.g9s).view();
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = getQuery().find(R.id.g4p).view();
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = getQuery().find(R.id.g4o).view();
            if (view6 != null) {
                view6.setVisibility(8);
            }
            Y0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 187), false);
    }

    public static void M0(ViewOnClickListenerC600610NaK viewOnClickListenerC600610NaK, View v) {
        C600620NaL c600620NaL;
        Map<String, ShopValueInfoItem> map;
        ShopValueInfoItem shopValueInfoItem;
        C599710NXi c599710NXi;
        viewOnClickListenerC600610NaK.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId()) && !viewOnClickListenerC600610NaK.d0().f.isPreview()) {
            int id = v.getId();
            if (id == R.id.g39) {
                viewOnClickListenerC600610NaK.R0(v);
            } else if (id == R.id.g30 && viewOnClickListenerC600610NaK.getView().getAlpha() >= 0.5d) {
                C0NXQ value = viewOnClickListenerC600610NaK.d0().f7288m.getValue();
                if (value != null && (c599710NXi = value.LIZJ) != null && c599710NXi.LIZLLL) {
                    viewOnClickListenerC600610NaK.R0(v);
                } else {
                    String storeHomePageUrl = viewOnClickListenerC600610NaK.d0().f.getStoreHomePageUrl();
                    String strRelease = null;
                    if (storeHomePageUrl != null) {
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        QContext qContext = viewOnClickListenerC600610NaK.getQContext();
                        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                            fragmentActivityFindFragmentActivity = qContext.activity();
                        }
                        eCRouterService.openSchema(fragmentActivityFindFragmentActivity, storeHomePageUrl);
                    }
                    ECStoreViewModel eCStoreViewModelD0 = viewOnClickListenerC600610NaK.d0();
                    Pair<String, String>[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("shop_id", viewOnClickListenerC600610NaK.d0().f.getShopId());
                    pairArr[1] = TuplesKt.to("author_id", viewOnClickListenerC600610NaK.d0().f.getStoreAccountParam().getUserId());
                    pairArr[2] = TuplesKt.to("store_source_method", viewOnClickListenerC600610NaK.d0().f.getStoreSourceMethod());
                    pairArr[3] = TuplesKt.to("store_group_type", viewOnClickListenerC600610NaK.d0().f.getStoreGroupType());
                    pairArr[4] = TuplesKt.to("store_source_page", viewOnClickListenerC600610NaK.d0().f.getStoreSourcePage());
                    pairArr[5] = TuplesKt.to("follow_status", String.valueOf(viewOnClickListenerC600610NaK.d0().f.getFollowStatus()));
                    C0NXQ value2 = viewOnClickListenerC600610NaK.d0().f7288m.getValue();
                    if (value2 != null && (c600620NaL = value2.LIZIZ) != null && (map = c600620NaL.LJI) != null && (shopValueInfoItem = map.get("fans")) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(shopValueInfoItem.getNumberText());
                        sb.append(shopValueInfoItem.getSuffix());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    pairArr[6] = TuplesKt.to("fans_text", strRelease);
                    eCStoreViewModelD0.doEventAction("store_bind_author_click", pairArr);
                    viewOnClickListenerC600610NaK.S0("103");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC600610NaK.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.white.ECShopInfoFirstPresenter", "com_bytedance_android_shopping_store_home_presenter_white_ECShopInfoFirstPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void U0(ShopInteraction shopInteraction, Float f) {
        float fFloatValue;
        float fFloatValue2;
        boolean z;
        boolean z2 = true;
        if (e0()) {
            if (f != null) {
                fFloatValue2 = f.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            float fMax = Math.max(fFloatValue2 - 0.5f, 0.0f) * 2;
            if (fFloatValue2 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("hongrendian");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alphaValue");
            sb.append(fMax);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            View view = getQuery().find(R.id.g4g).view();
            if (view != null) {
                view.setAlpha(1 - fMax);
                if (z) {
                    view.setVisibility(8);
                } else {
                    view.setVisibility(0);
                }
            }
            View view2 = getQuery().find(R.id.g4p).view();
            if (view2 != null) {
                view2.setAlpha(fMax);
                if (z) {
                    view2.setVisibility(0);
                } else {
                    view2.setVisibility(8);
                }
            }
            View view3 = getQuery().find(R.id.g4o).view();
            if (view3 != null) {
                view3.setAlpha(fMax);
                if (z) {
                    view3.setVisibility(0);
                    return;
                } else {
                    view3.setVisibility(8);
                    return;
                }
            }
            return;
        }
        if (shopInteraction == ShopInteraction.INIT) {
            Integer value = d0().T1.getValue();
            if (value == null || value.intValue() != 0) {
                z2 = false;
            }
            if (z2) {
                View view4 = getQuery().find(R.id.g4s).view();
                if (view4 != null) {
                    view4.setVisibility(8);
                }
            } else {
                View view5 = getQuery().find(R.id.g30).view();
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                View view6 = getQuery().find(R.id.g39).view();
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                View view7 = getQuery().find(R.id.g4s).view();
                if (view7 != null) {
                    view7.setVisibility(0);
                }
            }
            View view8 = getQuery().find(R.id.g4g).view();
            if (view8 != null) {
                view8.setVisibility(8);
            }
            if (!this.y) {
                Y0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                return;
            }
            return;
        }
        if (shopInteraction != ShopInteraction.MEDIA_COLLAPSING) {
            return;
        }
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float fMax2 = Math.max(fFloatValue - 0.5f, 0.0f) * 2;
        View view9 = getQuery().find(R.id.g30).view();
        if (view9 != null) {
            view9.setAlpha(fMax2);
            view9.setVisibility(0);
        }
        View view10 = getQuery().find(R.id.g39).view();
        if (view10 != null) {
            view10.setAlpha(fMax2);
            view10.setVisibility(0);
        }
        if (!this.y) {
            return;
        }
        Object objEvaluate = this.z.evaluate(fFloatValue, -1, -15329245);
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        Y0(((Integer) objEvaluate).intValue());
    }
}
