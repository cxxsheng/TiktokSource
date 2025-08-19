package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0b26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962030b26 {
    public boolean LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public long LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchResult(success=");
        sb.append(this.LIZ);
        sb.append(", data=~~~, errMsg=");
        sb.append((Object) this.LIZJ);
        sb.append(", timeConsumed=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962030b26(String str, String str2, boolean z, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? "" : str2;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = 0L;
    }
}
