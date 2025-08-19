package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849890XFo {
    public static final Map<Pair<List<String>, String>, Pair<String, String>> LIZ = new LinkedHashMap();
    public static final Map<String, Pair<String, String>> LIZIZ = new LinkedHashMap();
    public static final Set<Pair<String, String>> LIZJ = new LinkedHashSet();

    public static Pair LIZJ(String businessId, String tabId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Pair pair = (Pair) ((LinkedHashMap) LIZIZ).get(businessId);
        if (pair != null) {
            return pair;
        }
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            if (Intrinsics.areEqual(businessId, ((Pair) entry.getKey()).getSecond()) && ((List) ((Pair) entry.getKey()).getFirst()).contains(tabId)) {
                return (Pair) entry.getValue();
            }
        }
        return null;
    }

    public static void LIZIZ(final String businessId, final String moduleId, final String modulePos) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(modulePos, "modulePos");
        if (moduleId.length() == 0) {
            return;
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0XFp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C849890XFo.LIZIZ.put(businessId, new Pair<>(moduleId, modulePos));
            }
        });
    }

    public static void LIZ(final String businessId, final String moduleId, final String modulePos, final List supportTabs) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(supportTabs, "supportTabs");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(modulePos, "modulePos");
        if (moduleId.length() == 0) {
            return;
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0XFn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C849890XFo.LIZ.put(new Pair<>(supportTabs, businessId), new Pair<>(moduleId, modulePos));
            }
        });
    }

    public static void LIZLLL(String businessId, String entranceStatus, String showPage, String enterMethod) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Pair<String, String> pairLIZJ = LIZJ(businessId, showPage);
        if (pairLIZJ == null) {
            return;
        }
        Set<Pair<String, String>> set = LIZJ;
        if (set.contains(pairLIZJ)) {
            return;
        }
        String first = pairLIZJ.getFirst();
        String second = pairLIZJ.getSecond();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", showPage);
        eventMapBuilderNewBuilder.appendParam("module_id", first);
        eventMapBuilderNewBuilder.appendParam("module_pos", second);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_navigation_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.ModuleShowUtils", "com.ss.android.ugc.aweme.sidebar.ModuleShowUtils", "mobModuleShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        set.add(pairLIZJ);
    }
}
