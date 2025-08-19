package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.NearbyTabNameSetting;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.container.common.lifecycle.LeaveType;
import com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995370bts {
    public static final void LIZ(C995390btu event, FragmentActivity activity, NearbyFeedStyle targetFeedStyle) {
        C988060bi5 c988060bi5LIZ;
        String str;
        String str2;
        Map<String, String> mapLIZLLL;
        LinkedHashMap linkedHashMap;
        Map<String, String> mapLIZIZ;
        String name;
        String strRelease;
        String str3;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetFeedStyle, "targetFeedStyle");
        NearbyPageType nearbyPageType = event.LJFF;
        Intrinsics.checkNotNullExpressionValue(nearbyPageType, "nearbyPageType");
        String strLJII = NearbyC2CardMobUtils.LJII(nearbyPageType);
        if (strLJII == null) {
            strLJII = "";
        }
        String name2 = null;
        if (!event.LIZIZ) {
            C1006140cBF.LJIL(event.LIZ, event.LJFF);
        } else {
            C1006140cBF.LJIL(null, event.LJFF);
        }
        if (event.LIZIZ) {
            C1006140cBF.LJIJJ(event.LIZ, event.LJFF);
        }
        NearbyPageType nearbyPageType2 = event.LJFF;
        Intrinsics.checkNotNullExpressionValue(nearbyPageType2, "nearbyPageType");
        String strLJII2 = NearbyC2CardMobUtils.LJII(nearbyPageType2);
        if (strLJII2 == null) {
            strLJII2 = "";
        }
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyPageType nearbyPageType3 = event.LJFF;
        Intrinsics.checkNotNullExpressionValue(nearbyPageType3, "nearbyPageType");
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyPageType3);
        if (nearbyEnterStatusHelperLIZ != null) {
            c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
        } else {
            c988060bi5LIZ = null;
        }
        NearbyPageType nearbyPageType4 = event.LJFF;
        Intrinsics.checkNotNullExpressionValue(nearbyPageType4, "nearbyPageType");
        if (c988060bi5LIZ != null) {
            str = c988060bi5LIZ.LIZLLL;
            if (str == null) {
                str = c988060bi5LIZ.LIZIZ;
            }
            str2 = c988060bi5LIZ.LIZJ;
            if (str2 == null) {
                str2 = c988060bi5LIZ.LIZ;
            }
        } else {
            str = null;
            str2 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType4));
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("previous_enter_method", str);
        eventMapBuilderNewBuilder.appendParam("from_city_name", strLJII);
        eventMapBuilderNewBuilder.appendParam("to_city_name", strLJII2);
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageType4);
        if (nearbyMobCommonManagerLIZ != null) {
            mapLIZLLL = nearbyMobCommonManagerLIZ.LIZLLL("");
        } else {
            mapLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZLLL);
        NearbyMobCommonManager nearbyMobCommonManagerLIZ2 = C985020bdB.LIZ(nearbyPageType4);
        if (nearbyMobCommonManagerLIZ2 != null) {
            if (nearbyMobCommonManagerLIZ2.LIZ != NearbyPageType.TAB_NEARBY) {
                linkedHashMap = new LinkedHashMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                if (targetFeedStyle == NearbyFeedStyle.FULL) {
                    str3 = "full";
                } else {
                    str3 = "life_dual";
                }
                linkedHashMap.put("life_homepage_fresh_type", str3);
            }
        } else {
            linkedHashMap = null;
        }
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW2 = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType4);
        if (nearbyTabPopupMenuManagerLIZ != null) {
            mapLIZIZ = nearbyTabPopupMenuManagerLIZ.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZIZ);
        if (nearbyPageType4 == NearbyPageType.TAB_GROUP_BUY) {
            eventMapBuilderNewBuilder.appendParam("life_extra_info", C987290bgq.LIZIZ(nearbyPageType4));
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_fresh_city_change_success", mapBuilder);
        if (event.LIZJ) {
            C2401111IsM.LIZIZ.LJIILL(activity).h.setValue(null);
            NearbyPageType nearbyPageType5 = event.LJFF;
            Intrinsics.checkNotNullExpressionValue(nearbyPageType5, "nearbyPageType");
            EventBusWrapper.post(new C994460bsP(false, null, nearbyPageType5, 47));
            if (event.LIZLLL) {
                if (event.LJFF == NearbyPageType.TAB_NEARBY) {
                    NearbyCities.CityBean cityBean = event.LIZ;
                    if (cityBean != null) {
                        name = cityBean.getName();
                    } else {
                        name = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(name) && C995380btt.LIZ(C1001400c3b.LIZ)) {
                        String strLIZIZ = ((C0CXQ) NearbyTabNameSetting.LIZIZ.getValue()).LIZIZ();
                        if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
                            try {
                                if (!event.LJ || SimpleLocationHelper.Companion.isLocationEnabled()) {
                                    Object[] objArr = new Object[1];
                                    NearbyCities.CityBean cityBean2 = event.LIZ;
                                    if (cityBean2 != null) {
                                        name2 = cityBean2.getName();
                                    }
                                    objArr[0] = name2;
                                    strRelease = String.format(strLIZIZ, Arrays.copyOf(objArr, 1));
                                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                                } else {
                                    strRelease = String.format(strLIZIZ, Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11300c)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                                }
                                if (strRelease.length() > 12) {
                                    String strSubstring = strRelease.substring(0, 10);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strSubstring);
                                    sb.append("...");
                                    strRelease = StringBuilderCache.release(sb);
                                }
                                DmtToast.makeNeutralToast(activity, strRelease).show();
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("city_name", NearbyC2CardMobUtils.LJI());
                                eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_fresh");
                                Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                                C1002310c54.LIZJ("city_change_success_toast", mapBuilder2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.nea110", "ochaciecom", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                } else {
                    DuxToast.showText(activity, activity.getString(R.string.__res_0x7f1137ed));
                }
            }
        }
        if (event.LIZJ && !event.LIZIZ) {
            C972830bJW<NearbyLifecycle> c972830bJW3 = NearbyLifecycle.LIZJ;
            LeaveType leaveType = LeaveType.CHANGE_CITY;
            Collection<NearbyLifecycle> collectionValues = NearbyLifecycle.LIZJ.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((NearbyLifecycle) it.next()).LIZIZ(leaveType);
            }
        }
    }
}
