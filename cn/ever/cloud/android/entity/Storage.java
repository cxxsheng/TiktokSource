package cn.ever.cloud.android.entity;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public final class Storage {
    public final long mediaNum;
    public final long quota;
    public final long usage;
    public final long userId;

    public final Storage copy(long j, long j2, long j3, long j4) {
        return new Storage(j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Storage)) {
            return false;
        }
        Storage storage = (Storage) obj;
        return this.userId == storage.userId && this.quota == storage.quota && this.usage == storage.usage && this.mediaNum == storage.mediaNum;
    }

    public int hashCode() {
        long j = this.userId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.quota;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.usage;
        long j4 = this.mediaNum;
        return ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4));
    }

    public final long getMediaNum() {
        return this.mediaNum;
    }

    public final long getQuota() {
        return this.quota;
    }

    public final long getUsage() {
        return this.usage;
    }

    public final long getUserId() {
        return this.userId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quota:");
        long j = 1024;
        sb.append((this.quota / j) / j);
        sb.append("M, usage:");
        sb.append((this.usage / j) / j);
        sb.append('M');
        return StringBuilderCache.release(sb);
    }

    public Storage(long j, long j2, long j3, long j4) {
        this.userId = j;
        this.quota = j2;
        this.usage = j3;
        this.mediaNum = j4;
    }
}
