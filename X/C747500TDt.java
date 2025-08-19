package X;

/* renamed from: X.0TDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747500TDt {
    public volatile Long LIZ;
    public volatile Long LIZIZ;

    public final long LIZ() {
        long jLongValue;
        Long l = this.LIZ;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = this.LIZIZ;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        return jLongValue + jLongValue2;
    }
}
