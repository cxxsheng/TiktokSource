package bolts;

/* loaded from: classes32.dex */
public class TaskCompletionSource<TResult> {
    public final Task<TResult> LIZ = new Task<>();

    public Task<TResult> getTask() {
        return this.LIZ;
    }

    public final void LIZ() {
        if (this.LIZ.trySetCancelled()) {
        } else {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public final boolean LIZLLL(Exception exc) {
        return this.LIZ.trySetError(exc);
    }

    public boolean trySetResult(TResult tresult) {
        return this.LIZ.trySetResult(tresult);
    }

    public final void LIZIZ(Exception exc) {
        if (LIZLLL(exc)) {
        } else {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public final void LIZJ(TResult tresult) {
        if (trySetResult(tresult)) {
        } else {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }
}
