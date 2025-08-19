package X;

/* renamed from: X.07Kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1887307Kq {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Long l) {
        if (l == null || l.longValue() <= 0 || l.longValue() >= System.currentTimeMillis()) {
            return 0L;
        }
        return System.currentTimeMillis() - l.longValue();
    }
}
