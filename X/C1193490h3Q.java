package X;

import Y.AObserverS256S0100000_26;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h3Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193490h3Q {
    public final C0ZHL LIZ;
    public final C1193520h3T LIZIZ;
    public List<HotSpotDynamicTab> LIZJ;
    public ItemMobParam LIZLLL;
    public boolean LJFF;
    public long LJ = -1;
    public final C1193500h3R LJI = new LifecycleEventObserver() { // from class: X.0h3R
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            NextLiveData<Boolean> nextLiveData;
            HotSpotDynamicTab hotSpotDynamicTab;
            C1193490h3Q c1193490h3Q;
            C1193520h3T c1193520h3T;
            NextLiveData<Boolean> nextLiveData2;
            String strLIZLLL;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = C277580AnZ.LIZ[event.ordinal()];
            if (i != 1) {
                if (i == 2 && (c1193520h3T = (c1193490h3Q = this.a).LIZIZ) != null && (nextLiveData2 = c1193520h3T.a) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE) && !c1193490h3Q.LJFF) {
                    HotSpotDynamicTab hotSpotDynamicTab2 = c1193490h3Q.LIZIZ.b;
                    if (hotSpotDynamicTab2 != null) {
                        strLIZLLL = hotSpotDynamicTab2.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    c1193490h3Q.LIZIZ(strLIZLLL);
                    return;
                }
                return;
            }
            C1193490h3Q c1193490h3Q2 = this.a;
            C1193520h3T c1193520h3T2 = c1193490h3Q2.LIZIZ;
            if (c1193520h3T2 == null || (nextLiveData = c1193520h3T2.a) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE) || c1193490h3Q2.LJFF || (hotSpotDynamicTab = c1193490h3Q2.LIZIZ.b) == null) {
                return;
            }
            c1193490h3Q2.LIZJ(hotSpotDynamicTab.LIZLLL());
        }
    };
    public final AObserverS256S0100000_26 LJII = new AObserverS256S0100000_26(this, 10);
    public final AObserverS256S0100000_26 LJIIIIZZ = new AObserverS256S0100000_26(this, 9);

    public final JSONObject LIZ() {
        String str;
        String str2;
        String str3;
        LogPbBean logPbBean;
        String str4;
        String str5;
        Map<String, String> map;
        JSONObject jSONObject = new JSONObject();
        ItemMobParam itemMobParam = this.LIZLLL;
        String str6 = null;
        if (itemMobParam != null) {
            str = itemMobParam.LJII;
        } else {
            str = null;
        }
        jSONObject.put("enter_from", str);
        ItemMobParam itemMobParam2 = this.LIZLLL;
        if (itemMobParam2 != null) {
            str2 = itemMobParam2.LJJLIIIJILLIZJL;
        } else {
            str2 = null;
        }
        jSONObject.put("author_id", str2);
        ItemMobParam itemMobParam3 = this.LIZLLL;
        if (itemMobParam3 != null) {
            str3 = itemMobParam3.LJJJJLL;
        } else {
            str3 = null;
        }
        jSONObject.put("group_id", str3);
        ItemMobParam itemMobParam4 = this.LIZLLL;
        if (itemMobParam4 != null) {
            logPbBean = itemMobParam4.LJIILL;
        } else {
            logPbBean = null;
        }
        jSONObject.put("log_pb", logPbBean);
        int i = 0;
        jSONObject.put("rank", 0);
        ItemMobParam itemMobParam5 = this.LIZLLL;
        if (itemMobParam5 != null && itemMobParam5.LJJJLZIJ) {
            i = 1;
        }
        jSONObject.put("is_fullscreen", i);
        ItemMobParam itemMobParam6 = this.LIZLLL;
        if (itemMobParam6 == null || (str4 = itemMobParam6.LJJIJ) == null) {
            str4 = ProfileManager.VERSION;
        }
        jSONObject.put("is_aladdin", str4);
        ItemMobParam itemMobParam7 = this.LIZLLL;
        if (itemMobParam7 != null) {
            str5 = itemMobParam7.LJFF;
        } else {
            str5 = null;
        }
        jSONObject.put("search_keyword", str5);
        ItemMobParam itemMobParam8 = this.LIZLLL;
        if (itemMobParam8 != null) {
            str6 = itemMobParam8.LJIIL;
        }
        jSONObject.put("search_id", str6);
        jSONObject.put("token_type", "douyin_trending_search_3tab");
        ItemMobParam itemMobParam9 = this.LIZLLL;
        if (itemMobParam9 != null && (map = itemMobParam9.LJJJIL) != null) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final void LIZIZ(String str) {
        if (this.LJ == -1) {
            return;
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("list_result_type", str);
        jSONObjectLIZ.put("duration", System.currentTimeMillis() - this.LJ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_text_time", jSONObjectLIZ, "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabEventReporter", "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabEventReporter", "mobDuration", "(Ljava/lang/String;)V", "0");
        this.LJ = -1L;
    }

    public final void LIZJ(String str) {
        String strSubstring;
        this.LJ = System.currentTimeMillis();
        JSONObject jSONObjectLIZ = LIZ();
        StringBuilder sb = new StringBuilder();
        List<HotSpotDynamicTab> list = this.LIZJ;
        if (list != null) {
            for (HotSpotDynamicTab hotSpotDynamicTab : list) {
                String strLIZLLL = hotSpotDynamicTab.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    sb.append(hotSpotDynamicTab.LIZLLL());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            strSubstring = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        jSONObjectLIZ.put("show_tab_type", strSubstring);
        jSONObjectLIZ.put("tab_landing", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_result_show", jSONObjectLIZ, "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabEventReporter", "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabEventReporter", "mobShow", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0h3R] */
    public C1193490h3Q(C0ZHL c0zhl, C1193520h3T c1193520h3T) {
        this.LIZ = c0zhl;
        this.LIZIZ = c1193520h3T;
    }
}
