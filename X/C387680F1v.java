package X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.0F1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387680F1v {
    public final C0F20<C387710F1y> LIZ;

    public C387680F1v(C387700F1x c387700F1x) {
        this.LIZ = c387700F1x;
    }

    public final boolean LIZ(int i) {
        if (i < 0 || i >= this.LIZ.getSize()) {
            return false;
        }
        C387690F1w<C387710F1y> c387690F1w = this.LIZ.get(i);
        Function1<Integer, C385750Exe> function1 = c387690F1w.LIZJ.LIZJ;
        int i2 = i - c387690F1w.LIZ;
        if (function1 != null && function1.invoke(Integer.valueOf(i2)) == C385750Exe.LIZ) {
            return true;
        }
        return false;
    }
}
