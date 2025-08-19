package X;

import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;

/* renamed from: X.0RZA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RZA implements ITask {
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        UploaderService.LIZ(true);
    }
}
