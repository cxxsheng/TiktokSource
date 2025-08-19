package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0tDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660930tDM {
    public static final C1660930tDM LIZJ = new C1660930tDM(true, null);
    public static final C1660930tDM LIZLLL = new C1660930tDM(false, "list player is null");
    public final boolean LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(success=");
        sb.append(this.LIZ);
        sb.append(", msg=\"");
        sb.append(this.LIZIZ);
        sb.append("\")");
        return StringBuilderCache.release(sb);
    }

    public C1660930tDM(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
