package X;

import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.10pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19409210pr {
    public final String LIZ;
    public C19409710pw LIZIZ;
    public long LIZJ;

    public final void LIZ() {
        C19409710pw c19409710pw;
        String str;
        String str2;
        String str3;
        JSONObject jsonObject;
        if (this.LIZJ != 0 && (c19409710pw = this.LIZIZ) != null) {
            CardEntry cardEntry = c19409710pw.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IProfileCardEntryView.CardAppearance.CurrentPage currentPage = c19409710pw.LJI.getCurrentPage();
            IProfileCardEntryView.CardAppearance.CurrentPage currentPage2 = IProfileCardEntryView.CardAppearance.CurrentPage.ALL_SERVICE;
            if (currentPage == currentPage2) {
                EditPageInfoStruct editPageInfoStruct = cardEntry.editPageInfo;
                if (editPageInfoStruct != null) {
                    str = editPageInfoStruct.title;
                } else {
                    str = null;
                }
            } else {
                str = cardEntry.title;
            }
            if (c19409710pw.LJI.getCurrentPage() == currentPage2) {
                EditPageInfoStruct editPageInfoStruct2 = cardEntry.editPageInfo;
                if (editPageInfoStruct2 != null) {
                    str2 = editPageInfoStruct2.subtitle;
                } else {
                    str2 = null;
                }
            } else {
                str2 = cardEntry.subtitle;
            }
            if (cardEntry.type == 120) {
                str3 = "more_function";
            } else {
                IProfileCardEntryView iProfileCardEntryView = c19409710pw.LJI;
                if (iProfileCardEntryView instanceof C19409510pu) {
                    str3 = "function";
                } else {
                    str3 = "service";
                    if (!(iProfileCardEntryView instanceof C192333106e) && Intrinsics.areEqual(c19409710pw.LIZIZ, AccountProxyService.userService().getCurUserId())) {
                        str3 = "";
                    }
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
            eventMapBuilderNewBuilder.appendParam("to_user_id", c19409710pw.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("function_id", String.valueOf(cardEntry.type));
            eventMapBuilderNewBuilder.appendParam("function_type", str3);
            eventMapBuilderNewBuilder.appendParam("function_name", str);
            eventMapBuilderNewBuilder.appendParam("sub_content", str2);
            eventMapBuilderNewBuilder.appendParam("is_red_dot", c19409710pw.LJ);
            eventMapBuilderNewBuilder.appendParam("index", c19409710pw.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("stay_duration", System.currentTimeMillis() - this.LIZJ);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNull(mapBuilder);
            linkedHashMap.putAll(mapBuilder);
            Map mapEmptyMap = c19409710pw.LJII;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            HashMap map = new HashMap(mapEmptyMap);
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!linkedHashMap.containsKey(key)) {
                    linkedHashMap.put(key, value);
                }
            }
            String str4 = cardEntry.eventParams;
            if (str4 != null && (jsonObject = JsonUtilKt.toJsonObject(str4)) != null) {
                try {
                    Iterator<String> itKeys = jsonObject.keys();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jsonObject.get(next).toString());
                            if (!linkedHashMap.containsKey(next)) {
                                linkedHashMap.put(next, jsonObject.get(next).toString());
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ada.EditCardPageDurationUtils", "processServerMobParam", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th, "processServerMobParam error");
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
            eventMapBuilderNewBuilder2.appendParam((Map<? extends String, ? extends String>) null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_expand_service_function_stay_duration", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobStayDuration", "(Ljava/util/Map;Ljava/util/Map;)V", "0");
        }
        this.LIZJ = 0L;
    }

    public C19409210pr(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
    }
}
