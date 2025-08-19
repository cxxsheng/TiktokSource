package X;

/* renamed from: X.0fmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144380fmD {
    public long LIZ;
    public volatile boolean LIZIZ;

    public C1144380fmD() {
        C1140120ffL.LIZ.getClass();
        C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
        c1150310fvmLIZ.LJ("key_next_profit_remind_time");
        this.LIZ = c1150310fvmLIZ.LIZ.getLong("key_next_profit_remind_time", 0L);
    }

    public final void LIZ() {
        if (this.LIZIZ || System.currentTimeMillis() < this.LIZ * 1000) {
            return;
        }
        this.LIZIZ = true;
        RunnableC436420GxB.LIZ(new RunnableC1144390fmE(new C1144430fmI(this)));
    }
}
