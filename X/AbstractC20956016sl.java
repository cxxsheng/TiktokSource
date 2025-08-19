package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20956016sl {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("(channelId=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", bizType=");
        sb.append(this.LIZJ);
        sb.append(", state=");
        sb.append(this.LIZLLL);
        sb.append(", linkMicId='");
        sb.append(this.LJ);
        sb.append("', name='");
        sb.append(this.LJI);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public AbstractC20956016sl(String str, int i, String str2, int i2, long j, String str3, int i3) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
