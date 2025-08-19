package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.08Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2124708Dy<T> {
    public boolean LIZ;
    public String LIZIZ;
    public T LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result{success=");
        sb.append(this.LIZ);
        sb.append(", statusMsg='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static <T> C2124708Dy<T> LIZ(T t2) {
        C2124708Dy<T> c2124708Dy = new C2124708Dy<>();
        c2124708Dy.LIZ = false;
        if (t2 != null) {
            c2124708Dy.LIZJ = t2;
        }
        return c2124708Dy;
    }
}
