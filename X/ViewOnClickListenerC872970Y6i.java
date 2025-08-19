package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.item.SearchPoiHorizontalLogHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC872970Y6i implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final C0B3T c;
    public SearchHorizontalData d;
    public Map<String, ? extends Object> e;
    public ItemMobParam f;
    public int g;
    public int h;
    public Integer i;
    public C872980Y6j j;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC872970Y6i.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC872970Y6i viewOnClickListenerC872970Y6i, View view) {
        String aid;
        Object obj;
        String str;
        int iHashCode;
        Aweme aweme;
        List<Aweme> awemeList;
        DynamicPatch dynamicPatch;
        String simpleName = null;
        if (NetworkUtils.isNetworkAvailable(viewOnClickListenerC872970Y6i.a)) {
            SearchHorizontalData searchHorizontalData = viewOnClickListenerC872970Y6i.d;
            if (searchHorizontalData != null && searchHorizontalData.getAweme() != null) {
                Integer num = viewOnClickListenerC872970Y6i.i;
                if (num != null) {
                    C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(num.intValue());
                    C0Z5S c0z5s = new C0Z5S();
                    if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null) {
                        awemeList = dynamicPatch.getAwemeList();
                    } else {
                        awemeList = null;
                    }
                    c0z5s.LJJLIIIJ(null, awemeList);
                    C562600LvD.LIZ = c0z5s;
                }
                C0Y8U c0y8u = viewOnClickListenerC872970Y6i.b;
                if (c0y8u != null) {
                    c0y8u.xd();
                }
                SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                SearchMediaCenter.LJIILLIIL(viewOnClickListenerC872970Y6i.g);
                C878160YQh c878160YQh = C878160YQh.LIZ;
                ItemMobParam itemMobParam = viewOnClickListenerC872970Y6i.f;
                if (itemMobParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                    itemMobParam = null;
                }
                c878160YQh.LIZ(itemMobParam);
                Bundle bundle = new Bundle();
                SearchHorizontalData searchHorizontalData2 = viewOnClickListenerC872970Y6i.d;
                if (searchHorizontalData2 != null && (aweme = searchHorizontalData2.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                bundle.putString("id", aid);
                bundle.putString("refer", "general_search");
                bundle.putString("video_from", "from_search_mix");
                bundle.putString("previous_page", "general_search");
                bundle.putInt("page_type", 9);
                C872980Y6j c872980Y6j = viewOnClickListenerC872970Y6i.j;
                if (c872980Y6j == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                    c872980Y6j = null;
                }
                Map<String, Object> map = c872980Y6j.LIZIZ;
                if (map != null) {
                    obj = map.get("keyword");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                bundle.putString("search_keyword", str);
                bundle.putBoolean("report_play_time_in_detail", true);
                Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(viewOnClickListenerC872970Y6i.a);
                if (activityByContext != null) {
                    iHashCode = activityByContext.hashCode();
                } else {
                    iHashCode = 0;
                }
                bundle.putInt("enter_from_hash_code", iHashCode);
                C0Y06 c0y06 = C0Y06.LIZ;
                Pair[] pairArr = new Pair[2];
                ItemMobParam itemMobParam2 = viewOnClickListenerC872970Y6i.f;
                if (itemMobParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                    itemMobParam2 = null;
                }
                pairArr[0] = TuplesKt.to("search_id", itemMobParam2.LJIIL);
                ItemMobParam itemMobParam3 = viewOnClickListenerC872970Y6i.f;
                if (itemMobParam3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                    itemMobParam3 = null;
                }
                pairArr[1] = TuplesKt.to("search_result_id", itemMobParam3.LJIL.invoke(null));
                C0Y06.LJ(new SearchPoiHorizontalLogHandler(MapsKt__MapsKt.mutableMapOf(pairArr)));
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC872970Y6i.a, "//aweme/detail");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                viewOnClickListenerC872970Y6i.c.LIZ("clickCellWithIndex", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(viewOnClickListenerC872970Y6i.h)), TuplesKt.to("type", UGCMonitor.TYPE_VIDEO)));
            }
        } else {
            DmtToast.makeNegativeToast(viewOnClickListenerC872970Y6i.a, R.string.network_unavailable).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC872970Y6i.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.cityhorizontal.it.SearchPoiHorizontalVideoActionHelper", "com_ss_android_ugc_aweme_xsearch_cityhorizontal_item_SearchPoiHorizontalVideoActionHelper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC872970Y6i(Context context, C0Y8U c0y8u, C0B3T lynxCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.a = context;
        this.b = c0y8u;
        this.c = lynxCallback;
        this.g = -1;
        this.h = -1;
    }
}
