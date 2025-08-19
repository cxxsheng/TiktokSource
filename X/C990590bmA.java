package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990590bmA {
    public final NearbyPageType LIZ;
    public String LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final void LIZJ() {
        this.LIZLLL = true;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZIZ = string;
        this.LIZJ = System.currentTimeMillis();
    }

    public C990590bmA(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = "";
        this.LJ = true;
    }

    public final void LIZ(boolean z) {
        if (!this.LIZLLL) {
            return;
        }
        if (z) {
            LIZLLL("back_home");
        } else {
            this.LIZJ = System.currentTimeMillis();
        }
    }

    public final void LIZIZ(C1690660tzJ c1690660tzJ) {
        this.LIZLLL = false;
        if (c1690660tzJ != null && c1690660tzJ.LIZ == 8) {
            LIZLLL("switch_feed_style");
        } else {
            LIZLLL("change_tab");
        }
    }

    public final void LIZLLL(String str) {
        Object tag;
        C1B2O fragment;
        C1B2O fragment2;
        View view;
        if (this.LIZJ > 0 && this.LIZIZ.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ));
            linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
            linkedHashMap.put("tab_city", NearbyC2CardMobUtils.LJI());
            linkedHashMap.put("enter_from", C979750bUg.LJIIJ(this.LIZ));
            linkedHashMap.put("leave_method", str);
            linkedHashMap.put("fresh_session_id", this.LIZIZ);
            linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZJ));
            if (this.LJ) {
                linkedHashMap.put("is_nearby_cold_launch", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("is_nearby_cold_launch", "0");
            }
            boolean z = NearbyEnterStatusHelper.LIZLLL;
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.LIZ);
            if (nearbyEnterStatusHelperLIZ != null) {
                C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
                linkedHashMap.put("previous_enter_from", c988060bi5LIZ.LIZJ);
                linkedHashMap.put("previous_enter_method", c988060bi5LIZ.LIZLLL);
            }
            if (C989900bl3.LJIILJJIL(this.LIZ)) {
                linkedHashMap.putAll(C989900bl3.LJ(this.LIZ));
            }
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            ConcurrentHashMap concurrentHashMapLJIIIIZZ = NearbyGeneralBubbleManager.LJIIIIZZ(this.LIZ);
            if (concurrentHashMapLJIIIIZZ != null) {
                for (Map.Entry entry : concurrentHashMapLJIIIIZZ.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.LIZ);
            if (nearbyMobCommonManagerLIZ != null) {
                for (Map.Entry entry2 : ((LinkedHashMap) nearbyMobCommonManagerLIZ.LIZLLL("fresh_stay_time")).entrySet()) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.LIZ);
            Object obj = null;
            if (interfaceC983780bbBLIZ != null && (fragment2 = interfaceC983780bbBLIZ.getFragment()) != null && (view = fragment2.getView()) != null) {
                tag = view.getTag(R.id.kpt);
            } else {
                tag = null;
            }
            if (tag instanceof String) {
                obj = tag;
            }
            String strLIZJ = C993640br5.LIZJ();
            if (strLIZJ != null) {
                linkedHashMap.put(strLIZJ, obj);
            }
            NearbyPageType nearbyPageType = this.LIZ;
            if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                linkedHashMap.put("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
                InterfaceC983780bbB interfaceC983780bbBLIZ2 = C981170bWy.LIZ(this.LIZ);
                if (interfaceC983780bbBLIZ2 != null && (fragment = interfaceC983780bbBLIZ2.getFragment()) != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via((Fragment) fragment);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    for (Map.Entry<String, Object> entry3 : btmSDK.createReportParams("a2552.b735718.c0.d0", pageFinderVia).entrySet()) {
                        linkedHashMap.put(entry3.getKey(), String.valueOf(entry3.getValue()));
                    }
                }
            }
            C1002310c54.LIZJ("fresh_stay_time", linkedHashMap);
            this.LJ = false;
        }
    }
}
