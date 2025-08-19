package X;

/* renamed from: X.0kNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321100kNF {
    public static final Exception LIZ(Throwable th) {
        if (th == null) {
            return null;
        }
        if (th instanceof Exception) {
            return (Exception) th;
        }
        return new Exception(th);
    }
}
