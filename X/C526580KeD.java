package X;

import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C526580KeD implements InterfaceC526530Ke8<CreationData, String> {
    @Override // X.InterfaceC526530Ke8
    public final void LIZ(Task<CreationData, String> task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // X.InterfaceC526530Ke8
    public final void LIZJ(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // X.InterfaceC526530Ke8
    public final void LIZLLL(Task<CreationData, String> task, Task.Status status) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(status, "status");
    }
}
