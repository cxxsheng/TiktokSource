package X;

import android.os.Handler;
import android.os.Message;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;

/* renamed from: X.0Ymz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888740Ymz<TTaskResult> implements Continuation<TTaskResult, Object> {
    public final Handler a;

    public C888740Ymz(WeakHandler weakHandler) {
        this.a = weakHandler;
    }

    @Override // bolts.Continuation
    public final Object then(Task<TTaskResult> task) {
        if (this.a != null && task != null && !task.isCancelled()) {
            Message messageObtainMessage = this.a.obtainMessage(0);
            if (task.isFaulted()) {
                messageObtainMessage.obj = task.getError();
            } else {
                TTaskResult result = task.getResult();
                messageObtainMessage.obj = result;
                if (result == null) {
                    return null;
                }
            }
            this.a.sendMessage(messageObtainMessage);
        }
        return null;
    }
}
