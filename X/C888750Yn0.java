package X;

import android.os.Handler;
import android.os.Message;
import bolts.Continuation;
import bolts.Task;

/* renamed from: X.0Yn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888750Yn0<TTaskResult> implements Continuation<TTaskResult, Object> {
    public final Handler a;
    public final int b;

    @Override // bolts.Continuation
    public final Object then(Task<TTaskResult> task) {
        Handler handler = this.a;
        if (handler == null) {
            return null;
        }
        Message messageObtainMessage = handler.obtainMessage(this.b);
        if (task.isCancelled()) {
            messageObtainMessage.obj = null;
        } else if (task.isFaulted()) {
            messageObtainMessage.obj = task.getError();
        } else {
            messageObtainMessage.obj = task.getResult();
        }
        this.a.sendMessage(messageObtainMessage);
        return null;
    }

    public C888750Yn0(Handler handler, int i) {
        this.a = handler;
        this.b = i;
    }
}
