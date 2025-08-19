package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HTN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTN {
    public String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadResult(isSuccess=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg='");
        sb.append(this.LJ);
        sb.append("', readType=");
        sb.append(this.LJFF);
        sb.append(", fromPkg='");
        sb.append(this.LIZJ);
        sb.append("', key='");
        sb.append(this.LIZ);
        sb.append("', value='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0HTN(String str, String str2, boolean z, int i) {
        this(0, str, (i & 4) != 0 ? "" : str2, (i & 2) != 0 ? false : z);
    }

    public C0HTN(int i, String str, String str2, boolean z) {
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = str2;
        this.LJFF = i;
        this.LIZ = "";
        this.LIZIZ = "";
    }
}
