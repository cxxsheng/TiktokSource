package X;

import android.util.Log;

/* renamed from: X.0Lom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C558610Lom {
    public final C558620Lon LIZ;

    public final void LIZ(long j) {
        this.LIZ.LIZIZ = Long.valueOf(j);
    }

    public final void LIZIZ(Throwable th) {
        this.LIZ.LIZJ = Log.getStackTraceString(th);
    }

    public C558610Lom(int i) {
        C558620Lon c558620Lon = new C558620Lon();
        this.LIZ = c558620Lon;
        c558620Lon.LIZ = Integer.valueOf(i);
    }
}
