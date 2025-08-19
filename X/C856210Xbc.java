package X;

import android.os.SystemClock;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.dialog.monitor.PopViewMonitorDataManager;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856210Xbc implements Function4<String, PopViewState, PopViewState, Boolean, Unit> {
    public final String a;
    public final boolean b;
    public final C112J c;
    public Function0<Unit> d;

    public C856210Xbc(String taskId, boolean z, C112J context) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = taskId;
        this.b = z;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(String str, PopViewState fromState, PopViewState popViewState, Boolean bool) {
        PopViewState toState = popViewState;
        bool.booleanValue();
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId ");
        sb.append(this.a);
        sb.append(" fromState ");
        sb.append(fromState);
        sb.append(" toState ");
        sb.append(toState);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = C856220Xbd.LIZ[toState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    Lazy lazy = PopViewMonitorDataManager.LIZ;
                    PopViewMonitorDataManager.LIZ(this.a);
                    Function0<Unit> function0 = this.d;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            } else {
                Lazy lazy2 = PopViewMonitorDataManager.LIZ;
                PopViewMonitorDataManager.LIZ(this.a);
                Function0<Unit> function02 = this.d;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        } else {
            Lazy lazy3 = PopViewMonitorDataManager.LIZ;
            String taskId = this.a;
            boolean z = this.b;
            C112J context = this.c;
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(context, "context");
            ((ConcurrentLinkedDeque) PopViewMonitorDataManager.LIZ.getValue()).push(new C855960XbD(taskId, SystemClock.elapsedRealtime(), z, context));
        }
        return Unit.INSTANCE;
    }
}
