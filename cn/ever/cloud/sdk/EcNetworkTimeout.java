package cn.ever.cloud.sdk;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class EcNetworkTimeout {
    public final long downloadMs;
    public final long generalMs;
    public final long uploadMs;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.generalMs), Long.valueOf(this.uploadMs), Long.valueOf(this.downloadMs)};
    }

    public final EcNetworkTimeout copy(long j, long j2, long j3) {
        return new EcNetworkTimeout(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcNetworkTimeout) {
            return CheckNpe.checkEqual(((EcNetworkTimeout) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcNetworkTimeout:%s,%s,%s", getObjects());
    }

    public final long getDownloadMs() {
        return this.downloadMs;
    }

    public final long getGeneralMs() {
        return this.generalMs;
    }

    public final long getUploadMs() {
        return this.uploadMs;
    }

    public EcNetworkTimeout(long j, long j2, long j3) {
        this.generalMs = j;
        this.uploadMs = j2;
        this.downloadMs = j3;
    }
}
