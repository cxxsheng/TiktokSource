package X;

import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;

/* renamed from: X.0GkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428540GkT<T> implements C08VT {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Status status;
        Status status2;
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null) {
            status = taskStatus.getStatus();
        } else {
            status = null;
        }
        if (status != Status.APPLY_SUCCESS) {
            if (taskStatus != null) {
                status2 = taskStatus.getStatus();
            } else {
                status2 = null;
            }
            if (status2 != Status.REMOVE_SUCCESS) {
                return;
            } else {
                throw null;
            }
        }
        throw null;
    }
}
