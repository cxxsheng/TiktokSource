package X;

import com.facebook.common.internal.Preconditions;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: X.0z9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889130z9Q implements InterfaceC1889120z9P, Closeable {
    public ByteBuffer a;
    public final int b;
    public final long c = System.identityHashCode(this);

    @Override // X.InterfaceC1889120z9P
    public int getSize() {
        return this.b;
    }

    @Override // X.InterfaceC1889120z9P
    public long getUniqueId() {
        return this.c;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized ByteBuffer getByteBuffer() {
        return this.a;
    }

    @Override // X.InterfaceC1889120z9P
    public long getNativePtr() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    @Override // X.InterfaceC1889120z9P, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.a = null;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized boolean isClosed() {
        boolean z;
        if (this.a != null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public C1889130z9Q(int i) {
        this.a = ByteBuffer.allocateDirect(i);
        this.b = i;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized byte read(int i) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!isClosed()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        if (i >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        if (i >= this.b) {
            z3 = false;
        }
        Preconditions.checkArgument(z3);
        return this.a.get(i);
    }

    @Override // X.InterfaceC1889120z9P
    public void copy(int i, InterfaceC1889120z9P interfaceC1889120z9P, int i2, int i3) {
        Preconditions.checkNotNull(interfaceC1889120z9P);
        if (interfaceC1889120z9P.getUniqueId() == getUniqueId()) {
            Preconditions.checkArgument(false);
        }
        if (interfaceC1889120z9P.getUniqueId() < getUniqueId()) {
            synchronized (interfaceC1889120z9P) {
                synchronized (this) {
                    LIZ(i, interfaceC1889120z9P, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC1889120z9P) {
                    LIZ(i, interfaceC1889120z9P, i2, i3);
                }
            }
        }
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized int read(int i, byte[] bArr, int i2, int i3) {
        boolean z;
        int iMin;
        Preconditions.checkNotNull(bArr);
        if (!isClosed()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        iMin = Math.min(Math.max(0, this.b - i), i3);
        C1889140z9R.LIZ(i, bArr.length, i2, iMin, this.b);
        this.a.position(i);
        this.a.get(bArr, i2, iMin);
        return iMin;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized int write(int i, byte[] bArr, int i2, int i3) {
        boolean z;
        int iMin;
        Preconditions.checkNotNull(bArr);
        if (!isClosed()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        iMin = Math.min(Math.max(0, this.b - i), i3);
        C1889140z9R.LIZ(i, bArr.length, i2, iMin, this.b);
        this.a.position(i);
        this.a.put(bArr, i2, iMin);
        return iMin;
    }

    public final void LIZ(int i, InterfaceC1889120z9P interfaceC1889120z9P, int i2, int i3) {
        if (interfaceC1889120z9P instanceof C1889130z9Q) {
            Preconditions.checkState(!isClosed());
            Preconditions.checkState(!interfaceC1889120z9P.isClosed());
            C1889140z9R.LIZ(i, interfaceC1889120z9P.getSize(), i2, i3, this.b);
            this.a.position(i);
            interfaceC1889120z9P.getByteBuffer().position(i2);
            byte[] bArr = new byte[i3];
            this.a.get(bArr, 0, i3);
            interfaceC1889120z9P.getByteBuffer().put(bArr, 0, i3);
            return;
        }
        throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
    }
}
