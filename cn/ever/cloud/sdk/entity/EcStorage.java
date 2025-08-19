package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class EcStorage {
    public final long quota;
    public final long usage;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.quota), Long.valueOf(this.usage)};
    }

    public final EcStorage copy(long j, long j2) {
        return new EcStorage(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcStorage) {
            return CheckNpe.checkEqual(((EcStorage) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcStorage:%s,%s", getObjects());
    }

    public final long getQuota() {
        return this.quota;
    }

    public final long getUsage() {
        return this.usage;
    }

    public EcStorage(long j, long j2) {
        this.quota = j;
        this.usage = j2;
    }
}
