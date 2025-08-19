package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HDO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDO {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final int LJI;
    public final int LJII;

    public C1HDO() {
        this("", "", 0L, 0L, 0L, 1.0f, 0, 0);
    }

    public C1HDO(String key, String path, long j, long j2, long j3, float f, int i, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = key;
        this.LIZIZ = path;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = f;
        this.LJI = i;
        this.LJII = i2;
    }
}
