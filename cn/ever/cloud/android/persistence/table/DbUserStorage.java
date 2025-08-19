package cn.ever.cloud.android.persistence.table;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class DbUserStorage {
    public final long mediaNum;
    public final long quota;
    public final long usage;
    public final long userId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.userId), Long.valueOf(this.quota), Long.valueOf(this.usage), Long.valueOf(this.mediaNum)};
    }

    public final DbUserStorage copy(long j, long j2, long j3, long j4) {
        return new DbUserStorage(j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbUserStorage) {
            return CheckNpe.checkEqual(((DbUserStorage) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DbUserStorage:%s,%s,%s,%s", getObjects());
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

    public DbUserStorage(long j, long j2, long j3, long j4) {
        this.userId = j;
        this.quota = j2;
        this.usage = j3;
        this.mediaNum = j4;
    }
}
