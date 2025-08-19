package X;

import com.bytedance.ies.ugc.aweme.classroom.uploader.model.UploadFileType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQN implements C0UQO {
    public final List<String> LIZ;
    public final UploadFileType LIZIZ;

    @Override // X.C0UQO
    public final UploadFileType LIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageMedia:%s", this.LIZ);
    }

    public C0UQN(List<String> imageList) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.LIZ = imageList;
        this.LIZIZ = UploadFileType.IMAGE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UQN)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UQN) obj).LIZ}, new Object[]{this.LIZ});
    }
}
