package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Gv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351791Gv0 {
    public final C2351781Guz LIZ;
    public final C2351841Gv5 LIZIZ;
    public boolean LIZJ = true;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" ");
        if (!this.LIZJ) {
            str = "+>";
        } else {
            str = "->";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C2351791Gv0(C2351781Guz c2351781Guz, C2351841Gv5 c2351841Gv5) {
        this.LIZ = c2351781Guz;
        this.LIZIZ = c2351841Gv5;
    }
}
