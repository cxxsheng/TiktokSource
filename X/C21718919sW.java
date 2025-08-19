package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* renamed from: X.19sW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21718919sW extends AbstractC21719019sX {
    public long a;

    public final int getCount() {
        long j;
        synchronized (this) {
            j = this.a;
        }
        if (j <= 2147483647L) {
            return (int) j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The byte count ");
        sb.append(j);
        sb.append(" is too large to be converted to an int");
        throw new ArithmeticException(StringBuilderCache.release(sb));
    }

    public C21718919sW(InputStream inputStream) {
        super(inputStream);
    }

    @Override // X.AbstractC21719019sX, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        long jSkip;
        jSkip = super.skip(j);
        this.a += jSkip;
        return jSkip;
    }
}
