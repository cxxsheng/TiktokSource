package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ActionType;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLG {
    public static C0RLH LIZJ(C0RLH msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZIZ = msg.LIZIZ();
        ActionType actionType = ActionType.COMPLETE;
        String strLIZJ = msg.LIZJ();
        String strLJ = msg.LJ();
        List<String> listLIZLLL = msg.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        return new C0RLH(strLIZIZ, actionType, strLIZJ, strLJ, listLIZLLL, StringBuilderCache.release(sb), System.currentTimeMillis(), "");
    }

    public static C0RLH LIZ(String actionName, String creationID) {
        String traceId = UUID.randomUUID().toString();
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(creationID, "creationID");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        ActionType actionType = ActionType.START;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        return new C0RLH(actionName, actionType, creationID, traceId, arrayList, StringBuilderCache.release(sb), System.currentTimeMillis(), "");
    }

    public static C0RLH LIZIZ(C0RLH msg, String errorMsg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String strLIZIZ = msg.LIZIZ();
        ActionType actionType = ActionType.ERROR;
        String strLIZJ = msg.LIZJ();
        String strLJ = msg.LJ();
        List<String> listLIZLLL = msg.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        return new C0RLH(strLIZIZ, actionType, strLIZJ, strLJ, listLIZLLL, StringBuilderCache.release(sb), System.currentTimeMillis(), errorMsg);
    }
}
