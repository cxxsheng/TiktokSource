package X;

import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;

/* renamed from: X.0ldS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369590ldS<T> implements C08VT {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null) {
            taskStatus.getStatus();
        }
        Status status = Status.TASK_START;
        throw null;
    }
}
