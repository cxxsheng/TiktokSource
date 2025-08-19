package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0R7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695040R7z extends C0R5M {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConcatFinishedEvent{videoPath='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", audioPath='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", metadata= ");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C695040R7z(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = i;
        this.LIZJ = str3;
    }
}
