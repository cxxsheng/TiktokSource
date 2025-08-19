package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.memory.MemoryPooledByteBuffer;
import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream;
import com.facebook.imagepipeline.memory.NativeMemoryChunk;
import com.facebook.imagepipeline.memory.PoolConfig;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0zA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889540zA5 {
    public final PoolConfig LIZ;
    public InterfaceC1889010z9E LIZIZ;
    public C1889580zA9 LIZJ;
    public C1889530zA4 LIZLLL;
    public C1889590zAA LJ;
    public C1889110z9O LJFF;
    public C1888940z97 LJI;
    public C1889690zAK LJII;

    public InterfaceC1888230z7y getPooledByteBufferFactory() {
        return getPooledByteBufferFactory(0);
    }

    public int getFlexByteArrayPoolMaxNumThreads() {
        return this.LIZ.getFlexByteArrayPoolParams().maxNumThreads;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0zA9] */
    public C1889580zA9 getBufferMemoryChunkPool() {
        if (this.LIZJ == null) {
            final InterfaceC1889020z9F memoryTrimmableRegistry = this.LIZ.getMemoryTrimmableRegistry();
            final C1889730zAO memoryChunkPoolParams = this.LIZ.getMemoryChunkPoolParams();
            final InterfaceC1890790zC6 memoryChunkPoolStatsTracker = this.LIZ.getMemoryChunkPoolStatsTracker();
            this.LIZJ = new AbstractC1889670zAI(memoryTrimmableRegistry, memoryChunkPoolParams, memoryChunkPoolStatsTracker) { // from class: X.0zA9
                @Override // X.AbstractC1889670zAI, com.facebook.imagepipeline.memory.BasePool
                public final InterfaceC1889120z9P LIZ(int i) {
                    return new C1889130z9Q(i);
                }

                @Override // X.AbstractC1889670zAI
                /* renamed from: LJIJ */
                public final InterfaceC1889120z9P LIZ(int i) {
                    return new C1889130z9Q(i);
                }
            };
        }
        return this.LIZJ;
    }

    public C1889530zA4 getFlexByteArrayPool() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C1889530zA4(this.LIZ.getMemoryTrimmableRegistry(), this.LIZ.getFlexByteArrayPoolParams());
        }
        return this.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0zAA] */
    public C1889590zAA getNativeMemoryChunkPool() {
        if (this.LJ == null) {
            final InterfaceC1889020z9F memoryTrimmableRegistry = this.LIZ.getMemoryTrimmableRegistry();
            final C1889730zAO memoryChunkPoolParams = this.LIZ.getMemoryChunkPoolParams();
            final InterfaceC1890790zC6 memoryChunkPoolStatsTracker = this.LIZ.getMemoryChunkPoolStatsTracker();
            this.LJ = new AbstractC1889670zAI(memoryTrimmableRegistry, memoryChunkPoolParams, memoryChunkPoolStatsTracker) { // from class: X.0zAA
                @Override // X.AbstractC1889670zAI, com.facebook.imagepipeline.memory.BasePool
                public final InterfaceC1889120z9P LIZ(int i) {
                    return new NativeMemoryChunk(i);
                }

                @Override // X.AbstractC1889670zAI
                /* renamed from: LJIJ */
                public final InterfaceC1889120z9P LIZ(int i) {
                    return new NativeMemoryChunk(i);
                }
            };
        }
        return this.LJ;
    }

    public C1888940z97 getPooledByteStreams() {
        if (this.LJI == null) {
            this.LJI = new C1888940z97(getSmallByteArrayPool());
        }
        return this.LJI;
    }

    public InterfaceC1889000z9D getSmallByteArrayPool() {
        if (this.LJII == null) {
            this.LJII = new C1889690zAK(this.LIZ.getMemoryTrimmableRegistry(), this.LIZ.getSmallByteArrayPoolParams(), this.LIZ.getSmallByteArrayPoolStatsTracker());
        }
        return this.LJII;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC1889010z9E getBitmapPool() {
        /*
            r4 = this;
            X.0z9E r0 = r4.LIZIZ
            if (r0 != 0) goto L2a
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            java.lang.String r1 = r0.getBitmapPoolType()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1868884870: goto L66;
                case -1106578487: goto L5d;
                case -404562712: goto L3d;
                case 95945896: goto L2d;
                default: goto L11;
            }
        L11:
            X.0zAJ r3 = new X.0zAJ
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            X.0z9F r2 = r0.getMemoryTrimmableRegistry()
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            X.0zAO r1 = r0.getBitmapPoolParams()
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            X.0zC6 r0 = r0.getBitmapPoolStatsTracker()
            r3.<init>(r2, r1, r0)
            r4.LIZIZ = r3
        L2a:
            X.0z9E r0 = r4.LIZIZ
            return r0
        L2d:
            java.lang.String r0 = "dummy"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            X.0zA1 r0 = new X.0zA1
            r0.<init>()
            r4.LIZIZ = r0
            goto L2a
        L3d:
            java.lang.String r0 = "experimental"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            X.0zC1 r3 = new X.0zC1
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            int r2 = r0.getBitmapPoolMaxPoolSize()
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            int r1 = r0.getBitmapPoolMaxBitmapSize()
            X.0zAH r0 = X.C1889660zAH.getInstance()
            r3.<init>(r2, r1, r0)
            r4.LIZIZ = r3
            goto L2a
        L5d:
            java.lang.String r0 = "legacy"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            goto L11
        L66:
            java.lang.String r0 = "legacy_default_params"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            X.0zAJ r3 = new X.0zAJ
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            X.0z9F r2 = r0.getMemoryTrimmableRegistry()
            X.0zAO r1 = X.C1889700zAL.get()
            com.facebook.imagepipeline.memory.PoolConfig r0 = r4.LIZ
            X.0zC6 r0 = r0.getBitmapPoolStatsTracker()
            r3.<init>(r2, r1, r0)
            r4.LIZIZ = r3
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1889540zA5.getBitmapPool():X.0z9E");
    }

    public C1889540zA5(PoolConfig poolConfig) {
        Preconditions.checkNotNull(poolConfig);
        this.LIZ = poolConfig;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0z9O] */
    public InterfaceC1888230z7y getPooledByteBufferFactory(int i) {
        final AbstractC1889670zAI nativeMemoryChunkPool;
        if (this.LJFF == null) {
            if (i != 0) {
                if (i == 1) {
                    nativeMemoryChunkPool = getBufferMemoryChunkPool();
                } else {
                    throw new IllegalArgumentException("Invalid MemoryChunkType");
                }
            } else {
                nativeMemoryChunkPool = getNativeMemoryChunkPool();
            }
            final C1888940z97 pooledByteStreams = getPooledByteStreams();
            this.LJFF = new InterfaceC1888230z7y(nativeMemoryChunkPool, pooledByteStreams) { // from class: X.0z9O
                public final C1888940z97 LIZ;
                public final AbstractC1889670zAI LIZIZ;

                @Override // X.InterfaceC1888230z7y
                public MemoryPooledByteBufferOutputStream newOutputStream() {
                    return new MemoryPooledByteBufferOutputStream(this.LIZIZ);
                }

                @Override // X.InterfaceC1888230z7y
                public MemoryPooledByteBufferOutputStream newOutputStream(int i2) {
                    return new MemoryPooledByteBufferOutputStream(this.LIZIZ, i2);
                }

                @Override // X.InterfaceC1888230z7y
                public MemoryPooledByteBuffer newByteBuffer(byte[] bArr) throws Throwable {
                    MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.LIZIZ, bArr.length);
                    try {
                        try {
                            memoryPooledByteBufferOutputStream.write(bArr, 0, bArr.length);
                            return memoryPooledByteBufferOutputStream.toByteBuffer();
                        } catch (IOException e) {
                            C1785210wRo.LIZIZ(e);
                            throw null;
                        }
                    } finally {
                        memoryPooledByteBufferOutputStream.close();
                    }
                }

                @Override // X.InterfaceC1888230z7y
                public MemoryPooledByteBuffer newByteBuffer(InputStream inputStream) throws Throwable {
                    MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.LIZIZ);
                    try {
                        this.LIZ.LIZIZ(inputStream, memoryPooledByteBufferOutputStream);
                        return memoryPooledByteBufferOutputStream.toByteBuffer();
                    } finally {
                        memoryPooledByteBufferOutputStream.close();
                    }
                }

                {
                    this.LIZIZ = nativeMemoryChunkPool;
                    this.LIZ = pooledByteStreams;
                }

                @Override // X.InterfaceC1888230z7y
                public MemoryPooledByteBuffer newByteBuffer(InputStream inputStream, int i2) throws Throwable {
                    MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.LIZIZ, i2);
                    try {
                        this.LIZ.LIZIZ(inputStream, memoryPooledByteBufferOutputStream);
                        return memoryPooledByteBufferOutputStream.toByteBuffer();
                    } finally {
                        memoryPooledByteBufferOutputStream.close();
                    }
                }

                @Override // X.InterfaceC1888230z7y
                public MemoryPooledByteBuffer newByteBuffer(InputStream inputStream, int i2, String str) throws Throwable {
                    MemoryPooledByteBuffer byteBuffer;
                    MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.LIZIZ, i2);
                    try {
                        if (this.LIZ.LIZ(inputStream, memoryPooledByteBufferOutputStream, str) != -1) {
                            byteBuffer = memoryPooledByteBufferOutputStream.toByteBuffer();
                        } else {
                            byteBuffer = null;
                        }
                        return byteBuffer;
                    } finally {
                        memoryPooledByteBufferOutputStream.close();
                    }
                }
            };
        }
        return this.LJFF;
    }
}
