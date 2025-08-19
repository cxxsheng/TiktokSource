package X;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504160Jj9<TTaskResult, TContinuationResult> implements Continuation {
    public static final C504160Jj9<TTaskResult, TContinuationResult> a = new C504160Jj9<>();

    @Override // bolts.Continuation
    public final Object then(Task<BaseResponse> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted()) {
            EventBusWrapper.post(new C504120Jj5());
            return null;
        }
        return null;
    }
}
