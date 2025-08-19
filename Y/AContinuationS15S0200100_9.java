package Y;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AContinuationS15S0200100_9 implements Continuation {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS15S0200100_9 aContinuationS15S0200100_9, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        long jCurrentTimeMillis = System.currentTimeMillis() - aContinuationS15S0200100_9.j2;
        DraftBoxViewHolder draftBoxViewHolder = (DraftBoxViewHolder) aContinuationS15S0200100_9.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        int iIntValue = ((Number) result).intValue();
        draftBoxViewHolder.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "load_info");
        eventMapBuilderNewBuilder.appendParam("count", iIntValue);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_draft_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder", "mobEntranceLoad", "(IJ)V", "0");
        if (task.isCompleted() && ((Number) task.getResult()).intValue() > 0) {
            Object result2 = task.getResult();
            Function1 function1 = (Function1) aContinuationS15S0200100_9.l1;
            Intrinsics.checkNotNull(result2);
            function1.invoke(result2);
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS15S0200100_9 aContinuationS15S0200100_9, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        long jCurrentTimeMillis = System.currentTimeMillis() - aContinuationS15S0200100_9.j2;
        PrivateAndDraftViewHolder privateAndDraftViewHolder = (PrivateAndDraftViewHolder) aContinuationS15S0200100_9.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        int iIntValue = ((Number) result).intValue();
        privateAndDraftViewHolder.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "load_info");
        eventMapBuilderNewBuilder.appendParam("count", iIntValue);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_draft_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder", "mobEntranceLoad", "(IJ)V", "0");
        if (task.isCompleted() && ((Number) task.getResult()).intValue() > 0) {
            Object result2 = task.getResult();
            Function1 function1 = (Function1) aContinuationS15S0200100_9.l1;
            Intrinsics.checkNotNull(result2);
            function1.invoke(result2);
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0003: IPUT (r2 I:long), (r0 I:Y.AContinuationS15S0200100_9) (LINE:67239939) Y.AContinuationS15S0200100_9.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0005: IPUT (r4 I:java.lang.Object), (r0 I:Y.AContinuationS15S0200100_9) (LINE:67239941) Y.AContinuationS15S0200100_9.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.AContinuationS15S0200100_9, java.lang.Object] */
    public AContinuationS15S0200100_9(long j, long j2, DraftBoxViewHolder draftBoxViewHolder, Function1<? super Integer, Unit> function1) {
        long j3;
        Object obj;
        obj.$t = function1;
        obj.j2 = j3;
        obj.l0 = obj;
        obj.l1 = draftBoxViewHolder;
        ?? obj2 = new Object();
    }
}
