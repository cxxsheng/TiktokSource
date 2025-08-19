package X;

import com.ss.android.ugc.aweme.watch_video_task.model.TaskState;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146450fpY {
    public static boolean LIZ(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new TaskState[]{TaskState.FINISH, TaskState.SUBMITTING, TaskState.SUBMITTED}).contains(state);
    }
}
