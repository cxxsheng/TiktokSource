package X;

/* renamed from: X.0IFV, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IFV {
    public volatile int a;
    public volatile boolean b;
    public C0IFZ c;

    public abstract void LIZIZ(int i, Thread thread, long j, String str, String str2, Throwable th);

    public C0IFV() {
        C0IFZ c0ifz = C0IFZ.LIZ;
        int i = C460320Hud.LIZ;
        this.a = 60;
        this.b = true;
        this.c = c0ifz;
        this.a = 60;
        this.b = true;
        this.c = c0ifz;
    }

    public final void LIZ(int i, Thread thread, long j, String str, String str2, Throwable th) {
        if (this.b && i == (this.a & i)) {
            LIZIZ(i, thread, j, str, str2, th);
        }
    }
}
