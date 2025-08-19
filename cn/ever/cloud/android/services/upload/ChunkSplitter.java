package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.network.entity.NChunk;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes6.dex */
public final class ChunkSplitter implements Iterator<NChunk>, KMappedMarker {
    public static final Companion Companion = new Companion();
    public long currentOffset;
    public final long offset;
    public final long partSize;
    public final long size;

    public static final class Companion {
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.currentOffset < this.offset + this.size) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public NChunk next() {
        long jMin = this.size - (this.currentOffset - this.offset);
        long j = this.partSize;
        if (jMin <= j || jMin - j >= 1048576) {
            jMin = Math.min(j, jMin);
        }
        NChunk nChunk = new NChunk(this.currentOffset, jMin);
        this.currentOffset += jMin;
        return nChunk;
    }

    public ChunkSplitter(long j, long j2, long j3) {
        this.offset = j;
        this.size = j2;
        this.partSize = j3;
        this.currentOffset = j;
    }
}
