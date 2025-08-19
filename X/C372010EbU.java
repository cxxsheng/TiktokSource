package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372010EbU {
    public final ParcelableSnapshotMutableState LIZ;
    public C326830Cko LIZIZ;
    public final C372000EbT LIZJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0EbT] */
    public C372010EbU() {
        C326830Cko c326830Cko = new C326830Cko(false, false);
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(c326830Cko, C385960Exz.LIZ);
        this.LIZIZ = new C326830Cko(false, false);
        this.LIZJ = new InterfaceC372020EbV() { // from class: X.0EbT
            @Override // X.InterfaceC372020EbV
            public final long LJJLIIIJL(int i, long j) {
                if (i == 1) {
                    this.a.LIZ(true, true);
                }
                int i2 = C0EYM.LJ;
                return C0EYM.LIZIZ;
            }

            @Override // X.InterfaceC372020EbV
            public final Object LJLIL(long j, Continuation<? super C371510Eag> continuation) {
                this.a.LIZ(true, false);
                return new C371510Eag(C371510Eag.LIZIZ);
            }

            @Override // X.InterfaceC372020EbV
            public final long LJJLIIIJLLLLLLLZ(int i, long j, long j2) {
                int i2 = C0EYM.LJ;
                return C0EYM.LIZIZ;
            }

            @Override // X.InterfaceC372020EbV
            public final Object LJLJJL(long j, long j2, Continuation<? super C371510Eag> continuation) {
                this.a.LIZ(false, false);
                return new C371510Eag(C371510Eag.LIZIZ);
            }
        };
    }

    public final void LIZ(boolean z, boolean z2) {
        C326830Cko c326830Cko = new C326830Cko(z, z2);
        if (!Intrinsics.areEqual(c326830Cko, this.LIZIZ)) {
            this.LIZIZ = c326830Cko;
            this.LIZ.setValue(c326830Cko);
        }
    }
}
