package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785060Uk9 {
    public final long LIZ;
    public final Message LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public long LJ;
    public boolean LJFF;

    public final void LIZ() {
        if (this.LIZJ < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        if (jCurrentTimeMillis >= this.LIZ) {
            this.LJ += jCurrentTimeMillis;
            this.LIZLLL++;
        }
        this.LIZJ = -1L;
    }

    public C785060Uk9(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = j;
        this.LIZIZ = msg;
        this.LIZJ = -1L;
    }
}
