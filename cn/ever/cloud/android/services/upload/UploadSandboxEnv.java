package cn.ever.cloud.android.services.upload;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadSandboxEnv {
    public final boolean copyToSandbox;
    public final long crc;
    public final String md5;
    public final String sandboxPath;
    public final long size;
    public boolean uploadPass;

    private Object[] getObjects() {
        return new Object[]{this.sandboxPath, this.md5, Long.valueOf(this.crc), Long.valueOf(this.size), Boolean.valueOf(this.copyToSandbox)};
    }

    public final UploadSandboxEnv copy(String sandboxPath, String md5, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        Intrinsics.checkNotNullParameter(md5, "md5");
        return new UploadSandboxEnv(sandboxPath, md5, j, j2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadSandboxEnv) {
            return CheckNpe.checkEqual(((UploadSandboxEnv) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadSandboxEnv:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getCopyToSandbox() {
        return this.copyToSandbox;
    }

    public final long getCrc() {
        return this.crc;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSandboxPath() {
        return this.sandboxPath;
    }

    public final long getSize() {
        return this.size;
    }

    public final boolean getUploadPass() {
        return this.uploadPass;
    }

    public final void setUploadPass(boolean z) {
        this.uploadPass = z;
    }

    public UploadSandboxEnv(String sandboxPath, String md5, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.sandboxPath = sandboxPath;
        this.md5 = md5;
        this.crc = j;
        this.size = j2;
        this.copyToSandbox = z;
    }
}
