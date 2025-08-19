package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.coloring.UGActiveDaysManager;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C550201yT implements InterfaceC1254380idd {
    @Override // X.InterfaceC1254380idd
    public final boolean LIZLLL(String str) {
        Map<String, JsonObject> mapLIZ;
        if (Intrinsics.areEqual("launch_log", str) || ((mapLIZ = C01QV.LIZ().LIZ()) != null && mapLIZ.containsKey(str))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1254380idd
    public void onEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        long jLongValue;
        if (str != null && jSONObject2 != null) {
            if (Intrinsics.areEqual("launch_log", str)) {
                Lazy lazy = UGActiveDaysManager.LIZ;
                CrashlyticsWrapper.log("UGActiveDaysManager", "updateActiveDaysByKey");
                try {
                    String[] stringArray = ((Keva) UGActiveDaysManager.LIZ.getValue()).getStringArray("contact_dialog_max_timeug_low_live_active_days", new String[0]);
                    Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (String str2 : stringArray) {
                        Intrinsics.checkNotNull(str2);
                        copyOnWriteArrayList.add(Long.valueOf(Long.parseLong(str2)));
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.col4.uga2", "gact2day1ti", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                }
                if (copyOnWriteArrayList.isEmpty()) {
                    jLongValue = 0;
                } else {
                    jLongValue = ((Number) copyOnWriteArrayList.get(CollectionsKt__CollectionsKt.getLastIndex(copyOnWriteArrayList))).longValue();
                }
                if (DateUtils.isSameDay(jLongValue)) {
                    CrashlyticsWrapper.log("UGActiveDaysManager", "same day");
                } else {
                    if (jLongValue > System.currentTimeMillis()) {
                        copyOnWriteArrayList.clear();
                    }
                    copyOnWriteArrayList.add(Long.valueOf(System.currentTimeMillis()));
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                    }
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    if (strArr != null) {
                        Keva keva = (Keva) UGActiveDaysManager.LIZ.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("contact_dialog_max_time");
                        sb.append("ug_low_live_active_days");
                        keva.storeStringArray(StringBuilderCache.release(sb), strArr);
                    }
                }
            }
            try {
                if (C550101yS.LIZLLL(str, jSONObject2)) {
                    if (!C373601Ql.LIZ()) {
                        CrashlyticsWrapper.log("UploaderEventColoringManager", "拦截成功，进行数据上报 ");
                    }
                    List listLIZIZ = C550101yS.LIZIZ(str);
                    AbstractC1253030ibS abstractC1253030ibS = C550101yS.LIZIZ;
                    if (abstractC1253030ibS != null) {
                        Map mapLIZJ = C550101yS.LIZJ(listLIZIZ, jSONObject2);
                        if (mapLIZJ == null) {
                            mapLIZJ = new HashMap();
                        }
                        C5636021n.LIZ(mapLIZJ, str, ((C1252820ib7) abstractC1253030ibS).LJJIFFI, ((C1252820ib7) abstractC1253030ibS).LJJI, abstractC1253030ibS.LJ(), C550101yS.LIZ, Long.valueOf(abstractC1253030ibS.LIZLLL()));
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.rou1.col4.UploaderEventColoringManager$GlobalEventCallbackImpl", "oe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
