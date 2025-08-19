package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19705711wa implements InterfaceC19675511ri {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final long LJFF;

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public C19705711wa() {
        this(-1, -1L, -1, -1L, -1L, "");
    }

    public C19705711wa(int i, long j, int i2, long j2, long j3, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = i2;
        this.LJFF = j3;
    }
}
