package X;

import android.os.SystemClock;

/* renamed from: X.0iTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248340iTt implements InterfaceC1247010iRk {
    public long LIZ;
    public final long LIZIZ;

    public C1248340iTt(long j) {
        this.LIZIZ = j;
    }

    @Override // X.InterfaceC1247010iRk
    public final boolean LIZ(InterfaceC1247000iRj interfaceC1247000iRj, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!interfaceC1247000iRj.LIZ(str)) {
            this.LIZ = jElapsedRealtime;
            return true;
        }
        if (jElapsedRealtime - this.LIZ > this.LIZIZ) {
            this.LIZ = jElapsedRealtime;
            return true;
        }
        return false;
    }
}
