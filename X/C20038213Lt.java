package X;

import com.douyin.janna.Janna;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.13Lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20038213Lt {
    public static volatile C20038213Lt LJ;
    public boolean LIZ;
    public TransmitHandler LIZIZ;
    public TransmitHandler LIZJ;
    public Janna LIZLLL;

    public static C20038213Lt LIZ() {
        if (LJ == null) {
            synchronized (C20038213Lt.class) {
                if (LJ == null) {
                    LJ = new C20038213Lt();
                }
            }
        }
        return LJ;
    }

    public final void LIZJ(Runnable runnable) {
        TransmitHandler transmitHandler = this.LIZJ;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(runnable, 0L);
        }
    }

    public final void LIZIZ(long j, Runnable runnable) {
        TransmitHandler transmitHandler = this.LIZIZ;
        if (transmitHandler != null && runnable != null && j >= 0) {
            transmitHandler.postDelayed(runnable, j);
        }
    }
}
