package X;

import com.bytedance.express.util.ThreadTimeUtil;

/* renamed from: X.02kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718802kZ {
    public final long LIZ = System.nanoTime();
    public final long LIZIZ = ThreadTimeUtil.currentThreadTimeMicro();
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final void LIZ() {
        this.LIZJ = System.nanoTime() - this.LIZ;
        this.LJ = ThreadTimeUtil.currentThreadTimeMicro() - this.LIZIZ;
    }
}
