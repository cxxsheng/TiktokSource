package X;

import com.bytedance.live.livelink.kmp.api.base.video.Status;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1U, reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class C0P1U {
    public static void LIZ(C0P1W c0p1w) {
        c0p1w.LIZLLL(Status.READY);
    }

    public static void LIZIZ(C0P1W c0p1w) {
        c0p1w.LIZLLL(Status.PAUSED);
    }

    public static void LIZLLL(C0P1W c0p1w) {
        c0p1w.LIZLLL(Status.UNDEFINED);
    }

    public static void LJ(C0P1W c0p1w) {
        c0p1w.LIZLLL(Status.RESUMED);
    }

    public static void LJFF(C0P1W c0p1w) {
        c0p1w.LIZLLL(Status.STARTED);
    }

    public static void LJI(C0P1W c0p1w) {
        c0p1w.LIZLLL(Status.STOPPED);
    }

    public static void LIZJ(C0P1W c0p1w, C0P0K frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Iterator<C0P1W> it = c0p1w.LIZIZ().iterator();
        while (it.hasNext()) {
            it.next().LIZJ(frame);
        }
    }
}
