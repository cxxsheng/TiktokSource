package X;

import Y.ASListenerS18S0100000_28;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PreloadChecker")
/* renamed from: X.0kDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315230kDm implements InterfaceC1230500i17 {
    public final RecyclerView LIZ;
    public final InterfaceC1313810kBU LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[PHI: r3
      0x0070: PHI (r3v3 int) = (r3v0 int), (r3v0 int), (r3v4 int) binds: [B:32:0x006d, B:73:0x0070, B:40:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092 A[PHI: r3
      0x0092: PHI (r3v1 int) = (r3v0 int), (r3v0 int), (r3v4 int) binds: [B:32:0x006d, B:72:0x0092, B:40:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1230500i17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r12) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1315230kDm.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public C1315230kDm(RecyclerView mRecyclerView, InterfaceC1313810kBU mOnVerticalPreloadListener) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mOnVerticalPreloadListener, "mOnVerticalPreloadListener");
        this.LIZ = mRecyclerView;
        this.LIZIZ = mOnVerticalPreloadListener;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
        mRecyclerView.addOnScrollListener(new ASListenerS18S0100000_28(this, 18));
    }
}
