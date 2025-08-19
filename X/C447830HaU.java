package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447830HaU {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{updateTime=");
        sb.append(this.LIZ);
        sb.append(", deviceId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", versionCode='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", token='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C447830HaU(int i, String str, String str2, String str3, long j, String str4) {
        this.LJ = i;
        this.LIZLLL = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZ = j;
        this.LJFF = str4;
    }
}
