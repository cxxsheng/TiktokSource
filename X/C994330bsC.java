package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.HalfCloseAction;
import com.bytedance.locallife.aweme.groupon.struct.HalfClosedAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994330bsC {
    public static final void LIZJ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C997103oM.LIZ.LJIIIIZZ;
        if (j <= 0) {
            j = jCurrentTimeMillis;
        }
        eventMapBuilder.appendParam("launch_app_duration", jCurrentTimeMillis - j);
    }

    public static final String LJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C979800bUl c979800bUlLJI = C989900bl3.LJI(pageType);
        if (c979800bUlLJI != null && c979800bUlLJI.LIZ() != null) {
            return C997300bwz.LIZIZ(pageType);
        }
        return C997300bwz.LIZIZ(pageType);
    }

    public static final void LJIIIIZZ(boolean z) {
        String str;
        String str2;
        Map<String, String> mapLIZLLL;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        if (C1002590c5W.LIZIZ(nearbyPageType).isFullScreen()) {
            str = "full";
        } else {
            str = "life_dual";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", str);
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_xtab", str2);
        eventMapBuilderNewBuilder.appendParam("city_name", NearbyC2CardMobUtils.LJI());
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageType);
        Map<String, String> mapLIZIZ = null;
        if (nearbyMobCommonManagerLIZ != null) {
            mapLIZLLL = nearbyMobCommonManagerLIZ.LIZLLL("");
        } else {
            mapLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZLLL);
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW2 = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
        if (nearbyTabPopupMenuManagerLIZ != null) {
            mapLIZIZ = nearbyTabPopupMenuManagerLIZ.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZIZ);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        C1002310c54.LIZJ("homepage_fresh_city_change", mapBuilder);
        C1002310c54.LIZJ("homepage_fresh_tab_click", mapBuilder);
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, NearbyPageType pageType) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        eventMapBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
        if (C1002590c5W.LIZIZ(pageType).LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("nearby_request_mode", str);
        eventMapBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
    }

    public static final void LIZIZ(C465480I7b c465480I7b, NearbyPageType pageType) {
        String str;
        Intrinsics.checkNotNullParameter(c465480I7b, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        c465480I7b.LIZIZ("page_type", C979750bUg.LIZLLL(pageType), NearbyMonitorParameterType.METRIC);
        if (C1002590c5W.LIZIZ(pageType).LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c465480I7b.LIZIZ("nearby_request_mode", str, NearbyMonitorParameterType.METRIC);
    }

    public static final void LJI(NearbyPageType pageType, View view) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(view, "view");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", pageType.getServerCode());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1015870cQw.LIZIZ(mapBuilder, view, "c77925.d575588", false, true, 10);
        C1002310c54.LIZJ("nearby_life_city_select_button_click", mapBuilder);
    }

    public static final void LJIIJ(NearbyPageType pageType, String refreshMethod, HashMap<String, String> map) {
        HashMap<String, String> map2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        if (pageType != NearbyPageType.TAB_NEARBY) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("refresh_method", refreshMethod);
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(pageType);
        if (nearbyMobCommonManagerLIZ != null) {
            map2 = nearbyMobCommonManagerLIZ.LJ();
        } else {
            map2 = new HashMap<>();
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_fresh_refresh_total", mapBuilder);
    }

    public static final void LJIIIZ(int i, NearbyPageType pageType, String lifeFreshActionType) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifeFreshActionType, "lifeFreshActionType");
        if (pageType != NearbyPageType.TAB_NEARBY) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("load_num", String.valueOf(i));
        eventMapBuilderNewBuilder.appendParam("life_fresh_action_type", lifeFreshActionType);
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(pageType);
        if (nearbyMobCommonManagerLIZ != null) {
            map = nearbyMobCommonManagerLIZ.LJ();
        } else {
            map = new HashMap<>();
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_loadmore", mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r3, java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            int[] r1 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageTypeKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r3.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L82
            r0 = 2
            if (r1 == r0) goto L7f
            java.lang.String r1 = "homepage_fresh"
        L19:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r1 = X.C997300bwz.LIZIZ(r3)
            java.lang.String r0 = "life_homepage_fresh_type"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "previous_enter_from"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "previous_enter_method"
            r2.appendParam(r0, r4)
            java.lang.String r1 = com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils.LJI()
            java.lang.String r0 = "city_name"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = X.C1006140cBF.LJIIJ(r3)
            if (r1 == 0) goto L6b
            java.lang.String r0 = r1.getCode()
            if (r0 == 0) goto L7c
            java.lang.String r1 = r1.getCode()
        L4a:
            java.lang.String r0 = "city_info"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            if (r3 != r0) goto L5c
            java.lang.String r1 = X.C987290bgq.LIZIZ(r3)
            java.lang.String r0 = "life_extra_info"
            r2.appendParam(r0, r1)
        L5c:
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "homepage_fresh_city_change"
            X.C1002310c54.LIZJ(r0, r1)
            return
        L6b:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = X.C1006140cBF.LIZIZ(r3)
            if (r1 == 0) goto L7c
            java.lang.String r0 = r1.getCode()
            if (r0 == 0) goto L7c
            java.lang.String r1 = r1.getCode()
            goto L4a
        L7c:
            java.lang.String r1 = ""
            goto L4a
        L7f:
            java.lang.String r1 = "life_dual_idpt"
            goto L19
        L82:
            java.lang.String r1 = "homepage_life"
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C994330bsC.LJII(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, java.lang.String, java.lang.String):void");
    }

    public static final void LJFF(NearbyPageType pageType, String str, String str2, View view) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(view, "view");
        Map<String, String> mapBuilder = LIZLLL(pageType, str, null, str2, null, 16).builder();
        Intrinsics.checkNotNull(mapBuilder);
        mapBuilder.put("page_type", C979750bUg.LIZLLL(pageType));
        C1015870cQw.LIZIZ(mapBuilder, view, "c0.d0", true, true, 10);
        C1002310c54.LIZJ("enter_nearby_life_page", mapBuilder);
    }

    public static final void LJIIL(NearbyPageType pageType, FragmentActivity fragmentActivity, String str, String str2) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType != NearbyPageType.TAB_NEARBY) {
            return;
        }
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL(pageType, str, fragmentActivity, str2, null, 16);
        LIZJ(eventMapBuilderLIZLLL);
        Map<String, String> mapBuilder = eventMapBuilderLIZLLL.builder();
        C998990bzi.LIZ(eventMapBuilderLIZLLL);
        Intrinsics.checkNotNull(mapBuilder);
        C1002310c54.LIZJ("homepage_fresh_refresh_city", mapBuilder);
    }

    public static final void LJIIJJI(NearbyPageType pageType, FragmentActivity fragmentActivity, String str, String str2, Function2<? super String, ? super String, Unit> extraAction) {
        String str3;
        String str4;
        ITopTabAbility topTabAbility;
        int tabCount;
        C1B2O fragment;
        Object tag;
        String str5;
        C1B2O fragment2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(extraAction, "extraAction");
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL(pageType, str, fragmentActivity, str2, null, 16);
        LIZJ(eventMapBuilderLIZLLL);
        int[] iArr = C0GAF.LIZ;
        int i = iArr[pageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str3 = "enter_homepage_fresh";
            } else {
                str3 = "enter_life_dual";
            }
        } else {
            str3 = "enter_homepage_life";
        }
        int i2 = iArr[pageType.ordinal()];
        if (i2 != 1) {
            if (i2 != 3) {
                str4 = null;
            } else {
                str4 = "homepage_nearby";
            }
        } else {
            str4 = "homepage_groupon";
        }
        if (pageType == NearbyPageType.TAB_NEARBY) {
            C998990bzi.LIZ(eventMapBuilderLIZLLL);
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZLLL.builder();
        extraAction.invoke(mapBuilder.get("enter_from"), mapBuilder.get("enter_method"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_enter_method", C547560LSt.LJFF(mapBuilder.get("enter_method")));
        linkedHashMap.put("life_notice_category", C547560LSt.LJFF(mapBuilder.get("notice_category")));
        linkedHashMap.put("life_scene_category_detail", C547560LSt.LJFF(mapBuilder.get("scene_category_detail")));
        Lazy lazy = NearbyUtils.LIZ;
        int i3 = C980440bVn.LIZ[pageType.ordinal()];
        if ((i3 != 1 && i3 != 2) || (topTabAbility = EzHomePage.getTopTabAbility()) == null) {
            tabCount = -1;
        } else {
            tabCount = topTabAbility.getTabCount() - topTabAbility.currentTabPosition();
        }
        linkedHashMap.put("life_groupon_tab_order", Integer.valueOf(tabCount));
        C983690bb2.LIZ = linkedHashMap;
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
        if (interfaceC983780bbBLIZ != null && (fragment2 = interfaceC983780bbBLIZ.getFragment()) != null) {
            C1008860cFd.LJIIZILJ(fragment2, C983690bb2.LIZ, null, true);
        }
        if (pageType == NearbyPageType.TAB_GROUP_BUY && C993640br5.LIZJ() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnterHomepageFresh: 发送enter_homepage_life_opt埋点 ");
            sb.append(System.currentTimeMillis());
            C981310bXC.LIZ(StringBuilderCache.release(sb));
            InterfaceC983780bbB interfaceC983780bbBLIZ2 = C981170bWy.LIZ(pageType);
            if (interfaceC983780bbBLIZ2 != null && (fragment = interfaceC983780bbBLIZ2.getFragment()) != null) {
                Intrinsics.checkNotNull(mapBuilder);
                C1008860cFd.LJIIJJI(fragment, "c0.d0", mapBuilder);
                Context context = fragment.getContext();
                if (context != null) {
                    View view = fragment.getView();
                    if (view != null) {
                        tag = view.getTag(R.id.kpt);
                    } else {
                        tag = null;
                    }
                    if (tag instanceof String) {
                        str5 = (String) tag;
                    } else {
                        str5 = null;
                    }
                    C993640br5.LIZJ.put(context, new WeakReference<>(fragment));
                    String strLIZIZ = C993640br5.LIZIZ(str5, 2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setBCMEnter 写入ID == ");
                    sb2.append(strLIZIZ);
                    C981310bXC.LIZ(StringBuilderCache.release(sb2));
                    if (fragment instanceof Activity) {
                        C1008860cFd.LJIIZILJ(fragment, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_enter_id", strLIZIZ)), null, false);
                    } else {
                        C1008860cFd.LJIJ(fragment, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_enter_id", strLIZIZ)));
                    }
                    if (C017I.LIZ == 1) {
                        C1002310c54.LIZIZ("enter_homepage_life_opt", new C1002340c57(MapsKt__MapsKt.toMutableMap(mapBuilder)), context, null);
                    } else {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_life_opt", mapBuilder, "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit", "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit$Companion", "sendEvent", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V", "0");
                    }
                }
            }
        }
        if (str4 != null) {
            if (C1BTA.LIZIZ.LJJIIJ(str4)) {
                Intrinsics.checkNotNull(mapBuilder);
                C1002310c54.LIZJ(str3, mapBuilder);
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(mapBuilder);
        C1002310c54.LIZJ(str3, mapBuilder);
    }

    public static EventMapBuilder LIZLLL(NearbyPageType pageType, String str, FragmentActivity fragmentActivity, String str2, String str3, int i) {
        List listEmptyList;
        String str4;
        Map<String, String> mapLIZIZ;
        C1B2O fragment;
        View view;
        NearbyOpenSubPageStruct nearbyOpenSubPageStruct;
        String targetId;
        CloseAnimationConfig closeAnimation;
        NearbyHalfScreenStruct halfScreen;
        String targetId2;
        CloseAnimationConfig closeAnimation2;
        NearbyPageType nearbyPageType;
        NearbyPageType nearbyPageType2;
        C979700bUb c979700bUbLJIIJJI;
        String str5;
        C993790brK c993790brKLJIIL;
        Map<String, String> map;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            fragmentActivity = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", "homepage_fresh");
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("display", C994340bsD.LIZ());
        int iLIZ = C998760bzL.LIZ();
        if (iLIZ != 0) {
            eventMapBuilderNewBuilder.appendParam("offline_state", iLIZ);
            eventMapBuilderNewBuilder.appendParam("offline_state_expiration", C998760bzL.LIZIZ());
        }
        if (pageType == NearbyPageType.TAB_NEARBY && Intrinsics.areEqual(str3, MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB.toString())) {
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(pageType);
            if (nearbyMobCommonManagerLIZ != null) {
                nearbyMobCommonManagerLIZ.LJFF = C500380Jd3.LIZ();
            }
            EventBusWrapper.post(new Object() { // from class: X.0bq2
            });
        }
        Keva keva = C1003980c7l.LIZ;
        C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
        if (c1003870c7aLJI != null && (map = c1003870c7aLJI.LJIIIIZZ) != null) {
            eventMapBuilderNewBuilder.appendParam(map);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (fragmentActivity != null) {
            C2401111IsM.LIZIZ.LJIILL(fragmentActivity).h.getValue();
        }
        C1003980c7l.LIZ(eventMapBuilderNewBuilder, pageType);
        if (C989900bl3.LJIILJJIL(pageType) && (c993790brKLJIIL = C989900bl3.LJIIL(pageType)) != null) {
            if (StringUtilsKt.isNonNullOrEmpty(c993790brKLJIIL.LJJIJIL)) {
                eventMapBuilderNewBuilder.appendParam("enter_from", c993790brKLJIIL.LJJIJIL);
            }
            if (StringUtilsKt.isNonNullOrEmpty(c993790brKLJIIL.LJJIJL)) {
                eventMapBuilderNewBuilder.appendParam("enter_method", c993790brKLJIIL.LJJIJL);
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", c993790brKLJIIL.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("from_poi_id", c993790brKLJIIL.LIZJ);
            eventMapBuilderNewBuilder.appendParam("from_poi_backend_type", c993790brKLJIIL.LIZ);
            if (c993790brKLJIIL.LJJJI.length() > 0) {
                Iterator<String> itKeys = c993790brKLJIIL.LJJJI.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = c993790brKLJIIL.LJJJI.optString(next);
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        eventMapBuilderNewBuilder.appendParam(next, strOptString);
                    }
                }
            }
            List<String> list = c993790brKLJIIL.LJJJIL;
            if (list != null) {
                eventMapBuilderNewBuilder.appendParam("nearby_guide_tans_info_type", String.valueOf(list));
            }
        }
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        ConcurrentHashMap concurrentHashMapLJIIIIZZ = NearbyGeneralBubbleManager.LJIIIIZZ(pageType);
        if (concurrentHashMapLJIIIIZZ != null) {
            for (Map.Entry entry : concurrentHashMapLJIIIIZZ.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", LJ(pageType));
        eventMapBuilderNewBuilder.appendParam("tab_city", NearbyC2CardMobUtils.LJII(pageType));
        eventMapBuilderNewBuilder.appendParam("tab_name", C1001400c3b.LIZ);
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(pageType);
        String strLJIIL = C1006140cBF.LJIIL(pageType);
        String strLIZLLL = C1006140cBF.LIZLLL(pageType);
        if (cityBeanLJIIJ == null || !C1009520cGh.LIZ(strLJIIL)) {
            strLJIIL = strLIZLLL;
        }
        NearbyPageType nearbyPageType3 = NearbyPageType.TAB_NEARBY;
        String[] stringArray = C1006140cBF.LJIIZILJ(nearbyPageType3).getStringArray("le_re_code_list", new String[0]);
        if (stringArray == null || (listEmptyList = ArraysKt___ArraysKt.toList(stringArray)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            str4 = GeckoXAdapter.INVALID_BUCKET_ID;
        } else if (!TextUtils.isEmpty(strLJIIL) && listEmptyList.contains(strLJIIL)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("tab_same_resident_city", str4);
        eventMapBuilderNewBuilder.appendParam("dpi", ApplicationUtil.LIZ().getResources().getDisplayMetrics().densityDpi);
        C972830bJW<NearbyMobCommonManager> c972830bJW2 = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ2 = C985020bdB.LIZ(pageType);
        if (nearbyMobCommonManagerLIZ2 != null && nearbyMobCommonManagerLIZ2.LIZ == nearbyPageType3) {
            for (Map.Entry entry2 : ((LinkedHashMap) nearbyMobCommonManagerLIZ2.LIZLLL("")).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        C972830bJW<NearbyTripGuideManager> c972830bJW3 = NearbyTripGuideManager.LJIIIZ;
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(pageType);
        if (nearbyTripGuideManagerLIZ != null && (nearbyPageType = nearbyTripGuideManagerLIZ.LIZ) == (nearbyPageType2 = NearbyPageType.TAB_NEARBY) && (c979700bUbLJIIJJI = C989900bl3.LJIIJJI(nearbyPageType)) != null) {
            String strLJII = C1006140cBF.LJII(nearbyTripGuideManagerLIZ.LIZ);
            Intrinsics.checkNotNullExpressionValue(strLJII, "getNearbyCityCode(...)");
            String strLIZ = c979700bUbLJIIJJI.LIZ("city_code", strLJII);
            if (strLIZ != null) {
                String strLJII2 = C1006140cBF.LJII(nearbyTripGuideManagerLIZ.LIZ);
                NearbyFeedStyle nearbyFeedStyleLJFF = C1002590c5W.LIZIZ(nearbyPageType2).LJFF();
                if (nearbyFeedStyleLJFF != null && nearbyTripGuideManagerLIZ.LJII(strLIZ, strLJII2, nearbyFeedStyleLJFF)) {
                    if (C1002590c5W.LIZIZ(nearbyPageType2).isFullScreen()) {
                        str5 = "life_dual";
                    } else {
                        str5 = "full";
                    }
                    eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", str5);
                }
            }
        }
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW4 = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(pageType);
        if (nearbyTabPopupMenuManagerLIZ != null) {
            mapLIZIZ = nearbyTabPopupMenuManagerLIZ.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZIZ);
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(pageType);
        if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
            String id = halfScreen.getId();
            Integer style = halfScreen.getStyle();
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_size", halfScreen.getSizeStyle().getOriginName());
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_attach_view_id", id);
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_style", style);
            HalfClosedAction halfClosedAction = halfScreen.getHalfClosedAction();
            if (halfClosedAction != null && (closeAnimation2 = halfClosedAction.getCloseAnimation()) != null) {
                targetId2 = closeAnimation2.getTargetId();
            } else {
                targetId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_close_animation_target_id", targetId2);
        }
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(pageType);
        if (nearbyOpenSubPageHandlerLJIIJ != null && (nearbyOpenSubPageStruct = nearbyOpenSubPageHandlerLJIIJ.LIZ) != null) {
            String highlightId = nearbyOpenSubPageStruct.getHighlightId();
            int uiStyle = nearbyOpenSubPageStruct.getUiStyle();
            if (highlightId == null) {
                highlightId = "null";
            }
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_size", nearbyOpenSubPageStruct.getSizeStyle().getOriginName());
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_attach_view_id", highlightId);
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_style", uiStyle);
            HalfCloseAction halfClosedAction2 = nearbyOpenSubPageStruct.getHalfClosedAction();
            if (halfClosedAction2 != null && (closeAnimation = halfClosedAction2.getCloseAnimation()) != null) {
                targetId = closeAnimation.getTargetId();
            } else {
                targetId = null;
            }
            eventMapBuilderNewBuilder.appendParam("groupon_half_screen_close_animation_target_id", targetId);
        }
        LIZJ(eventMapBuilderNewBuilder);
        C998170byO.LIZ(eventMapBuilderNewBuilder, "nearby_enter_id");
        C998170byO.LIZ(eventMapBuilderNewBuilder, "nearby_homepage_track_param");
        if (Intrinsics.areEqual(str3, "EVENT_ENTER_HOMEPAGE_TAB") && C993640br5.LIZJ() != null) {
            if (pageType == NearbyPageType.TAB_GROUP_BUY) {
                C987290bgq.LIZJ(eventMapBuilderNewBuilder, pageType);
            }
            String strLIZIZ = C993640br5.LIZIZ(null, 1);
            InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
            if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null && (view = fragment.getView()) != null) {
                view.setTag(R.id.kpt, strLIZIZ);
            }
            String strLIZJ = C993640br5.LIZJ();
            if (strLIZJ != null) {
                eventMapBuilderNewBuilder.appendParam(strLIZJ, strLIZIZ);
            }
        }
        return eventMapBuilderNewBuilder;
    }
}
