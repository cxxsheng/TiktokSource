package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1123020fDl {
    public static boolean LIZ;
    public static String LIZIZ;
    public static long LIZJ;
    public static int LIZLLL = -1;
    public static boolean LJ;
    public static int LJFF;
    public static int LJI;

    public static boolean LIZ() {
        if (LIZ || !HangoutWidgetGuideServiceImpl.a.LIZJ(LIZIZ)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        long j;
        if (LIZ) {
            LogLevel logLevel = LogLevel.VERBOSE;
            return;
        }
        LIZ = true;
        if (!HangoutWidgetGuideServiceImpl.a.LIZJ(LIZIZ)) {
            LogLevel logLevel2 = LogLevel.VERBOSE;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("install_name", LIZIZ);
        C1259950imc c1259950imc = C997103oM.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1259950imc, "getInstance(...)");
        eventMapBuilderNewBuilder.appendParam("app_start_duration", c1259950imc.LJII("app_start_to_main_focus"));
        long j2 = c1259950imc.LJIIIIZZ;
        long j3 = -1;
        if (j2 > 0 && jCurrentTimeMillis > 0 && jCurrentTimeMillis >= j2) {
            j = jCurrentTimeMillis - j2;
        } else {
            j = -1;
        }
        eventMapBuilderNewBuilder.appendParam("first_feed_duration", j);
        long j4 = c1259950imc.LJIIIIZZ;
        long j5 = LIZJ;
        if (j4 > 0 && j5 > 0 && j5 >= j4) {
            j3 = j5 - j4;
        }
        LogLevel logLevel3 = LogLevel.VERBOSE;
        int i = 0;
        if (j3 > 0 && j3 <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cold_boot_application_to_splash", "cold_boot_splash_to_main", "cold_boot_main_create_to_resume"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            for (String str : listListOf) {
                C1259950imc c1259950imc2 = C997103oM.LIZ;
                Intrinsics.checkNotNullExpressionValue(c1259950imc2, "getInstance(...)");
                long jLJII = c1259950imc2.LJII(str);
                LogLevel logLevel4 = LogLevel.VERBOSE;
                arrayList.add(TuplesKt.to(str, Long.valueOf(jLJII)));
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    pair.getFirst();
                    if (((Number) pair.getSecond()).longValue() > 1000) {
                        break;
                    }
                }
                i = 1;
            } else {
                i = 1;
            }
        }
        eventMapBuilderNewBuilder.appendParam("pre_launch_state", 1 ^ i);
        eventMapBuilderNewBuilder.appendParam("status", LJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("request_type", LIZLLL);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        LogLevel logLevel5 = LogLevel.VERBOSE;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_widget_launch", mapBuilder, "com.bytedance.ies.ugc.aweme.hangout.desktopguide.mob.HangoutWidgetLaunchMob", "com.bytedance.ies.ugc.aweme.hangout.desktopguide.mob.HangoutWidgetLaunchMob", "report", "()V", "0");
    }
}
