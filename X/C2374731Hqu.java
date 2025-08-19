package X;

import java.io.Closeable;

/* renamed from: X.1Hqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374731Hqu implements Closeable {
    public final int a;
    public final byte[] b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public long h;
    public int i;
    public long j;
    public C2374751Hqw k;
    public C2374771Hqy l;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f = true;
    }

    public C2374731Hqu() {
        byte[] bArr = C2374761Hqx.LIZ;
        this.b = new byte[8];
        this.i = -1;
        this.a = 8;
        this.d = false;
    }
}
