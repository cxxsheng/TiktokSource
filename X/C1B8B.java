package X;

import Y.ASListenerS32S0100000_46;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8B, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8B implements InterfaceC1230500i17 {
    public final RecyclerView LIZ;
    public final C1B8C LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081 A[PHI: r7
      0x0081: PHI (r7v3 int) = (r7v0 int), (r7v0 int), (r7v4 int) binds: [B:41:0x007e, B:107:0x0081, B:53:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c1 A[PHI: r7
      0x00c1: PHI (r7v1 int) = (r7v0 int), (r7v0 int), (r7v4 int) binds: [B:41:0x007e, B:106:0x00c1, B:53:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014e  */
    @Override // X.InterfaceC1230500i17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r11) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B8B.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public C1B8B(RecyclerView mRecyclerView, C1B8C loader) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.LIZ = mRecyclerView;
        this.LIZIZ = loader;
        this.LJ = -1;
        this.LJFF = -1;
        mRecyclerView.addOnScrollListener(new ASListenerS32S0100000_46(this, 19));
    }
}
