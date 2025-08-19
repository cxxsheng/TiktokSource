package X;

import com.bytedance.jedi.arch.ext.list.Payload;

/* renamed from: X.16NA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16NA extends Payload {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public C16NA() {
        this(0L, 0L, false, 0L, null, 63);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C16NA(long j, long j2, boolean z, long j3, String str, int i) {
        z = (i & 1) != 0 ? true : z;
        j = (i & 4) != 0 ? 0L : j;
        j2 = (i & 8) != 0 ? 0L : j2;
        j3 = (i & 16) != 0 ? 0L : j3;
        str = (i & 32) != 0 ? "" : str;
        super(z, 0);
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = str;
    }
}
