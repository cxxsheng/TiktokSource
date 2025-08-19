package X;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0DsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356910DsE implements InterfaceC356500DrZ {
    public final Job LIZ;

    @Override // X.InterfaceC356500DrZ
    public final void cancel() {
        Job.DefaultImpls.cancel$default(this.LIZ, (CancellationException) null, 1, (Object) null);
    }

    public C356910DsE(Job job) {
        Intrinsics.checkNotNullParameter(job, "job");
        this.LIZ = job;
    }
}
