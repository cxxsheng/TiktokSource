package com.bytedance.android.chunkstreamprediction.network;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes20.dex */
public class ChunkReadingReport {
    public final List<Snapshot> LIZ;
    public volatile long LIZIZ;

    public final synchronized List<Snapshot> LIZ() {
        return this.LIZ;
    }

    public ChunkReadingReport copy() {
        return new ChunkReadingReport(LIZ(), this.LIZIZ);
    }

    public ChunkReadingReport() {
        this.LIZ = new ArrayList();
    }

    public static final class Snapshot {
        public volatile long LIZ;
        public volatile long LIZIZ;
        public volatile long LIZJ;
        public volatile long LIZLLL;
        public volatile long LJ;
        public volatile long LJFF;
        public volatile int byteCount;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.toString());
            sb.append(", startTs: ");
            sb.append(this.LIZ);
            sb.append(", endTs: ");
            sb.append(this.LJFF);
            sb.append(", readFinishTs: ");
            sb.append(this.LIZJ);
            sb.append(", deserializeFinishTs: ");
            sb.append(this.LIZLLL);
            sb.append(", distributeFinishTs: ");
            sb.append(this.LJ);
            sb.append(", byteCount: ");
            sb.append(this.byteCount);
            return StringBuilderCache.release(sb);
        }
    }

    public ChunkReadingReport(List<Snapshot> list, long j) {
        this.LIZ = new ArrayList(list);
        this.LIZIZ = j;
    }
}
