package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.module.player.extension.SearchFeedParam;
import com.ss.android.ugc.aweme.base.module.player.extension.SearchMobExtension;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.model.SearchCommonDetailModel;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.detail.operators.SearchMixCommerceExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.JsonUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchEnterDetailFeedAnimOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGoodsInnerVideoExperiment;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx;
import com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YDE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDE {
    public View LIZ;
    public JSONObject LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public List<? extends Aweme> LIZLLL;
    public int LJ = -1;
    public String LJFF;
    public Integer LJI;
    public List<? extends C0YEH> LJII;
    public String LJIIIIZZ;
    public VideoViewLocation LJIIIZ;
    public boolean LJIIJ;
    public ItemMobParam LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Boolean LJIILL;
    public C0YDF LJIILLIIL;

    public final void LIZ(Function2<? super Bundle, ? super C0YDE, Unit> function2) {
        String strOptString;
        int iIntValue;
        Aweme aweme;
        Bundle bundleLIZIZ;
        String str;
        Object objOpt;
        IPlayerManager iPlayerManager;
        SearchVideoDataProvider dataProvider;
        int iIntValue2;
        Context context;
        Activity activityByContext;
        Integer numValueOf;
        JSONObject jSONObjectOptJSONObject;
        List<? extends C0YEH> list;
        Aweme aweme2;
        ArrayList arrayList;
        int iIndexOf;
        String aid;
        SearchJumpDetailTools.LIZ.getClass();
        List<? extends Aweme> list2 = this.LIZLLL;
        if (list2 != null && list2.size() != 0) {
            Lazy lazy = SearchTools.LIZ;
            Context contextLJIIIZ = SearchTools.LJIIIZ(this.LIZ);
            if (contextLJIIIZ == null) {
                contextLJIIIZ = SearchTools.LIZIZ();
            }
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(contextLJIIIZ);
            if (C21629519e6.LJJJ(this.LIZLLL)) {
                List<? extends Aweme> list3 = this.LIZLLL;
                if (list3 != null) {
                    aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list3, this.LJ);
                } else {
                    aweme2 = null;
                }
                List<? extends Aweme> list4 = this.LIZLLL;
                if (list4 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : list4) {
                        Aweme aweme3 = (Aweme) obj;
                        String aid2 = aweme3.getAid();
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        if (!Intrinsics.areEqual(aid2, aid) || (aweme2 != null && aweme3.getAwemeType() == aweme2.getAwemeType())) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                this.LIZLLL = arrayList;
                if (arrayList != null) {
                    iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) arrayList, aweme2);
                } else {
                    iIndexOf = 0;
                }
                this.LJ = iIndexOf;
            }
            SearchCommonDetailModel searchCommonDetailModel = new SearchCommonDetailModel(this.LIZLLL, this.LJII);
            C562600LvD.LIZ = searchCommonDetailModel;
            if (((Boolean) SearchGoodsInnerVideoExperiment.LIZ.getValue()).booleanValue() && (list = this.LJII) != null) {
                Iterator<? extends C0YEH> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next() instanceof C0YD6) {
                            detailFeedRouterBuildRoute.dataExtension(SearchMixCommerceExtension.class, searchCommonDetailModel);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            C878160YQh.LIZ.LIZ(this.LJIIJJI);
            View view = this.LIZ;
            if (view != null && !Intrinsics.areEqual(this.LJIILJJIL, "system")) {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                detailFeedRouterBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            }
            Bundle bundle = new Bundle();
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("search_params")) != null) {
                strOptString = jSONObjectOptJSONObject.optString("enter_from");
            } else {
                strOptString = null;
            }
            if (!Intrinsics.areEqual(strOptString, "search_order_center") && !Intrinsics.areEqual(strOptString, "search_ecommerce")) {
                bundle.putString("previous_page", "general_search");
                bundle.putString("refer", "general_search");
            } else {
                bundle.putString("previous_page", strOptString);
                bundle.putString("refer", strOptString);
            }
            bundle.putString("video_from", "from_search_common");
            bundle.putInt("page_type", 9);
            if (this.LJIIJ) {
                bundle.putBoolean("videodetail_watched_monitor", true);
                bundle.putInt("adater_hash_code", C0YQR.LIZ);
            }
            if (!TextUtils.equals(this.LJIIIIZZ, "general_stack_live")) {
                bundle.putInt("search_result_level", 1);
            }
            bundle.putBoolean("force_sync_player", true);
            bundle.putBoolean("report_play_time_in_detail", true);
            View view2 = this.LIZ;
            if (view2 != null && (context = view2.getContext()) != null && (activityByContext = AhaUtil.Companion.activity().getActivityByContext(context)) != null && (numValueOf = Integer.valueOf(activityByContext.hashCode())) != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
            bundle.putInt("enter_from_hash_code", iIntValue);
            bundle.putInt("page_type", 9);
            SearchJumpDetailTools.LJFF(this.LIZLLL, JsonUtils.jsonToMap(this.LIZIZ), this.LJIIL);
            List<? extends Aweme> list5 = this.LIZLLL;
            if (list5 != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list5, this.LJ)) != null) {
                if (aweme.isMultiImage()) {
                    Integer num = this.LJI;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    bundle.putInt("photos_position", iIntValue2);
                }
                bundle.putString("id", aweme.getAid());
                bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
                if (!aweme.isLive()) {
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    Intrinsics.checkNotNullExpressionValue(iAwemeServiceLJIJI, "getService(...)");
                    iAwemeServiceLJIJI.LLIIIZ(aweme);
                    p pVarLIZJ = q.a.LIZ.LIZJ(this.LJFF);
                    if (pVarLIZJ != null && (iPlayerManager = pVarLIZJ.LJI) != null) {
                        C0Y1L.LIZIZ().LIZLLL(iPlayerManager);
                        C0Y1L.LIZIZ().LIZJ = -1L;
                        C0Y1L.LIZIZ().LJII = true;
                        View view3 = this.LIZ;
                        if (view3 != null) {
                            SearchJumpDetailTools.LIZ.getClass();
                            if (view3 instanceof SearchVideoForLynx) {
                                dataProvider = ((SearchVideoForLynx) view3).getDataProvider();
                            } else if (view3 instanceof SearchPhotosAlbumForLynx) {
                                dataProvider = ((SearchPhotosAlbumForLynx) view3).getDataProvider();
                            }
                            if (dataProvider != null) {
                                dataProvider.r = null;
                            }
                        }
                        pVarLIZJ.LJI = null;
                    }
                }
                if (aweme.isLive()) {
                    C905010ZVo.LIZ(bundle, aweme);
                    View view4 = this.LIZ;
                    if (view4 instanceof C0Y9B) {
                        Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.xsearch.live.SearchLiveForLynx");
                        C0YDB.LIZ(bundle, ((C0Y9B) view4).getPaidStatus());
                    }
                    JSONObject jSONObject2 = this.LIZIZ;
                    if (jSONObject2 != null && (objOpt = jSONObject2.opt("store_id")) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.putOpt("store_id", objOpt);
                        bundle.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    }
                }
            } else {
                aweme = null;
            }
            JSONObject jSONObject4 = this.LIZIZ;
            if (jSONObject4 != null) {
                Iterator<String> itKeys = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    C1140004Rf.LIZ(bundle, next, jSONObject4.get(next));
                }
            }
            C1140004Rf.LIZIZ(bundle, this.LIZJ);
            if (C0YD1.LIZ() && (str = this.LJIILIIL) != null && str.length() != 0) {
                bundle.putString("source_btm_token", this.LJIILIIL);
            }
            VideoViewLocation videoViewLocation = this.LJIIIZ;
            if (videoViewLocation != null) {
                C867720XuB.LIZ(videoViewLocation, bundle);
            }
            if (function2 != null) {
                function2.invoke(bundle, this);
            }
            C20123413hl.LJ("general_search");
            C0YDF c0ydf = this.LJIILLIIL;
            if (Intrinsics.areEqual(this.LJIILL, Boolean.TRUE) && c0ydf != null) {
                SearchRouter searchRouter = SearchRouter.LIZ;
                c0ydf.LJFF = bundle;
                searchRouter.getClass();
                Aweme aweme4 = c0ydf.LIZ;
                List<Aweme> list6 = c0ydf.LIZIZ;
                View view5 = c0ydf.LIZJ;
                Context context2 = c0ydf.LIZLLL;
                String str2 = c0ydf.LJ;
                Bundle bundle2 = c0ydf.LJFF;
                SearchFeedParam searchFeedParam = new SearchFeedParam();
                searchFeedParam.setAid(aweme4.getAid());
                searchFeedParam.setEnterFrom(str2);
                searchFeedParam.setEventType(str2);
                String aid3 = aweme4.getAid();
                DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context2);
                detailFeedRouterBuildRoute2.feedParam(searchFeedParam);
                detailFeedRouterBuildRoute2.dataExtension(FixedFeedDataExtension.class, list6);
                detailFeedRouterBuildRoute2.mobExtension(SearchMobExtension.class);
                if (aid3 != null && view5 != null) {
                    detailFeedRouterBuildRoute2.animConfig(new C1BGD(aweme4, view5, false, false, false, false, null, false, 252));
                }
                detailFeedRouterBuildRoute2.withParam("exit_scale_in_duration", 100L);
                if (bundle2 != null) {
                    detailFeedRouterBuildRoute2.withParam(bundle2);
                }
                detailFeedRouterBuildRoute2.open();
                return;
            }
            detailFeedRouterBuildRoute.withParam(bundle);
            View view6 = this.LIZ;
            IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
            ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 941);
            if (((Boolean) SearchEnterDetailFeedAnimOpt.LIZJ.getValue()).booleanValue() && (bundleLIZIZ = C881460YbF.LIZIZ(detailFeedRouterBuildRoute, aweme, view6, iPlayerManagerLIZ, false, ((Boolean) SearchEnterDetailFeedAnimOpt.LIZLLL.getValue()).booleanValue(), aLambdaS852S0100000_21)) != null) {
                detailFeedRouterBuildRoute.withParam(bundleLIZIZ);
            }
            detailFeedRouterBuildRoute.open();
        }
    }
}
