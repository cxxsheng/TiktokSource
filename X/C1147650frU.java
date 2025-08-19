package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0frU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147650frU {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public static String LJFF = "";
    public static String LJI = "";
    public static String LJII = "";

    public static int LIZ() {
        AtomicInteger atomicInteger = LJ;
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        if (iIncrementAndGet == 3) {
            if (!LIZLLL) {
                int i = 1;
                LIZLLL = true;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if ((!Intrinsics.areEqual(LJI, "home_page_lucky_bag") || (!Intrinsics.areEqual(LJII, "home_page_lucky_bag") && !Intrinsics.areEqual(LJII, "home_page_money_tab"))) && (!Intrinsics.areEqual(LJI, "home_page_camera") || !Intrinsics.areEqual(LJII, "home_page_camera"))) {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("entrance_is_duplicate", i);
                eventMapBuilderNewBuilder.appendParam("entrance_top_left", LJFF);
                eventMapBuilderNewBuilder.appendParam("entrance_top_right", LJI);
                eventMapBuilderNewBuilder.appendParam("entrance_bottom", LJII);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_home_entrance_duplicate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "mobEntranceDuplicate", "()V", "0");
            }
            atomicInteger.set(0);
        }
        return iIncrementAndGet;
    }
}
