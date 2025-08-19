package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744510vOA {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("imagePath=");
        sb.append(this.LIZ);
        sb.append(", videoPath=");
        sb.append(this.LIZIZ);
        sb.append(", imageWidth=");
        sb.append(this.LIZJ);
        sb.append(", imageHeight=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1744510vOA(String str, String str2, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
