package X;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.Map;

/* renamed from: X.0vDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ChoreographerFrameCallbackC1737780vDJ implements Choreographer.FrameCallback {
    public static final ChoreographerFrameCallbackC1737780vDJ a = new ChoreographerFrameCallbackC1737780vDJ();

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (C1737750vDG.LJFF && C1737750vDG.LIZJ > 0) {
            C1737750vDG.LIZLLL = SystemClock.elapsedRealtime();
            Map<String, String> map = C1737750vDG.LJIIIZ;
            map.put(C1737750vDG.LIZJ("resume"), String.valueOf(C1737750vDG.LIZLLL - C1737750vDG.LIZJ));
            map.put(C1737750vDG.LIZJ("preload_msg"), String.valueOf(C1737750vDG.LJIIIIZZ));
        }
    }
}
