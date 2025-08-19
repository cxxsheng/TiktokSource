package X;

import Y.ASListenerS22S0100000_33;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701980uHZ implements InterfaceC1697870uAw {
    public final RecyclerView LIZ;
    public final InterfaceC1700010uEO LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[PHI: r4
      0x0058: PHI (r4v3 int) = (r4v0 int), (r4v0 int), (r4v4 int) binds: [B:26:0x0055, B:67:0x0058, B:34:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[PHI: r4
      0x007a: PHI (r4v1 int) = (r4v0 int), (r4v0 int), (r4v4 int) binds: [B:26:0x0055, B:66:0x007a, B:34:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1697870uAw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r12) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1701980uHZ.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public C1701980uHZ(RecyclerView mRecyclerView, InterfaceC1700010uEO mOnVerticalPreloadListener) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mOnVerticalPreloadListener, "mOnVerticalPreloadListener");
        this.LIZ = mRecyclerView;
        this.LIZIZ = mOnVerticalPreloadListener;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
        mRecyclerView.addOnScrollListener(new ASListenerS22S0100000_33(this, 10));
    }
}
