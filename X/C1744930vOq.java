package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744930vOq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompileResult{videoPath=");
        sb.append(this.LIZ);
        sb.append(", videoMd5=");
        sb.append(this.LIZIZ);
        sb.append(", checkPic=");
        sb.append(this.LIZJ);
        sb.append(", thumbnailPath=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1744930vOq(String str, String str2, String str3, String str4, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
    }
}
