package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.RecordPageComponentDelayTimingFix;
import com.ss.android.ugc.aweme.property.ToolLowEndOptimizeStateDispatch;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690140QvR {
    public static final List<InterfaceC690160QvT> LIZ;
    public static ScheduleType LIZIZ;
    public static final Map<Integer, ScheduleType> LIZJ;
    public static C690190QvW LIZLLL;

    static {
        List<InterfaceC690160QvT> arrayList;
        if (((Boolean) RecordPageComponentDelayTimingFix.LIZ.getValue()).booleanValue()) {
            arrayList = new CopyOnWriteArrayList<>();
        } else {
            arrayList = new ArrayList<>();
        }
        LIZ = arrayList;
        LIZIZ = ScheduleType.DEFAULT;
        LIZJ = new LinkedHashMap();
    }

    public static final void LIZ() {
        while (true) {
            ScheduleType scheduleTypeRemove = LIZJ.remove(Integer.valueOf(LIZIZ.ordinal() + 1));
            if (scheduleTypeRemove == null) {
                return;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch next state=");
            sb.append(scheduleTypeRemove);
            ToolsLogUtil.i(c1339120kqJ, "RecordLoadStrategy", StringBuilderCache.release(sb));
            LIZLLL(scheduleTypeRemove);
        }
    }

    public static final void LIZLLL(ScheduleType scheduleType) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchLoadStateOnly ");
        sb.append(scheduleType);
        ToolsLogUtil.i(c1339120kqJ, "RecordLoadStrategy", StringBuilderCache.release(sb));
        LIZIZ = scheduleType;
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC690160QvT) it.next()).LIZ(LIZIZ);
        }
    }

    public static final void LIZJ(ScheduleType scheduleType) {
        if (LIZIZ.compareTo(scheduleType) >= 0) {
            return;
        }
        if (ToolLowEndOptimizeStateDispatch.LIZ() && scheduleType.ordinal() > ScheduleType.UI_FRAME_AVAILABLE.ordinal()) {
            if (LIZIZ.ordinal() + 1 != scheduleType.ordinal() && scheduleType != ScheduleType.ACTIVITY_DESTROY) {
                LIZJ.put(Integer.valueOf(scheduleType.ordinal()), scheduleType);
                return;
            } else {
                LIZLLL(scheduleType);
                LIZ();
                return;
            }
        }
        while (LIZIZ.ordinal() < scheduleType.ordinal()) {
            LIZLLL(ScheduleType.values()[LIZIZ.ordinal() + 1]);
        }
        if (!ToolLowEndOptimizeStateDispatch.LIZ()) {
            return;
        }
        LIZ();
    }

    public static void LIZIZ(InterfaceC680210QfQ interfaceC680210QfQ, final Function0 init) {
        final ScheduleType scheduleType = ScheduleType.DEFAULT;
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
        Intrinsics.checkNotNullParameter(init, "init");
        if (RecordComponentsPerfExperiment.LIZ()) {
            scheduleType = ScheduleType.ACTIVITY_ENTER_ANIMATION_END;
        }
        if (scheduleType.compareTo(LIZIZ) <= 0) {
            init.invoke();
        } else {
            LIZ.add(new InterfaceC690160QvT() { // from class: X.0QvS
                @Override // X.InterfaceC690160QvT
                public final void LIZ(ScheduleType state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (scheduleType == state) {
                        init.invoke();
                    }
                }
            });
        }
    }
}
