package X;

import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ppu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531070ppu extends ByteArrayOutputStream {
    public final AtomicBoolean a;
    public final AtomicBoolean b;
    public final CountDownLatch c;
    public final Object d;
    public C1530670ppG e;
    public final AtomicInteger f;

    public final byte[] LIZIZ() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public final int LIZJ() {
        int i;
        synchronized (this.d) {
            i = ((ByteArrayOutputStream) this).count;
        }
        return i;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b.compareAndSet(false, true)) {
            C1530670ppG c1530670ppG = this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConcurrentIOMeta@");
            sb.append(hashCode());
            sb.append(" closed");
            C1530670ppG.LIZ(c1530670ppG, 4, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
            super.close();
            synchronized (this.d) {
                ((ByteArrayOutputStream) this).buf = null;
                ((ByteArrayOutputStream) this).count = 0;
                C1530670ppG.LIZ(this.e, 3, "Concurrent", "release locker for #close", false, null, null, 56);
                this.d.notifyAll();
            }
            this.c.countDown();
            C1530670ppG.LIZ(this.e, 3, "Concurrent", "release finishWaiter for #close", false, null, null, 56);
        }
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConcurrentIOMeta@");
        sb.append(hashCode());
        sb.append("(readAvailable=");
        sb.append(LIZJ());
        sb.append(", isFulFilled=");
        sb.append(this.a.get());
        sb.append(", isClosed=");
        sb.append(this.b.get());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        if (!this.a.compareAndSet(false, true)) {
            C1530670ppG.LIZ(this.e, 4, "Concurrent", "already finished when invoke finish", false, null, null, 56);
            return;
        }
        C1530670ppG c1530670ppG = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke finished success, closed=");
        sb.append(this.b.get());
        C1530670ppG.LIZ(c1530670ppG, 4, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
        int iLIZJ = LIZJ();
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        if (bArr == null) {
            Intrinsics.throwNpe();
        }
        if (iLIZJ < bArr.length) {
            byte[] bArr2 = ((ByteArrayOutputStream) this).buf;
            Intrinsics.checkExpressionValueIsNotNull(bArr2, "super.buf");
            byte[] bArrCopyOf = Arrays.copyOf(bArr2, LIZJ());
            Intrinsics.checkExpressionValueIsNotNull(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            ((ByteArrayOutputStream) this).buf = bArrCopyOf;
        }
        synchronized (this.d) {
            C1530670ppG.LIZ(this.e, 3, "Concurrent", "release locker for #finish", false, null, null, 56);
            this.d.notifyAll();
        }
        this.c.countDown();
        C1530670ppG.LIZ(this.e, 3, "Concurrent", "release finishWaiter for #finish", false, null, null, 56);
    }

    public C1531070ppu(int i, C1530670ppG c1530670ppG, AtomicInteger atomicInteger) {
        super(i);
        this.e = c1530670ppG;
        this.f = atomicInteger;
        this.a = new AtomicBoolean(false);
        this.b = new AtomicBoolean(false);
        this.c = new CountDownLatch(1);
        this.d = new Object();
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        if (bArr != null) {
            synchronized (this.d) {
                if (!this.b.get()) {
                    if (this.a.get()) {
                        C1530670ppG c1530670ppG = this.e;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("buffer has been fulfilled, buffer={b:");
                        sb.append(((ByteArrayOutputStream) this).buf);
                        sb.append(", size:");
                        sb.append(((ByteArrayOutputStream) this).count);
                        sb.append("}, write={b:");
                        sb.append(bArr);
                        sb.append(", off:");
                        sb.append(i);
                        sb.append(", len:");
                        sb.append(i2);
                        sb.append('}');
                        C1530670ppG.LIZ(c1530670ppG, 6, "Concurrent", StringBuilderCache.release(sb), true, null, null, 48);
                    }
                    C1530670ppG c1530670ppG2 = this.e;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("write (bytes:");
                    sb2.append(bArr);
                    sb2.append(", size=");
                    sb2.append(Math.min(bArr.length - i, i2));
                    sb2.append(')');
                    C1530670ppG.LIZ(c1530670ppG2, 3, "Concurrent", StringBuilderCache.release(sb2), false, null, null, 56);
                    super.write(bArr, i, i2);
                    this.d.notifyAll();
                } else {
                    throw new IOException("ConcurrentIOMeta closed!");
                }
            }
            return;
        }
        throw new IOException("ByteArray is NULL!");
    }

    public final int read(int i, byte[] bArr, int i2, int i3) throws IOException {
        long j;
        if (!this.b.get()) {
            if (bArr != null) {
                Ref.IntRef intRef = new Ref.IntRef();
                int andIncrement = this.f.getAndIncrement();
                synchronized (this.d) {
                    intRef.element = ((ByteArrayOutputStream) this).count - i;
                    while (intRef.element <= 0) {
                        C1530670ppG c1530670ppG = this.e;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(andIncrement);
                        sb.append("]count=");
                        sb.append(((ByteArrayOutputStream) this).count);
                        sb.append(", start=");
                        sb.append(i);
                        sb.append(", sizeCanRead=");
                        sb.append(intRef.element);
                        sb.append(", isFulFilled=");
                        sb.append(this.a.get());
                        sb.append(", isClosed=");
                        sb.append(this.b);
                        C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
                        if (this.a.get() || this.b.get()) {
                            return -1;
                        }
                        C1530670ppG c1530670ppG2 = this.e;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(andIncrement);
                        sb2.append("]start to wait writing");
                        C1530670ppG.LIZ(c1530670ppG2, 3, "Concurrent", StringBuilderCache.release(sb2), false, null, null, 56);
                        Object obj = this.d;
                        if (ThreadUtils.LIZ()) {
                            j = 500;
                        } else {
                            j = 1000;
                        }
                        obj.wait(j);
                        C1530670ppG c1530670ppG3 = this.e;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('[');
                        sb3.append(andIncrement);
                        sb3.append("]receive write side release");
                        C1530670ppG.LIZ(c1530670ppG3, 3, "Concurrent", StringBuilderCache.release(sb3), false, null, null, 56);
                        intRef.element = ((ByteArrayOutputStream) this).count - i;
                    }
                    if (this.b.get()) {
                        return -1;
                    }
                    Integer numValueOf = Integer.valueOf(((ByteArrayOutputStream) this).count);
                    byte[] bArr2 = ((ByteArrayOutputStream) this).buf;
                    if (bArr2 == null) {
                        Intrinsics.throwNpe();
                    }
                    Pair pair = TuplesKt.to(numValueOf, bArr2);
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    byte[] bArr3 = (byte[]) pair.getSecond();
                    C1530670ppG c1530670ppG4 = this.e;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('[');
                    sb4.append(andIncrement);
                    sb4.append("]get snapshot: {maxReadableSize:");
                    sb4.append(iIntValue);
                    sb4.append(", buffer:");
                    sb4.append(bArr3);
                    sb4.append(", sizeCanRead=");
                    sb4.append(intRef.element);
                    sb4.append('}');
                    C1530670ppG.LIZ(c1530670ppG4, 4, "Concurrent", StringBuilderCache.release(sb4), false, null, null, 56);
                    int iMin = Math.min(bArr.length - i2, i3);
                    if (iMin <= 0) {
                        return 0;
                    }
                    int iMin2 = Math.min(intRef.element, iMin);
                    C1530670ppG c1530670ppG5 = this.e;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append('[');
                    sb5.append(andIncrement);
                    sb5.append("]read from buffer: {sizeCanRead:");
                    sb5.append(intRef.element);
                    sb5.append(", sizeToRead:");
                    sb5.append(iMin);
                    sb5.append(", readSize=");
                    sb5.append(iMin2);
                    sb5.append('}');
                    C1530670ppG.LIZ(c1530670ppG5, 4, "Concurrent", StringBuilderCache.release(sb5), false, null, null, 56);
                    ArraysKt.copyInto(bArr3, bArr, i2, i, i + iMin2);
                    return iMin2;
                }
            }
            throw new IOException("ByteArray is NULL!");
        }
        throw new IOException("ConcurrentIOMeta closed!");
    }
}
