package X;

import bolts.Continuation;
import bolts.Task;

/* renamed from: X.0HEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442050HEy<TTaskResult, TContinuationResult> implements Continuation {
    public static final C442050HEy<TTaskResult, TContinuationResult> a = new C442050HEy<>();

    @Override // bolts.Continuation
    public final Object then(Task task) {
        return task;
    }
}
