package cn.ever.cloud.android.services.upload;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UploadTaskItemId {
    public final long inner;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.inner)};
    }

    public final UploadTaskItemId copy(long j) {
        return new UploadTaskItemId(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadTaskItemId) {
            return CheckNpe.checkEqual(((UploadTaskItemId) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadTaskItemId:%s", getObjects());
    }

    public final long getInner() {
        return this.inner;
    }

    public UploadTaskItemId(long j) {
        this.inner = j;
    }
}
