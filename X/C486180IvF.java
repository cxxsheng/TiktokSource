package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486180IvF {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{appId: ");
        sb.append(this.LIZ);
        sb.append(", uniqueId: ");
        sb.append(this.LIZIZ);
        sb.append(", appName: ");
        sb.append((String) null);
        sb.append(", isGame: ");
        sb.append(this.LIZJ);
        sb.append(", isSpecial: ");
        sb.append(this.LIZLLL);
        sb.append(", preAppId: ");
        sb.append(this.LJ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
