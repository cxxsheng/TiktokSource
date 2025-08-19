package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Yyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896060Yyn<TTaskResult, TContinuationResult> implements Continuation {
    public static final C896060Yyn<TTaskResult, TContinuationResult> a = new C896060Yyn<>();

    @Override // bolts.Continuation
    public final Object then(Task task) {
        if (task.isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchHistoryWordApi: deleteHistoryWord, error = ");
            sb.append(task.getError());
            C1181120gjT.LIZJ("SearchLog", StringBuilderCache.release(sb), null);
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchHistoryWordApi: deleteHistoryWord, result = ");
        sb2.append((String) task.getResult());
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb2));
        return null;
    }
}
