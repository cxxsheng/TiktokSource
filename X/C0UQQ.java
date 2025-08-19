package X;

import com.bytedance.ies.ugc.aweme.classroom.uploader.model.UploadFileType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQQ implements C0UQO {
    public final String LIZ;
    public final UploadFileType LIZIZ;

    @Override // X.C0UQO
    public final UploadFileType LIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMedia:%s", this.LIZ);
    }

    public C0UQQ(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = videoPath;
        this.LIZIZ = UploadFileType.VIDEO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UQQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UQQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
