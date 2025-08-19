package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.1DoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271221DoL {
    public final int LIZ;
    public final Queue<byte[]> LIZIZ = new LinkedList();
    public final Queue<Long> LIZJ = new LinkedList();
    public byte[] LIZLLL;

    public final void LIZ() {
        try {
            if (!this.LIZIZ.isEmpty()) {
                ((LinkedList) this.LIZIZ).clear();
                ((LinkedList) this.LIZJ).clear();
            }
            this.LIZLLL = null;
            C1950207dh.LIZJ("AudioDataCollector clear");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.aud15", "cle", "java/lang/Exception", ProfileManager.VERSION);
            C1950207dh.LIZIZ("clear error", e);
        }
    }

    public C2271221DoL(int i) {
        this.LIZ = i;
    }
}
