package X;

import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754180TbR {
    public static final <T> void LIZIZ(TaskCompletionSource<T> taskCompletionSource, T t2) {
        Intrinsics.checkNotNullParameter(taskCompletionSource, "<this>");
        if (!taskCompletionSource.trySetResult(t2)) {
            C545560LLb.LIZJ.LJ("safe catch, Cannot set the result of a completed task.");
        }
    }

    public static final <T> void LIZ(TaskCompletionSource<T> taskCompletionSource, Exception error) {
        Intrinsics.checkNotNullParameter(taskCompletionSource, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        if (!taskCompletionSource.LIZLLL(error)) {
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("safe catch, Cannot set the error on a completed task. ");
            sb.append(error);
            c545560LLb.LJ(StringBuilderCache.release(sb));
        }
    }
}
