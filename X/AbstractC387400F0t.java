package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;

/* renamed from: X.0F0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC387400F0t {
    public final InterfaceC387440F0x LIZ;
    public final C0F2Y LIZIZ;
    public final long LIZJ;

    public abstract C387310F0k LIZ(int i, Object obj, Object obj2, List<? extends C0FCX> list);

    public final C387310F0k LIZIZ(int i) {
        return LIZ(i, this.LIZ.getKey(i), this.LIZ.LIZJ(i), this.LIZIZ.LJIIL(i, this.LIZJ));
    }

    public AbstractC387400F0t(long j, boolean z, InterfaceC387440F0x interfaceC387440F0x, C0F2Y c0f2y) {
        int iLJII;
        this.LIZ = interfaceC387440F0x;
        this.LIZIZ = c0f2y;
        int iLJI = UserPublishActiveness.INVALID_VALUE;
        if (z) {
            iLJII = C0F43.LJII(j);
        } else {
            iLJII = UserPublishActiveness.INVALID_VALUE;
            iLJI = C0F43.LJI(j);
        }
        this.LIZJ = C0F42.LIZ(0, iLJII, 0, iLJI);
    }
}
