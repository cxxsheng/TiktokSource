package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.utils.CompilationState;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2055207ud {
    public static boolean LIZIZ;
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static String LIZJ = "";

    public static void LIZ(CompilationState state) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(state, "state");
        if (LIZIZ) {
            return;
        }
        HashMap<String, Long> map = LIZ;
        Long l = map.get(state.getState());
        long jLongValue2 = 0;
        if (l == null || l.longValue() < 0) {
            map.put(state.getState(), Long.valueOf(System.currentTimeMillis()));
            CompilationState compilationState = CompilationState.ONPREDRAW;
            if (state == compilationState) {
                LIZIZ = true;
                Long l2 = map.get(CompilationState.ONSHOW.getState());
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l3 = map.get(compilationState.getState());
                if (l3 != null) {
                    jLongValue2 = l3.longValue();
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("bindTime", jLongValue2 - jLongValue);
                eventMapBuilderNewBuilder.appendParam("enter_method", LIZJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mix_dialog_bind_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.utils.CompilationDurationUtil", "com.ss.android.ugc.aweme.detail.utils.CompilationDurationUtil", "tryReportTime", "()V", "0");
            }
        }
    }
}
