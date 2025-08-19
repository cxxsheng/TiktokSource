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
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC872990Y6k implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final InterfaceC872300Y3t c;
    public final C0B3T d;
    public Map<String, ? extends Object> e;
    public ItemMobParam f;
    public List<? extends Aweme> g;
    public SearchHorizontalData h;
    public int i;
    public C873000Y6l j;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC872990Y6k.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC872990Y6k viewOnClickListenerC872990Y6k, View view) {
        SearchHorizontalData searchHorizontalData;
        int iHashCode;
        Aweme aweme;
        Aweme aweme2;
        String simpleName = null;
        if (NetworkUtils.isNetworkAvailable(viewOnClickListenerC872990Y6k.a) && (searchHorizontalData = viewOnClickListenerC872990Y6k.h) != null && searchHorizontalData.getAweme() != null) {
            C0Z5S c0z5s = new C0Z5S();
            c0z5s.LJJLIIIJ(null, viewOnClickListenerC872990Y6k.g);
            C562600LvD.LIZ = c0z5s;
            C878160YQh c878160YQh = C878160YQh.LIZ;
            ItemMobParam itemMobParam = viewOnClickListenerC872990Y6k.f;
            if (itemMobParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                itemMobParam = null;
            }
            c878160YQh.LIZ(itemMobParam);
            C0Y8U c0y8u = viewOnClickListenerC872990Y6k.b;
            if (c0y8u != null) {
                c0y8u.xd();
            }
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LJIILLIIL(viewOnClickListenerC872990Y6k.i);
            Bundle bundle = new Bundle();
            bundle.putString("refer", "general_search");
            bundle.putString("video_from", "from_no_request");
            bundle.putInt("page_type", 9);
            ItemMobParam itemMobParam2 = viewOnClickListenerC872990Y6k.f;
            if (itemMobParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                itemMobParam2 = null;
            }
            bundle.putString("search_keyword", itemMobParam2.LJFF);
            ItemMobParam itemMobParam3 = viewOnClickListenerC872990Y6k.f;
            if (itemMobParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                itemMobParam3 = null;
            }
            bundle.putString("search_id", itemMobParam3.LJIIL);
            C873000Y6l c873000Y6l = viewOnClickListenerC872990Y6k.j;
            if (c873000Y6l == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                c873000Y6l = null;
            }
            bundle.putString("search_result_id", c873000Y6l.LIZ.LJIL.invoke(null));
            bundle.putBoolean("force_sync_player", true);
            Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(viewOnClickListenerC872990Y6k.a);
            if (activityByContext != null) {
                iHashCode = activityByContext.hashCode();
            } else {
                iHashCode = 0;
            }
            bundle.putInt("enter_from_hash_code", iHashCode);
            SearchHorizontalData searchHorizontalData2 = viewOnClickListenerC872990Y6k.h;
            if (searchHorizontalData2 != null && (aweme2 = searchHorizontalData2.getAweme()) != null) {
                bundle.putString("id", aweme2.getAid());
                bundle.putInt("profile_enterprise_type", aweme2.getEnterpriseType());
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC872990Y6k.a, "//aweme/detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
            C0B3T c0b3t = viewOnClickListenerC872990Y6k.d;
            Pair[] pairArr = new Pair[2];
            C873000Y6l c873000Y6l2 = viewOnClickListenerC872990Y6k.j;
            if (c873000Y6l2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                c873000Y6l2 = null;
            }
            pairArr[0] = TuplesKt.to("index", Integer.valueOf(c873000Y6l2.LIZJ));
            pairArr[1] = TuplesKt.to("type", UGCMonitor.TYPE_VIDEO);
            c0b3t.LIZ("clickCellWithIndex", MapsKt__MapsKt.hashMapOf(pairArr));
            SearchHorizontalData searchHorizontalData3 = viewOnClickListenerC872990Y6k.h;
            if (searchHorizontalData3 != null && (aweme = searchHorizontalData3.getAweme()) != null) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                C873000Y6l c873000Y6l3 = viewOnClickListenerC872990Y6k.j;
                if (c873000Y6l3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                    c873000Y6l3 = null;
                }
                String str = c873000Y6l3.LIZ.LJII;
                ItemMobParam itemMobParam4 = viewOnClickListenerC872990Y6k.f;
                if (itemMobParam4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                    itemMobParam4 = null;
                }
                String str2 = itemMobParam4.LJFF;
                int i = viewOnClickListenerC872990Y6k.i;
                C873000Y6l c873000Y6l4 = viewOnClickListenerC872990Y6k.j;
                if (c873000Y6l4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                    c873000Y6l4 = null;
                }
                C0YSV.LJI(view, str, aweme, str2, i, c873000Y6l4.LIZ.LJIL.invoke(null), aid);
            }
        } else {
            DmtToast.makeNegativeToast(viewOnClickListenerC872990Y6k.a, R.string.network_unavailable).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC872990Y6k.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.simplehorizintal.SearchSimpleHorizontalVideoActionHelper", "com_ss_android_ugc_aweme_xsearch_simplehorizintal_SearchSimpleHorizontalVideoActionHelper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC872990Y6k(Context context, C0Y8U c0y8u, InterfaceC872300Y3t interfaceC872300Y3t, C0B3T lynxCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.a = context;
        this.b = c0y8u;
        this.c = interfaceC872300Y3t;
        this.d = lynxCallback;
        this.i = -1;
    }
}
