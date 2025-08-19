package X;

import java.io.Closeable;
import java.io.IOException;
import okio.Source;

/* renamed from: X.1A7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178431A7i implements Closeable {
    public final String a;
    public final long b;
    public final Source[] c;
    public final /* synthetic */ C1A7I d;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        for (Source source : this.c) {
            C1292090jcS.LIZJ(source);
        }
    }

    public C2178431A7i(C1A7I c1a7i, String str, long j, Source[] sourceArr) {
        this.d = c1a7i;
        this.a = str;
        this.b = j;
        this.c = sourceArr;
    }
}
