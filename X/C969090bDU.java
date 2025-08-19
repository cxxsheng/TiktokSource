package X;

import Y.AObjectS117S0000000_23;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* renamed from: X.0bDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969090bDU<T> {
    public String LIZ;
    public C969060bDR LIZIZ;
    public InterfaceC374330EfE<? super T> LIZJ;
    public Job LIZLLL;
    public Function1<? super T, Boolean> LJ = new AObjectS117S0000000_23(1);
    public InterfaceC969050bDQ LJFF;

    public final void LIZ() {
        C969060bDR c969060bDR;
        C969080bDT c969080bDT;
        Job job;
        Job job2 = this.LIZLLL;
        boolean z = false;
        if (job2 != null && !job2.isActive()) {
            z = true;
        }
        if (!z && (job = this.LIZLLL) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        InterfaceC374330EfE<? super T> interfaceC374330EfE = this.LIZJ;
        if ((interfaceC374330EfE instanceof C969080bDT) && (c969080bDT = (C969080bDT) interfaceC374330EfE) != null) {
            c969080bDT.LIZ = new AObjectS117S0000000_23(0);
        }
        InterfaceC969050bDQ interfaceC969050bDQ = this.LJFF;
        if (interfaceC969050bDQ != null && (c969060bDR = this.LIZIZ) != null) {
            c969060bDR.LIZIZ.remove(String.valueOf(interfaceC969050bDQ.hashCode()));
        }
    }
}
