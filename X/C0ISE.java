package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ISE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISE extends C0ISC {
    public static final C0ISE LIZIZ = new C0ISE();
    public static boolean LIZJ;

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("User(enable=");
        sb.append(LIZJ);
        sb.append(" featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
