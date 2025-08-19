package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1970407gx {
    public int LIZ;
    public String LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{taskType=");
        int i = this.LIZJ;
        String str2 = "N/A";
        if (1 == i) {
            str = "player";
        } else if (2 != i) {
            str = "N/A";
        } else {
            str = "preloader";
        }
        sb.append(str);
        sb.append(", action=");
        int i2 = this.LIZ;
        if (-1 == i2) {
            str2 = "und";
        } else if (i2 == 0) {
            str2 = "start";
        } else if (1 == i2) {
            str2 = "complete";
        } else if (2 == i2) {
            str2 = "cancel";
        }
        sb.append(str2);
        sb.append(", bytesLoaded=");
        sb.append(this.LIZLLL);
        sb.append(", off=");
        sb.append(this.LJFF);
        sb.append(", endOff=");
        sb.append(this.LJI);
        sb.append(", fileKey: ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
