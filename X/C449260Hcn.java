package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Hcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449260Hcn {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryLoginInfo{uid=");
        sb.append(this.LIZ);
        sb.append(", secUid='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", avatarUrl='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", screenName='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C449260Hcn(long j, String str, String str2, String str3) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
