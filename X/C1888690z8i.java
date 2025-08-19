package X;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.0z8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888690z8i implements PooledByteBuffer, ResourceReleaser<C1888690z8i>, InterfaceC1889460z9x {
    public Map<String, String> a;
    public final CloseableReference<PooledByteBuffer> byteBufferRef;
    public boolean isHitBitmapMemoryCache;
    public boolean isHitEncodeMemoryCache;

    public Map<String, String> getExtraInfo() {
        return this.a;
    }

    @Override // X.InterfaceC1889460z9x
    public void hitBitmapMemoryCache() {
        setHitBitmapMemoryCache(true);
    }

    @Override // X.InterfaceC1889460z9x
    public void hitEncodeMemoryCache() {
        setHitEncodeMemoryCache(true);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.byteBufferRef.get().close();
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public ByteBuffer getByteBuffer() {
        return this.byteBufferRef.get().getByteBuffer();
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public long getNativePtr() {
        return this.byteBufferRef.get().getNativePtr();
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public boolean isClosed() {
        return this.byteBufferRef.get().isClosed();
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public int size() {
        return this.byteBufferRef.get().size();
    }

    public void setExtraInfo(Map<String, String> map) {
        this.a = map;
    }

    public void setHitBitmapMemoryCache(boolean z) {
        this.isHitBitmapMemoryCache = z;
    }

    public void setHitEncodeMemoryCache(boolean z) {
        this.isHitEncodeMemoryCache = z;
    }

    public C1888690z8i(CloseableReference<PooledByteBuffer> closeableReference) {
        this.byteBufferRef = closeableReference;
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public byte read(int i) {
        return this.byteBufferRef.get().read(i);
    }

    @Override // com.facebook.common.references.ResourceReleaser
    public void release(C1888690z8i c1888690z8i) {
        c1888690z8i.byteBufferRef.close();
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public int read(int i, byte[] bArr, int i2, int i3) {
        return this.byteBufferRef.get().read(i, bArr, i2, i3);
    }
}
